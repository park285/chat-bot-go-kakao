package bot

import (
	"errors"
	"testing"

	"github.com/park285/iris-client-go/webhook"
)

func TestPaidWorkConsumesCanonicalWebhookPartitionFromContext(t *testing.T) {
	t.Parallel()

	message := &webhook.Message{
		Msg:  "!그림 고양이",
		Room: "raw-webhook-room",
		JSON: &webhook.MessageJSON{
			ChatID:    "normalized-chat-room",
			ChatLogID: "root-chat-log",
		},
	}

	canonical, ok := ResolveWebhookExecutionPartition(message)
	if !ok {
		t.Fatal("ResolveWebhookExecutionPartition() failed")
	}

	if !canonical.IsFallback() {
		t.Fatal("identity-less webhook partition must use fallback scope")
	}

	incoming := incomingMessageFromIris(message)
	meta := messageContextFromIncoming(&incoming)

	if meta.RoomID != "normalized-chat-room" || meta.ThreadID != "root-chat-log" {
		t.Fatalf("test setup did not exercise normalized message context: %#v", meta)
	}

	ctx := withExecutionPartition(t.Context(), canonical)

	resolved, err := resolvePaidWorkPartition(ctx, meta, ExecutionLaneDraw)
	if err != nil {
		t.Fatalf("resolvePaidWorkPartition() error = %v", err)
	}

	if resolved != canonical {
		t.Fatalf("resolved partition = %#v, want canonical webhook partition %#v", resolved, canonical)
	}

	independentlyDerived, err := paidWorkPartition(meta, ExecutionLaneDraw)
	if err != nil {
		t.Fatalf("paidWorkPartition() fallback error = %v", err)
	}

	if independentlyDerived.PaidWorkKey() == canonical.PaidWorkKey() {
		t.Fatal("test fixture did not distinguish webhook ordering scope from normalized handler context")
	}
}

func TestPaidWorkRejectsContextLaneMismatch(t *testing.T) {
	t.Parallel()

	partition, ok := ResolveExecutionPartition("user-a", testRoomID, "thread", ExecutionLaneDraw)
	if !ok {
		t.Fatal("ResolveExecutionPartition() failed")
	}

	ctx := withExecutionPartition(t.Context(), partition)
	_, err := resolvePaidWorkPartition(ctx, &messageContext{UserID: "user-a"}, ExecutionLaneStandard)

	if !errors.Is(err, ErrPaidWorkLaneMismatch) {
		t.Fatalf("resolvePaidWorkPartition() error = %v, want ErrPaidWorkLaneMismatch", err)
	}
}

func TestExecutionPartitionContextRejectsInvalidValue(t *testing.T) {
	t.Parallel()

	ctx := withExecutionPartition(t.Context(), ExecutionPartition{})
	if _, ok := executionPartitionFromContext(ctx); ok {
		t.Fatal("invalid execution partition was stored in context")
	}
}
