package app

import (
	"context"
	"time"
)

func (a *App) startReadyCacheWarmer(ctx context.Context) {
	if a == nil || a.cfg == nil {
		return
	}

	interval := readyCacheWarmInterval(a.cfg.ReadyCacheTTL)

	a.readyWarmer = startBackgroundLoop(ctx, a.logger, "ready_cache_warmer", func(warmCtx context.Context) {
		runReadyCacheWarmLoop(warmCtx, interval, a.warmReadyCacheOnce)
	})
}

func (a *App) warmReadyCacheOnce(ctx context.Context) {
	checkCtx, cancel := context.WithTimeout(ctx, a.cfg.ReadyTimeout)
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
