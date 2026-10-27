package app

import (
	"context"
	"log/slog"
	"time"

	"github.com/park285/shared-go/v2/pkg/panicguard"

	"github.com/kapu/chat-bot-go-kakao/internal/platform/goroutinelog"
)

func (a *App) startReadyCacheWarmer(ctx context.Context) {
	if a == nil || a.readyCache == nil || a.cfg == nil || a.cfg.ReadyCacheTTL <= 0 {
		return
	}

	interval := readyCacheWarmInterval(a.cfg.ReadyCacheTTL)

	warmCtx, cancel := context.WithCancel(ctx)

	a.stopReadyWarm = cancel
	a.readyWarmDone = make(chan struct{})

	go func() {
		defer close(a.readyWarmDone)

		panicguard.Run(a.logger, goroutinelog.Contract, "ready_cache_warmer", func() {
			runReadyCacheWarmLoop(warmCtx, interval, a.warmReadyCacheOnce)
		})
	}()
}

func (a *App) stopReadyCacheWarmer(ctx context.Context) {
	if a.stopReadyWarm != nil {
		a.stopReadyWarm()
	}

	if a.readyWarmDone == nil {
		return
	}

	select {
	case <-a.readyWarmDone:
	case <-ctx.Done():
		if a.logger != nil {
			a.logger.Warn("ready_cache_warmer_stop_timeout", slog.Any("error", ctx.Err()))
		}
	}
}

// read-through인 cachedDependencyStatus와 달리 항상 재평가+Store해 만료 시각을 매 tick 갱신한다(외부 폴링 없이 캐시 warm 유지).
func (a *App) warmReadyCacheOnce(ctx context.Context) {
	checkCtx, cancel := context.WithTimeout(ctx, a.readyTimeout())
	defer cancel()

	status := a.dependencyStatus(checkCtx)
	a.readyCache.Store(time.Now().UTC(), status.Deps, status.Problems)
}

func runReadyCacheWarmLoop(ctx context.Context, interval time.Duration, warm func(context.Context)) {
	warm(ctx)

	ticker := time.NewTicker(interval)
	defer ticker.Stop()

	for {
		select {
		case <-ctx.Done():
			return
		case <-ticker.C:
			warm(ctx)
		}
	}
}

func readyCacheWarmInterval(ttl time.Duration) time.Duration {
	interval := ttl / 2
	if interval <= 0 {
		return ttl
	}

	return interval
}
