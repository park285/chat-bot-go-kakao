package memoryv2

import (
	"context"
	"crypto/sha256"
	"encoding/hex"
	"errors"
	"reflect"
	"strconv"
	"strings"
	"testing"
	"time"

	"github.com/alicebob/miniredis/v2"
	"github.com/jackc/pgx/v5"
	"github.com/valkey-io/valkey-go"

	"github.com/kapu/chat-bot-go-kakao/internal/session/memoryv2/memtypes"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/valkeytest"
)

func importSource(t *testing.T) (valkey.Client, *miniredis.Miniredis, time.Time) {
	t.Helper()

	server := miniredis.RunT(t)
	now := time.Now().UTC().Truncate(time.Millisecond)
	server.SetTime(now)

	src, err := valkey.NewClient(valkey.ClientOption{InitAddress: []string{server.Addr()}, DisableCache: true})
	if err != nil {
		t.Fatal(err)
	}

	t.Cleanup(src.Close)

	return src, server, now
}

func importTx(t *testing.T, r *Repository, src valkey.Client) (int64, error) {
	t.Helper()

	ctx := t.Context()

	var count int64

	err := pgx.BeginFunc(ctx, r.pool, func(tx pgx.Tx) error {
		imported, importErr := ImportValkey(ctx, src, tx)

		count = imported

		return importErr
	})

	return count, err
}

func TestImportPreservesExchangeSegmentsStateAndExactExpiryAcrossRestart(t *testing.T) {
	r := newTestRepository(t)
	src, _, now := importSource(t)
	ctx := t.Context()
	sid := testSID
	stateRaw, hash, user, assist, deadline := seedCompactedSource(t, src, now)
	b := src.B()

	for range 2 {
		if n, err := importTx(t, r, src); err != nil || n != 6 {
			t.Fatalf("import: %d, %v", n, err)
		}
	}

	restarted := NewRepository(r.pool, nil, 0)
	got := mustLoadSnapshot(t, restarted, sid, "restarted")
	assertImportedContext(t, &got, user, assist, hash)

	if err := restarted.AppendExchange(ctx, AppendParams{SID: sid, RoomID: appendTestRoomID, UserID: appendTestUserID, TTLSeconds: 30, IdempotencyKey: "receipt"}); err != nil {
		t.Fatal(err)
	}

	if after := mustLoadSnapshot(t, restarted, sid, "duplicate"); !reflect.DeepEqual(got, after) {
		t.Fatal("duplicate changed imported snapshot")
	}

	assertImportedExpiryAndCheckpoint(t, r, deadline, stateRaw)

	sourceExpiry, err := src.Do(ctx, b.Pexpiretime().Key(legacyKey("recent")).Build()).AsInt64()
	if err != nil || sourceExpiry != deadline.UnixMilli() {
		t.Fatal("import modified source deadline")
	}

	execTestSQL(t, r, "UPDATE session_context_items SET body='private-conflict' WHERE part='recent' AND ordinal=3")

	if n, err := importTx(t, r, src); n != 0 || err == nil || !errors.Is(err, errImport) || strings.Contains(err.Error(), "private-conflict") {
		t.Fatal("conflicting retry accepted or disclosed data")
	}
}

