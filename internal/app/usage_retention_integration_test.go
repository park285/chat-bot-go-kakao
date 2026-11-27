package app

import (
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/question"
	"github.com/kapu/chat-bot-go-kakao/internal/storage/statedb"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/statedbtest"
)

const (
	retentionStateDelivered = "delivered"
	retentionStateFinalized = "finalized"
	retentionStateStaged    = "staged"
)

func TestUsageRetentionPassPrunesEveryTargetIntegration(t *testing.T) {
	db := newUsageRetentionTestDB(t)
	old := time.Now().UTC().Add(-60 * 24 * time.Hour)

	statedbtest.Exec(t, db, `INSERT INTO image_quota_usage(user_id,used_date,usage_count)
		VALUES ('expire-user',?1,1), ('aged-quota-user',?2,1)`, retentionQuotaDay(0), retentionQuotaDay(-60))
	statedbtest.Exec(t, db, `INSERT INTO draw_operations
		(message_id,room_id,user_id,session_id,thread_id,thread_scope,quota_date,charged,remaining,state,claim_token,claim_expires_at,created_at,updated_at,terminal_at)
		VALUES ('expired-claim','room','expire-user','session','',0,?1,1,0,'reserved','token-expired',?3,?4,?4,NULL),
		       ('terminal-draw','room','terminal-user','session','',0,?2,0,0,'handoff_completed','token-terminal',?5,?5,?5,?5)`,
		retentionQuotaDay(0), retentionQuotaDay(-60), time.Now().Add(-time.Second).UnixMilli(), time.Now().UnixMilli(), old.UnixMilli())

	insertRetentionOutbox(t, db, "aged-reply", retentionStateFinalized, old)

	id := insertRetentionSession(t, db)
	insertRetentionTurn(t, db, id, "aged-turn", old)
	insertRetentionLedger(t, db, "aged-ledger", retentionStateDelivered, old)

	statedbtest.Exec(t, db, `INSERT INTO session_deletion_tombstones (session_id, state, deleted_at)
		VALUES (?1, 'deleted', ?2)`, newTestSessionID(t), old.UnixMilli())

	deleted, err := newUsageRetention(db).PruneBefore(t.Context(), time.Now().Add(-30*24*time.Hour), question.MaxPruneBatch)
	if err != nil {
		t.Fatalf("PruneBefore() error = %v", err)
	}

	if deleted != 1 {
		t.Fatalf("PruneBefore() deleted = %d, want maximum target count 1", deleted)
	}

	assertExpiredDrawClaimReleased(t, db)

	for _, remaining := range []struct {
		target string
		count  int
	}{
		{target: "terminal draw operations", count: retentionQueryCount(t, db, `SELECT count(*) FROM draw_operations WHERE message_id = 'terminal-draw'`)},
		{target: "staged question replies", count: retentionQueryCount(t, db, `SELECT count(*) FROM question_reply_outbox WHERE canonical_message_id = 'aged-reply'`)},
		{target: "session turn applications", count: retentionQueryCount(t, db, `SELECT count(*) FROM session_turn_applications WHERE canonical_message_id = 'aged-turn'`)},
		{target: "session deletion tombstones", count: retentionQueryCount(t, db, `SELECT count(*) FROM session_deletion_tombstones`)},
		{target: "AI usage", count: retentionQueryCount(t, db, `SELECT count(*) FROM ai_usage_ledger WHERE canonical_message_id = 'aged-ledger'`)},
		{target: "image quota usage", count: retentionQueryCount(t, db, `SELECT count(*) FROM image_quota_usage WHERE user_id = 'aged-quota-user'`)},
	} {
		if remaining.count != 0 {
			t.Errorf("%s rows after one pass = %d, want 0", remaining.target, remaining.count)
		}
	}
}

func assertExpiredDrawClaimReleased(t *testing.T, db *statedb.DB) {
	t.Helper()

	var (
		expiredState string
		expiredUsage int
	)

	if err := db.Reader().QueryRowContext(t.Context(), `SELECT d.state, COALESCE((SELECT sum(q.usage_count) FROM image_quota_usage q WHERE q.user_id=d.user_id),0)
		FROM draw_operations d WHERE d.message_id = 'expired-claim'`).Scan(&expiredState, &expiredUsage); err != nil {
		t.Fatalf("read expired draw claim: %v", err)
	}

	if expiredState != "released" || expiredUsage != 0 {
		t.Fatalf("expired draw claim = %s/%d, want released/0", expiredState, expiredUsage)
	}
}

