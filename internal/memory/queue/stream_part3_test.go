package queue

import (
	"testing"
	"time"
)

func TestConsumerConsumeReturnsZeroOnEmptyBlockedRead(t *testing.T) {
	t.Parallel()

	client, cleanup := newTestValkey(t)
	defer cleanup()

	consumer := NewConsumer(client, stubProcessor{}, ConsumerOptions{
		StreamKey: testStreamKey,
		DLQKey:    testDLQKey,
		Group:     testConsumerGroup,
		Consumer:  testConsumerGroup,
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
	publisher := NewPublisher(client, testStreamKey, WithMaxLen(5))

	for range 10 {
		task := CaptureTask{RoomID: testRoomID, Prompt: fieldPrompt, Answer: fieldAnswer, When: time.Now().UTC()}
		if err := publisher.Publish(t.Context(), task); err != nil {
			t.Fatalf("Publish() error = %v", err)
		}
	}

	resp := client.Do(t.Context(), client.B().Xlen().Key(testStreamKey).Build())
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
