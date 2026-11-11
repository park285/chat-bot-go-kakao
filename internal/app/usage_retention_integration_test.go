package app

import (
	"testing"
	"time"

	"github.com/jackc/pgx/v5/pgxpool"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/question"
	"github.com/kapu/chat-bot-go-kakao/internal/storage/dbmigrate"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/dbtest"
)

const (
	retentionStateDelivered = "delivered"
	retentionStateFinalized = "finalized"
	retentionStateStaged    = "staged"
)

// 한 번의 정리 pass가 조립된 일곱 대상을 모두 실행한다.
func TestUsageRetentionPassPrunesEveryTargetIntegration(t *testing.T) {
	db := newUsageRetentionTestPool(t)
	old := time.Now().UTC().Add(-60 * 24 * time.Hour)

	if _, err := db.Exec(t.Context(), `INSERT INTO image_quota_usage(user_id,used_date,usage_count)
		VALUES ('expire-user',current_date,1), ('aged-quota-user',current_date-60,1)`); err != nil {
		t.Fatalf("seed image quota usage: %v", err)
	}

	if _, err := db.Exec(t.Context(), `INSERT INTO draw_operations
		(message_id,room_id,user_id,session_id,thread_id,thread_scope,quota_date,charged,remaining,state,claim_token,claim_expires_at,terminal_at)
		VALUES ('expired-claim','room','expire-user','session','',0,current_date,true,0,'reserved','token-expired',now()-interval '1 second',NULL),
		       ('terminal-draw','room','terminal-user','session','',0,current_date-60,false,0,'handoff_completed','token-terminal',now()-interval '60 days',now()-interval '60 days')`); err != nil {
		t.Fatalf("seed draw operations: %v", err)
	}

	insertRetentionOutbox(t, db, "aged-reply", retentionStateFinalized, old)
	insertRetentionSession(t, db, "retention-session")
	insertRetentionTurn(t, db, "retention-session", "aged-turn", old)
	insertRetentionLedger(t, db, "aged-ledger", retentionStateDelivered, old)

	if _, err := db.Exec(t.Context(), `INSERT INTO session_deletion_tombstones (session_id, state, deleted_at)
		VALUES ('aged-deleted-session', 'deleted', $1)`, old); err != nil {
		t.Fatalf("seed deletion tombstone: %v", err)
	}

	deleted, err := newUsageRetention(db).PruneBefore(t.Context(), time.Now().Add(-30*24*time.Hour), question.MaxPruneBatch)
	if err != nil {
		t.Fatalf("PruneBefore() error = %v", err)
	}

	if deleted != 1 {
		t.Fatalf("PruneBefore() deleted = %d, want maximum target count 1", deleted)
	}

	var (
		expiredState string
		expiredUsage int
	)

	if err := db.QueryRow(t.Context(), `SELECT d.state, COALESCE((SELECT sum(q.usage_count) FROM image_quota_usage q WHERE q.user_id=d.user_id),0)
		FROM draw_operations d WHERE d.message_id = 'expired-claim'`).Scan(&expiredState, &expiredUsage); err != nil {
		t.Fatalf("read expired draw claim: %v", err)
	}

	if expiredState != "released" || expiredUsage != 0 {
		t.Fatalf("expired draw claim = %s/%d, want released/0", expiredState, expiredUsage)
	}

	for _, remaining := range []struct {
		target, query string
	}{
		{target: "terminal draw operations", query: `SELECT count(*) FROM draw_operations WHERE message_id = 'terminal-draw'`},
		{target: "staged question replies", query: `SELECT count(*) FROM question_reply_outbox WHERE canonical_message_id = 'aged-reply'`},
		{target: "session turn applications", query: `SELECT count(*) FROM session_turn_applications WHERE canonical_message_id = 'aged-turn'`},
		{target: "session deletion tombstones", query: `SELECT count(*) FROM session_deletion_tombstones WHERE session_id = 'aged-deleted-session'`},
		{target: "AI usage", query: `SELECT count(*) FROM ai_usage_ledger WHERE canonical_message_id = 'aged-ledger'`},
		{target: "image quota usage", query: `SELECT count(*) FROM image_quota_usage WHERE user_id = 'aged-quota-user'`},
	} {
		var count int

		if err := db.QueryRow(t.Context(), remaining.query).Scan(&count); err != nil {
			t.Fatalf("count %s: %v", remaining.target, err)
		}

		if count != 0 {
			t.Errorf("%s rows after one pass = %d, want 0", remaining.target, count)
		}
	}
}

