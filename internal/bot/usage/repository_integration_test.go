package usage

import (
	"strings"
	"testing"
	"time"

	"github.com/jackc/pgx/v5/pgxpool"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/artifact"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
	"github.com/kapu/chat-bot-go-kakao/internal/storage/dbmigrate"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/dbtest"
)

func newUsageTestPool(t *testing.T) *pgxpool.Pool {
	t.Helper()

	pool := dbtest.NewTempDB(t, dbtest.RequireDSN(t), t.Name())

	if err := dbmigrate.Apply(t.Context(), pool); err != nil {
		t.Fatalf("Apply() error = %v", err)
	}

	return pool
}

func TestRepositoryIdempotencyKSTAndBoundedPruneIntegration(t *testing.T) {
	pool := newUsageTestPool(t)
	repository := NewRepository(pool)

	repository.now = func() time.Time { return time.Date(2026, time.July, 18, 15, 0, 0, 0, time.UTC) }

	stageDeliveredUsage(t, repository, "message:1", 12)

	for _, tokens := range []int64{0, -1} {
		if _, insertErr := pool.Exec(t.Context(), `
			INSERT INTO ai_usage_ledger (canonical_message_id, user_id, used_date, token_count)
			VALUES ($1, 'user-1', DATE '2026-07-19', $2)`, "invalid:"+time.Now().String(), tokens); insertErr == nil {
			t.Fatalf("database accepted token_count %d, want strict-positive constraint failure", tokens)
		}
	}

	// 같은 canonical message의 재시도는 첫 staged payload와 예약 토큰을 유지한다.
	stageDeliveredUsage(t, repository, "message:1", 99)

	daily, err := repository.Get(t.Context(), "user-1")
	if err != nil {
		t.Fatalf("Get() error = %v", err)
	}

	if daily.Tokens != 12 || daily.UsedDate.Day() != 19 {
		t.Fatalf("DailyUsage = %#v, want 12 tokens on KST July 19", daily)
	}

	if _, insertErr := pool.Exec(t.Context(), `
		INSERT INTO ai_usage_ledger (canonical_message_id, user_id, used_date, token_count)
		VALUES ('old:1', 'user-1', DATE '2026-07-01', 1),
		       ('old:2', 'user-1', DATE '2026-07-02', 1)`); insertErr != nil {
		t.Fatalf("insert old usage: %v", insertErr)
	}

	deleted, err := repository.PruneBefore(t.Context(), time.Date(2026, time.July, 10, 0, 0, 0, 0, time.UTC), 1)
	if err != nil {
		t.Fatalf("PruneBefore() error = %v", err)
	}

	if deleted != 1 {
		t.Fatalf("PruneBefore() deleted = %d, want bounded 1", deleted)
	}

	daily, err = repository.Get(t.Context(), "user-1")
	if err != nil || daily.Tokens != 12 {
		t.Fatalf("current daily usage after prune = %#v, %v", daily, err)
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
	pool := newUsageTestPool(t)

	repository := NewRepository(pool)
	repository.now = func() time.Time { return time.Date(2026, time.July, 18, 15, 0, 0, 0, time.UTC) }
	if _, err := pool.Exec(t.Context(), `
		INSERT INTO session_metadata (session_id, room_id, user_id, thread_id, seq)
		VALUES ('session-original', 'room-1', 'user-1', 'session-thread-original', 1)
	`); err != nil {
		t.Fatalf("insert managed session metadata: %v", err)
	}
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
		staged.Artifact == nil || string(staged.Artifact.Content) != "exact artifact" || !staged.Persisted {
		t.Fatalf("staged reply = %#v, want exact first payload", staged)
	}
	assertDurableThreadBinding(t, pool, first)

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
	if _, err := pool.Exec(t.Context(), `UPDATE question_reply_outbox SET terminal_at = now() - interval '60 days' WHERE canonical_message_id = $1`, blocked.CanonicalMessageID); err != nil {
		t.Fatalf("age blocked fixture: %v", err)
	}
	if _, err := repository.PruneBefore(t.Context(), time.Now().Add(-30*24*time.Hour), 10); err != nil {
		t.Fatalf("PruneBefore() blocked outbox error = %v", err)
	}
	if _, found, err := repository.LoadReply(t.Context(), blocked.CanonicalMessageID); err != nil || found {
		t.Fatalf("blocked LoadReply() after retention found=%v error=%v", found, err)
	}
	assertDurableThreadBinding(t, pool, first)
}

//nolint:gocyclo,wsl_v5 // notice의 stage부터 retention까지 단일 DB lifecycle로 검증한다.
func TestRepositoryPreservesFirstNoticeKindAndPayloadIntegration(t *testing.T) {
	pool := newUsageTestPool(t)
	repository := NewRepository(pool)
	first := StagedReply{
		CanonicalMessageID: "message:notice-first", UserID: "notice-user", RoomID: "notice-room",
		ThreadID: "notice-thread", ThreadScope: 2, ClientRequestID: "notice-request",
		Kind: StagedReplyNotice, ReplyText: "durable preparation notice",
	}

	staged, err := repository.StageReply(t.Context(), first)
	if err != nil {
		t.Fatalf("StageReply(notice) error = %v", err)
	}
	if !staged.Persisted || staged.Kind != StagedReplyNotice || staged.ReplyText != first.ReplyText || staged.ClientRequestID != first.ClientRequestID {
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
	if rows := retentionRowCount(t, pool, "ai_usage_ledger"); rows != 0 {
		t.Fatalf("AI usage rows after notice delivery = %d, want 0", rows)
	}
	if _, err := pool.Exec(t.Context(), `UPDATE question_reply_outbox SET terminal_at = now() - interval '60 days' WHERE canonical_message_id = $1`, first.CanonicalMessageID); err != nil {
		t.Fatalf("age finalized notice: %v", err)
	}
	if _, err := repository.PruneBefore(t.Context(), time.Now().Add(-30*24*time.Hour), 10); err != nil {
		t.Fatalf("PruneBefore() finalized notice error = %v", err)
	}
	if _, found, err := repository.LoadReply(t.Context(), first.CanonicalMessageID); err != nil || found {
		t.Fatalf("LoadReply() after notice retention found=%v error=%v", found, err)
	}
}

func assertDurableThreadBinding(t *testing.T, pool *pgxpool.Pool, staged StagedReply) {
	t.Helper()

	var boundSessionID, bindingKind string

	if err := pool.QueryRow(t.Context(), `
		SELECT session_id, binding_kind
		FROM session_thread_bindings
		WHERE room_id = $1 AND user_id = $2 AND thread_id = $3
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
	pool := newUsageTestPool(t)

	if _, err := pool.Exec(t.Context(), `
		INSERT INTO session_metadata (session_id, room_id, user_id, seq)
		VALUES ('session-first', 'room-conflict', 'user-conflict', 1),
		       ('session-second', 'room-conflict', 'user-conflict', 2)
	`); err != nil {
		t.Fatalf("insert managed sessions: %v", err)
	}

	if _, err := pool.Exec(t.Context(), `SELECT bind_session_thread($1, $2, $3, $4)`,
		"room-conflict", "user-conflict", "thread-conflict", "session-first"); err != nil {
		t.Fatalf("seed immutable binding: %v", err)
	}

	staged := StagedReply{
		CanonicalMessageID: "message:binding-conflict", UserID: "user-conflict", RoomID: "room-conflict",
		ThreadID: "thread-conflict", ThreadScope: 2, ClientRequestID: "request-binding-conflict",
		ActiveSessionID: "session-second", ReplyText: "must roll back", TotalTokens: 11,
	}
	if _, err := NewRepository(pool).StageReply(t.Context(), staged); !session.IsThreadBindingPermanentError(err) {
		t.Fatalf("StageReply(conflict) error = %v, want permanent binding failure", err)
	}

	for table, keyColumn := range map[string]string{
		"question_reply_outbox": "canonical_message_id",
		"ai_usage_ledger":       "canonical_message_id",
	} {
		var count int

		query := "SELECT count(*) FROM " + table + " WHERE " + keyColumn + " = $1"

		if err := pool.QueryRow(t.Context(), query, staged.CanonicalMessageID).Scan(&count); err != nil {
			t.Fatalf("count %s rollback rows: %v", table, err)
		}

		if count != 0 {
			t.Fatalf("%s rows after binding conflict = %d, want 0", table, count)
		}
	}
}

func TestPruneBeforeReportsFullOutboxBatchIntegration(t *testing.T) {
	pool := newUsageTestPool(t)

	if _, err := pool.Exec(t.Context(), `
		INSERT INTO question_reply_outbox (
			canonical_message_id, user_id, room_id, thread_id, thread_scope,
			client_request_id, reply_text, storage_text, input_tokens,
			output_tokens, total_tokens, cached_input_tokens,
			reasoning_output_tokens, model, state, created_at, delivered_at, terminal_at
		) VALUES
			('message:outbox-old-1', 'user-1', 'room-1', '', 0,
			 'request-1', '[finalized]', '', 1, 1, 2, 0, 0, '', 'finalized', now() - interval '60 days', now() - interval '60 days', now() - interval '60 days'),
			('message:outbox-old-2', 'user-1', 'room-1', '', 0,
			 'request-2', '[finalized]', '', 1, 1, 2, 0, 0, '', 'finalized', now() - interval '60 days', now() - interval '60 days', now() - interval '60 days')
	`); err != nil {
		t.Fatalf("insert old outbox rows: %v", err)
	}

	deleted, err := NewRepository(pool).PruneBefore(t.Context(), time.Now().Add(-30*24*time.Hour), 1)
	if err != nil {
		t.Fatalf("PruneBefore() error = %v", err)
	}

	if deleted != 1 {
		t.Fatalf("PruneBefore() deleted = %d, want full outbox batch signal 1", deleted)
	}

	var remaining int

	if err := pool.QueryRow(t.Context(), `SELECT count(*) FROM question_reply_outbox`).Scan(&remaining); err != nil {
		t.Fatalf("count remaining outbox rows: %v", err)
	}

	if remaining != 1 {
		t.Fatalf("remaining outbox rows = %d, want 1", remaining)
	}
}

//nolint:wsl_v5 // EXPLAIN 결과를 한 test에서 수집·검증한다.
func TestDailyUsageQueryCanUseCoveringIndexIntegration(t *testing.T) {
	pool := newUsageTestPool(t)

	// SET enable_seqscan은 session-scoped라 EXPLAIN과 같은 연결에서 실행해야 한다.
	conn, err := pool.Acquire(t.Context())
	if err != nil {
		t.Fatalf("acquire EXPLAIN connection: %v", err)
	}
	defer conn.Release()
	if _, execErr := conn.Exec(t.Context(), "SET enable_seqscan = off"); execErr != nil {
		t.Fatalf("disable seqscan: %v", execErr)
	}
	rows, err := conn.Query(t.Context(), "EXPLAIN "+queryGet, "user-1", time.Date(2026, time.July, 18, 0, 0, 0, 0, time.UTC))
	if err != nil {
		t.Fatalf("EXPLAIN daily usage: %v", err)
	}
	defer rows.Close()
	var plan strings.Builder
	for rows.Next() {
		var line string
		if err := rows.Scan(&line); err != nil {
			t.Fatalf("scan EXPLAIN: %v", err)
		}
		plan.WriteString(line)
	}
	if err := rows.Err(); err != nil {
		t.Fatalf("read EXPLAIN: %v", err)
	}
	if !strings.Contains(plan.String(), "idx_ai_usage_ledger_user_date") {
		t.Fatalf("daily usage plan = %q, want covering index", plan.String())
	}
}

func TestRepositoryPreservesReplyFormatAcrossRestaging(t *testing.T) {
	pool := newUsageTestPool(t)
	repository := NewRepository(pool)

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

			loaded, found, err := NewRepository(pool).LoadReply(t.Context(), first.CanonicalMessageID)
			if err != nil || !found || loaded.RichText != richText || loaded.ReplyText != first.ReplyText || loaded.ClientRequestID != first.ClientRequestID {
				t.Fatalf("reload changed original wire payload: %#v, %t, %v", loaded, found, err)
			}
		})
	}
}
