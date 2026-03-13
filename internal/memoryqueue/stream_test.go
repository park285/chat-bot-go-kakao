package memoryqueue

import (
	"context"
	"errors"
	"testing"
	"time"

	"github.com/alicebob/miniredis/v2"
	"github.com/valkey-io/valkey-go"
)

type stubProcessor struct{ err error }

func (s stubProcessor) Process(context.Context, CaptureTask) error { return s.err }

func newTestValkey(t *testing.T) (valkey.Client, func()) {
	t.Helper()
	server := miniredis.RunT(t)
	client, err := valkey.NewClient(valkey.ClientOption{InitAddress: []string{server.Addr()}, DisableCache: true})
	if err != nil {
		t.Fatalf("NewClient() error = %v", err)
	}
	return client, func() { client.Close(); server.Close() }
}

func TestTaskFieldsPreservesAttempts(t *testing.T) {
	t.Parallel()
	task := CaptureTask{RoomID: "room-1", Prompt: "prompt", Answer: "answer", When: time.Date(2026, time.March, 13, 0, 0, 0, 0, time.UTC), Attempts: 3, LastError: "boom"}
	fields := taskFields(task)
	if got := fields["attempts"]; got != "3" {
		t.Fatalf("attempts field = %q, want %q", got, "3")
	}
	parsed, err := parseTask(fields)
	if err != nil {
		t.Fatalf("parseTask() error = %v", err)
	}
	if parsed.Attempts != 3 {
		t.Fatalf("parsed.Attempts = %d, want %d", parsed.Attempts, 3)
	}
}

func TestConsumerMovesPoisonMessageToDLQAfterRetries(t *testing.T) {
	t.Parallel()
	client, cleanup := newTestValkey(t)
	defer cleanup()
	publisher := NewPublisher(client, "stream")
	if err := publisher.Publish(context.Background(), CaptureTask{RoomID: "room-1", Prompt: "prompt", Answer: "answer", When: time.Now().UTC()}); err != nil {
		t.Fatalf("Publish() error = %v", err)
	}
	consumer := NewConsumer(client, stubProcessor{err: errors.New("boom")}, ConsumerOptions{StreamKey: "stream", DLQKey: "stream:dlq", Group: "memory-service", Consumer: "memory-service", MaxRetries: 2, ClaimIdle: time.Millisecond})
	if err := consumer.ensureGroup(context.Background()); err != nil {
		t.Fatalf("ensureGroup() error = %v", err)
	}
	processed, err := consumer.consume(context.Background(), ">", 10, 0)
	if err != nil {
		t.Fatalf("consume() error = %v", err)
	}
	if processed != 1 {
		t.Fatalf("processed first consume = %d, want 1", processed)
	}
	deadline := time.Now().Add(200 * time.Millisecond)
	processed = 0
	for time.Now().Before(deadline) {
		processed, err = consumer.consume(context.Background(), ">", 10, 0)
		if err != nil {
			t.Fatalf("second consume() error = %v", err)
		}
		if processed == 1 {
			break
		}
		time.Sleep(5 * time.Millisecond)
	}
	if processed != 1 {
		t.Fatalf("processed second consume = %d, want 1", processed)
	}
	items, err := consumer.ListDLQ(context.Background(), 10)
	if err != nil {
		t.Fatalf("ListDLQ() error = %v", err)
	}
	if len(items) != 1 {
		t.Fatalf("len(items) = %d, want 1", len(items))
	}
	if items[0].Task.Attempts != 2 {
		t.Fatalf("DLQ attempts = %d, want 2", items[0].Task.Attempts)
	}
}
