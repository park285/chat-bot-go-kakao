package usage

import (
	"slices"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/storage/statedb"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/statedbtest"
)

func TestPruneRepliesBeforeDeletesOldestUnblockedRepliesAcrossStatesIntegration(t *testing.T) {
	db := newUsageTestDB(t)

	for _, reply := range []struct {
		messageID, state                   string
		createdAt, deliveredAt, terminalAt any
	}{
		{messageID: "active-busy-3", state: "staged", createdAt: 3},
		{messageID: "active-busy-4", state: "delivered", createdAt: 4, deliveredAt: 5},
		{messageID: "active-10", state: "staged", createdAt: 10},
		{messageID: "active-30", state: "delivered", createdAt: 30, deliveredAt: 31},
		{messageID: "active-retained-150", state: "delivered", createdAt: 150, deliveredAt: 151},
		{messageID: "terminal-busy-5", state: "finalized", createdAt: 1, deliveredAt: 2, terminalAt: 5},
		{messageID: "terminal-busy-6", state: "blocked", createdAt: 1, terminalAt: 6},
		{messageID: "terminal-10", state: "finalized", createdAt: 1, deliveredAt: 2, terminalAt: 10},
		{messageID: "terminal-40", state: "canceled", createdAt: 2, terminalAt: 40},
		{messageID: "terminal-retained-200", state: "finalized", createdAt: 1, deliveredAt: 2, terminalAt: 200},
	} {
		statedbtest.Exec(t, db, `INSERT INTO question_reply_outbox (canonical_message_id, user_id, room_id, thread_id, thread_scope,
			client_request_id, reply_text, storage_text, input_tokens, output_tokens, total_tokens, cached_input_tokens,
			reasoning_output_tokens, model, state, created_at, delivered_at, terminal_at)
			VALUES (?1, 'user-1', 'room-1', '', 0, 'request-' || ?1, 'reply', '', 0, 0, 0, 0, 0, '', ?2, ?3, ?4, ?5)`,
			reply.messageID, reply.state, reply.createdAt, reply.deliveredAt, reply.terminalAt)
	}

	for _, messageID := range []string{"active-busy-3", "active-busy-4", "terminal-busy-5", "terminal-busy-6"} {
		statedbtest.Exec(t, db, `INSERT INTO iris_webhook_inbox (scope, message_id, ordering_key, payload, available_at, created_at, updated_at)
			VALUES ('chatbotgo', ?1, 'room-1', '{"kind":"message"}', 0, 0, 0)`, messageID)
	}

	for _, want := range [][]string{{"active-10", "terminal-10"}, {"active-30", "terminal-40"}, {}} {
		before := remainingReplies(t, db)

		deleted, err := PruneRepliesBefore(t.Context(), db, time.UnixMilli(100), 2)
		if err != nil {
			t.Fatalf("PruneRepliesBefore: %v", err)
		}

		after := remainingReplies(t, db)
		gone := slices.DeleteFunc(before, func(messageID string) bool { return slices.Contains(after, messageID) })

		if deleted != int64(len(want)) || !slices.Equal(gone, want) {
			t.Fatalf("pruned %d rows %v, want %v", deleted, gone, want)
		}
	}

	want := []string{"active-busy-3", "active-busy-4", "active-retained-150", "terminal-busy-5", "terminal-busy-6", "terminal-retained-200"}
	if got := remainingReplies(t, db); !slices.Equal(got, want) {
		t.Fatalf("remaining replies = %v, want %v", got, want)
	}
}

func TestPruneRepliesBeforeSearchesRetentionIndexesWhenMostRepliesExpiredIntegration(t *testing.T) {
	db := newUsageTestDB(t)

	statedbtest.Exec(t, db, `INSERT INTO question_reply_outbox (canonical_message_id, user_id, room_id, thread_id, thread_scope,
		client_request_id, reply_text, storage_text, input_tokens, output_tokens, total_tokens, cached_input_tokens,
		reasoning_output_tokens, model, state, created_at, delivered_at, terminal_at)
		SELECT 'message-' || value, 'user-1', 'room-1', '', 0, 'request-' || value, 'reply', '', 0, 0, 0, 0, 0, '',
		       iif(value > 20_000, 'staged', 'finalized'), value, iif(value > 20_000, NULL, value), iif(value > 20_000, NULL, value)
		FROM generate_series(1, 20_500)`)
	statedbtest.Exec(t, db, "ANALYZE")

	plan := statedbtest.QueryPlan(t, db, pruneRepliesBeforeSQL, int64(30_000), 100)

	if !slices.Contains(plan, "SEARCH reply USING INDEX idx_question_reply_outbox_active_retention (created_at<?)") ||
		!slices.Contains(plan, "SEARCH reply USING INDEX idx_question_reply_outbox_terminal_retention (terminal_at<?)") {
		t.Fatalf("prune replies plan = %q, want retention index searches", plan)
	}
}

func remainingReplies(t *testing.T, db *statedb.DB) []string {
	t.Helper()

	rows, err := db.Reader().QueryContext(t.Context(), "SELECT canonical_message_id FROM question_reply_outbox ORDER BY canonical_message_id")
	if err != nil {
		t.Fatalf("list replies: %v", err)
	}
	defer rows.Close()

	var messageIDs []string

	for rows.Next() {
		var messageID string

		if err := rows.Scan(&messageID); err != nil {
			t.Fatalf("scan reply: %v", err)
		}

		messageIDs = append(messageIDs, messageID)
	}

	if err := rows.Err(); err != nil {
		t.Fatalf("read replies: %v", err)
	}

	return messageIDs
}
