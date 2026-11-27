package pgimport_test

import (
	"bytes"
	"crypto/sha256"
	_ "embed"
	"errors"
	"maps"
	"slices"
	"strings"
	"testing"
	"time"

	"github.com/jackc/pgx/v5"
	"github.com/jackc/pgx/v5/pgconn"
	"github.com/jackc/pgx/v5/pgxpool"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/usage"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
	"github.com/kapu/chat-bot-go-kakao/internal/storage/statedb"
	"github.com/kapu/chat-bot-go-kakao/internal/storage/statedb/pgimport"
	"github.com/kapu/chat-bot-go-kakao/internal/storage/webhookinbox"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/migrateddb"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/statedbtest"
)

//go:embed testdata/seed.sql
var seedSQL string

const (
	settleFreshReceiptSQL = `UPDATE public.chatbot_valkey_cutover SET disposition = 'fresh', imported_at = clock_timestamp(), counts = '{}'
WHERE singleton RETURNING target_id::text`
	liveOldWriterSQL = `INSERT INTO public.chatbot_writer_lease (singleton, owner_token, expires_at)
VALUES (true, 'old-runtime', clock_timestamp() + interval '1 minute')`
	expireOldWriterSQL  = `UPDATE public.chatbot_writer_lease SET expires_at = clock_timestamp() - interval '1 second'`
	oldWriterAcquireSQL = `INSERT INTO public.chatbot_writer_lease AS lease (singleton, owner_token, expires_at)
VALUES (true, 'old-runtime', clock_timestamp() + interval '30 seconds')
ON CONFLICT (singleton) DO UPDATE SET owner_token = EXCLUDED.owner_token, expires_at = EXCLUDED.expires_at
WHERE lease.expires_at <= clock_timestamp()`
	dirtyPreferenceSQL = `INSERT INTO user_preferences (user_id, created_at, updated_at) VALUES ('stray', 1, 1)`
)

func TestImportCopiesPostgresStateAndFencesOldWritersIntegration(t *testing.T) {
	ctx := t.Context()
	pool := migrateddb.New(t)

	if _, err := pool.Exec(ctx, seedSQL); err != nil {
		t.Fatalf("seed PostgreSQL: %v", err)
	}

	var targetID string

	if err := pool.QueryRow(ctx, settleFreshReceiptSQL).Scan(&targetID); err != nil {
		t.Fatalf("settle receipt: %v", err)
	}

	pgExec(t, pool, liveOldWriterSQL)

	held := statedbtest.Open(t)
	if _, err := pgimport.Import(ctx, pool, held, targetID); !errors.Is(err, pgimport.ErrWriterLeaseHeld) {
		t.Fatalf("Import() with a live old writer error = %v, want %v", err, pgimport.ErrWriterLeaseHeld)
	}

	if _, err := statedb.ReadOrigin(ctx, held); !errors.Is(err, statedb.ErrOriginMissing) {
		t.Fatalf("origin after refused import = %v, want %v", err, statedb.ErrOriginMissing)
	}

	pgExec(t, pool, expireOldWriterSQL)

	if _, err := pgimport.Import(ctx, pool, held, "00000000-0000-4000-8000-00000000ffff"); !errors.Is(err, pgimport.ErrTargetMismatch) {
		t.Fatalf("Import() with another target error = %v, want %v", err, pgimport.ErrTargetMismatch)
	}

	dirty := statedbtest.Open(t)
	statedbtest.Exec(t, dirty, dirtyPreferenceSQL)

	if _, err := pgimport.Import(ctx, pool, dirty, targetID); !errors.Is(err, pgimport.ErrStateNotEmpty) {
		t.Fatalf("Import() into a dirty database error = %v, want %v", err, pgimport.ErrStateNotEmpty)
	}

	requireLeaseOwner(t, pool, "")

	db := statedbtest.Open(t)

	result, err := pgimport.Import(ctx, pool, db, targetID)
	if err != nil {
		t.Fatalf("Import() error = %v", err)
	}

	requireImportedRows(t, result)
	requireLeaseOwner(t, pool, pgimport.HandoffLeaseOwner)

	if tag := pgExec(t, pool, oldWriterAcquireSQL); tag.RowsAffected() != 0 {
		t.Fatalf("old writer acquired the fenced lease: %s", tag)
	}

	requireImportedState(t, db, targetID)

	again := statedbtest.Open(t)
	statedbtest.Exec(t, again, dirtyPreferenceSQL)

	if _, err := pgimport.Import(ctx, pool, again, targetID); !errors.Is(err, pgimport.ErrStateNotEmpty) {
		t.Fatalf("second Import() error = %v, want %v", err, pgimport.ErrStateNotEmpty)
	}

	requireLeaseOwner(t, pool, pgimport.HandoffLeaseOwner)
}