func seedCompactedSource(t *testing.T, src valkey.Client, now time.Time) (string, string, memtypes.Turn, memtypes.Turn, time.Time) {
	t.Helper()

	ctx := t.Context()
	state := memtypes.CanonicalState{SchemaVersion: 1, Facts: []memtypes.Item{{ID: "f", Text: "compacted", EvidenceTurnIDs: []int64{1, 2}}}}
	stateRaw := mustMarshalState(t, &state)
	sum := sha256.Sum256([]byte(stateRaw))
	hash := hex.EncodeToString(sum[:])
	user := memtypes.Turn{TurnID: 3, ExchangeID: 2, Role: memtypes.RoleUser, Content: "source", ReplayTokensEst: 3, CreatedAt: now}
	assist := memtypes.Turn{TurnID: 4, ExchangeID: 2, Role: memtypes.RoleAssistant, Content: "answer", ReplayTokensEst: 2, CreatedAt: now}
	deadline := now.Add(20 * time.Minute)
	b := src.B()
	segment := b.Xadd().Key(legacyKey("segments")).Id("1-0").FieldValue().FieldValue("from_turn_id", "1").FieldValue("to_turn_id", "2").FieldValue("from_exchange_id", "1").FieldValue("to_exchange_id", "1").FieldValue("next_summary_version", "1").FieldValue("segment_summary", "summary").FieldValue("state_hash", hash).FieldValue("patch_json", `{"patch_schema_version":1,"merge_version":1}`).FieldValue("checkpoint_state_json", stateRaw).Build()

	for _, result := range src.DoMulti(ctx,
		b.Set().Key(legacyKey("state")).Value(stateRaw).Build(),
		b.Hset().Key(legacyKey("meta")).FieldValue().FieldValue("summary_version", "1").FieldValue("segment_seq", "1").FieldValue("last_compacted_turn_id", "2").FieldValue("last_compacted_exchange_id", "1").FieldValue("state_hash", hash).Build(),
		segment,
		b.Rpush().Key(legacyKey("recent")).Element(mustMarshalTurn(t, user), mustMarshalTurn(t, assist)).Build(),
		b.Sadd().Key(legacyKey("applied_exchanges")).Member("receipt").Build(),
		b.Hset().Key(legacyKey("recent_meta")).FieldValue().FieldValue("turn_seq", "4").FieldValue("exchange_seq", "2").FieldValue("recent_turns_exact", "2").FieldValue("recent_exchanges_exact", "1").FieldValue("recent_replay_tokens_est", "5").FieldValue("last_model", "fixture").FieldValue("overflow_flag", "1").FieldValue("updated_at_ms", strconv.FormatInt(now.UnixMilli(), 10)).Build(),
		b.Pexpireat().Key(legacyKey("recent")).MillisecondsTimestamp(deadline.UnixMilli()).Build(),
	) {
		if err := result.Error(); err != nil {
			t.Fatal(err)
		}
	}

	return stateRaw, hash, user, assist, deadline
}

func assertImportedContext(t *testing.T, got *memtypes.Snapshot, user, assist memtypes.Turn, hash string) {
	t.Helper()

	if !reflect.DeepEqual(got.Recent, []memtypes.Turn{user, assist}) || len(got.State.Facts) != 1 || got.State.Facts[0].Text != "compacted" || !reflect.DeepEqual(got.State.Facts[0].EvidenceTurnIDs, []int64{1, 2}) || got.StateMeta.StateHash != hash || got.StateMeta.SegmentSeq != 1 || got.RecentMeta.TurnSeq != 4 || !got.RecentMeta.OverflowFlag || !got.RecentMeta.UpdatedAt.Equal(user.CreatedAt) {
		t.Fatal("snapshot changed across migration")
	}
}

func assertImportedExpiryAndCheckpoint(t *testing.T, r *Repository, deadline time.Time, stateRaw string) {
	t.Helper()

	var (
		persisted        time.Time
		storedCheckpoint string
	)

	if err := r.pool.QueryRow(t.Context(), "SELECT expires_at FROM session_context_parts WHERE session_id=$1 AND part='recent'", testSID).Scan(&persisted); err != nil || !persisted.Equal(deadline) {
		t.Fatalf("absolute expiry: %v, %v", persisted, err)
	}

	if ttl := partTTL(t, r, testSID, "state"); ttl != -1 {
		t.Fatal("persistent state got expiry")
	}

	if err := r.pool.QueryRow(t.Context(), "SELECT body::jsonb->>'checkpoint_state_json' FROM session_context_items WHERE session_id=$1 AND part='segments' AND item_key='1-0' AND ordinal=1", testSID).Scan(&storedCheckpoint); err != nil || storedCheckpoint != stateRaw {
		t.Fatal("checkpoint or stream id changed")
	}
}

func TestImportMalformedLineageRollsBackWithoutChangingSource(t *testing.T) {
	r := newTestRepository(t)
	src, _, _ := importSource(t)
	ctx := t.Context()
	b := src.B()

	for _, res := range src.DoMulti(ctx, b.Sadd().Key(legacyKey("applied_exchanges")).Member("private-receipt").Build(), b.Rpush().Key(legacyKey("recent")).Element(`{"role":"user","content":"private-legacy","createdAt":""}`).Build()) {
		if err := res.Error(); err != nil {
			t.Fatal(err)
		}
	}

	if n, err := importTx(t, r, src); n != 0 || err == nil || !errors.Is(err, errImport) || strings.Contains(err.Error(), "private") {
		t.Fatal("malformed source accepted or disclosed")
	}

	var rows int

	if err := r.pool.QueryRow(ctx, "SELECT count(*) FROM session_context_parts").Scan(&rows); err != nil || rows != 0 {
		t.Fatal("partial data survived rollback")
	}

	v, err := src.Do(ctx, b.Llen().Key(legacyKey("recent")).Build()).AsInt64()
	if err != nil || v != 1 {
		t.Fatal("rollback altered source")
	}
}

