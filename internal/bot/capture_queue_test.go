package bot

import (
	"sync/atomic"
	"testing"
)

func TestCaptureWorkerPoolTrySubmitReturnsFalseWhenQueueFull(t *testing.T) {
	t.Parallel()

	pool := newCaptureWorkerPool(1, 1)
	started := make(chan struct{}, 1)
	release := make(chan struct{})

	if ok := pool.TrySubmit(func() {
		started <- struct{}{}

		<-release
	}); !ok {
		t.Fatal("first TrySubmit() = false, want true")
	}

	<-started

	if ok := pool.TrySubmit(func() {}); !ok {
		t.Fatal("second TrySubmit() = false, want true")
	}

	if ok := pool.TrySubmit(func() {}); ok {
		t.Fatal("third TrySubmit() = true, want false when queue is full")
	}

	close(release)
	pool.StopAndWait()
}

func TestCaptureWorkerPoolStopAndWaitDrainsQueuedTasks(t *testing.T) {
	t.Parallel()

	pool := newCaptureWorkerPool(1, 1)

	var completed atomic.Int32

	started := make(chan struct{}, 1)
	release := make(chan struct{})

	if ok := pool.TrySubmit(func() {
		started <- struct{}{}

		<-release
		completed.Add(1)
	}); !ok {
		t.Fatal("first TrySubmit() = false, want true")
	}

	<-started

	if ok := pool.TrySubmit(func() {
		completed.Add(1)
	}); !ok {
		t.Fatal("second TrySubmit() = false, want true")
	}

	close(release)
	pool.StopAndWait()

	if got := completed.Load(); got != 2 {
		t.Fatalf("completed tasks = %d, want 2", got)
	}
}
