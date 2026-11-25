package memoryv2

import (
	"context"
	"crypto/sha256"
	"encoding/hex"
	jsonv2 "encoding/json/v2"
	"errors"
	"math"
	"strconv"
	"strings"
	"time"

	"github.com/jackc/pgx/v5"
	"github.com/oklog/ulid/v2"
	"github.com/park285/shared-go/postgres/pgxdb"
	"github.com/valkey-io/valkey-go"

	"github.com/kapu/chat-bot-go-kakao/internal/session/memoryv2/memtypes"
	"github.com/kapu/chat-bot-go-kakao/internal/storage/pgwrite"
	"github.com/kapu/chat-bot-go-kakao/internal/storage/valkeyimport"
)

var (
	errImport        = errors.New("session context import could not verify source and destination")
	errSourceExpired = errors.New("session context source expired during import")
)

type importedSession struct {
	turnWindow

	parts                            map[string]bool
	recentMeta                       memtypes.RecentMeta
	stateMeta                        memtypes.StateMeta
	lastSegment                      int64
	compactedTurn, compactedExchange int64
	segmentHash                      string
	stateHash                        string
}

type turnWindow struct {
	turns, replay, exchanges int
	lastTurn, lastExchange   int64
}

func ImportValkey(ctx context.Context, src valkey.Client, tx pgx.Tx) (int64, error) {
	if src == nil || tx == nil {
		return 0, errImport
	}

	var verify bool

	if err := pgxdb.QueryRow(ctx, tx, contextPartsExistSQL).Scan(&verify); err != nil {
		return 0, errImport
	}

	sessions := make(importedSessions)

	var count int64

	err := valkeyimport.Scan(ctx, src, "chatbot:session:*", func(key string) error {
		copied, err := sessions.copyKey(ctx, src, tx, key, verify)
		if copied {
			count++
		}

		return err
	})
	if err != nil {
		return 0, errImport
	}

	for _, session := range sessions {
		if !session.valid() {
			return 0, errImport
		}
	}

	if err := sessions.verifyCoverage(ctx, tx); err != nil {
		return 0, errImport
	}

	return count, nil
}

type importedSessions map[string]*importedSession

func (sessions importedSessions) copyKey(ctx context.Context, src valkey.Client, tx pgx.Tx, key string, verify bool) (bool, error) {
	raw, ok := strings.CutPrefix(key, "chatbot:session:{")
	sid, part, end := strings.Cut(raw, "}:")

	if !ok || !end {
		return false, errImport
	}

	if _, err := ulid.ParseStrict(sid); err != nil {
		return false, errImport
	}

	expiry, copyErr := src.Do(ctx, src.B().Pexpiretime().Key(key).Build()).AsInt64()
	if copyErr != nil || expiry < -2 {
		return false, errImport
	}

	if expiry == -2 {
		return false, nil
	}

	session, ownerErr := sessions.owner(ctx, tx, sid)
	if ownerErr != nil {
		return false, ownerErr
	}

	candidate := *session

	copyErr = pgwrite.Savepoint(ctx, tx, func(sub pgx.Tx) error {
		readErr := candidate.copyPart(ctx, src, sub, sid, part, key, expiry, verify)

		final, err := src.Do(ctx, src.B().Pexpiretime().Key(key).Build()).AsInt64()
		if err != nil {
			return errImport
		}

		if final == -2 && valkeyimport.Expired(ctx, src, expiry) {
			return errSourceExpired
		}

		if final != expiry {
			return errImport
		}

		return readErr
	})

	if errors.Is(copyErr, errSourceExpired) {
		return false, nil
	}

	if copyErr != nil {
		return false, errImport
	}

	*session = candidate
	session.parts[part] = true

	return true, nil
}

func (sessions importedSessions) owner(ctx context.Context, tx pgx.Tx, sid string) (*importedSession, error) {
	if s := sessions[sid]; s != nil {
		return s, nil
	}

	var owned bool

	if err := pgxdb.QueryRow(ctx, tx, sessionOwnerExistsSQL, sid).Scan(&owned); err != nil || !owned {
		return nil, errImport
	}

	s := &importedSession{parts: make(map[string]bool)}

	sessions[sid] = s

	return s, nil
}