func legacyKey(part string) string { return "chatbot:session:{" + testSID + "}:" + part }

func TestRealValkeyContextImportPreservesPagedReceipts(t *testing.T) {
	const contextImportDB = 13

	src := valkeytest.NewExclusiveDBClient(t, contextImportDB)
	r := newTestRepository(t)
	ctx := t.Context()
	members := make([]string, 400)

	for i := range members {
		members[i] = "synthetic-receipt:" + strconv.Itoa(i)
	}

	key := legacyKey("applied_exchanges")
	if err := src.Do(ctx, src.B().Sadd().Key(key).Member(members...).Build()).Error(); err != nil {
		t.Fatal(err)
	}

	deadline := time.Now().Add(time.Hour).UnixMilli()
	if err := src.Do(ctx, src.B().Pexpireat().Key(key).MillisecondsTimestamp(deadline).Build()).Error(); err != nil {
		t.Fatal(err)
	}

	for range 2 {
		if count, err := importTx(t, r, src); err != nil || count != 1 {
			t.Fatalf("import %d: %v", count, err)
		}
	}

	var (
		gotMembers int
		expiry     time.Time
	)

	err := r.pool.QueryRow(ctx, "SELECT count(*),max(p.expires_at) FROM session_context_parts p JOIN session_context_items i USING(session_id,part) WHERE p.session_id=$1 AND p.part='applied_exchanges'", testSID).Scan(&gotMembers, &expiry)

	if err != nil || gotMembers != len(members) || expiry.UnixMilli() != deadline {
		t.Fatalf("receipt count=%d expiry=%v err=%v", gotMembers, expiry, err)
	}
}

type expireDuringScan struct {
	valkey.Client

	advance func()
}

func (s *expireDuringScan) Do(ctx context.Context, cmd valkey.Completed) valkey.ValkeyResult {
	scanning := cmd.Commands()[0] == "SSCAN"
	result := s.Client.Do(ctx, cmd)

	if scanning {
		s.advance()
	}

	return result
}

func TestDisappearingReceiptRequiresObservedExpiryAndRollsBackPart(t *testing.T) {
	r := newTestRepository(t)

	for _, advance := range []time.Duration{0, time.Minute} {
		src, server, now := importSource(t)
		key := legacyKey("applied_exchanges")

		if _, err := server.SAdd(key, "receipt"); err != nil {
			t.Fatal(err)
		}

		server.SetTTL(key, time.Minute)

		interrupted := &expireDuringScan{Client: src, advance: func() { server.FastForward(time.Minute); server.SetTime(now.Add(advance)) }}
		count, err := importTx(t, r, interrupted)

		if count != 0 || (err != nil) != (advance == 0) {
			t.Fatalf("clock advance %v: copied=%d, err=%v", advance, count, err)
		}

		var parts int

		if err := r.pool.QueryRow(t.Context(), `SELECT count(*) FROM session_context_parts WHERE session_id=$1`, testSID).Scan(&parts); err != nil || parts != 0 {
			t.Fatalf("partial receipt persisted: %d, %v", parts, err)
		}
	}
}

func TestImportRejectsReversedPersistedPairEvenWhenCountersMatch(t *testing.T) {
	r := newTestRepository(t)
	src, _, now := importSource(t)
	first := memtypes.Turn{Role: memtypes.RoleAssistant, TurnID: 1, ExchangeID: 1, CreatedAt: now, ReplayTokensEst: 1}
	last := memtypes.Turn{Role: memtypes.RoleUser, TurnID: 2, ExchangeID: 1, CreatedAt: now, ReplayTokensEst: 1}
	b := src.B()

	for _, res := range src.DoMulti(t.Context(),
		b.Rpush().Key(legacyKey("recent")).Element(mustMarshalTurn(t, first), mustMarshalTurn(t, last)).Build(),
		b.Hset().Key(legacyKey("recent_meta")).FieldValue().FieldValue("turn_seq", "2").FieldValue("exchange_seq", "1").FieldValue("recent_turns_exact", "2").FieldValue("recent_exchanges_exact", "1").FieldValue("recent_replay_tokens_est", "2").Build(),
	) {
		if err := res.Error(); err != nil {
			t.Fatal(err)
		}
	}

	if count, err := importTx(t, r, src); count != 0 || !errors.Is(err, errImport) {
		t.Fatalf("reversed pair: count=%d, err=%v", count, err)
	}

	got := mustLoadSnapshot(t, r, testSID, "failed import")
	assertRecentLen(t, &got, 0)
}
