package app

import (
	"context"
	"log/slog"

	"github.com/jackc/pgx/v5/pgxpool"

	"github.com/kapu/chat-bot-go-kakao/internal/agentmemory"
	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/observability"
	"github.com/kapu/chat-bot-go-kakao/internal/runtimekit"
)

func startMemoryPruneLoopIfEnabled(ctx context.Context, app *App, cfg *config.Config, metadataPool *pgxpool.Pool, logger *slog.Logger, metrics *observability.Metrics) {
	if metadataPool == nil || cfg.MemoryRetention <= 0 || cfg.MemoryPruneInterval <= 0 {
		return
	}

	pruneCtx, pruneCancel := context.WithCancel(ctx)

	app.stopMemoryPrune = pruneCancel
	app.memoryPruneDone = make(chan struct{})

	loop := agentmemory.PruneLoop{
		Store:     agentmemory.NewStore(metadataPool),
		Retention: cfg.MemoryRetention,
		Interval:  cfg.MemoryPruneInterval,
		BatchSize: cfg.MemoryPruneBatchSize,
		Metrics:   metrics,
		Logger:    logger,
	}

	go func() {
		defer close(app.memoryPruneDone)

		runtimekit.RecoverLogged(logger, "memory_prune_loop", func() {
			loop.Run(pruneCtx)
		})
	}()
}

func (a *App) stopMemoryPruneLoop(ctx context.Context) {
	if a.stopMemoryPrune != nil {
		a.stopMemoryPrune()
	}

	if a.memoryPruneDone == nil {
		return
	}

	select {
	case <-a.memoryPruneDone:
	case <-ctx.Done():
		if a.logger != nil {
			a.logger.Warn("memory_prune_stop_timeout", slog.Any("error", ctx.Err()))
		}
	}
}
