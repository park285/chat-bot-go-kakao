package bot

import (
	"context"
	"fmt"
	"sync/atomic"
	"testing"
)

func TestPaidWorkLimiterAllocationBudget(t *testing.T) {
	limiter := newPaidWorkLimiter(0, 0)
	partition, ok := ResolveExecutionPartition("allocation-user", "allocation-room", "allocation-thread", ExecutionLaneStandard)
	if !ok {
		t.Fatal("ResolveExecutionPartition() failed")
	}

	// Warm the shard map and slot pool before measuring steady-state admission.
	release, err := limiter.acquire(context.Background(), partition)
	if err != nil {
		t.Fatalf("warm acquire: %v", err)
	}
	release()

	allocations := testing.AllocsPerRun(1000, func() {
		release, acquireErr := limiter.acquire(context.Background(), partition)
		if acquireErr != nil {
			panic(acquireErr)
		}
		release()
	})
	if allocations > 2 {
		t.Fatalf("paid-work uncontended allocations = %.2f, want <= 2", allocations)
	}
	if slots := limiter.activeSlotCount(); slots != 0 {
		t.Fatalf("active slots after allocation test = %d, want 0", slots)
	}
}

func BenchmarkPaidWorkLimiterUncontended(b *testing.B) {
	limiter := newPaidWorkLimiter(0, 0)
	partition, ok := ResolveExecutionPartition("benchmark-user", "benchmark-room", "benchmark-thread", ExecutionLaneStandard)
	if !ok {
		b.Fatal("ResolveExecutionPartition() failed")
	}

	// Warm the shard map and sync.Pool so the benchmark measures steady-state
	// admission rather than one-time construction.
	release, err := limiter.acquire(context.Background(), partition)
	if err != nil {
		b.Fatalf("warm acquire: %v", err)
	}
	release()

	b.ReportAllocs()
	b.ResetTimer()

	for b.Loop() {
		release, acquireErr := limiter.acquire(context.Background(), partition)
		if acquireErr != nil {
			b.Fatalf("acquire: %v", acquireErr)
		}
		release()
	}

	b.StopTimer()
	if slots := limiter.activeSlotCount(); slots != 0 {
		b.Fatalf("active slots after benchmark = %d, want 0", slots)
	}
}

func BenchmarkPaidWorkLimiterParallelPartitions(b *testing.B) {
	limiter := newPaidWorkLimiter(0, 0)
	var workerID atomic.Uint64

	b.ReportAllocs()
	b.RunParallel(func(pb *testing.PB) {
		id := workerID.Add(1)
		partition, ok := ResolveExecutionPartition(
			fmt.Sprintf("benchmark-user-%d", id),
			"benchmark-room",
			"benchmark-thread",
			ExecutionLaneStandard,
		)
		if !ok {
			b.Fatal("ResolveExecutionPartition() failed")
		}

		for pb.Next() {
			release, err := limiter.acquire(context.Background(), partition)
			if err != nil {
				b.Errorf("acquire: %v", err)
				return
			}
			release()
		}
	})

	if slots := limiter.activeSlotCount(); slots != 0 {
		b.Fatalf("active slots after parallel benchmark = %d, want 0", slots)
	}
}
