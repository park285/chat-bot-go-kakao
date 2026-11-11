package app

import (
	"context"
	"log/slog"

	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/observability"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
	"github.com/kapu/chat-bot-go-kakao/internal/session/ghostprune"
)

func startGhostPruneLoopIfEnabled(
	ctx context.Context,
	app *App,
	cfg *config.Config,
	catalog *session.ValkeySessionCatalog,
	repo *session.PGMetadataRepo,
	logger *slog.Logger,
	metrics *observability.Metrics,
) {
	if repo == nil || catalog == nil || cfg.Session.IndexPruneInterval <= 0 {
		return
	}

	loop := &ghostprune.Loop{
		Catalog:      catalog,
		MetadataRepo: repo,
		Metrics:      metrics,
		Logger:       logger,
		Interval:     cfg.Session.IndexPruneInterval,
	}

	app.ghostPrune = startBackgroundLoop(ctx, logger, "ghost_prune_loop", loop.Run)
}
