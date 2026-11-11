package app

import (
	"context"
	"fmt"
	"log/slog"

	"github.com/park285/shared-go/v2/pkg/panicguard"

	"github.com/kapu/chat-bot-go-kakao/internal/platform/goroutinelog"
)

// backgroundLoop은 app이 시작하고 Close가 취소한 뒤 join하는 goroutine 하나의 수명이다.
type backgroundLoop struct {
	name   string
	cancel context.CancelFunc
	done   chan struct{}
}

func startBackgroundLoop(ctx context.Context, logger *slog.Logger, name string, run func(context.Context)) *backgroundLoop {
	loopCtx, cancel := context.WithCancel(ctx)
	loop := &backgroundLoop{name: name, cancel: cancel, done: make(chan struct{})}

	go func() {
		defer close(loop.done)

		panicguard.Run(logger, goroutinelog.Contract, name, func() {
			run(loopCtx)
		})
	}()

	return loop
}

// stop은 loop를 취소하고 ctx 예산 안에서 종료를 기다린다. 이미 끝난 loop는 만료된 ctx에서도 nil을 반환한다.
func (l *backgroundLoop) stop(ctx context.Context) error {
	if l == nil {
		return nil
	}

	l.cancel()

	select {
	case <-l.done:
		return nil
	default:
	}

	select {
	case <-l.done:
		return nil
	case <-ctx.Done():
		return fmt.Errorf("stop %s: %w", l.name, ctx.Err())
	}
}
