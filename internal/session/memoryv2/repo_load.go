package memoryv2

import (
	"context"
	"database/sql"
	jsonv2 "encoding/json/v2"
	"errors"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/session/memoryv2/memtypes"
)

var errUnsupportedSessionMemorySnapshot = errors.New("unsupported session memory snapshot")

func (r *Repository) Load(ctx context.Context, sid string) (memtypes.Snapshot, error) {
	if r == nil || r.db == nil {
		return memtypes.Snapshot{}, errRepositoryUnavailable
	}

	rows, err := r.db.Reader().QueryContext(ctx, loadSessionContextSQL, sid, time.Now().UnixMilli())
	if err != nil {
		return memtypes.Snapshot{}, contextDBError(err)
	}
	defer rows.Close()

	snap := snapshotRead{SID: sid}

	for rows.Next() {
		var (
			part    string
			body    []byte
			ordinal int64
		)

		if err := rows.Scan(&part, &body, &ordinal); err != nil {
			return memtypes.Snapshot{}, contextDBError(err)
		}

		if err := snap.accept(part, body, ordinal); err != nil {
			return memtypes.Snapshot{}, err
		}
	}

	if err := rows.Err(); err != nil {
		return memtypes.Snapshot{}, contextDBError(err)
	}

	if !snap.valid() {
		return memtypes.Snapshot{}, errUnsupportedSessionMemorySnapshot
	}

	if snap.recentMeta && snap.compactParts == 0 {
		snap.State.SchemaVersion = 1
	}

	return snap.Snapshot, nil
}

type snapshotRead struct {
	memtypes.Snapshot

	tail         turnWindow
	compactParts int
	recentMeta   bool
}

func (s *snapshotRead) accept(part string, body []byte, ordinal int64) error {
	var decodeErr error

	switch part {
	case "tombstone":
		return errContextOwner
	case "state":
		s.compactParts++

		decodeErr = jsonv2.Unmarshal(body, &s.State, jsonv2.RejectUnknownMembers(true))

		if s.State.SchemaVersion != 1 {
			return errUnsupportedSessionMemorySnapshot
		}
	case "meta":
		s.compactParts++

		decodeErr = jsonv2.Unmarshal(body, &s.StateMeta, jsonv2.RejectUnknownMembers(true))
	case "segments":
		s.compactParts++
	case "recent_meta":
		s.recentMeta = true
		decodeErr = jsonv2.Unmarshal(body, &s.RecentMeta, jsonv2.RejectUnknownMembers(true))
	case "recent":
		turn, err := s.tail.acceptTurn(body)
		if err != nil || ordinal != turn.TurnID {
			return errUnsupportedSessionMemorySnapshot
		}

		s.Recent = append(s.Recent, turn)
	}

	if decodeErr != nil {
		return errUnsupportedSessionMemorySnapshot
	}

	return nil
}

func (s *snapshotRead) valid() bool {
	if !s.recentMeta {
		return s.tail.turns == 0 && s.compactParts == 0
	}

	m := &s.RecentMeta
	if !validRecentCounters(m) || s.tail.turns != m.RecentTurnsExact || s.tail.replay != m.RecentReplayTokensEst {
		return false
	}

	first := int64(0)

	if len(s.Recent) > 0 {
		first = s.Recent[0].TurnID
	}

	return matchesWindow(m, len(s.Recent) > 0, s.compactParts, first, s.tail.lastTurn) &&
		s.StateMeta.LastCompactedTurnID == m.TurnSeq-int64(s.tail.turns) &&
		s.StateMeta.LastCompactedExchangeID == m.ExchangeSeq-int64(s.tail.exchanges)
}

type rowQuerier interface {
	QueryRowContext(ctx context.Context, query string, args ...any) *sql.Row
}

func readMeta[T any](ctx context.Context, db rowQuerier, sid, part string, out *T, locked bool) (bool, error) {
	var raw []byte

	err := db.QueryRowContext(ctx, readMetaSQL, sid, part, locked, time.Now().UnixMilli()).Scan(&raw)

	if errors.Is(err, sql.ErrNoRows) {
		return false, nil
	}

	if err != nil {
		return false, contextDBError(err)
	}

	if err := jsonv2.Unmarshal(raw, out, jsonv2.RejectUnknownMembers(true)); err != nil {
		return false, errUnsupportedSessionMemorySnapshot
	}

	return true, nil
}

func (r *Repository) LoadRecentMeta(ctx context.Context, sid string) (memtypes.RecentMeta, error) {
	if r == nil || r.db == nil {
		return memtypes.RecentMeta{}, errRepositoryUnavailable
	}

	var meta memtypes.RecentMeta

	present, err := readMeta(ctx, r.db.Reader(), sid, "recent_meta", &meta, false)
	if err != nil {
		return memtypes.RecentMeta{}, err
	}

	if present && !validRecentCounters(&meta) {
		return memtypes.RecentMeta{}, errUnsupportedSessionMemorySnapshot
	}

	return meta, nil
}
