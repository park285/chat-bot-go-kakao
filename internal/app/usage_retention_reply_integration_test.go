package app

import (
	"testing"
	"time"

	"github.com/jackc/pgx/v5/pgxpool"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/usage"
)

func TestPruneBeforeBoundsAIUsageLedgerAndKeepsCurrentUsageIntegration(t *testing.T) {
	db := newUsageRetentionTestPool(t)

	if _, err := db.Exec(t.Context(), `
		INSERT INTO ai_usage_ledger (canonical_message_id, user_id, used_date, token_count, state)
		VALUES ('message:1', 'user-1', DATE '2026-07-19', 12, 'delivered'),
		       ('old:1', 'user-1', DATE '2026-07-01', 1, 'delivered'),
		       ('old:2', 'user-1', DATE '2026-07-02', 1, 'delivered')`); err != nil {
		t.Fatalf("insert usage ledger: %v", err)
	}

	deleted, err := newUsageRetention(db).PruneBefore(t.Context(), time.Date(2026, time.July, 10, 0, 0, 0, 0, time.UTC), 1)
	if err != nil {
		t.Fatalf("PruneBefore() error = %v", err)
	}

	if deleted != 1 {
		t.Fatalf("PruneBefore() deleted = %d, want bounded 1", deleted)
	}

	var current int64

	if err := db.QueryRow(t.Context(), `SELECT COALESCE(SUM(token_count), 0) FROM ai_usage_ledger
		WHERE user_id = 'user-1' AND used_date = DATE '2026-07-19' AND state = 'delivered'`).Scan(&current); err != nil || current != 12 {
		t.Fatalf("current daily usage after prune = %d, %v", current, err)
	}

	if remaining := retentionRowCount(t, db, "ai_usage_ledger"); remaining != 2 {
		t.Fatalf("remaining usage ledger rows = %d, want current row and one bounded old row", remaining)
	}
}

func TestPruneBeforeRemovesAgedBlockedReplyAndKeepsThreadBindingIntegration(t *testing.T) {
	db := newUsageRetentionTestPool(t)
	repository := usage.NewRepository(db)

	if _, err := db.Exec(t.Context(), `
		INSERT INTO session_metadata (session_id, room_id, user_id, thread_id, seq)
		VALUES ('session-original', 'room-1', 'user-1', 'session-thread-original', 1)
	`); err != nil {
		t.Fatalf("insert managed session metadata: %v", err)
	}

	first := usage.StagedReply{
		CanonicalMessageID: "message:stage-1", UserID: "user-1", RoomID: "room-1",
		ThreadID: "thread-original", ThreadScope: 2, ClientRequestID: "request-exact-1",
		ActiveSessionID: "session-original", SessionThreadID: "session-thread-original",
		ReplyText: "exact reply", StorageText: "exact storage", TotalTokens: 15, Model: "model-a",
	}
	if _, err := repository.StageReply(t.Context(), first); err != nil {
		t.Fatalf("StageReply() error = %v", err)
	}

	blocked := first

	blocked.CanonicalMessageID = "message:blocked-1"
	blocked.ClientRequestID = "request-blocked-1"

	if _, err := repository.StageReply(t.Context(), blocked); err != nil {
		t.Fatalf("stage blocked fixture: %v", err)
	}

	if err := repository.BlockReply(t.Context(), blocked.CanonicalMessageID); err != nil {
		t.Fatalf("BlockReply() error = %v", err)
	}

	ageReplyTerminalAt(t, db, blocked.CanonicalMessageID)

	if _, err := newUsageRetention(db).PruneBefore(t.Context(), time.Now().Add(-30*24*time.Hour), 10); err != nil {
		t.Fatalf("PruneBefore() blocked outbox error = %v", err)
	}

	if _, found, err := repository.LoadReply(t.Context(), blocked.CanonicalMessageID); err != nil || found {
		t.Fatalf("blocked LoadReply() after retention found=%v error=%v", found, err)
	}

	assertDurableThreadBinding(t, db, first)
}

