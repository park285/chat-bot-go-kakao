package memoryqueue

import (
	"context"
	"errors"
	"fmt"
	"sync/atomic"
	"testing"
	"time"

	"github.com/alicebob/miniredis/v2"
	"github.com/valkey-io/valkey-go"
)

type stubProcessor struct{ err error }

func (s stubProcessor) Process(context.Context, CaptureTask) error { return s.err }

type countingProcessor struct {
	err       error
	processed chan struct{}
	count     *int
}

func (p countingProcessor) Process(context.Context, CaptureTask) error {
	if p.count != nil {
		*p.count++
	}

	if p.processed != nil {
		select {
		case p.processed <- struct{}{}:
		default:
		}
	}

	return p.err
}

type blockingProcessor struct {
	started     chan struct{}
	release     <-chan struct{}
	inFlight    atomic.Int32
	maxInFlight atomic.Int32
}

func (p *blockingProcessor) Process(ctx context.Context, _ CaptureTask) error { //nolint:gocritic // 테스트 헬퍼 — 값 전달 의도적.
	current := p.inFlight.Add(1)
	defer p.inFlight.Add(-1)

	for {
		currentMax := p.maxInFlight.Load()
		if current <= currentMax || p.maxInFlight.CompareAndSwap(currentMax, current) {
			break
		}
	}

	select {
	case p.started <- struct{}{}:
	default:
	}

	select {
	case <-p.release:
		return nil
	case <-ctx.Done():
		return fmt.Errorf("wait for concurrent release: %w", ctx.Err())
	}
}

type testCleanup func()

func newTestValkey(t *testing.T) (valkey.Client, testCleanup) {
	t.Helper()

	server := miniredis.RunT(t)

	client, err := valkey.NewClient(valkey.ClientOption{InitAddress: []string{server.Addr()}, DisableCache: true})
	if err != nil {
		t.Fatalf("NewClient() error = %v", err)
	}

	return client, func() { client.Close(); server.Close() }
}

func requireConsumerGroup(t *testing.T, consumer *Consumer) {
	t.Helper()

	if err := consumer.ensureGroup(t.Context()); err != nil {
		t.Fatalf("ensureGroup() error = %v", err)
	}
}

func requireSingleConsume(t *testing.T, consumer *Consumer) {
	t.Helper()

	processed, err := consumer.consume(t.Context(), ">", 10, 0)
	if err != nil {
		t.Fatalf("consume() error = %v", err)
	}

	if processed != 1 {
		t.Fatalf("processed = %d, want 1", processed)
	}
}

func requireStreamEntries(t *testing.T, client valkey.Client, streamKey string, want int) []valkey.XRangeEntry {
	t.Helper()

	resp := client.Do(t.Context(), client.B().Xrange().Key(streamKey).Start("-").End("+").Count(10).Build())
	if respErr := resp.Error(); respErr != nil {
		t.Fatalf("Xrange(%s) error = %v", streamKey, respErr)
	}

	entries, err := resp.AsXRange()
	if err != nil {
		t.Fatalf("Xrange(%s) decode error = %v", streamKey, err)
	}

	if len(entries) != want {
		t.Fatalf("len(entries) = %d, want %d", len(entries), want)
	}

	return entries
}

func pendingCount(t *testing.T, client valkey.Client, streamKey, group string) int64 {
	t.Helper()

	resp := client.Do(t.Context(), client.B().Xpending().Key(streamKey).Group(group).Build())
	if pendingErr := resp.Error(); pendingErr != nil {
		t.Fatalf("Xpending() error = %v", pendingErr)
	}

	summary, err := resp.ToArray()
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

	return count
}

func requirePendingCountEventually(t *testing.T, client valkey.Client, streamKey, group string, want int64) {
	t.Helper()

	deadline := time.Now().Add(time.Second)
	for time.Now().Before(deadline) {
		if got := pendingCount(t, client, streamKey, group); got == want {
			return
		}

		time.Sleep(10 * time.Millisecond)
	}

	got := pendingCount(t, client, streamKey, group)
	t.Fatalf("pending count = %d, want %d", got, want)
}

func waitForProcessorStarts(t *testing.T, started <-chan struct{}, want int) {
	t.Helper()

	for range want {
		select {
		case <-started:
		case <-time.After(time.Second):
			t.Fatal("timed out waiting for concurrent task start")
		}
	}
}

type consumeResult struct {
	processed int
	err       error
}

func startConsume(t *testing.T, consumer *Consumer, resultCh chan<- consumeResult) {
	t.Helper()

	go func() {
		processed, err := consumer.consume(t.Context(), ">", 1, time.Second)
		resultCh <- consumeResult{processed: processed, err: err}
	}()
}

