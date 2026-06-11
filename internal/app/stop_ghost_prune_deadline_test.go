package app

import (
	"context"
	"testing"
	"time"
)

func TestStopGhostPruneLoopBoundedByShutdownContext(t *testing.T) {
	t.Parallel()

	app := &App{
		stopGhostPrune: func() {},
		ghostPruneDone: make(chan struct{}),
	}

	ctx, cancel := context.WithTimeout(t.Context(), 50*time.Millisecond)
	defer cancel()

	done := make(chan struct{})

	start := time.Now()

	go func() {
		app.stopGhostPruneLoop(ctx)

		close(done)
	}()

	select {
	case <-done:
		if elapsed := time.Since(start); elapsed > 500*time.Millisecond {
			t.Fatalf("stopGhostPruneLoop returned after %v, want bounded by shutdown ctx (~50ms)", elapsed)
		}
	case <-time.After(2 * time.Second):
		t.Fatal("stopGhostPruneLoop did not return within 2s; wait unbounded by shutdown ctx")
	}
}

func TestStopGhostPruneLoopReturnsWhenDoneClosesPromptly(t *testing.T) {
	t.Parallel()

	doneCh := make(chan struct{})
	close(doneCh)

	app := &App{
		stopGhostPrune: func() {},
		ghostPruneDone: doneCh,
	}

	ctx, cancel := context.WithTimeout(t.Context(), 2*time.Second)
	defer cancel()

	returned := make(chan struct{})

	go func() {
		app.stopGhostPruneLoop(ctx)

		close(returned)
	}()

	select {
	case <-returned:
	case <-time.After(time.Second):
		t.Fatal("stopGhostPruneLoop did not return promptly when ghostPruneDone already closed")
	}
}
