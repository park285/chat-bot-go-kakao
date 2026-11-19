package bot

import (
	"context"
	"errors"
	"fmt"
	"testing"
	"testing/synctest"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

func TestPaidWorkAdmissionCanceledWaiterDoesNotLeakCapacity(t *testing.T) {
	t.Parallel()

	synctest.Test(t, func(t *testing.T) {
		limiter := newPaidWorkLimiter(1, time.Second)
		partition := mustPaidWorkPartition(t, &types.MessageContext{RoomID: testRoomID, UserID: captureTestUserID}, types.ExecutionLaneStandard)

		releaseFirst, err := limiter.acquire(t.Context(), partition)
		if err != nil {
			t.Fatalf("first acquire: %v", err)
		}

		waitCtx, cancel := context.WithCancel(t.Context())
		waitResult := make(chan error, 1)

		go func() {
			_, acquireErr := limiter.acquire(waitCtx, partition)
			waitResult <- acquireErr
		}()

		waitForPaidWorkWaiters(t, limiter, partition, 1)
		cancel()

		if waitErr := <-waitResult; !errors.Is(waitErr, context.Canceled) {
			t.Fatalf("canceled waiter error = %v, want context.Canceled", waitErr)
		}

		releaseFirst()

		releaseNext, err := limiter.acquire(t.Context(), partition)
		if err != nil {
			t.Fatalf("acquire after canceled waiter: %v", err)
		}

		releaseNext()

		if slots := limiter.activeSlotCount(); slots != 0 {
			t.Fatalf("active slots after canceled waiter cleanup = %d, want 0", slots)
		}
	})
}

func TestPaidWorkZeroWaitFailsImmediatelyWithoutWaiterLeak(t *testing.T) {
	t.Parallel()

	limiter := newPaidWorkLimiter(1, 0)
	partition := mustPaidWorkPartition(t, &types.MessageContext{RoomID: testRoomID, UserID: captureTestUserID}, types.ExecutionLaneStandard)

	release, err := limiter.acquire(t.Context(), partition)
	if err != nil {
		t.Fatalf("first acquire: %v", err)
	}
	defer release()

	started := time.Now()

	if _, err := limiter.acquire(t.Context(), partition); !errors.Is(err, ErrPaidWorkWaitTimeout) {
		t.Fatalf("second acquire error = %v, want ErrPaidWorkWaitTimeout", err)
	}

	if elapsed := time.Since(started); elapsed > 100*time.Millisecond {
		t.Fatalf("zero-wait acquire took %v, want immediate rejection", elapsed)
	}

	if waiters := limiter.waiterCount(partition.PaidWorkCoordinate()); waiters != 0 {
		t.Fatalf("zero-wait waiter count = %d, want 0", waiters)
	}
}

func TestPaidWorkLimiterReclaimsIdleSlots(t *testing.T) {
	t.Parallel()

	limiter := newPaidWorkLimiter(0, 0)

	for index := range 1000 {
		partition := mustPaidWorkPartition(t, &types.MessageContext{
			RoomID: testRoomID,
			UserID: fmt.Sprintf("user-%d", index),
		}, types.ExecutionLaneStandard)

		release, err := limiter.acquire(t.Context(), partition)
		if err != nil {
			t.Fatalf("acquire user %d: %v", index, err)
		}

		release()
	}

	if slots := limiter.activeSlotCount(); slots != 0 {
		t.Fatalf("active slots after sequential release = %d, want 0", slots)
	}
}

func (l *paidWorkLimiter) waiterCount(partitionKey types.ExecutionPartitionKey) int {
	shard := l.shardFor(partitionKey)
	shard.mu.Lock()
	defer shard.mu.Unlock()

	if slot := shard.slots[partitionKey]; slot != nil {
		return slot.waiters
	}

	return 0
}

func (l *paidWorkLimiter) activeSlotCount() int {
	total := 0

	for index := range l.shards {
		shard := &l.shards[index]
		shard.mu.Lock()

		total += len(shard.slots)
		shard.mu.Unlock()
	}

	return total
}
