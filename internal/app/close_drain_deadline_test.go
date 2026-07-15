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

type blockingCtxPool struct {
	block      chan struct{}
	ctxHonored bool
}

func (p *blockingCtxPool) StopAndWait() {
	<-p.block
}

func (p *blockingCtxPool) StopAndWaitContext(ctx context.Context) error {
	select {
	case <-p.block:
		return nil
	case <-ctx.Done():
		p.ctxHonored = true

		return fmt.Errorf("stop blocked: %w", ctx.Err())
	}
}

func TestCloseStepsBoundedByShutdownContext(t *testing.T) {
	t.Parallel()

	pool := &blockingCtxPool{block: make(chan struct{})}
	closer := &blockingCtxCloser{block: make(chan struct{})}

	app := &App{
		webhookTaskPool: pool,
		botCloser:       closer,
	}

	ctx, cancel := context.WithTimeout(t.Context(), 50*time.Millisecond)
	defer cancel()

	done := make(chan struct{})

	start := time.Now()

	go func() {
		for _, step := range app.closeSteps() {
			_ = step.Close(ctx)
		}

		close(done)
	}()

	select {
	case <-done:
		elapsed := time.Since(start)

		if elapsed > 1*time.Second {
			t.Fatalf("closeSteps drained after %v, want bounded by shutdown ctx (~50ms)", elapsed)
		}

		if !pool.ctxHonored {
			t.Fatal("webhookTaskPool drain did not honor shutdown ctx")
		}

		if !closer.ctxHonored {
			t.Fatal("botCloser drain did not honor shutdown ctx")
		}
	case <-time.After(2 * time.Second):
		t.Fatal("closeSteps did not return within 2s; drain unbounded by shutdown ctx")
	}
}
