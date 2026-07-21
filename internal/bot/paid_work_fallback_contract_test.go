package bot

import "testing"

func TestPaidWorkLimiterSerializesIdentityLessLanes(t *testing.T) {
	t.Parallel()

	standard, ok := ResolveExecutionPartition("", "room", "thread", ExecutionLaneStandard)
	if !ok {
		t.Fatal("ResolveExecutionPartition(standard fallback) failed")
	}

	draw, ok := ResolveExecutionPartition("", "room", "thread", ExecutionLaneDraw)
	if !ok {
		t.Fatal("ResolveExecutionPartition(draw fallback) failed")
	}

	if standard.PaidWorkCoordinate() != draw.PaidWorkCoordinate() {
		t.Fatalf("fallback limiter coordinates differ: standard=%#v draw=%#v", standard.PaidWorkCoordinate(), draw.PaidWorkCoordinate())
	}

	assertPaidWorkPartitionSerializes(t, standard, draw)
}

func TestPaidWorkLimiterKeepsDifferentFallbackThreadsIndependent(t *testing.T) {
	t.Parallel()

	first, ok := ResolveExecutionPartition("", "room", "thread-a", ExecutionLaneStandard)
	if !ok {
		t.Fatal("ResolveExecutionPartition(first fallback) failed")
	}

	second, ok := ResolveExecutionPartition("", "room", "thread-b", ExecutionLaneDraw)
	if !ok {
		t.Fatal("ResolveExecutionPartition(second fallback) failed")
	}

	if first.PaidWorkCoordinate() == second.PaidWorkCoordinate() {
		t.Fatalf("different fallback threads share limiter coordinate: %#v", first.PaidWorkCoordinate())
	}

	limiter := newPaidWorkLimiter(0, 0)

	releaseFirst, err := limiter.acquire(t.Context(), first)
	if err != nil {
		t.Fatalf("acquire first fallback: %v", err)
	}
	defer releaseFirst()

	releaseSecond, err := limiter.acquire(t.Context(), second)
	if err != nil {
		t.Fatalf("acquire independent fallback while first active: %v", err)
	}

	releaseSecond()
}
