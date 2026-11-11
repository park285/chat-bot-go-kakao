package app

import (
	"context"
	"errors"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/config"
)

func TestStopGhostPruneLoopBoundedByShutdownContext(t *testing.T) {
	t.Parallel()

	app := &App{
		ghostPrune: &backgroundLoop{name: "ghost_prune_loop", cancel: func() {}, done: make(chan struct{})},
	}

	ctx, cancel := context.WithTimeout(t.Context(), 50*time.Millisecond)
	defer cancel()

	done := make(chan error, 1)

	start := time.Now()

	go func() {
		done <- app.ghostPrune.stop(ctx)
	}()

	select {
	case err := <-done:
		if elapsed := time.Since(start); elapsed > 500*time.Millisecond {
			t.Fatalf("ghost prune stop returned after %v, want bounded by shutdown ctx (~50ms)", elapsed)
		}

		if !errors.Is(err, context.DeadlineExceeded) {
			t.Fatalf("ghost prune stop error = %v, want shutdown deadline", err)
		}
	case <-time.After(2 * time.Second):
		t.Fatal("ghost prune stop did not return within 2s; wait unbounded by shutdown ctx")
	}
}

func TestStopGhostPruneLoopReturnsWhenDoneClosesPromptly(t *testing.T) {
	t.Parallel()

	doneCh := make(chan struct{})
	close(doneCh)

	app := &App{
		ghostPrune: &backgroundLoop{name: "ghost_prune_loop", cancel: func() {}, done: doneCh},
	}

	ctx, cancel := context.WithTimeout(t.Context(), 2*time.Second)
	defer cancel()

	returned := make(chan error, 1)

	go func() {
		returned <- app.ghostPrune.stop(ctx)
	}()

	select {
	case err := <-returned:
		if err != nil {
			t.Fatalf("ghost prune stop error = %v, want nil for a finished loop", err)
		}
	case <-time.After(time.Second):
		t.Fatal("ghost prune stop did not return promptly when the loop already finished")
	}
}

func TestCloseRetainsSharedResourcesWhenLoopDoesNotStop(t *testing.T) {
	t.Parallel()

	loopDone := make(chan struct{})
	irisClient := &trackingAppIrisClient{}
	app := &App{
		cfg: &config.Config{
			HTTPShutdownTimeout:   20 * time.Millisecond,
			WorkerShutdownTimeout: 20 * time.Millisecond,
		},
		irisClient: irisClient,
		ghostPrune: &backgroundLoop{name: "ghost_prune_loop", cancel: func() {}, done: loopDone},
	}

	if err := app.Close(t.Context()); !errors.Is(err, context.DeadlineExceeded) {
		t.Fatalf("Close() error = %v, want loop stop deadline", err)
	}

	if irisClient.closed.Load() {
		t.Fatal("shared resources closed while the ghost prune loop was still running")
	}

	close(loopDone)

	if err := app.Close(t.Context()); err != nil {
		t.Fatalf("Close() retry error = %v", err)
	}

	if !irisClient.closed.Load() {
		t.Fatal("shared resources were not closed after the loop stopped")
	}
}