func (s *importedSession) valid() bool {
	compacted := s.parts["state"]
	if s.parts["meta"] != compacted || s.parts["segments"] != compacted {
		return false
	}

	if !s.parts["recent_meta"] {
		return !compacted && !s.parts["recent"]
	}

	m := s.recentMeta
	if !validRecentCounters(&m) || m.RecentTurnsExact != s.turns || m.RecentExchangesExact != s.exchanges || m.RecentReplayTokensEst != s.replay {
		return false
	}

	if s.turns > 0 && (m.TurnSeq != s.lastTurn || m.ExchangeSeq != s.lastExchange) {
		return false
	}

	if m.TurnSeq-int64(s.turns) != s.compactedTurn || m.ExchangeSeq-int64(s.exchanges) != s.compactedExchange {
		return false
	}

	return !compacted || s.validCompaction()
}

func validRecentCounters(m *memtypes.RecentMeta) bool {
	return m.TurnSeq > 0 && m.TurnSeq%2 == 0 && m.ExchangeSeq == m.TurnSeq/2 &&
		m.RecentTurnsExact >= 0 && int64(m.RecentTurnsExact) <= m.TurnSeq && m.RecentTurnsExact%2 == 0 &&
		m.RecentExchangesExact == m.RecentTurnsExact/2 && m.RecentReplayTokensEst >= 0 &&
		m.LastRequestInputTokens >= 0 && m.LastRequestOutputTokens >= 0 && m.LastRequestCachedInputTokens >= 0
}

func (s *importedSession) validCompaction() bool {
	return s.stateMeta.StateHash == s.stateHash && s.segmentHash == s.stateHash &&
		s.stateMeta.LastCompactedTurnID == s.compactedTurn && s.stateMeta.LastCompactedExchangeID == s.compactedExchange &&
		s.stateMeta.SummaryVersion == s.lastSegment && s.stateMeta.SegmentSeq == s.lastSegment
}

func (sessions importedSessions) verifyCoverage(ctx context.Context, tx pgx.Tx) error {
	rows, err := pgxdb.Query(ctx, tx, verifyCoverageSQL)
	if err != nil {
		return errImport
	}
	defer rows.Close()

	for rows.Next() {
		var sid, part string

		if err := rows.Scan(&sid, &part); err != nil {
			return errImport
		}

		session := sessions[sid]
		if session == nil || !session.parts[part] {
			return errImport
		}
	}

	if err := rows.Err(); err != nil {
		return errImport
	}

	return nil
}

func (s *importedSession) copyPart(ctx context.Context, src valkey.Client, tx pgx.Tx, sid, part, key string, expiry int64, verify bool) error {
	var body string

	switch part {
	case "state":
		value, err := src.Do(ctx, src.B().Get().Key(key).Build()).ToString()
		if err != nil {
			return errImport
		}

		var state memtypes.CanonicalState

		if err := jsonv2.Unmarshal([]byte(value), &state, jsonv2.RejectUnknownMembers(true)); err != nil || state.SchemaVersion != 1 {
			return errImport
		}

		body = value

		sum := sha256.Sum256([]byte(value))

		s.stateHash = hex.EncodeToString(sum[:])
	case "meta", "recent_meta":
		values, err := src.Do(ctx, src.B().Hgetall().Key(key).Build()).AsStrMap()
		if err != nil || len(values) == 0 {
			return errImport
		}

		body, err = s.importMeta(part, values)
		if err != nil {
			return err
		}
	case "recent", "segments", "applied_exchanges":
	default:
		return errImport
	}

	var deadline *time.Time

	if expiry >= 0 {
		deadline = new(time.UnixMilli(expiry).UTC())
	}

	if !verify {
		if _, err := pgxdb.Exec(ctx, tx, importContextPartSQL, sid, part, body, deadline); err != nil {
			return errImport
		}
	}

	var equal bool

	if err := pgxdb.QueryRow(ctx, tx, verifyContextPartSQL, sid, part, body, deadline).Scan(&equal); err != nil || !equal {
		return errImport
	}

	return s.copyItems(ctx, src, tx, sid, part, key, verify)
}

