package bot

import (
	"context"
	"testing"
	"time"
)

const (
	captureTestRoomID   = "room-1"
	captureTestUserID   = "user-1"
	captureTestThreadID = "thread-1"
)

type recordingPublisher struct {
	inputs []MemoryCaptureRequest
}

func (r *recordingPublisher) Publish(_ context.Context, input *MemoryCaptureRequest) error {
	r.inputs = append(r.inputs, *input)
	return nil
}

func TestMemoryCaptureCoordinatorEnqueueFallsBackWithoutPool(t *testing.T) {
	t.Parallel()

	publisher := &recordingPublisher{}
	coordinator := NewMemoryCaptureCoordinator(
		publisher,
		50*time.Millisecond,
		nil,
		nil,
		nil,
		nil,
	)

	coordinator.Enqueue(t.Context(), captureTestRoomID, captureTestUserID, captureTestThreadID, "prompt", "answer", "raw-answer", "gpt-test")

	if got := len(publisher.inputs); got != 1 {
		t.Fatalf("len(publisher.inputs) = %d, want 1", got)
	}

	if publisher.inputs[0].RoomID != captureTestRoomID || publisher.inputs[0].UserID != captureTestUserID || publisher.inputs[0].ThreadID != captureTestThreadID {
		t.Fatalf("publisher.inputs[0] metadata = %#v", publisher.inputs[0])
	}

	if publisher.inputs[0].ModelAnswer != "raw-answer" || publisher.inputs[0].Model != "gpt-test" || publisher.inputs[0].CaptureID == "" {
		t.Fatalf("publisher.inputs[0] capture = %#v", publisher.inputs[0])
	}
}

func TestMemoryCaptureCoordinatorEnqueueNoopsWithoutPublisher(t *testing.T) {
	t.Parallel()

	coordinator := NewMemoryCaptureCoordinator(
		nil,
		50*time.Millisecond,
		nil,
		nil,
		nil,
		nil,
	)

	coordinator.Enqueue(t.Context(), captureTestRoomID, captureTestUserID, captureTestThreadID, "prompt", "answer", "raw-answer", "gpt-test")
}
