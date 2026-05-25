package app

import (
	"context"
	"database/sql"
	"fmt"
	"io"
	"log/slog"
	"time"

	"github.com/jackc/pgx/v5/pgxpool"
	iris "github.com/park285/iris-client-go/iris"
	"github.com/park285/shared-go/pkg/workerpool"
	"github.com/valkey-io/valkey-go"

	"github.com/kapu/chat-bot-go-kakao/internal/config"
	memoryhttp "github.com/kapu/chat-bot-go-kakao/internal/memory/http"
	"github.com/kapu/chat-bot-go-kakao/internal/observability"
)

func New(ctx context.Context, cfg *config.Config) (*App, error) {
	runtime, err := BuildRuntimeBootstrap(ctx, cfg)
	if err != nil {
		return nil, fmt.Errorf("build runtime bootstrap: %w", err)
	}

	logger, logCloser, metrics := runtime.Logger, runtime.LogCloser, runtime.Metrics
	traceShutdown, valkeyClient := runtime.TraceShutdown, runtime.ValkeyClient

	bundle, err := prepareBotInit(ctx, cfg, logger, valkeyClient)
	if err != nil {
		CloseRuntimeOnInitError(ctx, runtime, logger)

		return nil, fmt.Errorf("prepare bot init: %w", err)
	}

	botRuntime, err := buildBotRuntimeForApp(ctx, bundle.toBotBuildInput(cfg, logger, metrics, valkeyClient))
	if err != nil {
		bundle.closeOnInitFailure(logger)
		CloseRuntimeOnInitError(ctx, runtime, logger)

		return nil, fmt.Errorf("build bot service: %w", err)
	}

	webhookTaskPool := workerpool.NewQueued(workerpool.QueuedConfig{
		Workers:   cfg.WebhookWorkerCount,
		QueueSize: cfg.WebhookQueueSize,
	})

	wh, err := buildIrisWebhookHandler(ctx, logger, metrics, valkeyClient, cfg, botRuntime.Handler, webhookTaskPool)
	if err != nil {
		webhookTaskPool.StopAndWait()
		bundle.closeOnInitFailure(logger)
		CloseRuntimeOnInitError(ctx, runtime, logger)

		return nil, fmt.Errorf("create iris webhook handler: %w", err)
	}

	app := newApp(cfg, logger, logCloser, traceShutdown, bundle.sessionStore, valkeyClient, wh, webhookTaskPool, botRuntime.Service, botRuntime.IrisClient, botRuntime.MemoryClient, metrics, bundle.quotaDB, bundle.metadataPool)
	startGhostPruneLoopIfEnabled(ctx, app, cfg, bundle.sessionCatalog, bundle.metadataRepo, valkeyClient, logger)

	return app, nil
}

func newApp(
	cfg *config.Config,
	logger *slog.Logger,
	logCloser io.Closer,
	traceShutdown func(context.Context) error,
	sessionStore appSessionManager,
	valkeyClient valkey.Client,
	wh *iris.WebhookHandler,
	webhookTaskPool interface{ StopAndWait() },
	botCloser interface{ Close() error },
	irisClient *iris.H2CClient,
	memoryClient *memoryhttp.Client,
	metrics *observability.Metrics,
	quotaDB *sql.DB,
	metadataPool *pgxpool.Pool,
) *App {
	app := &App{
		cfg:             cfg,
		logger:          logger,
		logCloser:       logCloser,
		webhook:         wh,
		webhookTaskPool: webhookTaskPool,
		botCloser:       botCloser,
		metrics:         metrics,
		traceShutdown:   traceShutdown,
		startedAt:       time.Now().UTC(),
		sessionStore:    sessionStore,
		readyCache:      NewReadyStatusCache(cfg.ReadyCacheTTL),
		irisClient:      irisClient,
		memoryClient:    memoryClient,
		valkeyClient:    valkeyClient,
		quotaDB:         quotaDB,
		metadataPool:    metadataPool,
	}

	if cfg.HTTPTransportEnabled("h2c") {
		app.server = newBotHTTPServer(cfg, app.routes())
	}

	return app
}