func TestRehearseCopiesEveryRowAndKeepsNothingIntegration(t *testing.T) {
	ctx := t.Context()
	pool := migrateddb.New(t)

	if _, err := pool.Exec(ctx, seedSQL); err != nil {
		t.Fatalf("seed PostgreSQL: %v", err)
	}

	var targetID string

	if err := pool.QueryRow(ctx, settleFreshReceiptSQL).Scan(&targetID); err != nil {
		t.Fatalf("settle receipt: %v", err)
	}

	pgExec(t, pool, liveOldWriterSQL)

	db := statedbtest.Open(t)

	if _, err := pgimport.Rehearse(ctx, pool, db, "00000000-0000-4000-8000-00000000ffff"); !errors.Is(err, pgimport.ErrTargetMismatch) {
		t.Fatalf("Rehearse() with another target error = %v, want %v", err, pgimport.ErrTargetMismatch)
	}

	result, err := pgimport.Rehearse(ctx, pool, db, targetID)
	if err != nil {
		t.Fatalf("Rehearse() with a live writer error = %v", err)
	}

	requireImportedRows(t, result)

	var owner string

	if err := pool.QueryRow(ctx, "SELECT owner_token FROM public.chatbot_writer_lease WHERE expires_at <> 'infinity'").Scan(&owner); err != nil || owner != "old-runtime" {
		t.Fatalf("writer lease after rehearsal = %q, %v; want the live old-runtime lease", owner, err)
	}

	if _, err := statedb.ReadOrigin(ctx, db); !errors.Is(err, statedb.ErrOriginMissing) {
		t.Fatalf("origin after rehearsal = %v, want %v", err, statedb.ErrOriginMissing)
	}

	var kept int64

	if err := db.Reader().QueryRowContext(ctx, "SELECT count(*) FROM iris_webhook_inbox").Scan(&kept); err != nil || kept != 0 {
		t.Fatalf("inbox rows after rehearsal = %d, %v; want 0", kept, err)
	}
}

func requireImportedRows(t *testing.T, result pgimport.Result) {
	t.Helper()

	if len(result.Rows) != 28 {
		t.Fatalf("imported tables = %d (%v), want 28", len(result.Rows), result.Rows)
	}

	for table, rows := range result.Rows {
		if rows == 0 {
			t.Errorf("seed left %s empty", table)
		}
	}

	if want := map[string]int64{"iris_nonce.created_at": 1}; !maps.Equal(result.MillisecondCollisions, want) {
		t.Fatalf("millisecond collisions = %v, want %v", result.MillisecondCollisions, want)
	}
}

func requireImportedState(t *testing.T, db *statedb.DB, targetID string) {
	t.Helper()

	ctx := t.Context()

	origin, err := statedb.ReadOrigin(ctx, db)
	if err != nil || origin.Disposition != "imported" || origin.SourceTargetID.String != targetID {
		t.Fatalf("origin = %+v, %v; want imported from %s", origin, err, targetID)
	}

	reply, found, err := usage.NewRepository(db).LoadReply(ctx, "msg-1")
	if err != nil || !found || reply.ReplyText != "answer text" || !reply.RichText || reply.TotalTokens != 30 {
		t.Fatalf("LoadReply() = %+v, %v, %v", reply, found, err)
	}

	metadata, err := session.NewStateMetadataRepo(db).GetBySessionIDs(ctx, []string{"sess-1"})
	if err != nil || len(metadata) != 1 || !metadata[0].Pinned ||
		!metadata[0].CreatedAt.Equal(time.Date(2026, time.November, 20, 1, 0, 0, 0, time.UTC)) {
		t.Fatalf("GetBySessionIDs() = %+v, %v", metadata, err)
	}

	resolved, err := webhookinbox.ResolveDead(ctx, db, []int64{2}, "operator")
	if err != nil || resolved.NewlyResolvedRows != 1 || resolved.NewlyBlockedRows != 1 {
		t.Fatalf("ResolveDead() = %+v, %v", resolved, err)
	}

	requireConvertedColumns(t, db)
	requireNextInboxID(t, db, 101)
	requireLegacyThreadSessions(t, db)
}

