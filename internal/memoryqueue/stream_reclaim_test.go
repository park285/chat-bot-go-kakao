package memoryqueue

import (
	"context"
	"testing"
	"time"
)

type successProcessor struct{}

func (successProcessor) Process(context.Context, CaptureTask) error { return nil }

func TestConsumerReclaimsPendingWithXAUTOCLAIM(t *testing.T) {
	t.Parallel()
	client, cleanup := newTestValkey(t)
	defer cleanup()

	publisher := NewPublisher(client, "stream")
	if err := publisher.Publish(context.Background(), CaptureTask{
		RoomID: "room-1", Prompt: "prompt", Answer: "answer", When: time.Now().UTC(),
	}); err != nil {
		t.Fatalf("Publish() error = %v", err)
	}

	seedConsumer := NewConsumer(client, successProcessor{}, ConsumerOptions{
		StreamKey: "stream", DLQKey: "stream:dlq", Group: "memory-service", Consumer: "worker-a", ClaimIdle: time.Millisecond,
	})
	if err := seedConsumer.ensureGroup(context.Background()); err != nil {
		t.Fatalf("ensureGroup() error = %v", err)
	}

	resp := client.Do(context.Background(), client.B().Xreadgroup().Group("memory-service", "worker-a").Count(1).Streams().Key("stream").Id(">").Build())
	if err := resp.Error(); err != nil {
		t.Fatalf("seed xreadgroup error = %v", err)
	}
	streams, err := resp.AsXRead()
	if err != nil {
		t.Fatalf("seed xreadgroup decode error = %v", err)
	}
	if len(streams["stream"]) != 1 {
		t.Fatalf("pending seed messages = %d, want 1", len(streams["stream"]))
	}

	time.Sleep(5 * time.Millisecond)

	reclaimingConsumer := NewConsumer(client, successProcessor{}, ConsumerOptions{
		StreamKey: "stream", DLQKey: "stream:dlq", Group: "memory-service", Consumer: "worker-b", ClaimIdle: time.Millisecond,
	})
	processed, err := reclaimingConsumer.reclaim(context.Background(), 10)
	if err != nil {
		t.Fatalf("reclaim() error = %v", err)
	}
	if processed != 1 {
		t.Fatalf("reclaim() processed = %d, want 1", processed)
	}

	processed, err = reclaimingConsumer.consume(context.Background(), "0", 10, 0)
	if err != nil {
		t.Fatalf("consume(0) after reclaim error = %v", err)
	}
	if processed != 0 {
		t.Fatalf("consume(0) after reclaim = %d, want 0", processed)
	}
}