func TestPruneBeforeRemovesAgedOutboxOrphansButProtectsActiveInboxIntegration(t *testing.T) {
	db := newUsageRetentionTestPool(t)
	old := time.Now().UTC().Add(-60 * 24 * time.Hour)
	recent := time.Now().UTC()
	fixtures := []struct {
		messageID   string
		state       string
		createdAt   time.Time
		inboxStatus string
		wantPresent bool
	}{
		{messageID: "old-staged-orphan", state: retentionStateStaged, createdAt: old},
		{messageID: "old-delivered-dead", state: retentionStateDelivered, createdAt: old, inboxStatus: "dead"},
		{messageID: "old-delivered-succeeded", state: retentionStateDelivered, createdAt: old, inboxStatus: "succeeded"},
		{messageID: "old-staged-stale", state: retentionStateStaged, createdAt: old, inboxStatus: "stale"},
		{messageID: "old-finalized-orphan", state: retentionStateFinalized, createdAt: old},
		{messageID: "old-staged-pending", state: retentionStateStaged, createdAt: old, inboxStatus: "pending", wantPresent: true},
		{messageID: "old-delivered-processing", state: retentionStateDelivered, createdAt: old, inboxStatus: "processing", wantPresent: true},
		{messageID: "old-staged-retry", state: retentionStateStaged, createdAt: old, inboxStatus: "retry", wantPresent: true},
		{messageID: "recent-staged-orphan", state: retentionStateStaged, createdAt: recent, wantPresent: true},
	}

	for _, fixture := range fixtures {
		insertRetentionOutbox(t, db, fixture.messageID, fixture.state, fixture.createdAt)
		insertRetentionLedger(t, db, fixture.messageID, fixture.state, fixture.createdAt)

		if fixture.inboxStatus != "" {
			insertRetentionInbox(t, db, fixture.messageID, fixture.inboxStatus, old)
		}
	}

	deleted, err := newUsageRetention(db).PruneBefore(t.Context(), recent.Add(-30*24*time.Hour), 100)
	if err != nil {
		t.Fatalf("PruneBefore() error = %v", err)
	}

	if deleted != 5 {
		t.Fatalf("PruneBefore() deleted = %d, want maximum target count 5", deleted)
	}

	for _, fixture := range fixtures {
		if present := retentionRowExists(t, db, "question_reply_outbox", fixture.messageID); present != fixture.wantPresent {
			t.Errorf("outbox %q present = %v, want %v", fixture.messageID, present, fixture.wantPresent)
		}

		if present := retentionRowExists(t, db, "ai_usage_ledger", fixture.messageID); present != fixture.wantPresent {
			t.Errorf("usage ledger %q present = %v, want %v", fixture.messageID, present, fixture.wantPresent)
		}
	}
}

func TestPruneBeforeRemovesConvergedSessionTurnsAndPreservesReplayDependenciesIntegration(t *testing.T) {
	db := newUsageRetentionTestPool(t)
	old := time.Now().UTC().Add(-60 * 24 * time.Hour)
	recent := time.Now().UTC()

	insertRetentionSession(t, db, "retention-session")
	insertRetentionTurn(t, db, "retention-session", "old-turn-terminal-outbox", old)
	insertRetentionOutbox(t, db, "old-turn-terminal-outbox", retentionStateFinalized, recent)
	insertRetentionTurn(t, db, "retention-session", "old-turn-no-outbox", old)
	insertRetentionTurn(t, db, "retention-session", "old-turn-active-inbox", old)
	insertRetentionOutbox(t, db, "old-turn-active-inbox", retentionStateStaged, old)
	insertRetentionLedger(t, db, "old-turn-active-inbox", retentionStateStaged, old)
	insertRetentionInbox(t, db, "old-turn-active-inbox", "retry", old)
	insertRetentionTurn(t, db, "retention-session", "old-turn-live-outbox", old)
	insertRetentionOutbox(t, db, "old-turn-live-outbox", retentionStateStaged, recent)
	insertRetentionTurn(t, db, "retention-session", "recent-turn-no-outbox", recent)

	deleted, err := newUsageRetention(db).PruneBefore(t.Context(), recent.Add(-30*24*time.Hour), 100)
	if err != nil {
		t.Fatalf("PruneBefore() error = %v", err)
	}

	if deleted != 2 {
		t.Fatalf("PruneBefore() deleted = %d, want maximum target count 2", deleted)
	}

	wants := map[string]bool{
		"old-turn-terminal-outbox": false,
		"old-turn-no-outbox":       false,
		"old-turn-active-inbox":    true,
		"old-turn-live-outbox":     true,
		"recent-turn-no-outbox":    true,
	}
	for messageID, wantPresent := range wants {
		if present := retentionRowExists(t, db, "session_turn_applications", messageID); present != wantPresent {
			t.Errorf("session turn %q present = %v, want %v", messageID, present, wantPresent)
		}
	}

	if !retentionRowExists(t, db, "question_reply_outbox", "old-turn-terminal-outbox") {
		t.Fatal("recent terminal outbox was removed while pruning its aged converged turn application")
	}

	for _, table := range []string{"question_reply_outbox", "session_turn_applications", "ai_usage_ledger"} {
		if !retentionRowExists(t, db, table, "old-turn-active-inbox") {
			t.Errorf("active retry dependency %s was pruned", table)
		}
	}
}

