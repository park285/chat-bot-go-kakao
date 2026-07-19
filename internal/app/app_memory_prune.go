package app

import (
	"context"
	"log/slog"
	"sync"
	"time"

	"github.com/jackc/pgx/v5/pgxpool"

	"github.com/kapu/chat-bot-go-kakao/internal/agentmemory"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/mentioninbox"
	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/observability"
	"github.com/kapu/chat-bot-go-kakao/internal/runtimekit"
)

func startMemoryPruneLoopIfEnabled(ctx context.Context, app *App, cfg *config.Config, metadataPool *pgxpool.Pool, logger *slog.Logger, metrics *observability.Metrics) {
	if app == nil || cfg == nil || metadataPool == nil {
		return
	}

	captureRetention := captureRunRetention(cfg.AIUsageRetentionDays)
	agentMemoryEnabled := agentMemoryPruneEnabled(cfg)
	mentionPruneEnabled := cfg.MentionInboxRetention > 0 && cfg.MentionInboxPruneInterval > 0

	if !agentMemoryEnabled && !mentionPruneEnabled {
		return
	}

	pruneCtx, pruneCancel := context.WithCancel(ctx)

	app.stopMemoryPrune = pruneCancel
	app.memoryPruneDone = make(chan struct{})

	go func() {
		defer close(app.memoryPruneDone)

		var loops sync.WaitGroup

		if agentMemoryEnabled {
			loops.Go(func() {
				loop := agentmemory.PruneLoop{
					Store:               agentmemory.NewStore(metadataPool),
					Retention:           cfg.MemoryRetention,
					CaptureRunRetention: captureRetention,
					Interval:            cfg.MemoryPruneInterval,
					BatchSize:           cfg.MemoryPruneBatchSize,
					Metrics:             metrics,
					Logger:              logger,
				}
				runtimekit.RecoverLogged(logger, "memory_prune_loop", func() {
					loop.Run(pruneCtx)
				})
			})
		}

		if mentionPruneEnabled {
			loops.Go(func() {
				loop := mentioninbox.PruneLoop{
					Repository: mentioninbox.NewPostgresRepository(metadataPool, metrics),
					Retention:  cfg.MentionInboxRetention,
					Interval:   cfg.MentionInboxPruneInterval,
					BatchSize:  cfg.MentionInboxPruneBatchSize,
					Logger:     logger,
				}
				runtimekit.RecoverLogged(logger, "mention_inbox_prune_loop", func() {
					loop.Run(pruneCtx)
				})
			})
		}

		loops.Wait()
	}()
}

func agentMemoryPruneEnabled(cfg *config.Config) bool {
	if cfg == nil || cfg.MemoryPruneInterval <= 0 {
		return false
	}

	return cfg.MemoryRetention > 0 || captureRunRetention(cfg.AIUsageRetentionDays) > 0
}

func captureRunRetention(aiUsageRetentionDays int) time.Duration {
	if aiUsageRetentionDays < 1 {
		return 0
	}

	return time.Duration(aiUsageRetentionDays+1) * 24 * time.Hour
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
