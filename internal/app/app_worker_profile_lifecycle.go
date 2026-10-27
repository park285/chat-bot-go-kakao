package app

import (
	"context"
	"fmt"

	"github.com/park285/shared-go/v2/pkg/panicguard"
	"github.com/park285/shared-go/v2/pkg/workercontract"

	"github.com/kapu/chat-bot-go-kakao/internal/platform/goroutinelog"
)

func (a *App) startWorkerProfileChecker(ctx context.Context, checker *workercontract.ProfileFileChecker) {
	checkerCtx, cancel := context.WithCancel(ctx)

	a.stopWorkerProfile = cancel
	a.workerProfileDone = make(chan struct{})

	go func() {
		defer close(a.workerProfileDone)

		panicguard.Run(a.logger, goroutinelog.Contract, "worker_profile_checker", func() {
			checker.Run(checkerCtx)
		})
	}()
}

func (a *App) stopWorkerProfileChecker(ctx context.Context) error {
	if a.stopWorkerProfile != nil {
		a.stopWorkerProfile()
	}

	if a.workerProfileDone == nil {
		return nil
	}

	select {
	case <-a.workerProfileDone:
		return nil
	case <-ctx.Done():
		return fmt.Errorf("stop worker profile checker: %w", ctx.Err())
	}
}
