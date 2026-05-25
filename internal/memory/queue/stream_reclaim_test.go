package queue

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

	publisher := NewPublisher(client, testStreamKey)
	if err := publisher.Publish(t.Context(), CaptureTask{
		RoomID: testRoomID, Prompt: fieldPrompt, Answer: fieldAnswer, When: time.Now().UTC(),
	}); err != nil {
		t.Fatalf("Publish() error = %v", err)
	}

	seedConsumer := NewConsumer(client, successProcessor{}, ConsumerOptions{
		StreamKey: testStreamKey, DLQKey: testDLQKey, Group: testConsumerGroup, Consumer: "worker-a", ClaimIdle: time.Millisecond,
	})
	if err := seedConsumer.ensureGroup(t.Context()); err != nil {
		t.Fatalf("ensureGroup() error = %v", err)
	}

	resp := client.Do(t.Context(), client.B().Xreadgroup().Group(testConsumerGroup, "worker-a").Count(1).Streams().Key(testStreamKey).Id(">").Build())
	if err := resp.Error(); err != nil {
		t.Fatalf("seed xreadgroup error = %v", err)
	}

	streams, err := resp.AsXRead()
	if err != nil {
		t.Fatalf("seed xreadgroup decode error = %v", err)
	}

	if len(streams[testStreamKey]) != 1 {
		t.Fatalf("pending seed messages = %d, want 1", len(streams[testStreamKey]))
	}

	time.Sleep(5 * time.Millisecond)

	reclaimingConsumer := NewConsumer(client, successProcessor{}, ConsumerOptions{
		StreamKey: testStreamKey, DLQKey: testDLQKey, Group: testConsumerGroup, Consumer: "worker-b", ClaimIdle: time.Millisecond,
	})

	processed, err := reclaimingConsumer.reclaim(t.Context(), 10)
	if err != nil {
		t.Fatalf("reclaim() error = %v", err)
	}

	if processed != 1 {
		t.Fatalf("reclaim() processed = %d, want 1", processed)
	}

	processed, err = reclaimingConsumer.consume(t.Context(), "0", 10, 0)
	if err != nil {
		t.Fatalf("consume(0) after reclaim error = %v", err)
	}

	if processed != 0 {
		t.Fatalf("consume(0) after reclaim = %d, want 0", processed)
	}
}
