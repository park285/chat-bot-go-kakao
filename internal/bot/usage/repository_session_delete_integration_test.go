package usage

import (
	"database/sql"
	"errors"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/dbmigrate"
	"github.com/kapu/chat-bot-go-kakao/internal/dbtest"
)

//nolint:wsl_v5,gocyclo,maintidx // disposable DB lifecycle 단계와 assertion 경계를 순서대로 검증한다.
func TestPreparePreservesAndCommitScrubsAllReplyStatesIntegration(t *testing.T) {
	dsn := dbtest.RequireDSN(t)
	db := dbtest.NewTempDB(t, dsn, t.Name())
	if err := dbmigrate.Apply(t.Context(), db); err != nil {
		t.Fatalf("Apply() error = %v", err)
	}

	repository := NewRepository(db)
	staged := sessionReplyFixture("message:cancel-staged", "session-delete")
	if _, err := repository.StageReply(t.Context(), staged); err != nil {
		t.Fatalf("stage staged reply: %v", err)
	}

	delivered := sessionReplyFixture("message:cancel-delivered", "session-delete")
	delivered.ClientRequestID = "request:cancel-delivered"
	if _, err := repository.StageReply(t.Context(), delivered); err != nil {
		t.Fatalf("stage delivered reply: %v", err)
	}
	if err := repository.MarkReplyDelivered(t.Context(), delivered.CanonicalMessageID); err != nil {
		t.Fatalf("mark delivered reply: %v", err)
	}

	blocked := sessionReplyFixture("message:cancel-blocked", "session-delete")
	blocked.ClientRequestID = "request:cancel-blocked"
	if _, err := repository.StageReply(t.Context(), blocked); err != nil {
		t.Fatalf("stage blocked reply: %v", err)
	}
	if err := repository.BlockReply(t.Context(), blocked.CanonicalMessageID); err != nil {
		t.Fatalf("block reply: %v", err)
	}

	if err := repository.PrepareSessionDeletion(t.Context(), staged.ActiveSessionID); err != nil {
		t.Fatalf("PrepareSessionDeletion() error = %v", err)
	}
	if err := repository.PrepareSessionDeletion(t.Context(), staged.ActiveSessionID); err != nil {
		t.Fatalf("idempotent PrepareSessionDeletion() error = %v", err)
	}

	assertPreservedSessionReply(t, repository, staged, "staged")
	assertPreservedSessionReply(t, repository, delivered, "delivered")
	assertPreservedSessionReply(t, repository, blocked, "blocked")

	late := sessionReplyFixture("message:during-delete", staged.ActiveSessionID)
	if _, err := repository.StageReply(t.Context(), late); !errors.Is(err, ErrSessionDeletionInProgress) {
		t.Fatalf("StageReply() while deleting error = %v, want ErrSessionDeletionInProgress", err)
	}
	if _, found, err := repository.LoadReply(t.Context(), late.CanonicalMessageID); err != nil || found {
		t.Fatalf("late reply while deleting found=%v error=%v", found, err)
	}

	if err := repository.CommitSessionDeletion(t.Context(), staged.ActiveSessionID); err != nil {
		t.Fatalf("CommitSessionDeletion() error = %v", err)
	}
	if err := repository.CommitSessionDeletion(t.Context(), staged.ActiveSessionID); err != nil {
		t.Fatalf("idempotent CommitSessionDeletion() error = %v", err)
	}

	for _, messageID := range []string{staged.CanonicalMessageID, delivered.CanonicalMessageID, blocked.CanonicalMessageID} {
		loaded, found, err := repository.LoadReply(t.Context(), messageID)
		if err != nil || !found {
			t.Fatalf("LoadReply(%q) found=%v error=%v", messageID, found, err)
		}
		if !loaded.Canceled || loaded.Delivered || loaded.ReplyText != "[canceled]" || loaded.StorageText != "" || loaded.Model != "" || loaded.MemoryEnabled {
			t.Fatalf("canceled reply %q retained side effects or payload: %#v", messageID, loaded)
		}
	}
}