func requireConsumeResults(t *testing.T, resultCh <-chan consumeResult, want int) {
	t.Helper()

	for range want {
		result := <-resultCh
		if result.err != nil {
			t.Fatalf("consume() error = %v", result.err)
		}

		if result.processed != 1 {
			t.Fatalf("consume() processed = %d, want 1", result.processed)
		}
	}
}

func requireRequeuedTask(t *testing.T, entries []valkey.XRangeEntry) {
	t.Helper()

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
}

func requireSeedPendingEntry(t *testing.T, client valkey.Client) {
	t.Helper()

	resp := client.Do(t.Context(), client.B().Xreadgroup().Group("memory-service", "memory-service").Count(1).Streams().Key("stream").Id(">").Build())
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
}

func newMemoryServiceConsumer(client valkey.Client, processor Processor, block time.Duration) *Consumer {
	return NewConsumer(client, processor, ConsumerOptions{
		StreamKey: "stream",
		DLQKey:    "stream:dlq",
		Group:     "memory-service",
		Consumer:  "memory-service",
		Block:     block,
		ClaimIdle: time.Millisecond,
	})
}

func TestTaskFieldsPreservesAttempts(t *testing.T) {
	t.Parallel()

	task := CaptureTask{RoomID: "room-1", Prompt: "prompt", Answer: "answer", When: time.Date(2026, time.March, 13, 0, 0, 0, 0, time.UTC), Attempts: 3, LastError: "boom"}

	fields := taskFields(&task)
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

	got := ConsumerOptions{}
	withDefaultConsumerOptions(&got)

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

	got := ConsumerOptions{
		Group:      " memory-service ",
		Consumer:   " ",
		Block:      20 * time.Millisecond,
		MaxRetries: 2,
		ClaimIdle:  3 * time.Second,
	}
	withDefaultConsumerOptions(&got)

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

func TestConsumerRetryDelay(t *testing.T) {
	t.Parallel()

	tests := []struct {
		name              string
		consecutiveErrors int
		wantMin           time.Duration
		wantMax           time.Duration
	}{
		{
			name:              "zero errors uses base range",
			consecutiveErrors: 0,
			wantMin:           consumerRetryBaseDelay / 2,
			wantMax:           consumerRetryBaseDelay - time.Nanosecond,
		},
		{
			name:              "middle errors grow exponentially",
			consecutiveErrors: 5,
			wantMin:           8 * time.Second,
			wantMax:           16*time.Second - time.Nanosecond,
		},
		{
			name:              "large errors cap at max delay",
			consecutiveErrors: 20,
			wantMin:           consumerRetryMaxDelay / 2,
			wantMax:           consumerRetryMaxDelay - time.Nanosecond,
		},
	}

	for _, tt := range tests {
		t.Run(tt.name, func(t *testing.T) {
			t.Parallel()

			got := consumerRetryDelay(tt.consecutiveErrors)
			if got < tt.wantMin || got > tt.wantMax {
				t.Fatalf("consumerRetryDelay(%d) = %v, want within [%v, %v]", tt.consecutiveErrors, got, tt.wantMin, tt.wantMax)
			}
		})
	}
}

func TestNewConsumerAllowsOmittedOptions(t *testing.T) {
	t.Parallel()

	client, cleanup := newTestValkey(t)
	defer cleanup()

	consumer := NewConsumer(client, stubProcessor{})
	if consumer == nil {
		t.Fatal("NewConsumer() = nil, want consumer")
	}

	if consumer.block != time.Second {
		t.Fatalf("block = %v, want %v", consumer.block, time.Second)
	}

	if consumer.maxRetries != 5 {
		t.Fatalf("maxRetries = %d, want %d", consumer.maxRetries, 5)
	}
}

func TestConsumerMovesPoisonMessageToDLQAfterRetries(t *testing.T) {
	t.Parallel()

	client, cleanup := newTestValkey(t)
	defer cleanup()

	publisher := NewPublisher(client, "stream")
	if err := publisher.Publish(t.Context(), CaptureTask{RoomID: "room-1", Prompt: "prompt", Answer: "answer", When: time.Now().UTC()}); err != nil {
		t.Fatalf("Publish() error = %v", err)
	}

	consumer := NewConsumer(client, stubProcessor{err: errors.New("boom")}, ConsumerOptions{StreamKey: "stream", DLQKey: "stream:dlq", Group: "memory-service", Consumer: "memory-service", MaxRetries: 2, ClaimIdle: time.Millisecond})
	if err := consumer.ensureGroup(t.Context()); err != nil {
		t.Fatalf("ensureGroup() error = %v", err)
	}

	processed, err := consumer.consume(t.Context(), ">", 10, 0)
	if err != nil {
		t.Fatalf("consume() error = %v", err)
	}

	if processed != 1 {
		t.Fatalf("processed first consume = %d, want 1", processed)
	}

	deadline := time.Now().Add(200 * time.Millisecond)

	processed = 0

	for time.Now().Before(deadline) {
		processed, err = consumer.consume(t.Context(), ">", 10, 0)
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

	items, err := consumer.ListDLQ(t.Context(), 10)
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
	if err := NewPublisher(client, "stream").Publish(t.Context(), task); err != nil {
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
	requireConsumerGroup(t, consumer)
	requireSingleConsume(t, consumer)
	requireRequeuedTask(t, requireStreamEntries(t, client, "stream", 2))

	items, err := consumer.ListDLQ(t.Context(), 10)
	if err != nil {
		t.Fatalf("ListDLQ() error = %v", err)
	}

	if len(items) != 0 {
		t.Fatalf("len(items) = %d, want 0", len(items))
	}
}

func TestRequeueDLQAtomicPublishAndDelete(t *testing.T) {
	t.Parallel()

	client, cleanup := newTestValkey(t)
	defer cleanup()

	consumer := NewConsumer(client, stubProcessor{}, ConsumerOptions{
		StreamKey: "stream",
		DLQKey:    "stream:dlq",
		Group:     "memory-service",
		Consumer:  "memory-service",
	})

	dlqTask := CaptureTask{
		RoomID:    "room-1",
		UserID:    "user-1",
		Prompt:    "prompt",
		Answer:    "answer",
		When:      time.Now().UTC(),
		Attempts:  3,
		LastError: "boom",
		FailedAt:  time.Now().UTC(),
	}
	if err := NewPublisher(client, "stream:dlq").Publish(t.Context(), dlqTask); err != nil {
		t.Fatalf("Publish() dlq error = %v", err)
	}

	items, err := consumer.ListDLQ(t.Context(), 10)
	if err != nil {
		t.Fatalf("ListDLQ() before requeue error = %v", err)
	}

	if len(items) != 1 {
		t.Fatalf("len(items) before requeue = %d, want 1", len(items))
	}

	err = consumer.RequeueDLQ(t.Context(), items[0].ID)
	if err != nil {
		t.Fatalf("RequeueDLQ() error = %v", err)
	}

	items, err = consumer.ListDLQ(t.Context(), 10)
	if err != nil {
		t.Fatalf("ListDLQ() after requeue error = %v", err)
	}

	if len(items) != 0 {
		t.Fatalf("len(items) after requeue = %d, want 0", len(items))
	}

	entries := requireStreamEntries(t, client, "stream", 1)

	task, err := parseTask(entries[0].FieldValues)
	if err != nil {
		t.Fatalf("parseTask() error = %v", err)
	}

	if task.Attempts != 0 {
		t.Fatalf("task.Attempts = %d, want 0", task.Attempts)
	}
}

func TestPublisherPublishRejectsMissingTask(t *testing.T) {
	t.Parallel()

	client, cleanup := newTestValkey(t)
	defer cleanup()

	err := NewPublisher(client, "stream").Publish(t.Context())
	if err == nil {
		t.Fatal("Publish() error = nil, want error")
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
	if err := consumer.ensureGroup(t.Context()); err != nil {
		t.Fatalf("ensureGroup() error = %v", err)
	}

	if err := client.Do(t.Context(), client.B().Xadd().Key("stream").Id("*").FieldValue().FieldValue("roomId", "room-1").FieldValue("prompt", " ").Build()).Error(); err != nil {
		t.Fatalf("seed malformed task error = %v", err)
	}

	processed, err := consumer.consume(t.Context(), ">", 10, 0)
	if err != nil {
		t.Fatalf("consume() error = %v", err)
	}

	if processed != 1 {
		t.Fatalf("processed = %d, want 1", processed)
	}

	pendingResp := client.Do(t.Context(), client.B().Xpending().Key("stream").Group("memory-service").Build())
	if pendingErr := pendingResp.Error(); pendingErr != nil {
		t.Fatalf("Xpending() error = %v", pendingErr)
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
	if err := NewPublisher(client, "stream").Publish(t.Context(), task); err != nil {
		t.Fatalf("Publish() error = %v", err)
	}

	consumer := newMemoryServiceConsumer(client, stubProcessor{}, 50*time.Millisecond)
	requireConsumerGroup(t, consumer)
	requireSeedPendingEntry(t, client)

	runCtx, cancel := context.WithCancel(t.Context())
	defer cancel()

	processedCount := 0
	processor := countingProcessor{processed: make(chan struct{}, 1), count: &processedCount}
	runner := newMemoryServiceConsumer(client, processor, 50*time.Millisecond)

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

	err := <-errCh
	if !errors.Is(err, context.Canceled) {
		t.Fatalf("Run() error = %v, want %v", err, context.Canceled)
	}

	if processedCount != 1 {
		t.Fatalf("processed count = %d, want 1", processedCount)
	}
}

func TestConsumerGroupProcessesTasksConcurrentlyAcrossConsumers(t *testing.T) {
	t.Parallel()

	client, cleanup := newTestValkey(t)
	defer cleanup()

	consumerA := NewConsumer(client, stubProcessor{}, ConsumerOptions{
		StreamKey: "stream",
		DLQKey:    "stream:dlq",
		Group:     "memory-service",
		Consumer:  "worker-a",
		ClaimIdle: time.Second,
	})
	consumerB := NewConsumer(client, stubProcessor{}, ConsumerOptions{
		StreamKey: "stream",
		DLQKey:    "stream:dlq",
		Group:     "memory-service",
		Consumer:  "worker-b",
		ClaimIdle: time.Second,
	})

	requireConsumerGroup(t, consumerA)
	requireConsumerGroup(t, consumerB)

	for range 2 {
		task := CaptureTask{RoomID: "room-1", Prompt: "prompt", Answer: "answer", When: time.Now().UTC()}
		if err := NewPublisher(client, "stream").Publish(t.Context(), task); err != nil {
			t.Fatalf("Publish() error = %v", err)
		}
	}

	release := make(chan struct{})
	processor := &blockingProcessor{
		started: make(chan struct{}, 2),
		release: release,
	}

	consumerA.processor = processor
	consumerB.processor = processor

	resultCh := make(chan consumeResult, 2)
	startConsume(t, consumerA, resultCh)

	startConsume(t, consumerB, resultCh)

	waitForProcessorStarts(t, processor.started, 2)

	if processor.maxInFlight.Load() < 2 {
		t.Fatalf("max in-flight = %d, want at least 2", processor.maxInFlight.Load())
	}

	if got := pendingCount(t, client, "stream", "memory-service"); got != 2 {
		t.Fatalf("pending count while blocked = %d, want 2", got)
	}

	close(release)
	requirePendingCountEventually(t, client, "stream", "memory-service", 0)
	requireConsumeResults(t, resultCh, 2)
}

func TestConsumerConsumeReturnsZeroOnEmptyBlockedRead(t *testing.T) {
	t.Parallel()

	client, cleanup := newTestValkey(t)
	defer cleanup()

	consumer := NewConsumer(client, stubProcessor{}, ConsumerOptions{
		StreamKey: "stream",
		DLQKey:    "stream:dlq",
		Group:     "memory-service",
		Consumer:  "memory-service",
		Block:     10 * time.Millisecond,
		ClaimIdle: time.Millisecond,
	})
	if err := consumer.ensureGroup(t.Context()); err != nil {
		t.Fatalf("ensureGroup() error = %v", err)
	}

	processed, err := consumer.consume(t.Context(), ">", 1, 10*time.Millisecond)
	if err != nil {
		t.Fatalf("consume() error = %v", err)
	}

	if processed != 0 {
		t.Fatalf("processed = %d, want 0", processed)
	}
}

func TestPublisherWithMaxLenTrimsStream(t *testing.T) {
	t.Parallel()

	client, cleanup := newTestValkey(t)
	defer cleanup()

	// maxLen=5로 Publisher 생성 후 10개 발행 → 스트림 길이 ≤ 7 확인.
	publisher := NewPublisher(client, "stream", WithMaxLen(5))

	for range 10 {
		task := CaptureTask{RoomID: "room-1", Prompt: "prompt", Answer: "answer", When: time.Now().UTC()}
		if err := publisher.Publish(t.Context(), task); err != nil {
			t.Fatalf("Publish() error = %v", err)
		}
	}

	resp := client.Do(t.Context(), client.B().Xlen().Key("stream").Build())
	if err := resp.Error(); err != nil {
		t.Fatalf("XLEN error = %v", err)
	}

	length, err := resp.AsInt64()
	if err != nil {
		t.Fatalf("XLEN decode error = %v", err)
	}

	// 근사(~) 트리밍이므로 정확히 5가 아닐 수 있으나 7 이하를 보장.
	const maxAllowed = int64(7)
	if length > maxAllowed {
		t.Fatalf("stream length = %d, want <= %d (approximate MAXLEN 5)", length, maxAllowed)
	}
}
