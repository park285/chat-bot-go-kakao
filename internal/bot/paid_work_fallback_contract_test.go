package bot

import (
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

func TestPaidWorkLimiterSerializesIdentityLessLanes(t *testing.T) {
	t.Parallel()

	standard, ok := types.ResolveExecutionPartition("", "room", "thread", types.ExecutionLaneStandard)
	if !ok {
		t.Fatal("ResolveExecutionPartition(standard fallback) failed")
	}

	draw, ok := types.ResolveExecutionPartition("", "room", "thread", types.ExecutionLaneDraw)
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

	first, ok := types.ResolveExecutionPartition("", "room", "thread-a", types.ExecutionLaneStandard)
	if !ok {
		t.Fatal("ResolveExecutionPartition(first fallback) failed")
	}

	second, ok := types.ResolveExecutionPartition("", "room", "thread-b", types.ExecutionLaneDraw)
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