func (s *importedSession) importMeta(part string, values map[string]string) (string, error) {
	var (
		data any
		err  error
	)

	switch part {
	case "meta":
		if !knownFields(values, "summary_version segment_seq last_compacted_turn_id last_compacted_exchange_id state_hash updated_at_ms") {
			return "", errImport
		}

		s.stateMeta, err = decodeStateMeta(values)
		data = &s.stateMeta
	case "recent_meta":
		if !knownFields(values, "turn_seq exchange_seq recent_turns_exact recent_exchanges_exact recent_replay_tokens_est last_request_input_tokens_actual last_request_output_tokens_actual last_request_cached_input_tokens last_model overflow_flag updated_at_ms") {
			return "", errImport
		}

		if v, ok := values["overflow_flag"]; ok && v != "0" && v != "1" {
			return "", errImport
		}

		s.recentMeta, err = decodeRecentMetaMap(values)
		data = &s.recentMeta
	default:
		return "", errImport
	}

	if err != nil {
		return "", errImport
	}

	raw, err := jsonv2.Marshal(data)
	if err != nil {
		return "", errImport
	}

	return string(raw), nil
}

func knownFields(values map[string]string, allowed string) bool {
	for key := range values {
		found := false

		for field := range strings.SplitSeq(allowed, " ") {
			if field == key {
				found = true
				break
			}
		}

		if !found {
			return false
		}
	}

	return true
}

type importItem struct {
	key, body string
	ordinal   int64
}

func (s *importedSession) copyItems(ctx context.Context, src valkey.Client, tx pgx.Tx, sid, part, key string, verify bool) error {
	if part != "recent" && part != "segments" && part != "applied_exchanges" {
		return nil
	}

	const page = 128

	keys, bodies := make([]string, 0, page), make([]string, 0, page)
	ordinals := make([]int64, 0, page)
	flush := func() error {
		if len(keys) == 0 {
			return nil
		}

		if !verify {
			if _, err := pgxdb.Exec(ctx, tx, importContextItemsSQL, sid, part, keys, ordinals, bodies); err != nil {
				return errImport
			}
		}

		var matches int

		if err := pgxdb.QueryRow(ctx, tx, countImportItemsSQL, sid, part, keys, ordinals, bodies).Scan(&matches); err != nil || matches != len(keys) {
			return errImport
		}

		keys, ordinals, bodies = keys[:0], ordinals[:0], bodies[:0]

		return nil
	}

	var count int64

	visit := func(v importItem) error {
		keys, ordinals, bodies = append(keys, v.key), append(ordinals, v.ordinal), append(bodies, v.body)
		count++

		if len(keys) == page {
			return flush()
		}

		return nil
	}

	count, err := s.visitItems(ctx, src, part, key, visit, &count)
	if err != nil || flush() != nil {
		return errImport
	}

	var stored int64

	if err := pgxdb.QueryRow(ctx, tx, countContextItemsSQL, sid, part).Scan(&stored); err != nil || stored != count {
		return errImport
	}

	return nil
}

func (s *importedSession) visitItems(ctx context.Context, src valkey.Client, part, key string, visit func(importItem) error, visited *int64) (int64, error) {
	var err error

	switch part {
	case "recent":
		err = s.readTurns(ctx, src, key, visit)
	case "segments":
		err = s.readSegments(ctx, src, key, visit)
	case "applied_exchanges":
		return readReceipts(ctx, src, key, visit)
	}

	return *visited, err
}

func (s *importedSession) readTurns(ctx context.Context, src valkey.Client, key string, visit func(importItem) error) error {
	const page = 128

	for offset := int64(0); ; offset += page {
		values, err := src.Do(ctx, src.B().Lrange().Key(key).Start(offset).Stop(offset+page-1).Build()).AsStrSlice()
		if err != nil {
			return errImport
		}

		for _, raw := range values {
			turn, err := s.acceptTurn([]byte(raw))
			if err != nil {
				return errImport
			}

			if err := visit(importItem{strconv.FormatInt(turn.TurnID, 10), raw, turn.TurnID}); err != nil {
				return err
			}
		}

		if len(values) < page {
			return nil
		}
	}
}

func (s *turnWindow) acceptTurn(raw []byte) (memtypes.Turn, error) {
	var turn memtypes.Turn

	if err := jsonv2.Unmarshal(raw, &turn, jsonv2.RejectUnknownMembers(true)); err != nil {
		return memtypes.Turn{}, errUnsupportedSessionMemorySnapshot
	}

	if turn.TurnID <= 0 || turn.ExchangeID != (turn.TurnID-1)/2+1 || turn.CreatedAt.IsZero() ||
		turn.ReplayTokensEst < 0 || turn.ReplayTokensEst > math.MaxInt-s.replay ||
		(s.turns > 0 && turn.TurnID != s.lastTurn+1) {
		return memtypes.Turn{}, errUnsupportedSessionMemorySnapshot
	}

	if s.turns%2 == 0 {
		if turn.Role != memtypes.RoleUser || turn.TurnID%2 != 1 {
			return memtypes.Turn{}, errUnsupportedSessionMemorySnapshot
		}

		s.exchanges++
	} else if turn.Role != memtypes.RoleAssistant {
		return memtypes.Turn{}, errUnsupportedSessionMemorySnapshot
	}

	s.lastTurn = turn.TurnID
	s.lastExchange = turn.ExchangeID
	s.turns++

	s.replay += turn.ReplayTokensEst

	return turn, nil
}

