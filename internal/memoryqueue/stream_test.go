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

type recordingProcessor struct {
	processed chan struct{}
	tasks     []CaptureTask
}

func (p *recordingProcessor) Process(_ context.Context, task CaptureTask) error {
	p.tasks = append(p.tasks, task)
	if p.processed != nil {
		select {
		case p.processed <- struct{}{}:
		default:
		}
	}
	return nil
}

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

func TestWithDefaultConsumerOptions(t *testing.T) {
	t.Parallel()

	got := withDefaultConsumerOptions(ConsumerOptions{})

	if got.Block != time.Second {
		t.Fatalf("Block = %v, want %v", got.Block, time.Second)
	}
	if got.MaxRetries != 5 {
		t.Fatalf("MaxRetries = %d, want %d", got.MaxRetries, 5)
	}
	if got.ClaimIdle != time.Minute {
		t.Fatalf("ClaimIdle = %v, want %v", got.ClaimIdle, time.Minute)
	}
	if got.Consumer != "" {
		t.Fatalf("Consumer = %q, want empty string when Group is empty", got.Consumer)
	}
}

func TestWithDefaultConsumerOptionsFallsBackToGroup(t *testing.T) {
	t.Parallel()

	got := withDefaultConsumerOptions(ConsumerOptions{
		Group:      " memory-service ",
		Consumer:   " ",
		Block:      20 * time.Millisecond,
		MaxRetries: 2,
		ClaimIdle:  3 * time.Second,
	})

	if got.Consumer != " memory-service " {
		t.Fatalf("Consumer = %q, want group fallback", got.Consumer)
	}
	if got.Block != 20*time.Millisecond {
		t.Fatalf("Block = %v, want %v", got.Block, 20*time.Millisecond)
	}
	if got.MaxRetries != 2 {
		t.Fatalf("MaxRetries = %d, want %d", got.MaxRetries, 2)
	}
	if got.ClaimIdle != 3*time.Second {
		t.Fatalf("ClaimIdle = %v, want %v", got.ClaimIdle, 3*time.Second)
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

func TestConsumerRequeuesFailedMessageBeforeMaxRetries(t *testing.T) {
	t.Parallel()
	client, cleanup := newTestValkey(t)
	defer cleanup()

	task := CaptureTask{RoomID: "room-1", Prompt: "prompt", Answer: "answer", When: time.Now().UTC()}
	if err := NewPublisher(client, "stream").Publish(context.Background(), task); err != nil {
		t.Fatalf("Publish() error = %v", err)
	}

	consumer := NewConsumer(client, stubProcessor{err: errors.New("boom")}, ConsumerOptions{
		StreamKey:  "stream",
		DLQKey:     "stream:dlq",
		Group:      "memory-service",
		Consumer:   "memory-service",
		MaxRetries: 3,
		ClaimIdle:  time.Millisecond,
	})
	if err := consumer.ensureGroup(context.Background()); err != nil {
		t.Fatalf("ensureGroup() error = %v", err)
	}

	processed, err := consumer.consume(context.Background(), ">", 10, 0)
	if err != nil {
		t.Fatalf("consume() error = %v", err)
	}
	if processed != 1 {
		t.Fatalf("processed = %d, want 1", processed)
	}

	resp := client.Do(context.Background(), client.B().Xrange().Key("stream").Start("-").End("+").Count(10).Build())
	if err := resp.Error(); err != nil {
		t.Fatalf("Xrange(stream) error = %v", err)
	}
	entries, err := resp.AsXRange()
	if err != nil {
		t.Fatalf("Xrange(stream) decode error = %v", err)
	}
	if len(entries) != 2 {
		t.Fatalf("len(entries) = %d, want 2 (original + retried)", len(entries))
	}
	retried, err := parseTask(entries[1].FieldValues)
	if err != nil {
		t.Fatalf("parseTask(retried) error = %v", err)
	}
	if retried.Attempts != 1 {
		t.Fatalf("retried.Attempts = %d, want 1", retried.Attempts)
	}
	if retried.LastError != "boom" {
		t.Fatalf("retried.LastError = %q, want %q", retried.LastError, "boom")
	}
	if retried.FailedAt.IsZero() {
		t.Fatal("retried.FailedAt is zero, want failure timestamp")
	}

	items, err := consumer.ListDLQ(context.Background(), 10)
	if err != nil {
		t.Fatalf("ListDLQ() error = %v", err)
	}
	if len(items) != 0 {
		t.Fatalf("len(items) = %d, want 0", len(items))
	}
}

func TestConsumerHandleEntryAcksMalformedTask(t *testing.T) {
	t.Parallel()
	client, cleanup := newTestValkey(t)
	defer cleanup()

	consumer := NewConsumer(client, stubProcessor{}, ConsumerOptions{
		StreamKey: "stream",
		Group:     "memory-service",
		Consumer:  "memory-service",
	})
	if err := consumer.ensureGroup(context.Background()); err != nil {
		t.Fatalf("ensureGroup() error = %v", err)
	}

	if err := client.Do(context.Background(), client.B().Xadd().Key("stream").Id("*").FieldValue().FieldValue("roomId", "room-1").FieldValue("prompt", " ").Build()).Error(); err != nil {
		t.Fatalf("seed malformed task error = %v", err)
	}

	processed, err := consumer.consume(context.Background(), ">", 10, 0)
	if err != nil {
		t.Fatalf("consume() error = %v", err)
	}
	if processed != 1 {
		t.Fatalf("processed = %d, want 1", processed)
	}

	pendingResp := client.Do(context.Background(), client.B().Xpending().Key("stream").Group("memory-service").Build())
	if err := pendingResp.Error(); err != nil {
		t.Fatalf("Xpending() error = %v", err)
	}
	summary, err := pendingResp.ToArray()
	if err != nil {
		t.Fatalf("Xpending() decode error = %v", err)
	}
	if len(summary) == 0 {
		t.Fatal("Xpending() summary is empty")
	}
	count, err := summary[0].AsInt64()
	if err != nil {
		t.Fatalf("Xpending() count decode error = %v", err)
	}
	if count != 0 {
		t.Fatalf("pending count = %d, want 0", count)
	}
}

func TestConsumerRunDrainsPendingOnceBeforeBlocking(t *testing.T) {
	t.Parallel()

	client, cleanup := newTestValkey(t)
	defer cleanup()

	task := CaptureTask{RoomID: "room-1", Prompt: "prompt", Answer: "answer", When: time.Now().UTC()}
	if err := NewPublisher(client, "stream").Publish(context.Background(), task); err != nil {
		t.Fatalf("Publish() error = %v", err)
	}

	consumer := NewConsumer(client, stubProcessor{}, ConsumerOptions{
		StreamKey: "stream",
		DLQKey:    "stream:dlq",
		Group:     "memory-service",
		Consumer:  "memory-service",
		Block:     50 * time.Millisecond,
		ClaimIdle: time.Millisecond,
	})
	if err := consumer.ensureGroup(context.Background()); err != nil {
		t.Fatalf("ensureGroup() error = %v", err)
	}

	resp := client.Do(context.Background(), client.B().Xreadgroup().Group("memory-service", "memory-service").Count(1).Streams().Key("stream").Id(">").Build())
	if err := resp.Error(); err != nil {
		t.Fatalf("seed pending XREADGROUP error = %v", err)
	}
	streams, err := resp.AsXRead()
	if err != nil {
		t.Fatalf("seed pending decode error = %v", err)
	}
	if got := len(streams["stream"]); got != 1 {
		t.Fatalf("seed pending entries = %d, want 1", got)
	}

	runCtx, cancel := context.WithCancel(context.Background())
	defer cancel()
	processor := &recordingProcessor{processed: make(chan struct{}, 1)}
	runner := NewConsumer(client, processor, ConsumerOptions{
		StreamKey: "stream",
		DLQKey:    "stream:dlq",
		Group:     "memory-service",
		Consumer:  "memory-service",
		Block:     50 * time.Millisecond,
		ClaimIdle: time.Millisecond,
	})

	errCh := make(chan error, 1)
	go func() {
		errCh <- runner.Run(runCtx)
	}()

	select {
	case <-processor.processed:
	case <-time.After(time.Second):
		t.Fatal("timed out waiting for pending task to be processed")
	}
	cancel()

	err = <-errCh
	if !errors.Is(err, context.Canceled) {
		t.Fatalf("Run() error = %v, want %v", err, context.Canceled)
	}
	if got := len(processor.tasks); got != 1 {
		t.Fatalf("processed tasks = %d, want 1", got)
	}
	if got := processor.tasks[0].Prompt; got != task.Prompt {
		t.Fatalf("processed prompt = %q, want %q", got, task.Prompt)
	}
}