//nolint:gocyclo // persisted reply snapshot의 모든 privacy/usage 필드를 한 assertion에서 비교한다.
func assertPreservedSessionReply(t *testing.T, repository *Repository, want StagedReply, state string) {
	t.Helper()

	got, found, err := repository.LoadReply(t.Context(), want.CanonicalMessageID)
	if err != nil || !found {
		t.Fatalf("LoadReply(%q) found=%v error=%v", want.CanonicalMessageID, found, err)
	}

	stateMatches := state == "staged" && !got.Delivered && !got.Blocked && !got.Canceled ||
		state == "delivered" && got.Delivered || state == "blocked" && got.Blocked
	if !stateMatches || got.CanonicalMessageID != want.CanonicalMessageID || got.UserID != want.UserID || got.RoomID != want.RoomID ||
		got.ThreadID != want.ThreadID || got.ThreadScope != want.ThreadScope || got.ClientRequestID != want.ClientRequestID ||
		got.ActiveSessionID != want.ActiveSessionID || got.SessionThreadID != want.SessionThreadID || got.CaptureThreadID != want.CaptureThreadID ||
		got.MemoryEnabled != want.MemoryEnabled || got.ReplyText != want.ReplyText || got.StorageText != want.StorageText ||
		got.InputTokens != want.InputTokens || got.OutputTokens != want.OutputTokens || got.TotalTokens != want.TotalTokens ||
		got.CachedInput != want.CachedInput || got.ReasoningOutput != want.ReasoningOutput || got.Model != want.Model {
		t.Fatalf("reply after deletion prepare = %#v, want preserved %#v in state %q", got, want, state)
	}
}

//nolint:wsl_v5 // disposable DB lifecycle 단계와 assertion 경계를 순서대로 검증한다.
func TestStageReplyAfterSessionDeletionCreatesTerminalTombstoneWithoutUsageIntegration(t *testing.T) {
	dsn := dbtest.RequireDSN(t)
	db := dbtest.NewTempDB(t, dsn, t.Name())
	if err := dbmigrate.Apply(t.Context(), db); err != nil {
		t.Fatalf("Apply() error = %v", err)
	}

	repository := NewRepository(db)
	if err := repository.PrepareSessionDeletion(t.Context(), "session-deleted"); err != nil {
		t.Fatalf("PrepareSessionDeletion() error = %v", err)
	}
	if err := repository.CommitSessionDeletion(t.Context(), "session-deleted"); err != nil {
		t.Fatalf("CommitSessionDeletion() error = %v", err)
	}
	if err := repository.CheckSessionReplyAllowed(t.Context(), "session-deleted"); !errors.Is(err, ErrSessionDeleted) {
		t.Fatalf("CheckSessionReplyAllowed() deleted session error = %v, want ErrSessionDeleted", err)
	}

	staged, err := repository.StageReply(t.Context(), sessionReplyFixture("message:late-stage", "session-deleted"))
	if err != nil {
		t.Fatalf("StageReply() after deletion error = %v", err)
	}
	if !staged.Canceled || !staged.Persisted || staged.ReplyText != "[canceled]" || staged.StorageText != "" || staged.TotalTokens != 0 {
		t.Fatalf("StageReply() after deletion = %#v, want scrubbed canceled tombstone", staged)
	}

	var ledgerRows int
	if err := db.QueryRowContext(t.Context(), `SELECT count(*) FROM ai_usage_ledger WHERE canonical_message_id = $1`, staged.CanonicalMessageID).Scan(&ledgerRows); err != nil {
		t.Fatalf("count usage ledger rows: %v", err)
	}
	if ledgerRows != 0 {
		t.Fatalf("usage ledger rows = %d, want 0 for canceled late stage", ledgerRows)
	}
}

