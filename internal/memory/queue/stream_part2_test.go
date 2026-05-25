package queue

import (
	"context"
	"errors"
	"testing"
	"time"
)

func TestNewConsumerAllowsOmittedOptions(t *testing.T) {
	t.Parallel()

	client, cleanup := newTestValkey(t)
	defer cleanup()

	consumer := NewConsumer(client, stubProcessor{})
	if consumer == nil {
		t.Fatal("NewConsumer() = nil, want consumer")

		return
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

	publisher := NewPublisher(client, testStreamKey)
	if err := publisher.Publish(t.Context(), CaptureTask{RoomID: testRoomID, Prompt: fieldPrompt, Answer: fieldAnswer, When: time.Now().UTC()}); err != nil {
		t.Fatalf("Publish() error = %v", err)
	}

	consumer := NewConsumer(client, stubProcessor{err: errors.New("boom")}, ConsumerOptions{StreamKey: testStreamKey, DLQKey: testDLQKey, Group: testConsumerGroup, Consumer: testConsumerGroup, MaxRetries: 2, ClaimIdle: time.Millisecond})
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

	task := CaptureTask{RoomID: testRoomID, Prompt: fieldPrompt, Answer: fieldAnswer, When: time.Now().UTC()}
	if err := NewPublisher(client, testStreamKey).Publish(t.Context(), task); err != nil {
		t.Fatalf("Publish() error = %v", err)
	}

	consumer := NewConsumer(client, stubProcessor{err: errors.New("boom")}, ConsumerOptions{
		StreamKey:  testStreamKey,
		DLQKey:     testDLQKey,
		Group:      testConsumerGroup,
		Consumer:   testConsumerGroup,
		MaxRetries: 3,
		ClaimIdle:  time.Millisecond,
	})
	requireConsumerGroup(t, consumer)
	requireSingleConsume(t, consumer)
	requireRequeuedTask(t, requireStreamEntries(t, client, testStreamKey, 2))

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
		StreamKey: testStreamKey,
		DLQKey:    testDLQKey,
		Group:     testConsumerGroup,
		Consumer:  testConsumerGroup,
	})

	dlqTask := CaptureTask{
		RoomID:    testRoomID,
		UserID:    "user-1",
		Prompt:    fieldPrompt,
		Answer:    fieldAnswer,
		When:      time.Now().UTC(),
		Attempts:  3,
		LastError: "boom",
		FailedAt:  time.Now().UTC(),
	}
	if err := NewPublisher(client, testDLQKey).Publish(t.Context(), dlqTask); err != nil {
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

	entries := requireStreamEntries(t, client, testStreamKey, 1)

	task, err := parseTask(entries[0].FieldValues)
	if err != nil {
		t.Fatalf("parseTask() error = %v", err)
	}

	if task.Attempts != 0 {
		t.Fatalf("task.Attempts = %d, want 0", task.Attempts)
	}
}

func TestConsumerHandleEntryAcksMalformedTask(t *testing.T) {
	t.Parallel()

	client, cleanup := newTestValkey(t)
	defer cleanup()

	consumer := NewConsumer(client, stubProcessor{}, ConsumerOptions{
		StreamKey: testStreamKey,
		Group:     testConsumerGroup,
		Consumer:  testConsumerGroup,
	})
	if err := consumer.ensureGroup(t.Context()); err != nil {
		t.Fatalf("ensureGroup() error = %v", err)
	}

	if err := client.Do(t.Context(), client.B().Xadd().Key(testStreamKey).Id("*").FieldValue().FieldValue("roomId", testRoomID).FieldValue(fieldPrompt, " ").Build()).Error(); err != nil {
		t.Fatalf("seed malformed task error = %v", err)
	}

	processed, err := consumer.consume(t.Context(), ">", 10, 0)
	if err != nil {
		t.Fatalf("consume() error = %v", err)
	}

	if processed != 1 {
		t.Fatalf("processed = %d, want 1", processed)
	}

	pendingResp := client.Do(t.Context(), client.B().Xpending().Key(testStreamKey).Group(testConsumerGroup).Build())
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

	task := CaptureTask{RoomID: testRoomID, Prompt: fieldPrompt, Answer: fieldAnswer, When: time.Now().UTC()}
	if err := NewPublisher(client, testStreamKey).Publish(t.Context(), task); err != nil {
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
		StreamKey: testStreamKey,
		DLQKey:    testDLQKey,
		Group:     testConsumerGroup,
		Consumer:  "worker-a",
		ClaimIdle: time.Second,
	})
	consumerB := NewConsumer(client, stubProcessor{}, ConsumerOptions{
		StreamKey: testStreamKey,
		DLQKey:    testDLQKey,
		Group:     testConsumerGroup,
		Consumer:  "worker-b",
		ClaimIdle: time.Second,
	})

	requireConsumerGroup(t, consumerA)
	requireConsumerGroup(t, consumerB)

	for range 2 {
		task := CaptureTask{RoomID: testRoomID, Prompt: fieldPrompt, Answer: fieldAnswer, When: time.Now().UTC()}
		if err := NewPublisher(client, testStreamKey).Publish(t.Context(), task); err != nil {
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

	if got := pendingCount(t, client, testStreamKey, testConsumerGroup); got != 2 {
		t.Fatalf("pending count while blocked = %d, want 2", got)
	}

	close(release)
	requirePendingCountEventually(t, client, testStreamKey, testConsumerGroup, 0)
	requireConsumeResults(t, resultCh, 2)
}
