package types

import "testing"

var executionPartitionSink ExecutionPartition

func TestExecutionPartitionEncodingAndFallback(t *testing.T) {
	t.Parallel()

	standard, ok := ResolveExecutionPartition(" user-1 ", "room", "thread", ExecutionLaneStandard)
	if !ok {
		t.Fatal("ResolveExecutionPartition(standard) failed")
	}

	if got, want := standard.OrderingPartitionKey(), "user-1\x1fstandard"; got != want {
		t.Fatalf("identified ordering key = %q, want %q", got, want)
	}

	if standard.PaidWorkCoordinate().String() != standard.OrderingPartitionKey() {
		t.Fatal("identified durable and paid-work keys diverged")
	}

	if standard.Identity() != "user-1" || standard.Lane() != ExecutionLaneStandard || standard.IsFallback() {
		t.Fatalf("identified partition metadata = %#v", standard)
	}

	fallback, ok := ResolveExecutionPartition("", " room ", " thread ", ExecutionLaneDraw)
	if !ok {
		t.Fatal("ResolveExecutionPartition(fallback) failed")
	}

	if got, want := fallback.PaidWorkCoordinate().String(), "room-thread\x1froom\x1fthread"; got != want {
		t.Fatalf("fallback paid-work key = %q, want %q", got, want)
	}

	if fallback.OrderingPartitionKey() != fallback.PaidWorkCoordinate().String() || !fallback.IsFallback() || fallback.Identity() != "" {
		t.Fatalf("fallback partition metadata = %#v", fallback)
	}
}

func TestFallbackPaidWorkCoordinateIsLaneIndependent(t *testing.T) {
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
		t.Fatalf("fallback coordinates differ by lane: standard=%#v draw=%#v", standard.PaidWorkCoordinate(), draw.PaidWorkCoordinate())
	}

	if standard.PaidWorkCoordinate().String() != draw.PaidWorkCoordinate().String() {
		t.Fatalf("fallback diagnostic keys differ by lane: %q != %q", standard.PaidWorkCoordinate().String(), draw.PaidWorkCoordinate().String())
	}
}

func TestFallbackScopeCanonicalizesIncompleteRoomThread(t *testing.T) {
	t.Parallel()

	threadA, ok := ResolveExecutionPartition("", "", "thread-a", ExecutionLaneStandard)
	if !ok {
		t.Fatal("ResolveExecutionPartition(thread-a fallback) failed")
	}

	threadB, ok := ResolveExecutionPartition("", "", "thread-b", ExecutionLaneDraw)
	if !ok {
		t.Fatal("ResolveExecutionPartition(thread-b fallback) failed")
	}

	if threadA.PaidWorkCoordinate() != threadB.PaidWorkCoordinate() {
		t.Fatalf("empty-room fallback retained unusable thread identity: a=%#v b=%#v", threadA.PaidWorkCoordinate(), threadB.PaidWorkCoordinate())
	}

	if got, want := threadA.PaidWorkCoordinate().String(), "room-thread\x1f"; got != want {
		t.Fatalf("empty-room fallback key = %q, want %q", got, want)
	}
}

func TestExecutionPartitionRejectsUnknownLane(t *testing.T) {
	t.Parallel()

	if _, ok := ResolveExecutionPartition("user", "room", "thread", ExecutionLane("unknown")); ok {
		t.Fatal("ResolveExecutionPartition() accepted an unknown lane")
	}

	if (ExecutionPartition{}).Valid() {
		t.Fatal("zero execution partition is valid")
	}

	if (ExecutionPartitionKey{}).Valid() {
		t.Fatal("zero execution partition key is valid")
	}
}

func TestExecutionPartitionResolverAllocationBudget(t *testing.T) {
	identifiedAllocs := testing.AllocsPerRun(1000, func() {
		partition, ok := ResolveExecutionPartition("user-123", "room", "thread", ExecutionLaneStandard)
		if !ok {
			panic("identified partition resolution failed")
		}

		executionPartitionSink = partition
	})
	if identifiedAllocs != 0 {
		t.Fatalf("identified partition allocations = %.2f, want 0", identifiedAllocs)
	}

	fallbackAllocs := testing.AllocsPerRun(1000, func() {
		partition, ok := ResolveExecutionPartition("", "room", "thread", ExecutionLaneDraw)
		if !ok {
			panic("fallback partition resolution failed")
		}

		executionPartitionSink = partition
	})
	if fallbackAllocs != 0 {
		t.Fatalf("fallback partition allocations = %.2f, want 0", fallbackAllocs)
	}
}

func BenchmarkResolveExecutionPartition(b *testing.B) {
	b.ReportAllocs()

	for range b.N {
		partition, _ := ResolveExecutionPartition("user-123", "room", "thread", ExecutionLaneStandard)

		executionPartitionSink = partition
	}
}

func BenchmarkResolveFallbackExecutionPartition(b *testing.B) {
	b.ReportAllocs()

	for range b.N {
		partition, _ := ResolveExecutionPartition("", "room", "thread", ExecutionLaneDraw)

		executionPartitionSink = partition
	}
}