func retentionQueryCount(t *testing.T, db *statedb.DB, query string) int {
	t.Helper()

	var count int

	if err := db.Reader().QueryRowContext(t.Context(), query).Scan(&count); err != nil {
		t.Fatalf("count rows %q: %v", query, err)
	}

	return count
}

func TestPruneBeforeRemovesAgedOutboxOrphansButProtectsActiveInboxIntegration(t *testing.T) {
	db := newUsageRetentionTestDB(t)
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
	db := newUsageRetentionTestDB(t)
	old := time.Now().UTC().Add(-60 * 24 * time.Hour)
	recent := time.Now().UTC()

	id := insertRetentionSession(t, db)
	insertRetentionTurn(t, db, id, "old-turn-terminal-outbox", old)
	insertRetentionOutbox(t, db, "old-turn-terminal-outbox", retentionStateFinalized, recent)
	insertRetentionTurn(t, db, id, "old-turn-no-outbox", old)
	insertRetentionTurn(t, db, id, "old-turn-active-inbox", old)
	insertRetentionOutbox(t, db, "old-turn-active-inbox", retentionStateStaged, old)
	insertRetentionLedger(t, db, "old-turn-active-inbox", retentionStateStaged, old)
	insertRetentionInbox(t, db, "old-turn-active-inbox", "retry", old)
	insertRetentionTurn(t, db, id, "old-turn-live-outbox", old)
	insertRetentionOutbox(t, db, "old-turn-live-outbox", retentionStateStaged, recent)
	insertRetentionTurn(t, db, id, "recent-turn-no-outbox", recent)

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
	db := newUsageRetentionTestDB(t)
	old := time.Now().UTC().Add(-60 * 24 * time.Hour)
	cutoff := time.Now().UTC().Add(-30 * 24 * time.Hour)

	id := insertRetentionSession(t, db)
	insertRetentionTurn(t, db, id, "bounded-turn-1", old)
	insertRetentionTurn(t, db, id, "bounded-turn-2", old)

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

func TestPruneBeforeRemovesAgedImageQuotaRowsAtKSTBoundaryIntegration(t *testing.T) {
	db := newUsageRetentionTestDB(t)
	before := time.Date(2026, time.July, 18, 15, 30, 0, 0, time.UTC)

	statedbtest.Exec(t, db, `
		INSERT INTO image_quota_usage (user_id, used_date, usage_count)
		VALUES ('quota-user-a', '2026-07-17', 1),
		       ('quota-user-b', '2026-07-18', 2),
		       ('quota-user-a', '2026-07-19', 3),
		       ('quota-user-b', '2026-07-20', 1)`)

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

	if remaining := retentionQueryCount(t, db, `SELECT count(*) FROM image_quota_usage`); remaining != 2 {
		t.Fatalf("remaining image quota rows = %d, want KST boundary day and later", remaining)
	}
}

func oldestImageQuotaDate(t *testing.T, db *statedb.DB) string {
	t.Helper()

	var oldest string

	if err := db.Reader().QueryRowContext(t.Context(), `SELECT min(used_date) FROM image_quota_usage`).Scan(&oldest); err != nil {
		t.Fatalf("read oldest image quota date: %v", err)
	}

	return oldest
}

func retentionQuotaDay(offsetDays int) string {
	return time.Now().UTC().AddDate(0, 0, offsetDays).Format(time.DateOnly)
}

func newUsageRetentionTestDB(t *testing.T) *statedb.DB {
	t.Helper()

	return statedbtest.Open(t)
}

func insertRetentionOutbox(t *testing.T, db *statedb.DB, messageID, state string, createdAt time.Time) {
	t.Helper()

	var deliveredAt, terminalAt *int64

	at := createdAt.UnixMilli()

	if state == retentionStateDelivered || state == retentionStateFinalized {
		deliveredAt = &at
	}

	if state == "blocked" || state == retentionStateFinalized || state == "canceled" {
		terminalAt = &at
	}

	statedbtest.Exec(t, db, `
		INSERT INTO question_reply_outbox (
			canonical_message_id, user_id, room_id, thread_id, thread_scope,
			client_request_id, reply_text, storage_text, input_tokens, output_tokens,
			total_tokens, cached_input_tokens, reasoning_output_tokens, model,
			state, created_at, delivered_at, terminal_at
		) VALUES (?1, 'retention-user', 'retention-room', '', 0, ?2, 'exact reply',
			'exact storage', 1, 1, 2, 0, 0, 'retention-model', ?3, ?4, ?5, ?6)`,
		messageID, "request:"+messageID, state, at, deliveredAt, terminalAt)
}

func insertRetentionInbox(t *testing.T, db *statedb.DB, messageID, status string, createdAt time.Time) {
	t.Helper()

	statedbtest.Exec(t, db, `
		INSERT INTO iris_webhook_inbox (scope, message_id, ordering_key, payload, status, available_at, created_at, updated_at,
			terminal_at, terminal_reason, claim_token, lease_until)
		VALUES ('chatbotgo', ?1, ?1, '{}',
			CASE WHEN ?2 IN ('pending','retry') THEN 'pending' WHEN ?2 = 'processing' THEN 'processing'
			     WHEN ?2 = 'dead' THEN 'manual_review' ELSE 'completed' END, ?3, ?3, ?3,
			CASE WHEN ?2 IN ('succeeded','dead','stale') THEN ?3 END,
			CASE WHEN ?2 = 'dead' THEN 'fixture failure' END,
			CASE WHEN ?2 = 'processing' THEN 'token' END,
			CASE WHEN ?2 = 'processing' THEN ?4 END)`,
		messageID, status, createdAt.UnixMilli(), time.Now().Add(time.Minute).UnixMilli())
}

func insertRetentionLedger(t *testing.T, db *statedb.DB, messageID, outboxState string, createdAt time.Time) {
	t.Helper()

	usageState := "pending"

	if outboxState == retentionStateDelivered || outboxState == retentionStateFinalized {
		usageState = retentionStateDelivered
	}

	statedbtest.Exec(t, db, `
		INSERT INTO ai_usage_ledger (
			canonical_message_id, user_id, used_date, token_count, state, created_at
		) VALUES (?1, 'retention-user', ?2, 2, ?3, ?4)`, messageID, createdAt.UTC().Format(time.DateOnly), usageState, createdAt.UnixMilli())
}

func insertRetentionSession(t *testing.T, db *statedb.DB) string {
	t.Helper()

	sessionID := newTestSessionID(t)
	statedbtest.Exec(t, db, `
		INSERT INTO session_metadata (session_id, room_id, user_id, seq, created_at, updated_at)
		SELECT ?1, 'retention-room', 'retention-user', COALESCE(max(seq), 0) + 1, 0, 0
		FROM session_metadata WHERE room_id = 'retention-room' AND user_id = 'retention-user'`, sessionID)

	return sessionID
}

func insertRetentionTurn(t *testing.T, db *statedb.DB, sessionID, messageID string, appliedAt time.Time) {
	t.Helper()

	statedbtest.Exec(t, db, `
		INSERT INTO session_turn_applications (session_id, canonical_message_id, applied_at)
		VALUES (?1, ?2, ?3)`, sessionID, messageID, appliedAt.UnixMilli())
}

func retentionRowExists(t *testing.T, db *statedb.DB, table, messageID string) bool {
	t.Helper()

	query := "SELECT EXISTS (SELECT 1 FROM " + table + " WHERE canonical_message_id = ?1)"

	var exists bool

	if err := db.Reader().QueryRowContext(t.Context(), query, messageID).Scan(&exists); err != nil {
		t.Fatalf("check %s row %q: %v", table, messageID, err)
	}

	return exists
}

func retentionRowCount(t *testing.T, db *statedb.DB, table string) int {
	t.Helper()

	query := "SELECT count(*) FROM " + table

	var count int

	if err := db.Reader().QueryRowContext(t.Context(), query).Scan(&count); err != nil {
		t.Fatalf("count %s rows: %v", table, err)
	}

	return count
}