func TestPruneBeforeRemovesAgedFinalizedNoticeIntegration(t *testing.T) {
	db := newUsageRetentionTestPool(t)
	repository := usage.NewRepository(db)
	notice := usage.StagedReply{
		CanonicalMessageID: "message:notice-first", UserID: "notice-user", RoomID: "notice-room",
		ThreadID: "notice-thread", ThreadScope: 2, ClientRequestID: "notice-request",
		Kind: usage.StagedReplyNotice, ReplyText: "durable preparation notice",
	}

	if _, err := repository.StageReply(t.Context(), notice); err != nil {
		t.Fatalf("StageReply(notice) error = %v", err)
	}

	if err := repository.MarkReplyDelivered(t.Context(), notice.CanonicalMessageID); err != nil {
		t.Fatalf("MarkReplyDelivered(notice) error = %v", err)
	}

	if err := repository.ClearReply(t.Context(), notice.CanonicalMessageID); err != nil {
		t.Fatalf("ClearReply(notice) error = %v", err)
	}

	ageReplyTerminalAt(t, db, notice.CanonicalMessageID)

	if _, err := newUsageRetention(db).PruneBefore(t.Context(), time.Now().Add(-30*24*time.Hour), 10); err != nil {
		t.Fatalf("PruneBefore() finalized notice error = %v", err)
	}

	if _, found, err := repository.LoadReply(t.Context(), notice.CanonicalMessageID); err != nil || found {
		t.Fatalf("LoadReply() after notice retention found=%v error=%v", found, err)
	}
}

func TestPruneBeforeReportsFullOutboxBatchIntegration(t *testing.T) {
	db := newUsageRetentionTestPool(t)
	old := time.Now().UTC().Add(-60 * 24 * time.Hour)

	insertRetentionOutbox(t, db, "message:outbox-old-1", retentionStateFinalized, old)
	insertRetentionOutbox(t, db, "message:outbox-old-2", retentionStateFinalized, old)

	deleted, err := newUsageRetention(db).PruneBefore(t.Context(), time.Now().Add(-30*24*time.Hour), 1)
	if err != nil {
		t.Fatalf("PruneBefore() error = %v", err)
	}

	if deleted != 1 {
		t.Fatalf("PruneBefore() deleted = %d, want full outbox batch signal 1", deleted)
	}

	if remaining := retentionRowCount(t, db, "question_reply_outbox"); remaining != 1 {
		t.Fatalf("remaining outbox rows = %d, want 1", remaining)
	}
}

func TestPruneBeforeKeepsActiveRetryReplyAndBoundsTerminalRowsIntegration(t *testing.T) {
	db := newUsageRetentionTestPool(t)
	repository := usage.NewRepository(db)

	insertRetentionSession(t, db, "session-terminal")
	insertRetentionSession(t, db, "session-live")

	terminal := retentionSessionReply("message:terminal-old", "session-terminal")
	if _, err := repository.StageReply(t.Context(), terminal); err != nil {
		t.Fatalf("stage terminal reply: %v", err)
	}

	if err := repository.PrepareSessionDeletion(t.Context(), terminal.ActiveSessionID); err != nil {
		t.Fatalf("prepare terminal deletion: %v", err)
	}

	if err := repository.CommitSessionDeletion(t.Context(), terminal.ActiveSessionID); err != nil {
		t.Fatalf("commit terminal deletion: %v", err)
	}

	ageReplyTerminalAt(t, db, terminal.CanonicalMessageID)

	live := retentionSessionReply("message:retry-live", "session-live")
	if _, err := repository.StageReply(t.Context(), live); err != nil {
		t.Fatalf("stage live reply: %v", err)
	}

	if _, err := db.Exec(t.Context(), `UPDATE question_reply_outbox SET created_at = now() - interval '60 days' WHERE canonical_message_id = $1`, live.CanonicalMessageID); err != nil {
		t.Fatalf("age live reply: %v", err)
	}

	insertRetentionInbox(t, db, live.CanonicalMessageID, "retry", time.Now().UTC().Add(-60*24*time.Hour))

	if _, err := newUsageRetention(db).PruneBefore(t.Context(), time.Now().Add(-30*24*time.Hour), 10); err != nil {
		t.Fatalf("PruneBefore() error = %v", err)
	}

	if _, found, err := repository.LoadReply(t.Context(), terminal.CanonicalMessageID); err != nil || found {
		t.Fatalf("terminal reply after prune found=%v error=%v", found, err)
	}

	if _, found, err := repository.LoadReply(t.Context(), live.CanonicalMessageID); err != nil || !found {
		t.Fatalf("active retry reply after prune found=%v error=%v", found, err)
	}
}