func requireLegacyThreadSessions(t *testing.T, db *statedb.DB) {
	t.Helper()

	var copied int

	if err := db.Reader().QueryRowContext(t.Context(),
		"SELECT count(*) FROM session_metadata WHERE user_id = 'user-legacy' AND thread_id = '9100'").Scan(&copied); err != nil || copied != 2 {
		t.Fatalf("legacy sessions sharing a thread = %d, %v; want both copied", copied, err)
	}

	if got, want := triggerSchema(t, db), triggerSchema(t, statedbtest.Open(t)); !slices.Equal(got, want) {
		t.Fatalf("triggers after import = %q, want the migrated set %q", got, want)
	}

	_, err := db.Writer().ExecContext(t.Context(), `INSERT INTO session_metadata
(session_id, room_id, user_id, thread_id, seq, created_at, updated_at) VALUES ('sess-legacy-c', '100', 'user-legacy', '9100', 3, 0, 0)`)
	if err == nil || !strings.Contains(err.Error(), "PTB01") {
		t.Fatalf("new session on a taken thread error = %v, want the PTB01 guard", err)
	}
}

func triggerSchema(t *testing.T, db *statedb.DB) []string {
	t.Helper()

	rows, err := db.Reader().QueryContext(t.Context(), "SELECT name || ' ' || tbl_name || ' ' || sql FROM sqlite_schema WHERE type = 'trigger' ORDER BY name")
	if err != nil {
		t.Fatal(err)
	}
	defer rows.Close()

	var triggers []string

	for rows.Next() {
		var trigger string

		if err := rows.Scan(&trigger); err != nil {
			t.Fatal(err)
		}

		triggers = append(triggers, trigger)
	}

	if err := rows.Err(); err != nil || len(triggers) == 0 {
		t.Fatalf("read triggers = %q, %v", triggers, err)
	}

	return triggers
}

func requireConvertedColumns(t *testing.T, db *statedb.DB) {
	t.Helper()

	var (
		ledgerCreated, threadReplies int64
		usedDate, billingSecond      string
		observedScope                []byte
	)

	err := db.Reader().QueryRowContext(t.Context(), `SELECT
    (SELECT created_at FROM ai_usage_ledger), (SELECT used_date FROM ai_usage_ledger),
    (SELECT thread_replies_enabled FROM user_preferences),
    (SELECT json_extract(billing, '$.a[1]') FROM admin_ai_observations),
    (SELECT scope_id FROM observed_image_context)`).Scan(&ledgerCreated, &usedDate, &threadReplies, &billingSecond, &observedScope)
	if err != nil {
		t.Fatal(err)
	}

	wantCreated := time.Date(2026, time.November, 20, 1, 2, 3, 987000000, time.UTC).UnixMilli()
	wantScope := sha256.Sum256([]byte{0x0a, 0x0b})

	if ledgerCreated != wantCreated || usedDate != "2026-11-20" || threadReplies != 0 || billingSecond != "2" ||
		!bytes.Equal(observedScope, wantScope[:]) {
		t.Fatalf("converted columns = %d, %q, %d, %q, %x; want %d, 2026-11-20, 0, 2, %x",
			ledgerCreated, usedDate, threadReplies, billingSecond, observedScope, wantCreated, wantScope)
	}
}

func requireNextInboxID(t *testing.T, db *statedb.DB, want int64) {
	t.Helper()

	var inboxID int64

	err := db.Writer().QueryRowContext(t.Context(), `INSERT INTO iris_webhook_inbox
(scope, message_id, ordering_key, payload, status, attempts, available_at, created_at, updated_at)
VALUES ('chatbotgo', 'msg-new', 'room-100', '{}', 'pending', 0, 0, 0, 0) RETURNING id`).Scan(&inboxID)
	if err != nil || inboxID != want {
		t.Fatalf("next inbox id = %d, %v; want %d", inboxID, err, want)
	}
}

func requireLeaseOwner(t *testing.T, pool *pgxpool.Pool, want string) {
	t.Helper()

	var (
		owner    string
		infinite bool
	)

	err := pool.QueryRow(t.Context(), "SELECT owner_token, expires_at = 'infinity' FROM public.chatbot_writer_lease").Scan(&owner, &infinite)

	switch {
	case want == "" && errors.Is(err, pgx.ErrNoRows):
		return
	case err != nil:
		t.Fatalf("read writer lease: %v", err)
	case owner != want || !infinite:
		t.Fatalf("writer lease = %q (infinite %v), want %q", owner, infinite, want)
	}
}

func pgExec(t *testing.T, pool *pgxpool.Pool, statement string) pgconn.CommandTag {
	t.Helper()

	tag, err := pool.Exec(t.Context(), statement)
	if err != nil {
		t.Fatalf("%s: %v", statement, err)
	}

	return tag
}
