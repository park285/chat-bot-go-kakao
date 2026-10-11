package app

import (
	"context"
	"log/slog"
	"sync/atomic"
	"testing"
	"time"

	"github.com/quic-go/quic-go/http3"

	"github.com/kapu/chat-bot-go-kakao/internal/config"
)

type trackingBotCloser struct {
	closed atomic.Bool
}

func (c *trackingBotCloser) CloseContext(context.Context) error {
	c.closed.Store(true)

	return nil
}

func TestRunClosesWorkersAfterListenerFailure(t *testing.T) {
	t.Parallel()

	closer := &trackingBotCloser{}
	app := &App{
		cfg: &config.Config{
			HTTPTransports:        []string{""},
			HTTPShutdownTimeout:   100 * time.Millisecond,
			WorkerShutdownTimeout: 100 * time.Millisecond,
		},
		logger:    slog.New(slog.DiscardHandler),
		h3Server:  &http3.Server{Addr: "127.0.0.1:-1"},
		botCloser: closer,
	}

	if err := app.Run(t.Context()); err == nil {
		t.Fatal("Run() error = nil, want listener failure")
	}

	if !closer.closed.Load() {
		t.Fatal("worker closer was not called after listener failure")
	}
}

func TestRunEarlyFailureDrainsBeforeClosingDependencies(t *testing.T) {
	for _, transport := range []string{"", "h3"} {
		t.Run(transport, func(t *testing.T) {
			worker := &trackingBotCloser{}
			client := &trackingAppIrisClient{}
			app := &App{
				cfg:    &config.Config{HTTPTransports: []string{transport}, HTTPShutdownTimeout: time.Second, WorkerShutdownTimeout: time.Second},
				logger: slog.New(slog.DiscardHandler), botCloser: worker, irisClient: client,
			}

			if err := app.Run(t.Context()); err == nil {
				t.Fatal("expected early configuration failure")
			}

			if !worker.closed.Load() || !client.closed.Load() {
				t.Fatal("early failure did not close workers and dependencies")
			}
		})
	}
}
