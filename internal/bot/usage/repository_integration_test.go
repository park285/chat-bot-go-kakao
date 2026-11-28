package usage

import (
	"slices"
	"strings"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/artifact"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
	"github.com/kapu/chat-bot-go-kakao/internal/storage/statedb"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/statedbtest"
)

func newUsageTestDB(t *testing.T) *statedb.DB {
	t.Helper()

	return statedbtest.Open(t)
}

func insertUsageMetadata(t *testing.T, db *statedb.DB, sessionID, roomID, userID, threadID string, seq int) {
	t.Helper()

	statedbtest.Exec(t, db, `INSERT INTO session_metadata (session_id, room_id, user_id, thread_id, seq, created_at, updated_at)
		VALUES (?1, ?2, ?3, ?4, ?5, 0, 0)`, sessionID, roomID, userID, threadID, seq)
}

func TestRepositoryIdempotencyAndKSTIntegration(t *testing.T) {
	db := newUsageTestDB(t)
	repository := NewRepository(db)

	repository.now = func() time.Time { return time.Date(2026, time.July, 18, 15, 0, 0, 0, time.UTC) }

	stageDeliveredUsage(t, repository, "message:1", 12)

	for _, tokens := range []int64{0, -1} {
		if _, insertErr := db.Writer().ExecContext(t.Context(), `
			INSERT INTO ai_usage_ledger (canonical_message_id, user_id, used_date, token_count, created_at)
			VALUES (?1, 'user-1', '2026-07-19', ?2, 0)`, "invalid:"+time.Now().String(), tokens); !statedb.IsConstraint(insertErr) {
			t.Fatalf("database accepted token_count %d (%v), want strict-positive constraint failure", tokens, insertErr)
		}
	}

	stageDeliveredUsage(t, repository, "message:1", 99)

	daily, err := repository.Get(t.Context(), "user-1")
	if err != nil {
		t.Fatalf("Get() error = %v", err)
	}

	if daily.Tokens != 12 || daily.UsedDate.Day() != 19 {
		t.Fatalf("DailyUsage = %#v, want 12 tokens on KST July 19", daily)
	}
}

func stageDeliveredUsage(t *testing.T, repository *Repository, messageID string, tokens int) {
	t.Helper()

	staged := validStagedReplyForTest()

	staged.CanonicalMessageID = messageID
	staged.ClientRequestID = "request:" + messageID
	staged.TotalTokens = tokens

	if _, err := repository.StageReply(t.Context(), staged); err != nil {
		t.Fatalf("StageReply(%s, %d) error = %v", messageID, tokens, err)
	}

	if err := repository.MarkReplyDelivered(t.Context(), messageID); err != nil {
		t.Fatalf("MarkReplyDelivered(%s) error = %v", messageID, err)
	}
}