//nolint:wsl_v5 // terminal/unfinished retention 상태를 한 DB lifecycle에서 비교한다.
func TestPruneBeforeKeepsActiveRetryReplyAndBoundsTerminalRowsIntegration(t *testing.T) {
	dsn := dbtest.RequireDSN(t)
	db := dbtest.NewTempDB(t, dsn, t.Name())
	if err := dbmigrate.Apply(t.Context(), db); err != nil {
		t.Fatalf("Apply() error = %v", err)
	}

	repository := NewRepository(db)
	unfinished := sessionReplyFixture("message:unfinished-old", "session-live")
	if _, err := repository.StageReply(t.Context(), unfinished); err != nil {
		t.Fatalf("stage unfinished reply: %v", err)
	}
	if _, err := db.ExecContext(t.Context(), `UPDATE question_reply_outbox SET created_at = now() - interval '60 days' WHERE canonical_message_id = $1`, unfinished.CanonicalMessageID); err != nil {
		t.Fatalf("age unfinished reply: %v", err)
	}

	if err := repository.PrepareSessionDeletion(t.Context(), unfinished.ActiveSessionID); err != nil {
		t.Fatalf("cancel session: %v", err)
	}
	if err := repository.CommitSessionDeletion(t.Context(), unfinished.ActiveSessionID); err != nil {
		t.Fatalf("mark session deleted: %v", err)
	}
	if _, err := db.ExecContext(t.Context(), `UPDATE question_reply_outbox SET terminal_at = now() - interval '60 days' WHERE canonical_message_id = $1`, unfinished.CanonicalMessageID); err != nil {
		t.Fatalf("age terminal reply: %v", err)
	}

	live := sessionReplyFixture("message:unfinished-live", "session-other")
	if _, err := repository.StageReply(t.Context(), live); err != nil {
		t.Fatalf("stage live unfinished reply: %v", err)
	}
	if _, err := db.ExecContext(t.Context(), `UPDATE question_reply_outbox SET created_at = now() - interval '60 days' WHERE canonical_message_id = $1`, live.CanonicalMessageID); err != nil {
		t.Fatalf("age live unfinished reply: %v", err)
	}
	if _, err := db.ExecContext(t.Context(), `
		INSERT INTO webhook_inbox (message_id, ordering_key, payload, status, created_at, updated_at)
		VALUES ($1, $1, '{}'::jsonb, 'retry', now() - interval '60 days', now() - interval '60 days')
	`, live.CanonicalMessageID); err != nil {
		t.Fatalf("insert active retry inbox: %v", err)
	}

	if _, err := repository.PruneBefore(t.Context(), time.Now().Add(-30*24*time.Hour), 10); err != nil {
		t.Fatalf("PruneBefore() error = %v", err)
	}
	if _, found, err := repository.LoadReply(t.Context(), unfinished.CanonicalMessageID); err != nil || found {
		t.Fatalf("terminal reply after prune found=%v error=%v", found, err)
	}
	if _, found, err := repository.LoadReply(t.Context(), live.CanonicalMessageID); err != nil || !found {
		t.Fatalf("unfinished reply after prune found=%v error=%v", found, err)
	}
}

