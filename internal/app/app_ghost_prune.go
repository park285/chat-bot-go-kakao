package app

import (
	"context"
	"log/slog"

	"github.com/park285/shared-go/v2/pkg/panicguard"
	"github.com/valkey-io/valkey-go"

	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/goroutinelog"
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
	valkeyClient valkey.Client,
	logger *slog.Logger,
	metrics *observability.Metrics,
) {
	if repo == nil || catalog == nil || cfg.Session.IndexPruneInterval <= 0 {
		return
	}

	pruneCtx, pruneCancel := context.WithCancel(ctx)

	app.stopGhostPrune = pruneCancel
	app.ghostPruneDone = make(chan struct{})

	loop := ghostprune.Loop{
		Catalog:      catalog,
		MetadataRepo: repo,
		ValkeyClient: valkeyClient,
		Metrics:      metrics,
		Logger:       logger,
		Interval:     cfg.Session.IndexPruneInterval,
	}

	go func() {
		defer close(app.ghostPruneDone)

		panicguard.Run(logger, goroutinelog.Contract, "ghost_prune_loop", func() {
			loop.Run(pruneCtx)
		})
	}()
}
