package bot

import (
	"errors"
	"testing"

	"github.com/park285/iris-client-go/v2/webhook"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

func TestPaidWorkConsumesCanonicalWebhookPartitionFromMessageValue(t *testing.T) {
	t.Parallel()

	message := &webhook.Message{
		Msg:  "!그림 고양이",
		Room: "raw-webhook-room",
		JSON: &webhook.MessageJSON{
			ChatID:    "normalized-chat-room",
			ChatLogID: "root-chat-log",
		},
	}

	incoming := incomingMessageFromIris(message)
	canonical := incoming.ExecutionPartition

	if !canonical.Valid() || !canonical.IsFallback() {
		t.Fatalf("incoming canonical partition = %#v, want valid fallback", canonical)
	}

	meta := messageContextFromIncoming(&incoming)
	if meta.RoomID != "normalized-chat-room" || meta.ThreadID != "root-chat-log" {
		t.Fatalf("test setup did not exercise normalized message context: %#v", meta)
	}

	resolved, err := paidWorkPartition(meta, types.ExecutionLaneDraw)
	if err != nil {
		t.Fatalf("paidWorkPartition() error = %v", err)
	}

	if resolved != canonical {
		t.Fatalf("resolved partition = %#v, want canonical webhook partition %#v", resolved, canonical)
	}

	independentMeta := *meta

	independentMeta.ExecutionPartition = types.ExecutionPartition{}

	independentlyDerived, err := paidWorkPartition(&independentMeta, types.ExecutionLaneDraw)
	if err != nil {
		t.Fatalf("paidWorkPartition() fallback error = %v", err)
	}

	if independentlyDerived.PaidWorkCoordinate().String() == canonical.PaidWorkCoordinate().String() {
		t.Fatal("test fixture did not distinguish webhook ordering scope from normalized handler context")
	}
}

func TestPaidWorkRejectsPropagatedLaneMismatch(t *testing.T) {
	t.Parallel()

	partition, ok := types.ResolveExecutionPartition("user-a", "room", "thread", types.ExecutionLaneDraw)
	if !ok {
		t.Fatal("ResolveExecutionPartition() failed")
	}

	_, err := paidWorkPartition(&types.MessageContext{
		UserID:             "user-a",
		ExecutionPartition: partition,
	}, types.ExecutionLaneStandard)
	if !errors.Is(err, ErrPaidWorkLaneMismatch) {
		t.Fatalf("paidWorkPartition() error = %v, want ErrPaidWorkLaneMismatch", err)
	}
}

func TestPaidWorkDerivesPartitionForNonWebhookCallers(t *testing.T) {
	t.Parallel()

	partition, err := paidWorkPartition(&types.MessageContext{
		RoomID:   "room",
		ThreadID: "thread",
		UserID:   " user-a ",
	}, types.ExecutionLaneStandard)
	if err != nil {
		t.Fatalf("paidWorkPartition() error = %v", err)
	}

	if got, want := partition.PaidWorkCoordinate().String(), "user-a\x1fstandard"; got != want {
		t.Fatalf("derived key = %q, want %q", got, want)
	}
}
