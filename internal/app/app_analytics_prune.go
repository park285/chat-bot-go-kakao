package app

import (
	"context"
	"errors"
	"log/slog"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/platform/analytics"
)

func (a *App) startAnalyticsPruneLoop(ctx context.Context) {
	if a == nil || a.analytics == nil {
		return
	}

	a.analyticsPrune = startBackgroundLoop(ctx, a.logger, "analytics_prune_loop", func(pruneCtx context.Context) {
		runAnalyticsPruneLoop(pruneCtx, analytics.PruneInterval, a.analytics.Prune, a.logger)
	})
}

// 보존 정리는 기동 직후와 interval마다 실행하며, context 종료로 끝난 정리는 실패로 기록하지 않는다.
func runAnalyticsPruneLoop(ctx context.Context, interval time.Duration, prune func(context.Context) error, logger *slog.Logger) {
	ticker := time.NewTicker(interval)
	defer ticker.Stop()

	for {
		if err := prune(ctx); err != nil && !errors.Is(err, context.Canceled) && !errors.Is(err, context.DeadlineExceeded) {
			logger.Warn("admin_analytics_prune_failed", slog.Any("error", err))
		}

		select {
		case <-ctx.Done():
			return
		case <-ticker.C:
		}
	}
}
