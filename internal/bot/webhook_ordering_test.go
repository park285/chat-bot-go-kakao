package bot

import (
	"testing"

	"github.com/park285/iris-client-go/webhook"
)

func TestExecutionPartitionConcurrencyMatrix(t *testing.T) {
	t.Parallel()

	partition := func(userID, text string) ExecutionPartition {
		t.Helper()

		resolved, ok := ResolveWebhookExecutionPartition(&webhook.Message{
			Msg:  text,
			Room: "room-1",
			JSON: &webhook.MessageJSON{UserID: userID},
		})
		if !ok {
			t.Fatalf("ResolveWebhookExecutionPartition(%q, %q) failed", userID, text)
		}

		return resolved
	}

	aStandard := partition("user-a", testAskHello)
	bStandard := partition("user-b", testAskHello)
	aDraw := partition("user-a", "!그림 고양이")
	aStandardAgain := partition("user-a", "!질문 다시")
	aDrawAgain := partition("user-a", "!그림 강아지")

	if aStandard.PaidWorkKey() == bStandard.PaidWorkKey() {
		t.Fatal("different users must have different standard partitions")
	}

	if aStandard.PaidWorkKey() == aDraw.PaidWorkKey() {
		t.Fatal("one user's standard and draw partitions must differ")
	}

	if aStandard.PaidWorkKey() != aStandardAgain.PaidWorkKey() {
		t.Fatal("one user's standard work must remain in one partition")
	}

	if aDraw.PaidWorkKey() != aDrawAgain.PaidWorkKey() {
		t.Fatal("one user's draw work must remain in one partition")
	}
}

func TestExecutionPartitionPersistedEncodingCompatibility(t *testing.T) {
	t.Parallel()

	standard, ok := ResolveExecutionPartition(" user-1 ", testRoomID, "thread", ExecutionLaneStandard)
	if !ok {
		t.Fatal("ResolveExecutionPartition(standard) failed")
	}

	draw, ok := ResolveExecutionPartition("user-1", testRoomID, "thread", ExecutionLaneDraw)
	if !ok {
		t.Fatal("ResolveExecutionPartition(draw) failed")
	}

	if got, want := standard.OrderingPartitionKey(), "user-1\x1fstandard"; got != want {
		t.Fatalf("standard persisted encoding = %q, want %q", got, want)
	}

	if got, want := draw.OrderingPartitionKey(), "user-1\x1fdraw"; got != want {
		t.Fatalf("draw persisted encoding = %q, want %q", got, want)
	}

	if standard.OrderingPartitionKey() != standard.PaidWorkKey() || draw.OrderingPartitionKey() != draw.PaidWorkKey() {
		t.Fatal("identified inbox and paid-work keys must come from the same canonical partition")
	}
}

func TestExecutionPartitionFallsBackToRoomThreadWithoutIdentity(t *testing.T) {
	t.Parallel()

	threadA := " thread-a "
	threadB := "thread-b"
	message := func(text string, threadID *string) *webhook.Message {
		return &webhook.Message{
			Msg:  text,
			Room: "room-1",
			JSON: &webhook.MessageJSON{ThreadID: threadID},
		}
	}

	standard, ok := ResolveWebhookExecutionPartition(message(testAskHello, &threadA))
	if !ok {
		t.Fatal("fallback standard partition was not resolved")
	}

	draw, ok := ResolveWebhookExecutionPartition(message("!그림 고양이", &threadA))
	if !ok {
		t.Fatal("fallback draw partition was not resolved")
	}

	otherThread, ok := ResolveWebhookExecutionPartition(message(testAskHello, &threadB))
	if !ok {
		t.Fatal("fallback partition for other thread was not resolved")
	}

	if !standard.IsFallback() || !draw.IsFallback() {
		t.Fatal("identity-less partitions must be marked as fallback")
	}

	if standard.OrderingPartitionKey() != "" || draw.OrderingPartitionKey() != "" {
		t.Fatal("identity-less work must persist a NULL ordering_partition")
	}

	if standard.PaidWorkKey() != draw.PaidWorkKey() {
		t.Fatal("identity-less standard and draw work must serialize at room/thread scope")
	}

	if got, want := standard.PaidWorkKey(), "room-thread\x1froom-1\x1fthread-a"; got != want {
		t.Fatalf("fallback key = %q, want normalized %q", got, want)
	}

	if standard.PaidWorkKey() == otherThread.PaidWorkKey() {
		t.Fatal("identity-less work in different threads must not share the fallback partition")
	}

	if got := WebhookOrderingPartitionKey(message(testAskHello, &threadA)); got != "" {
		t.Fatalf("WebhookOrderingPartitionKey() = %q, want identity-less fallback", got)
	}
}

func TestResolveExecutionPartitionRejectsUnknownLane(t *testing.T) {
	t.Parallel()

	if _, ok := ResolveExecutionPartition("user-1", testRoomID, "thread", ExecutionLane("unknown")); ok {
		t.Fatal("ResolveExecutionPartition() accepted an unknown lane")
	}
}
