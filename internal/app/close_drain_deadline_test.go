package app

import (
	"context"
	"fmt"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/config"
)

type blockingCtxCloser struct {
	block      chan struct{}
	ctxHonored bool
}

func TestCloseRetainsWorkerDependenciesWhenWorkerDrainTimesOut(t *testing.T) {
	t.Parallel()

	worker := &blockingCtxCloser{block: make(chan struct{})}
	irisClient := &trackingAppIrisClient{}
	app := &App{
		cfg: &config.Config{
			HTTPServerConfig: config.HTTPServerConfig{HTTPShutdownTimeout: 20 * time.Millisecond},
			WorkerJobConfig:  config.WorkerJobConfig{WorkerShutdownTimeout: 20 * time.Millisecond},
		},
		botCloser:  worker,
		irisClient: irisClient,
	}

	err := app.Close(t.Context())
	if err == nil {
		t.Fatal("Close() error = nil, want worker drain timeout")
	}

	if irisClient.closed.Load() {
		t.Fatal("iris client closed while worker finalizers may still be running")
	}

	close(worker.block)

	if err := app.Close(t.Context()); err != nil {
		t.Fatalf("Close() retry error = %v", err)
	}

	if !irisClient.closed.Load() {
		t.Fatal("iris client was not closed after workers drained")
	}
}

func (c *blockingCtxCloser) Close() error {
	<-c.block

	return nil
}

func (c *blockingCtxCloser) CloseContext(ctx context.Context) error {
	select {
	case <-c.block:
		return nil
	case <-ctx.Done():
		c.ctxHonored = true

		return fmt.Errorf("close blocked: %w", ctx.Err())
	}
}
