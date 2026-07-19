package usage

import (
	"database/sql"
	"strings"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/dbmigrate"
	"github.com/kapu/chat-bot-go-kakao/internal/dbtest"
)

const (
	retentionStateDelivered = "delivered"
	retentionStateFinalized = "finalized"
	retentionStateStaged    = "staged"
)

//nolint:wsl_v5 // fixture setup과 retention 결과 검증을 한 lifecycle로 읽는다.
func TestPruneBeforeRemovesAgedOutboxOrphansButProtectsActiveInboxIntegration(t *testing.T) {
	db := newRetentionTestDB(t)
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

	deleted, err := NewRepository(db).PruneBefore(t.Context(), recent.Add(-30*24*time.Hour), 100)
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

//nolint:wsl_v5 // fixture setup과 retention 결과 검증을 한 lifecycle로 읽는다.
func TestPruneBeforeRemovesConvergedSessionTurnsAndPreservesReplayDependenciesIntegration(t *testing.T) {
	db := newRetentionTestDB(t)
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

	deleted, err := NewRepository(db).PruneBefore(t.Context(), recent.Add(-30*24*time.Hour), 100)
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

//nolint:wsl_v5 // 각 bounded prune pass와 남은 row 수를 함께 검증한다.
func TestPruneBeforeReportsFullSessionTurnBatchIntegration(t *testing.T) {
	db := newRetentionTestDB(t)
	old := time.Now().UTC().Add(-60 * 24 * time.Hour)
	cutoff := time.Now().UTC().Add(-30 * 24 * time.Hour)
	insertRetentionSession(t, db, "bounded-session")
	insertRetentionTurn(t, db, "bounded-session", "bounded-turn-1", old)
	insertRetentionTurn(t, db, "bounded-session", "bounded-turn-2", old)
	repository := NewRepository(db)

	for call, wantRemaining := range []int{1, 0} {
		deleted, err := repository.PruneBefore(t.Context(), cutoff, 1)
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

	deleted, err := repository.PruneBefore(t.Context(), cutoff, 1)
	if err != nil {
		t.Fatalf("final PruneBefore() error = %v", err)
	}
	if deleted != 0 {
		t.Fatalf("final PruneBefore() deleted = %d, want 0", deleted)
	}
}

//nolint:wsl_v5 // outbox와 usage ledger의 transaction rollback invariant를 함께 검증한다.
func TestDeliveryFinalizationFailsClosedWithoutUsageReservationIntegration(t *testing.T) {
	db := newRetentionTestDB(t)
	const messageID = "missing-usage-reservation"
	insertRetentionOutbox(t, db, messageID, retentionStateStaged, time.Now().UTC())
	repository := NewRepository(db)

	err := repository.MarkReplyDelivered(t.Context(), messageID)
	if err == nil || !strings.Contains(err.Error(), "reservation is missing") {
		t.Fatalf("MarkReplyDelivered() error = %v, want missing reservation", err)
	}
	loaded, found, err := repository.LoadReply(t.Context(), messageID)
	if err != nil || !found || loaded.Delivered {
		t.Fatalf("LoadReply() after failed delivery = %#v, found=%v error=%v, want staged rollback", loaded, found, err)
	}

	err = repository.Finalize(t.Context(), "missing-direct-reservation", 2, false)
	if err == nil || !strings.Contains(err.Error(), "reservation is missing") {
		t.Fatalf("Finalize() error = %v, want missing reservation", err)
	}
}

//nolint:wsl_v5 // zero usage의 stage-deliver-finalize lifecycle과 retry idempotency를 함께 검증한다.
func TestZeroUsageReplyDeliveryAndFinalizationWithoutLedgerIntegration(t *testing.T) {
	db := newRetentionTestDB(t)
	repository := NewRepository(db)
	staged := StagedReply{
		CanonicalMessageID: "zero-usage-reply", UserID: "zero-user", RoomID: "zero-room",
		ClientRequestID: "zero-request", ReplyText: "zero usage exact reply", StorageText: "zero usage storage",
		ActiveSessionID: "", SessionThreadID: "zero-thread", CaptureThreadID: "zero-thread", MemoryEnabled: true,
	}

	result, err := repository.StageReply(t.Context(), staged)
	if err != nil {
		t.Fatalf("StageReply() error = %v", err)
	}
	if !result.Persisted || result.TotalTokens != 0 || result.InputTokens != 0 || result.OutputTokens != 0 {
		t.Fatalf("StageReply() = %#v, want persisted zero-token reply", result)
	}
	if rows := retentionRowCount(t, db, "ai_usage_ledger"); rows != 0 {
		t.Fatalf("usage ledger rows after zero-token stage = %d, want 0", rows)
	}

	for attempt := 1; attempt <= 2; attempt++ {
		if markErr := repository.MarkReplyDelivered(t.Context(), staged.CanonicalMessageID); markErr != nil {
			t.Fatalf("MarkReplyDelivered() attempt %d error = %v", attempt, markErr)
		}
	}
	if clearErr := repository.ClearReply(t.Context(), staged.CanonicalMessageID); clearErr != nil {
		t.Fatalf("ClearReply() error = %v", clearErr)
	}
	loaded, found, err := repository.LoadReply(t.Context(), staged.CanonicalMessageID)
	if err != nil || !found || !loaded.Finalized || loaded.ReplyText != "[finalized]" || loaded.StorageText != "" {
		t.Fatalf("LoadReply() after zero usage finalization = %#v, found=%v error=%v", loaded, found, err)
	}
	if rows := retentionRowCount(t, db, "ai_usage_ledger"); rows != 0 {
		t.Fatalf("usage ledger rows after zero-token finalization = %d, want 0", rows)
	}
	if finalizeErr := repository.Finalize(t.Context(), "zero-direct-finalize", 0, false); finalizeErr != nil {
		t.Fatalf("Finalize() zero-token no-op error = %v", finalizeErr)
	}
}

//nolint:wsl_v5 // test DB 준비를 한 helper에 모은다.
func newRetentionTestDB(t *testing.T) *sql.DB {
	t.Helper()
	db := dbtest.NewTempDB(t, dbtest.RequireDSN(t), t.Name())
	if err := dbmigrate.Apply(t.Context(), db); err != nil {
		t.Fatalf("Apply() error = %v", err)
	}

	return db
}

//nolint:wsl_v5 // nullable timestamp fixture를 state에 맞춰 구성한다.
func insertRetentionOutbox(t *testing.T, db *sql.DB, messageID, state string, createdAt time.Time) {
	t.Helper()
	var deliveredAt, terminalAt any
	if state == retentionStateDelivered || state == retentionStateFinalized {
		deliveredAt = createdAt
	}
	if state == "blocked" || state == retentionStateFinalized || state == "canceled" {
		terminalAt = createdAt
	}
	if _, err := db.ExecContext(t.Context(), `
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

//nolint:wsl_v5 // inbox fixture insert를 한 statement로 유지한다.
func insertRetentionInbox(t *testing.T, db *sql.DB, messageID, status string, createdAt time.Time) {
	t.Helper()
	if _, err := db.ExecContext(t.Context(), `
		INSERT INTO webhook_inbox (
			message_id, ordering_key, payload, status, created_at, updated_at, completed_at
		) VALUES ($1, $1, '{}'::jsonb, $2, $3::timestamptz, $3::timestamptz,
			CASE WHEN $2 IN ('succeeded', 'dead', 'stale') THEN $3::timestamptz ELSE NULL END)`,
		messageID, status, createdAt); err != nil {
		t.Fatalf("insert inbox %q: %v", messageID, err)
	}
}

//nolint:wsl_v5 // usage fixture insert를 한 statement로 유지한다.
func insertRetentionLedger(t *testing.T, db *sql.DB, messageID, outboxState string, createdAt time.Time) {
	t.Helper()
	usageState := "pending"
	if outboxState == retentionStateDelivered || outboxState == retentionStateFinalized {
		usageState = retentionStateDelivered
	}
	if _, err := db.ExecContext(t.Context(), `
		INSERT INTO ai_usage_ledger (
			canonical_message_id, user_id, used_date, token_count, state, created_at
		) VALUES ($1, 'retention-user', $2, 2, $3, $4)`,
		messageID, createdAt, usageState, createdAt); err != nil {
		t.Fatalf("insert usage ledger %q: %v", messageID, err)
	}
}

//nolint:wsl_v5 // session fixture insert를 한 statement로 유지한다.
func insertRetentionSession(t *testing.T, db *sql.DB, sessionID string) {
	t.Helper()
	if _, err := db.ExecContext(t.Context(), `
		INSERT INTO session_metadata (session_id, room_id, user_id, seq)
		VALUES ($1, 'retention-room', 'retention-user', 1)`, sessionID); err != nil {
		t.Fatalf("insert session %q: %v", sessionID, err)
	}
}

//nolint:wsl_v5 // turn application fixture insert를 한 statement로 유지한다.
func insertRetentionTurn(t *testing.T, db *sql.DB, sessionID, messageID string, appliedAt time.Time) {
	t.Helper()
	if _, err := db.ExecContext(t.Context(), `
		INSERT INTO session_turn_applications (session_id, canonical_message_id, applied_at)
		VALUES ($1, $2, $3)`, sessionID, messageID, appliedAt); err != nil {
		t.Fatalf("insert session turn %q: %v", messageID, err)
	}
}

//nolint:wsl_v5 // 동적 table 이름은 test 상수로만 제한한다.
func retentionRowExists(t *testing.T, db *sql.DB, table, messageID string) bool {
	t.Helper()
	query := "SELECT EXISTS (SELECT 1 FROM " + table + " WHERE canonical_message_id = $1)"
	var exists bool
	if err := db.QueryRowContext(t.Context(), query, messageID).Scan(&exists); err != nil {
		t.Fatalf("check %s row %q: %v", table, messageID, err)
	}

	return exists
}

//nolint:wsl_v5 // 동적 table 이름은 test 상수로만 제한한다.
func retentionRowCount(t *testing.T, db *sql.DB, table string) int {
	t.Helper()
	query := "SELECT count(*) FROM " + table
	var count int
	if err := db.QueryRowContext(t.Context(), query).Scan(&count); err != nil {
		t.Fatalf("count %s rows: %v", table, err)
	}

	return count
}