//nolint:gocyclo,wsl_v5,govet,maintidx // 하나의 disposable DB에서 stage부터 cleanup까지 lifecycle을 검증한다.
func TestRepositoryStagesExactReplyAndFinalizesUsageAtomicallyIntegration(t *testing.T) {
	db := newUsageTestDB(t)

	repository := NewRepository(db)
	repository.now = func() time.Time { return time.Date(2026, time.July, 18, 15, 0, 0, 0, time.UTC) }
	insertUsageMetadata(t, db, "session-original", "room-1", "user-1", "session-thread-original", 1)
	first := StagedReply{
		CanonicalMessageID: "message:stage-1", UserID: "user-1", RoomID: "room-1",
		ThreadID: "thread-original", ThreadScope: 2, ClientRequestID: "request-exact-1",
		ActiveSessionID: "session-original", SessionThreadID: "session-thread-original",
		ReplyText: "  exact reply\n", StorageText: "exact storage", InputTokens: 10,
		Artifact:     &artifact.Prepared{Format: artifact.FormatTXT, FileName: "answer.txt", ContentType: "text/plain", Content: []byte("exact artifact")},
		OutputTokens: 5, TotalTokens: 15, CachedInput: 3, ReasoningOutput: 2, Model: "model-a",
	}
	staged, err := repository.StageReply(t.Context(), first)
	if err != nil {
		t.Fatalf("StageReply() error = %v", err)
	}
	if staged.ReplyText != first.ReplyText || staged.ThreadID != first.ThreadID || staged.ClientRequestID != first.ClientRequestID ||
		staged.ActiveSessionID != first.ActiveSessionID || staged.SessionThreadID != first.SessionThreadID ||
		staged.Artifact == nil || string(staged.Artifact.Content) != "exact artifact" {
		t.Fatalf("staged reply = %#v, want exact first payload", staged)
	}
	assertDurableThreadBinding(t, db, first)

	conflict := first
	conflict.ReplyText = "different reply"
	conflict.ThreadID = "different-thread"
	conflict.ClientRequestID = "different-request"
	conflict.ActiveSessionID = "session-conflict"
	conflict.SessionThreadID = "session-thread-conflict"
	conflict.Artifact = &artifact.Prepared{Format: artifact.FormatTXT, FileName: "other.txt", ContentType: "text/plain", Content: []byte("different")}
	conflict.TotalTokens = 999
	winner, err := repository.StageReply(t.Context(), conflict)
	if err != nil {
		t.Fatalf("conflicting StageReply() error = %v", err)
	}
	if winner.ReplyText != first.ReplyText || winner.ThreadID != first.ThreadID || winner.ClientRequestID != first.ClientRequestID || winner.TotalTokens != first.TotalTokens ||
		winner.ActiveSessionID != first.ActiveSessionID || winner.SessionThreadID != first.SessionThreadID ||
		winner.Artifact == nil || string(winner.Artifact.Content) != "exact artifact" {
		t.Fatalf("conflict winner = %#v, want persisted first payload and usage", winner)
	}

	daily, err := repository.Get(t.Context(), first.UserID)
	if err != nil || daily.Tokens != 0 {
		t.Fatalf("pending daily usage = %#v, %v, want zero", daily, err)
	}
	if markErr := repository.MarkReplyDelivered(t.Context(), first.CanonicalMessageID); markErr != nil {
		t.Fatalf("MarkReplyDelivered() error = %v", markErr)
	}
	daily, err = repository.Get(t.Context(), first.UserID)
	if err != nil || daily.Tokens != 15 {
		t.Fatalf("delivered daily usage = %#v, %v, want 15", daily, err)
	}
	loaded, found, err := repository.LoadReply(t.Context(), first.CanonicalMessageID)
	if err != nil || !found || !loaded.Delivered || loaded.StorageText != first.StorageText || loaded.Artifact == nil || string(loaded.Artifact.Content) != "exact artifact" {
		t.Fatalf("delivered LoadReply() = %#v, %v, %v", loaded, found, err)
	}
	if err := repository.ClearReply(t.Context(), first.CanonicalMessageID); err != nil {
		t.Fatalf("ClearReply() error = %v", err)
	}
	loaded, found, err = repository.LoadReply(t.Context(), first.CanonicalMessageID)
	if err != nil || !found || !loaded.Finalized || loaded.ReplyText != "[finalized]" || loaded.StorageText != "" || loaded.Artifact != nil || loaded.SessionThreadID != first.SessionThreadID {
		t.Fatalf("LoadReply() after finalization = %#v, found=%v error=%v", loaded, found, err)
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
	if err := repository.BlockReply(t.Context(), blocked.CanonicalMessageID); err != nil {
		t.Fatalf("idempotent BlockReply() error = %v", err)
	}
	loaded, found, err = repository.LoadReply(t.Context(), blocked.CanonicalMessageID)
	if err != nil || !found || !loaded.Blocked || loaded.Artifact != nil {
		t.Fatalf("blocked LoadReply() = %#v, %v, %v", loaded, found, err)
	}
	if err := repository.MarkReplyDelivered(t.Context(), blocked.CanonicalMessageID); err == nil {
		t.Fatal("MarkReplyDelivered() error = nil for blocked outbox")
	}
}

//nolint:wsl_v5 // notice의 stage부터 finalization까지 단일 DB lifecycle로 검증한다.
func TestRepositoryPreservesFirstNoticeKindAndPayloadIntegration(t *testing.T) {
	db := newUsageTestDB(t)
	repository := NewRepository(db)
	first := StagedReply{
		CanonicalMessageID: "message:notice-first", UserID: "notice-user", RoomID: "notice-room",
		ThreadID: "notice-thread", ThreadScope: 2, ClientRequestID: "notice-request",
		Kind: StagedReplyNotice, ReplyText: "durable preparation notice",
	}

	staged, err := repository.StageReply(t.Context(), first)
	if err != nil {
		t.Fatalf("StageReply(notice) error = %v", err)
	}
	if staged.Kind != StagedReplyNotice || staged.ReplyText != first.ReplyText || staged.ClientRequestID != first.ClientRequestID {
		t.Fatalf("StageReply(notice) = %#v, want exact persisted notice", staged)
	}

	conflict := StagedReply{
		CanonicalMessageID: first.CanonicalMessageID, UserID: first.UserID, RoomID: first.RoomID,
		ClientRequestID: "later-answer-request", Kind: StagedReplyAnswer,
		ReplyText: "later generated answer", StorageText: "later generated storage", TotalTokens: 19, Model: "later-model",
	}
	winner, err := repository.StageReply(t.Context(), conflict)
	if err != nil {
		t.Fatalf("StageReply(conflicting answer) error = %v", err)
	}
	if winner.Kind != StagedReplyNotice || winner.ReplyText != first.ReplyText || winner.ClientRequestID != first.ClientRequestID || winner.TotalTokens != 0 {
		t.Fatalf("StageReply(conflicting answer) winner = %#v, want first notice", winner)
	}

	if markErr := repository.MarkReplyDelivered(t.Context(), first.CanonicalMessageID); markErr != nil {
		t.Fatalf("MarkReplyDelivered(notice) error = %v", markErr)
	}
	if clearErr := repository.ClearReply(t.Context(), first.CanonicalMessageID); clearErr != nil {
		t.Fatalf("ClearReply(notice) error = %v", clearErr)
	}
	loaded, found, err := repository.LoadReply(t.Context(), first.CanonicalMessageID)
	if err != nil || !found || !loaded.Finalized || loaded.Kind != StagedReplyNotice {
		t.Fatalf("LoadReply(finalized notice) = %#v, found=%v error=%v", loaded, found, err)
	}
	if rows := retentionRowCount(t, db, "ai_usage_ledger"); rows != 0 {
		t.Fatalf("AI usage rows after notice delivery = %d, want 0", rows)
	}
}

func assertDurableThreadBinding(t *testing.T, db *statedb.DB, staged StagedReply) {
	t.Helper()

	var boundSessionID, bindingKind string

	if err := db.Reader().QueryRowContext(t.Context(), `
		SELECT session_id, binding_kind
		FROM session_thread_bindings
		WHERE room_id = ?1 AND user_id = ?2 AND thread_id = ?3
	`, staged.RoomID, staged.UserID, staged.ThreadID).Scan(&boundSessionID, &bindingKind); err != nil {
		t.Fatalf("read durable thread binding: %v", err)
	}

	if boundSessionID != staged.ActiveSessionID {
		t.Fatalf("bound session = %q, want %q", boundSessionID, staged.ActiveSessionID)
	}

	if bindingKind != "implicit_reply" {
		t.Fatalf("outbox binding kind = %q, want implicit_reply", bindingKind)
	}
}

func TestRepositoryThreadBindingConflictRollsBackOutboxAndUsageIntegration(t *testing.T) {
	db := newUsageTestDB(t)

	insertUsageMetadata(t, db, "session-first", "room-conflict", "user-conflict", "", 1)
	insertUsageMetadata(t, db, "session-second", "room-conflict", "user-conflict", "", 2)

	if err := statedb.Write(t.Context(), db, func(tx *statedb.Tx) error {
		return session.BindReplyThread(t.Context(), tx, session.ThreadBinding{
			RoomID: "room-conflict", UserID: "user-conflict", ThreadID: "thread-conflict", SessionID: "session-first",
		})
	}); err != nil {
		t.Fatalf("seed immutable binding: %v", err)
	}

	staged := StagedReply{
		CanonicalMessageID: "message:binding-conflict", UserID: "user-conflict", RoomID: "room-conflict",
		ThreadID: "thread-conflict", ThreadScope: 2, ClientRequestID: "request-binding-conflict",
		ActiveSessionID: "session-second", ReplyText: "must roll back", TotalTokens: 11,
	}
	if _, err := NewRepository(db).StageReply(t.Context(), staged); !session.IsThreadBindingPermanentError(err) {
		t.Fatalf("StageReply(conflict) error = %v, want permanent binding failure", err)
	}

	for table, keyColumn := range map[string]string{
		"question_reply_outbox": "canonical_message_id",
		"ai_usage_ledger":       "canonical_message_id",
	} {
		var count int

		query := "SELECT count(*) FROM " + table + " WHERE " + keyColumn + " = ?1"

		if err := db.Reader().QueryRowContext(t.Context(), query, staged.CanonicalMessageID).Scan(&count); err != nil {
			t.Fatalf("count %s rollback rows: %v", table, err)
		}

		if count != 0 {
			t.Fatalf("%s rows after binding conflict = %d, want 0", table, count)
		}
	}
}

func TestDailyUsageQueryCanUseCoveringIndexIntegration(t *testing.T) {
	plan := explainUsageQuery(t, newUsageTestDB(t), getSQL, "user-1", "2026-07-18")

	if !slices.ContainsFunc(plan, func(detail string) bool {
		return strings.Contains(detail, "COVERING INDEX idx_ai_usage_ledger_user_date")
	}) {
		t.Fatalf("daily usage plan = %q, want covering index", plan)
	}
}

func TestCancelSessionRepliesSearchesActiveSessionIndexIntegration(t *testing.T) {
	plan := explainUsageQuery(t, newUsageTestDB(t), cancelSessionRepliesSQL, "session-1", int64(0))

	if !slices.Contains(plan, "SEARCH question_reply_outbox USING INDEX idx_question_reply_outbox_active_session (active_session_id=?)") {
		t.Fatalf("cancel session replies plan = %q, want active session index search", plan)
	}
}

func explainUsageQuery(t *testing.T, db *statedb.DB, query string, args ...any) []string {
	t.Helper()

	rows, err := db.Reader().QueryContext(t.Context(), "EXPLAIN QUERY PLAN "+query, args...)
	if err != nil {
		t.Fatalf("EXPLAIN usage query: %v", err)
	}
	defer rows.Close()

	var plan []string

	for rows.Next() {
		var (
			id, parent, unused int
			detail             string
		)

		if err := rows.Scan(&id, &parent, &unused, &detail); err != nil {
			t.Fatalf("scan EXPLAIN: %v", err)
		}

		plan = append(plan, detail)
	}

	if err := rows.Err(); err != nil {
		t.Fatalf("read EXPLAIN: %v", err)
	}

	return plan
}

func TestRepositoryPreservesReplyFormatAcrossRestaging(t *testing.T) {
	db := newUsageTestDB(t)
	repository := NewRepository(db)

	for _, richText := range []bool{false, true} {
		t.Run(map[bool]string{false: "legacy", true: "richtext"}[richText], func(t *testing.T) {
			first := validStagedReplyForTest()

			first.CanonicalMessageID = "format:" + t.Name()
			first.RichText = richText
			first.ReplyText = "# 제목\n**원문**"

			staged, err := repository.StageReply(t.Context(), first)
			if err != nil || staged.RichText != richText {
				t.Fatalf("stage format = %#v, %v", staged, err)
			}

			conflict := first

			conflict.RichText = !richText
			conflict.ReplyText = "changed"
			conflict.ClientRequestID = "changed"

			winner, err := repository.StageReply(t.Context(), conflict)
			if err != nil || winner.RichText != richText || winner.ReplyText != first.ReplyText || winner.ClientRequestID != first.ClientRequestID {
				t.Fatalf("restage changed original wire payload: %#v, %v", winner, err)
			}

			loaded, found, err := NewRepository(db).LoadReply(t.Context(), first.CanonicalMessageID)
			if err != nil || !found || loaded.RichText != richText || loaded.ReplyText != first.ReplyText || loaded.ClientRequestID != first.ClientRequestID {
				t.Fatalf("reload changed original wire payload: %#v, %t, %v", loaded, found, err)
			}
		})
	}
}

func TestDeliveryFinalizationFailsClosedWithoutUsageReservationIntegration(t *testing.T) {
	db := newUsageTestDB(t)

	const messageID = "missing-usage-reservation"

	statedbtest.Exec(t, db, `
		INSERT INTO question_reply_outbox (
			canonical_message_id, user_id, room_id, thread_id, thread_scope,
			client_request_id, reply_text, storage_text, input_tokens, output_tokens,
			total_tokens, cached_input_tokens, reasoning_output_tokens, model, state, created_at
		) VALUES (?1, 'retention-user', 'retention-room', '', 0, ?2, 'exact reply',
			'exact storage', 1, 1, 2, 0, 0, 'retention-model', 'staged', 0)`,
		messageID, "request:"+messageID)

	repository := NewRepository(db)
	err := repository.MarkReplyDelivered(t.Context(), messageID)

	if err == nil || !strings.Contains(err.Error(), "reservation is missing") {
		t.Fatalf("MarkReplyDelivered() error = %v, want missing reservation", err)
	}

	loaded, found, err := repository.LoadReply(t.Context(), messageID)
	if err != nil || !found || loaded.Delivered {
		t.Fatalf("LoadReply() after failed delivery = %#v, found=%v error=%v, want staged rollback", loaded, found, err)
	}
}

func TestZeroUsageReplyDeliveryAndFinalizationWithoutLedgerIntegration(t *testing.T) {
	db := newUsageTestDB(t)
	repository := NewRepository(db)
	staged := StagedReply{
		CanonicalMessageID: "zero-usage-reply", UserID: "zero-user", RoomID: "zero-room",
		ClientRequestID: "zero-request", ReplyText: "zero usage exact reply", StorageText: "zero usage storage",
		SessionThreadID: "zero-thread",
	}

	result, err := repository.StageReply(t.Context(), staged)
	if err != nil {
		t.Fatalf("StageReply() error = %v", err)
	}

	if result.TotalTokens != 0 || result.InputTokens != 0 || result.OutputTokens != 0 {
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