func TestPruneBeforeKeepsDeletionTombstoneUntilMetadataIsDeletedIntegration(t *testing.T) {
	db := newUsageRetentionTestPool(t)

	const sessionID = "session-catalog-delete-pending"

	insertRetentionSession(t, db, sessionID)

	repository := usage.NewRepository(db)
	retention := newUsageRetention(db)

	if err := repository.PrepareSessionDeletion(t.Context(), sessionID); err != nil {
		t.Fatalf("PrepareSessionDeletion() error = %v", err)
	}

	ageDeletionTombstone(t, db, sessionID)

	if _, err := retention.PruneBefore(t.Context(), time.Now().Add(-30*24*time.Hour), 10); err != nil {
		t.Fatalf("PruneBefore() with live metadata error = %v", err)
	}

	if tombstones := deletionTombstoneCount(t, db, sessionID); tombstones != 1 {
		t.Fatalf("tombstones with live metadata = %d, want fail-closed 1", tombstones)
	}

	if err := repository.CommitSessionDeletion(t.Context(), sessionID); err != nil {
		t.Fatalf("CommitSessionDeletion() error = %v", err)
	}

	ageDeletionTombstone(t, db, sessionID)

	if _, err := db.Exec(t.Context(), `DELETE FROM session_metadata WHERE session_id = $1`, sessionID); err != nil {
		t.Fatalf("delete session metadata: %v", err)
	}

	if _, err := retention.PruneBefore(t.Context(), time.Now().Add(-30*24*time.Hour), 10); err != nil {
		t.Fatalf("PruneBefore() after metadata deletion error = %v", err)
	}

	if tombstones := deletionTombstoneCount(t, db, sessionID); tombstones != 0 {
		t.Fatalf("tombstones after metadata deletion = %d, want 0", tombstones)
	}
}

func retentionSessionReply(messageID, sessionID string) usage.StagedReply {
	return usage.StagedReply{
		CanonicalMessageID: messageID,
		UserID:             "retention-user",
		RoomID:             "retention-room",
		ThreadID:           "thread:" + sessionID,
		ThreadScope:        2,
		ClientRequestID:    "request:" + messageID,
		ActiveSessionID:    sessionID,
		SessionThreadID:    "session-thread",
		ReplyText:          "private answer",
		StorageText:        "private stored answer",
		TotalTokens:        10,
		Model:              "model-private",
	}
}

func ageReplyTerminalAt(t *testing.T, db *pgxpool.Pool, messageID string) {
	t.Helper()

	if _, err := db.Exec(t.Context(), `UPDATE question_reply_outbox SET terminal_at = now() - interval '60 days' WHERE canonical_message_id = $1`, messageID); err != nil {
		t.Fatalf("age terminal reply %q: %v", messageID, err)
	}
}

func ageDeletionTombstone(t *testing.T, db *pgxpool.Pool, sessionID string) {
	t.Helper()

	if _, err := db.Exec(t.Context(), `UPDATE session_deletion_tombstones SET deleted_at = now() - interval '60 days' WHERE session_id = $1`, sessionID); err != nil {
		t.Fatalf("age deletion tombstone: %v", err)
	}
}

func deletionTombstoneCount(t *testing.T, db *pgxpool.Pool, sessionID string) int {
	t.Helper()

	var tombstones int

	if err := db.QueryRow(t.Context(), `SELECT count(*) FROM session_deletion_tombstones WHERE session_id = $1`, sessionID).Scan(&tombstones); err != nil {
		t.Fatalf("count deletion tombstones: %v", err)
	}

	return tombstones
}

func assertDurableThreadBinding(t *testing.T, db *pgxpool.Pool, staged usage.StagedReply) {
	t.Helper()

	var boundSessionID, bindingKind string

	if err := db.QueryRow(t.Context(), `
		SELECT session_id, binding_kind
		FROM session_thread_bindings
		WHERE room_id = $1 AND user_id = $2 AND thread_id = $3
	`, staged.RoomID, staged.UserID, staged.ThreadID).Scan(&boundSessionID, &bindingKind); err != nil {
		t.Fatalf("read durable thread binding: %v", err)
	}

	if boundSessionID != staged.ActiveSessionID || bindingKind != "implicit_reply" {
		t.Fatalf("thread binding = %q/%q, want %q/implicit_reply", boundSessionID, bindingKind, staged.ActiveSessionID)
	}
}
