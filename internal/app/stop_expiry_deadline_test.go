package app

import (
	"context"
	"errors"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/config"
)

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
		statePrune: &backgroundLoop{name: "state_expiry", cancel: func() {}, done: loopDone},
	}

	if err := app.Close(t.Context()); !errors.Is(err, context.DeadlineExceeded) {
		t.Fatalf("Close() error = %v, want loop stop deadline", err)
	}

	if irisClient.closed.Load() {
		t.Fatal("shared resources closed while expiry work was still running")
	}

	close(loopDone)

	if err := app.Close(t.Context()); err != nil {
		t.Fatalf("Close() retry error = %v", err)
	}

	if !irisClient.closed.Load() {
		t.Fatal("shared resources were not closed after the loop stopped")
	}
}
