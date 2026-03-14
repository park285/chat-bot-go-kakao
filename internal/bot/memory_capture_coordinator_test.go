package bot

import (
	"context"
	"testing"
	"time"
)

type recordingPublisher struct {
	inputs []MemoryCaptureRequest
}

func (r *recordingPublisher) Publish(_ context.Context, input MemoryCaptureRequest) error {
	r.inputs = append(r.inputs, input)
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
		nil,
	)

	coordinator.Enqueue(context.Background(), "room-1", "user-1", "thread-1", "prompt", "answer")

	if got := len(publisher.inputs); got != 1 {
		t.Fatalf("len(publisher.inputs) = %d, want 1", got)
	}
	if publisher.inputs[0].RoomID != "room-1" || publisher.inputs[0].UserID != "user-1" || publisher.inputs[0].ThreadID != "thread-1" {
		t.Fatalf("publisher.inputs[0] metadata = %#v", publisher.inputs[0])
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
		nil,
	)

	coordinator.Enqueue(context.Background(), "room-1", "user-1", "thread-1", "prompt", "answer")
}