func (s *importedSession) readSegments(ctx context.Context, src valkey.Client, key string, visit func(importItem) error) error {
	const page = 64

	for start := "-"; ; {
		entries, err := src.Do(ctx, src.B().Xrange().Key(key).Start(start).End("+").Count(page).Build()).AsXRangeSlices()
		if err != nil {
			return errImport
		}

		for _, entry := range entries {
			if len(entry.FieldValues) != 9 {
				return errImport
			}

			fields := make(map[string]string, len(entry.FieldValues))
			for _, f := range entry.FieldValues {
				fields[f.Field] = f.Value
			}

			version, err := s.acceptSegment(fields)
			if err != nil {
				return errImport
			}

			raw, err := jsonv2.Marshal(fields, jsonv2.Deterministic(true))
			if err != nil {
				return errImport
			}

			if err := visit(importItem{entry.ID, string(raw), version}); err != nil {
				return err
			}
		}

		if len(entries) < page {
			return nil
		}

		start = "(" + entries[len(entries)-1].ID
	}
}

func readReceipts(ctx context.Context, src valkey.Client, key string, visit func(importItem) error) (int64, error) {
	var cursor uint64

	for {
		page, err := src.Do(ctx, src.B().Sscan().Key(key).Cursor(cursor).Count(128).Build()).AsScanEntry()
		if err != nil {
			return 0, errImport
		}

		for _, value := range page.Elements {
			if value == "" {
				return 0, errImport
			}

			if err := visit(importItem{key: value}); err != nil {
				return 0, errImport
			}
		}

		cursor = page.Cursor
		if cursor == 0 {
			break
		}
	}

	cardinality, err := src.Do(ctx, src.B().Scard().Key(key).Build()).AsInt64()
	if err != nil {
		return 0, errImport
	}

	return cardinality, nil
}

func (s *importedSession) acceptSegment(v map[string]string) (int64, error) {
	const fields = "from_turn_id to_turn_id from_exchange_id to_exchange_id next_summary_version segment_summary patch_json state_hash checkpoint_state_json"

	if len(v) != 9 || !knownFields(v, fields) {
		return 0, errImport
	}

	d := persistedMetaDecoder{values: v}
	from, to := d.int64Value("from_turn_id"), d.int64Value("to_turn_id")
	first, last := d.int64Value("from_exchange_id"), d.int64Value("to_exchange_id")
	version := d.int64Value("next_summary_version")

	if d.err != nil || !validSegmentRange(from, to, first, last) || !s.nextSegment(version, from) {
		return 0, errImport
	}

	var patch memtypes.Patch

	if err := jsonv2.Unmarshal([]byte(v["patch_json"]), &patch, jsonv2.RejectUnknownMembers(true)); err != nil || validateSchema(&patch) != nil {
		return 0, errImport
	}

	hash := v["state_hash"]
	if raw, err := hex.DecodeString(hash); err != nil || len(raw) != sha256.Size {
		return 0, errImport
	}

	if cp := v["checkpoint_state_json"]; cp != "" {
		var state memtypes.CanonicalState

		sum := sha256.Sum256([]byte(cp))

		if err := jsonv2.Unmarshal([]byte(cp), &state, jsonv2.RejectUnknownMembers(true)); err != nil || state.SchemaVersion != 1 || hex.EncodeToString(sum[:]) != hash {
			return 0, errImport
		}
	}

	s.lastSegment, s.compactedTurn, s.compactedExchange, s.segmentHash = version, to, last, hash

	return version, nil
}

func validSegmentRange(from, to, first, last int64) bool {
	return from > 0 && from%2 == 1 && to > from && to%2 == 0 && first == (from-1)/2+1 && last == to/2
}

func (s *importedSession) nextSegment(version, from int64) bool {
	return version > 0 && (version != 1 || from == 1) && (s.lastSegment == 0 || (version == s.lastSegment+1 && from == s.compactedTurn+1))
}
