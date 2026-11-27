package usage

import (
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/storage/webhookinbox"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/statedbtest"
)

func TestDeadResolutionBlocksReplyStagedByRepositoryIntegration(t *testing.T) {
	db := newUsageTestDB(t)
	repository := NewRepository(db)
	staged := StagedReply{
		CanonicalMessageID: "message:dead-resolution", UserID: "user-dead", RoomID: "room-dead",
		ClientRequestID: "request-dead", ReplyText: "retained answer", StorageText: "retained storage",
		TotalTokens: 9, Model: "model-dead",
	}

	if _, err := repository.StageReply(t.Context(), staged); err != nil {
		t.Fatalf("StageReply() error = %v", err)
	}

	now := time.Now().UnixMilli()
	statedbtest.Exec(t, db, `INSERT INTO iris_webhook_inbox (scope, id, message_id, ordering_key, payload, status, attempts,
		terminal_at, terminal_reason, available_at, created_at, updated_at)
		VALUES ('chatbotgo', 1, ?1, 'room-dead', '{}', 'manual_review', 6, ?2, 'permanent failure', ?2, ?2, ?2)`,
		staged.CanonicalMessageID, now)
	statedbtest.Exec(t, db, `INSERT INTO chatbot_webhook_inbox_metadata (inbox_id, last_error) VALUES (1, 'permanent failure')`)

	result, err := webhookinbox.ResolveDead(t.Context(), db, []int64{1}, "operator")
	if err != nil || result != (webhookinbox.DeadResolutionResult{TargetRows: 1, NewlyResolvedRows: 1, NewlyBlockedRows: 1}) {
		t.Fatalf("ResolveDead() = %+v, %v; want the repository-staged reply blocked", result, err)
	}

	loaded, found, err := repository.LoadReply(t.Context(), staged.CanonicalMessageID)
	if err != nil || !found || !loaded.Blocked || loaded.Delivered ||
		loaded.ReplyText != staged.ReplyText || loaded.StorageText != staged.StorageText {
		t.Fatalf("LoadReply() after resolution = %#v, found=%v, err=%v; want blocked with preserved contents", loaded, found, err)
	}
}