//nolint:wsl_v5 // metadata 존재 여부에 따른 tombstone retention을 한 lifecycle에서 검증한다.
func TestPruneBeforeKeepsDeletionTombstoneUntilMetadataIsDeletedIntegration(t *testing.T) {
	dsn := dbtest.RequireDSN(t)
	db := dbtest.NewTempDB(t, dsn, t.Name())
	if err := dbmigrate.Apply(t.Context(), db); err != nil {
		t.Fatalf("Apply() error = %v", err)
	}

	const sessionID = "session-catalog-delete-pending"
	if _, err := db.ExecContext(t.Context(), `
		INSERT INTO session_metadata (session_id, room_id, user_id, seq)
		VALUES ($1, 'room-delete-pending', 'user-delete-pending', 1)
	`, sessionID); err != nil {
		t.Fatalf("insert session metadata: %v", err)
	}

	repository := NewRepository(db)
	if err := repository.PrepareSessionDeletion(t.Context(), sessionID); err != nil {
		t.Fatalf("PrepareSessionDeletion() error = %v", err)
	}
	if _, err := db.ExecContext(t.Context(), `UPDATE session_deletion_tombstones SET deleted_at = now() - interval '60 days' WHERE session_id = $1`, sessionID); err != nil {
		t.Fatalf("age deletion tombstone: %v", err)
	}
	if _, err := repository.PruneBefore(t.Context(), time.Now().Add(-30*24*time.Hour), 10); err != nil {
		t.Fatalf("PruneBefore() with live metadata error = %v", err)
	}

	var tombstones int
	if err := db.QueryRowContext(t.Context(), `SELECT count(*) FROM session_deletion_tombstones WHERE session_id = $1`, sessionID).Scan(&tombstones); err != nil {
		t.Fatalf("count retained tombstones: %v", err)
	}
	if tombstones != 1 {
		t.Fatalf("tombstones with live metadata = %d, want fail-closed 1", tombstones)
	}

	if err := repository.CommitSessionDeletion(t.Context(), sessionID); err != nil {
		t.Fatalf("CommitSessionDeletion() error = %v", err)
	}
	if _, err := db.ExecContext(t.Context(), `UPDATE session_deletion_tombstones SET deleted_at = now() - interval '60 days' WHERE session_id = $1`, sessionID); err != nil {
		t.Fatalf("age committed deletion tombstone: %v", err)
	}
	if _, err := db.ExecContext(t.Context(), `DELETE FROM session_metadata WHERE session_id = $1`, sessionID); err != nil {
		t.Fatalf("delete session metadata: %v", err)
	}
	if _, err := repository.PruneBefore(t.Context(), time.Now().Add(-30*24*time.Hour), 10); err != nil {
		t.Fatalf("PruneBefore() after metadata deletion error = %v", err)
	}
	if err := db.QueryRowContext(t.Context(), `SELECT count(*) FROM session_deletion_tombstones WHERE session_id = $1`, sessionID).Scan(&tombstones); err != nil {
		t.Fatalf("count pruned tombstones: %v", err)
	}
	if tombstones != 0 {
		t.Fatalf("tombstones after metadata deletion = %d, want 0", tombstones)
	}
}

//nolint:wsl_v5,gocyclo,funlen,maintidx // pending deletion, compensation, 후속 stage를 한 lifecycle에서 검증한다.
func TestAbortSessionDeletionUnblocksFutureStageAndPreservesExistingRowsIntegration(t *testing.T) {
	dsn := dbtest.RequireDSN(t)
	db := dbtest.NewTempDB(t, dsn, t.Name())
	if err := dbmigrate.Apply(t.Context(), db); err != nil {
		t.Fatalf("Apply() error = %v", err)
	}

	repository := NewRepository(db)
	staged := sessionReplyFixture("message:staged-before-failed-delete", "session-delete-failed")
	if _, err := repository.StageReply(t.Context(), staged); err != nil {
		t.Fatalf("stage staged reply: %v", err)
	}

	delivered := sessionReplyFixture("message:delivered-before-failed-delete", staged.ActiveSessionID)
	if _, err := repository.StageReply(t.Context(), delivered); err != nil {
		t.Fatalf("stage delivered reply: %v", err)
	}
	if err := repository.MarkReplyDelivered(t.Context(), delivered.CanonicalMessageID); err != nil {
		t.Fatalf("mark delivered reply: %v", err)
	}

	blocked := sessionReplyFixture("message:blocked-before-failed-delete", staged.ActiveSessionID)
	if _, err := repository.StageReply(t.Context(), blocked); err != nil {
		t.Fatalf("stage blocked reply: %v", err)
	}
	if err := repository.BlockReply(t.Context(), blocked.CanonicalMessageID); err != nil {
		t.Fatalf("block reply: %v", err)
	}

	messageIDs := []string{staged.CanonicalMessageID, delivered.CanonicalMessageID, blocked.CanonicalMessageID}
	before := loadSessionReplySnapshots(t, db, messageIDs)

	if err := repository.PrepareSessionDeletion(t.Context(), staged.ActiveSessionID); err != nil {
		t.Fatalf("PrepareSessionDeletion() error = %v", err)
	}
	assertSessionReplySnapshots(t, before, loadSessionReplySnapshots(t, db, messageIDs), "after prepare")

	if err := repository.CheckSessionReplyAllowed(t.Context(), staged.ActiveSessionID); !errors.Is(err, ErrSessionDeletionInProgress) {
		t.Fatalf("CheckSessionReplyAllowed() pending deletion error = %v", err)
	}

	pending := sessionReplyFixture("message:while-delete-pending", staged.ActiveSessionID)
	if _, err := repository.StageReply(t.Context(), pending); !errors.Is(err, ErrSessionDeletionInProgress) {
		t.Fatalf("StageReply() pending deletion error = %v, want ErrSessionDeletionInProgress", err)
	}
	if _, found, err := repository.LoadReply(t.Context(), pending.CanonicalMessageID); err != nil || found {
		t.Fatalf("pending deletion reply persisted found=%v error=%v", found, err)
	}

	if err := repository.AbortSessionDeletion(t.Context(), staged.ActiveSessionID); err != nil {
		t.Fatalf("AbortSessionDeletion() error = %v", err)
	}
	if err := repository.AbortSessionDeletion(t.Context(), staged.ActiveSessionID); err != nil {
		t.Fatalf("idempotent AbortSessionDeletion() error = %v", err)
	}
	assertSessionReplySnapshots(t, before, loadSessionReplySnapshots(t, db, messageIDs), "after abort")

	if err := repository.CheckSessionReplyAllowed(t.Context(), staged.ActiveSessionID); err != nil {
		t.Fatalf("CheckSessionReplyAllowed() after compensation error = %v", err)
	}
	future := sessionReplyFixture("message:after-failed-delete", staged.ActiveSessionID)
	staged, err := repository.StageReply(t.Context(), future)
	if err != nil {
		t.Fatalf("StageReply() after compensation error = %v", err)
	}
	if staged.Canceled || staged.Finalized || staged.Blocked || staged.ReplyText != future.ReplyText {
		t.Fatalf("StageReply() after compensation = %#v, want normal staged reply", staged)
	}

	old, found, err := repository.LoadReply(t.Context(), messageIDs[0])
	if err != nil || !found || old.Canceled || old.Delivered || old.Blocked || old.ReplyText != "private answer" || old.StorageText != "private stored answer" {
		t.Fatalf("old reply after deletion abort = %#v, found=%v error=%v", old, found, err)
	}
}

