package bot

import (
	"testing"

	"github.com/park285/iris-client-go/v3/webhook"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

func TestExecutionPartitionConcurrencyMatrix(t *testing.T) {
	t.Parallel()

	partition := func(userID, text string) types.ExecutionPartition {
		t.Helper()

		resolved, ok := ResolveWebhookExecutionPartition(&webhook.Message{
			Msg:  text,
			Room: captureTestRoomID,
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
	aDrawAlias := partition("user-a", "!질문 이미지 생성 해질녘 바다")

	if aStandard.PaidWorkCoordinate().String() == bStandard.PaidWorkCoordinate().String() {
		t.Fatal("different users must have different standard partitions")
	}

	if aStandard.PaidWorkCoordinate().String() == aDraw.PaidWorkCoordinate().String() {
		t.Fatal("one user's standard and draw partitions must differ")
	}

	if aStandard.PaidWorkCoordinate().String() != aStandardAgain.PaidWorkCoordinate().String() {
		t.Fatal("one user's standard work must remain in one partition")
	}

	if aDraw.PaidWorkCoordinate().String() != aDrawAgain.PaidWorkCoordinate().String() {
		t.Fatal("one user's draw work must remain in one partition")
	}

	if aDraw.PaidWorkCoordinate().String() != aDrawAlias.PaidWorkCoordinate().String() {
		t.Fatal("question draw aliases must use the canonical draw partition")
	}
}

func TestExecutionPartitionCanonicalPersistedEncoding(t *testing.T) {
	t.Parallel()

	standard, ok := types.ResolveExecutionPartition(" user-1 ", testRoomID, "thread", types.ExecutionLaneStandard)
	if !ok {
		t.Fatal("ResolveExecutionPartition(standard) failed")
	}

	draw, ok := types.ResolveExecutionPartition("user-1", testRoomID, "thread", types.ExecutionLaneDraw)
	if !ok {
		t.Fatal("ResolveExecutionPartition(draw) failed")
	}

	if got, want := standard.OrderingPartitionKey(), "user-1\x1fstandard"; got != want {
		t.Fatalf("standard persisted encoding = %q, want %q", got, want)
	}

	if got, want := draw.OrderingPartitionKey(), "user-1\x1fdraw"; got != want {
		t.Fatalf("draw persisted encoding = %q, want %q", got, want)
	}

	if standard.OrderingPartitionKey() != standard.PaidWorkCoordinate().String() || draw.OrderingPartitionKey() != draw.PaidWorkCoordinate().String() {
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
			Room: captureTestRoomID,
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

	if standard.OrderingPartitionKey() != standard.PaidWorkCoordinate().String() || draw.OrderingPartitionKey() != draw.PaidWorkCoordinate().String() {
		t.Fatal("identity-less work must persist its canonical fallback partition")
	}

	if standard.PaidWorkCoordinate().String() != draw.PaidWorkCoordinate().String() {
		t.Fatal("identity-less standard and draw work must serialize at room/thread scope")
	}

	if got, want := standard.PaidWorkCoordinate().String(), "room-thread\x1froom-1\x1fthread-a"; got != want {
		t.Fatalf("fallback key = %q, want normalized %q", got, want)
	}

	if standard.PaidWorkCoordinate().String() == otherThread.PaidWorkCoordinate().String() {
		t.Fatal("identity-less work in different threads must not share the fallback partition")
	}

	if got, want := WebhookOrderingPartitionKey(message(testAskHello, &threadA)), standard.PaidWorkCoordinate().String(); got != want {
		t.Fatalf("WebhookOrderingPartitionKey() = %q, want %q", got, want)
	}
}

func TestResolveExecutionPartitionRejectsUnknownLane(t *testing.T) {
	t.Parallel()

	if _, ok := types.ResolveExecutionPartition("user-1", testRoomID, "thread", types.ExecutionLane("unknown")); ok {
		t.Fatal("ResolveExecutionPartition() accepted an unknown lane")
	}
}
