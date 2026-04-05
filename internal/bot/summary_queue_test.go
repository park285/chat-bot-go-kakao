package bot

import (
	"sync"
	"sync/atomic"
	"testing"
)

func requireSummarySubmitted(t *testing.T, ok bool, message string) {
	t.Helper()

	if !ok {
		t.Fatal(message)
	}
}

func TestSummaryWorkerPoolTrySubmitExecutesTask(t *testing.T) {
	t.Parallel()

	pool := newSummaryPool(1, 1)
	defer pool.StopAndWait()

	done := make(chan struct{}, 1)

	requireSummarySubmitted(t, pool.TrySubmit(func() {
		done <- struct{}{}
	}), "TrySubmit() = false, want true")

	<-done
}

func TestSummaryWorkerPoolTrySubmitReturnsFalseWhenQueueFull(t *testing.T) {
	t.Parallel()

	pool := newSummaryPool(1, 1)
	started := make(chan struct{}, 1)
	release := make(chan struct{})

	requireSummarySubmitted(t, pool.TrySubmit(func() {
		started <- struct{}{}

		<-release
	}), "first TrySubmit() = false, want true")

	<-started

	requireSummarySubmitted(t, pool.TrySubmit(func() {}), "second TrySubmit() = false, want true")

	if ok := pool.TrySubmit(func() {}); ok {
		t.Fatal("third TrySubmit() = true, want false when queue is full")
	}

	close(release)
	pool.StopAndWait()
}

func TestSummaryWorkerPoolStopAndWaitDrainsQueuedTasks(t *testing.T) {
	t.Parallel()

	pool := newSummaryPool(1, 1)

	var completed atomic.Int32

	started := make(chan struct{}, 1)
	release := make(chan struct{})

	requireSummarySubmitted(t, pool.TrySubmit(func() {
		started <- struct{}{}

		<-release
		completed.Add(1)
	}), "first TrySubmit() = false, want true")

	<-started

	requireSummarySubmitted(t, pool.TrySubmit(func() {
		completed.Add(1)
	}), "second TrySubmit() = false, want true")

	close(release)
	pool.StopAndWait()

	if got := completed.Load(); got != 2 {
		t.Fatalf("completed tasks = %d, want 2", got)
	}
}

func TestSummaryWorkerPoolTrySubmitConcurrentSafe(t *testing.T) {
	t.Parallel()

	const totalTasks = 64

	pool := newSummaryPool(4, totalTasks)
	defer pool.StopAndWait()

	var submitted atomic.Int32
	var completed atomic.Int32

	var submitWG sync.WaitGroup
	for range totalTasks {
		submitWG.Add(1)

		go func() {
			defer submitWG.Done()

			if pool.TrySubmit(func() {
				completed.Add(1)
			}) {
				submitted.Add(1)
			}
		}()
	}

	submitWG.Wait()
	pool.StopAndWait()

	if got := submitted.Load(); got != totalTasks {
		t.Fatalf("submitted tasks = %d, want %d", got, totalTasks)
	}

	if got := completed.Load(); got != totalTasks {
		t.Fatalf("completed tasks = %d, want %d", got, totalTasks)
	}
}

func TestNoopSummaryQueueTrySubmitAlwaysReturnsFalse(t *testing.T) {
	t.Parallel()

	queue := noopSummaryQueue{}

	if ok := queue.TrySubmit(func() {}); ok {
		t.Fatal("TrySubmit() = true, want false")
	}

	queue.StopAndWait()
}