func TestPruneBeforeReportsFullSessionTurnBatchIntegration(t *testing.T) {
	db := newUsageRetentionTestPool(t)
	old := time.Now().UTC().Add(-60 * 24 * time.Hour)
	cutoff := time.Now().UTC().Add(-30 * 24 * time.Hour)

	insertRetentionSession(t, db, "bounded-session")
	insertRetentionTurn(t, db, "bounded-session", "bounded-turn-1", old)
	insertRetentionTurn(t, db, "bounded-session", "bounded-turn-2", old)

	retention := newUsageRetention(db)

	for call, wantRemaining := range []int{1, 0} {
		deleted, err := retention.PruneBefore(t.Context(), cutoff, 1)
		if err != nil {
			t.Fatalf("PruneBefore() call %d error = %v", call+1, err)
		}

		if deleted != 1 {
			t.Fatalf("PruneBefore() call %d deleted = %d, want full batch signal 1", call+1, deleted)
		}

		if remaining := retentionRowCount(t, db, "session_turn_applications"); remaining != wantRemaining {
			t.Fatalf("remaining session turns after call %d = %d, want %d", call+1, remaining, wantRemaining)
		}
	}

	deleted, err := retention.PruneBefore(t.Context(), cutoff, 1)
	if err != nil {
		t.Fatalf("final PruneBefore() error = %v", err)
	}

	if deleted != 0 {
		t.Fatalf("final PruneBefore() deleted = %d, want 0", deleted)
	}
}

// image_quota_usage.used_date는 KST 날짜다. UTC 날짜로 경계를 자르면 KST 자정 직후 하루치가 남는다.
func TestPruneBeforeRemovesAgedImageQuotaRowsAtKSTBoundaryIntegration(t *testing.T) {
	db := newUsageRetentionTestPool(t)
	before := time.Date(2026, time.July, 18, 15, 30, 0, 0, time.UTC)

	if _, err := db.Exec(t.Context(), `
		INSERT INTO image_quota_usage (user_id, used_date, usage_count)
		VALUES ('quota-user-a', DATE '2026-07-17', 1),
		       ('quota-user-b', DATE '2026-07-18', 2),
		       ('quota-user-a', DATE '2026-07-19', 3),
		       ('quota-user-b', DATE '2026-07-20', 1)`); err != nil {
		t.Fatalf("seed image quota usage: %v", err)
	}

	retention := newUsageRetention(db)

	for call, wantOldest := range []string{"2026-07-18", "2026-07-19"} {
		deleted, err := retention.PruneBefore(t.Context(), before, 1)
		if err != nil {
			t.Fatalf("PruneBefore() call %d error = %v", call+1, err)
		}

		if deleted != 1 {
			t.Fatalf("PruneBefore() call %d deleted = %d, want full batch signal 1", call+1, deleted)
		}

		if oldest := oldestImageQuotaDate(t, db); oldest != wantOldest {
			t.Fatalf("oldest image quota date after call %d = %s, want %s", call+1, oldest, wantOldest)
		}
	}

	deleted, err := retention.PruneBefore(t.Context(), before, 1)
	if err != nil || deleted != 0 {
		t.Fatalf("final PruneBefore() = %d, %v, want 0 with KST boundary day retained", deleted, err)
	}

	if remaining := retentionRowCount(t, db, "image_quota_usage"); remaining != 2 {
		t.Fatalf("remaining image quota rows = %d, want KST boundary day and later", remaining)
	}
}

func oldestImageQuotaDate(t *testing.T, db *pgxpool.Pool) string {
	t.Helper()

	var oldest string

	if err := db.QueryRow(t.Context(), `SELECT min(used_date)::text FROM image_quota_usage`).Scan(&oldest); err != nil {
		t.Fatalf("read oldest image quota date: %v", err)
	}

	return oldest
}

func newUsageRetentionTestPool(t *testing.T) *pgxpool.Pool {
	t.Helper()

	pool := dbtest.NewTempDB(t, dbtest.RequireDSN(t), t.Name())

	if err := dbmigrate.Apply(t.Context(), pool); err != nil {
		t.Fatalf("Apply() error = %v", err)
	}

	return pool
}