func loadSessionReplySnapshots(t *testing.T, db *sql.DB, messageIDs []string) map[string]string {
	t.Helper()

	snapshots := make(map[string]string, len(messageIDs))

	for _, messageID := range messageIDs {
		var snapshot string

		if err := db.QueryRowContext(t.Context(), `
			SELECT jsonb_build_object(
				'outbox', to_jsonb(outbox_row),
				'ledger', (SELECT to_jsonb(ledger_row) FROM ai_usage_ledger AS ledger_row WHERE ledger_row.canonical_message_id = outbox_row.canonical_message_id)
			)::text
			FROM question_reply_outbox AS outbox_row
			WHERE canonical_message_id = $1
		`, messageID).Scan(&snapshot); err != nil {
			t.Fatalf("snapshot reply %q: %v", messageID, err)
		}

		snapshots[messageID] = snapshot
	}

	return snapshots
}

func assertSessionReplySnapshots(t *testing.T, want, got map[string]string, phase string) {
	t.Helper()

	for messageID, wantSnapshot := range want {
		if gotSnapshot := got[messageID]; gotSnapshot != wantSnapshot {
			t.Fatalf("reply %q changed %s\nwant: %s\n got: %s", messageID, phase, wantSnapshot, gotSnapshot)
		}
	}
}

func sessionReplyFixture(messageID, sessionID string) StagedReply {
	return StagedReply{
		CanonicalMessageID: messageID,
		UserID:             "user-session-delete",
		RoomID:             "room-session-delete",
		ThreadID:           "thread-session-delete",
		ThreadScope:        2,
		ClientRequestID:    "request:" + messageID,
		ActiveSessionID:    sessionID,
		SessionThreadID:    "session-thread",
		CaptureThreadID:    "capture-thread",
		MemoryEnabled:      true,
		ReplyText:          "private answer",
		StorageText:        "private stored answer",
		InputTokens:        4,
		OutputTokens:       6,
		TotalTokens:        10,
		CachedInput:        1,
		ReasoningOutput:    2,
		Model:              "model-private",
	}
}