func insertRetentionOutbox(t *testing.T, db *pgxpool.Pool, messageID, state string, createdAt time.Time) {
	t.Helper()

	var deliveredAt, terminalAt any

	if state == retentionStateDelivered || state == retentionStateFinalized {
		deliveredAt = createdAt
	}

	if state == "blocked" || state == retentionStateFinalized || state == "canceled" {
		terminalAt = createdAt
	}

	if _, err := db.Exec(t.Context(), `
		INSERT INTO question_reply_outbox (
			canonical_message_id, user_id, room_id, thread_id, thread_scope,
			client_request_id, reply_text, storage_text, input_tokens, output_tokens,
			total_tokens, cached_input_tokens, reasoning_output_tokens, model,
			state, created_at, delivered_at, terminal_at
		) VALUES ($1, 'retention-user', 'retention-room', '', 0, $2, 'exact reply',
			'exact storage', 1, 1, 2, 0, 0, 'retention-model', $3, $4, $5, $6)`,
		messageID, "request:"+messageID, state, createdAt, deliveredAt, terminalAt); err != nil {
		t.Fatalf("insert outbox %q: %v", messageID, err)
	}
}

func insertRetentionInbox(t *testing.T, db *pgxpool.Pool, messageID, status string, createdAt time.Time) {
	t.Helper()

	if _, err := db.Exec(t.Context(), `
 INSERT INTO iris_webhook_inbox (scope, message_id, ordering_key, payload, status, created_at, updated_at,
 terminal_at, terminal_reason, claim_token, lease_until)
 VALUES ('chatbotgo', $1, $1, '{}',
 CASE WHEN $2 IN ('pending','retry') THEN 'pending' WHEN $2 = 'processing' THEN 'processing'
 WHEN $2 = 'dead' THEN 'manual_review' ELSE 'completed' END, $3, $3,
 CASE WHEN $2 IN ('succeeded','dead','stale') THEN $3::timestamptz ELSE NULL END,
 CASE WHEN $2 = 'dead' THEN 'fixture failure' ELSE NULL END,
 CASE WHEN $2 = 'processing' THEN 'token' ELSE NULL END,
 CASE WHEN $2 = 'processing' THEN now()+interval '1 minute' ELSE NULL END)`, messageID, status, createdAt); err != nil {
		t.Fatalf("insert inbox %q: %v", messageID, err)
	}
}

func insertRetentionLedger(t *testing.T, db *pgxpool.Pool, messageID, outboxState string, createdAt time.Time) {
	t.Helper()

	usageState := "pending"

	if outboxState == retentionStateDelivered || outboxState == retentionStateFinalized {
		usageState = retentionStateDelivered
	}

	if _, err := db.Exec(t.Context(), `
		INSERT INTO ai_usage_ledger (
			canonical_message_id, user_id, used_date, token_count, state, created_at
		) VALUES ($1, 'retention-user', $2, 2, $3, $4)`, messageID, createdAt, usageState, createdAt); err != nil {
		t.Fatalf("insert usage ledger %q: %v", messageID, err)
	}
}

func insertRetentionSession(t *testing.T, db *pgxpool.Pool, sessionID string) {
	t.Helper()

	if _, err := db.Exec(t.Context(), `
		INSERT INTO session_metadata (session_id, room_id, user_id, seq)
		SELECT $1, 'retention-room', 'retention-user', COALESCE(max(seq), 0) + 1
		FROM session_metadata WHERE room_id = 'retention-room' AND user_id = 'retention-user'`, sessionID); err != nil {
		t.Fatalf("insert session %q: %v", sessionID, err)
	}
}

func insertRetentionTurn(t *testing.T, db *pgxpool.Pool, sessionID, messageID string, appliedAt time.Time) {
	t.Helper()

	if _, err := db.Exec(t.Context(), `
		INSERT INTO session_turn_applications (session_id, canonical_message_id, applied_at)
		VALUES ($1, $2, $3)`, sessionID, messageID, appliedAt); err != nil {
		t.Fatalf("insert session turn %q: %v", messageID, err)
	}
}

func retentionRowExists(t *testing.T, db *pgxpool.Pool, table, messageID string) bool {
	t.Helper()

	query := "SELECT EXISTS (SELECT 1 FROM " + table + " WHERE canonical_message_id = $1)"

	var exists bool

	if err := db.QueryRow(t.Context(), query, messageID).Scan(&exists); err != nil {
		t.Fatalf("check %s row %q: %v", table, messageID, err)
	}

	return exists
}

func retentionRowCount(t *testing.T, db *pgxpool.Pool, table string) int {
	t.Helper()

	query := "SELECT count(*) FROM " + table

	var count int

	if err := db.QueryRow(t.Context(), query).Scan(&count); err != nil {
		t.Fatalf("count %s rows: %v", table, err)
	}

	return count
}
