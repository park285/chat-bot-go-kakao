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
	"github.com/park285/iris-client-go/webhook"
	"github.com/valkey-io/valkey-go"

	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/observability"
	"github.com/kapu/chat-bot-go-kakao/internal/runtimekit"
	"github.com/kapu/chat-bot-go-kakao/internal/webhookinbox"
)

func New(ctx context.Context, cfg *config.Config) (*App, error) {
	runtime, err := BuildRuntimeBootstrap(ctx, cfg)
	if err != nil {
		return nil, fmt.Errorf("build runtime bootstrap: %w", err)
	}

	logger, logCloser, metrics := runtime.Logger, runtime.LogCloser, runtime.Metrics
	traceShutdown, valkeyClient, writerGuard := runtime.TraceShutdown, runtime.ValkeyClient, runtime.WriterGuard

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

	inboxRuntime, webhookMessageHandler, err := buildWebhookInboxRuntime(ctx, bundle.metadataPool, botRuntime.Handler, cfg, logger, metrics)
	if err != nil {
		_ = botRuntime.Service.CloseContext(ctx)
		_ = botRuntime.IrisClient.Close()

		bundle.closeOnInitFailure(logger)
		CloseRuntimeOnInitError(ctx, runtime, logger)

		return nil, fmt.Errorf("build durable webhook inbox: %w", err)
	}

	wh, err := buildIrisWebhookHandler(ctx, logger, metrics, valkeyClient, cfg, webhookMessageHandler, nil)
	if err != nil {
		if inboxRuntime != nil {
			_ = inboxRuntime.CloseContext(context.Background())
		}

		_ = botRuntime.Service.CloseContext(ctx)
		_ = botRuntime.IrisClient.Close()

		bundle.closeOnInitFailure(logger)
		CloseRuntimeOnInitError(ctx, runtime, logger)

		return nil, fmt.Errorf("create iris webhook handler: %w", err)
	}

	bindWebhookDiagnostics(metrics, wh)

	app := newApp(cfg, logger, logCloser, traceShutdown, bundle.sessionStore, valkeyClient, writerGuard, wh, inboxRuntime, nil, botRuntime.Service, botRuntime.IrisClient, metrics, bundle.quotaDB, bundle.metadataPool)
	startGhostPruneLoopIfEnabled(ctx, app, cfg, bundle.sessionCatalog, bundle.metadataRepo, valkeyClient, logger, metrics)
	startMemoryPruneLoopIfEnabled(ctx, app, cfg, bundle.metadataPool, logger, metrics)
	app.startReadyCacheWarmer(ctx)

	return app, nil
}

func newApp(
	cfg *config.Config,
	logger *slog.Logger,
	logCloser io.Closer,
	traceShutdown func(context.Context) error,
	sessionStore appSessionManager,
	valkeyClient valkey.Client,
	writerGuard *runtimekit.ValkeyWriterGuard,
	wh *webhook.Handler,
	webhookInbox *webhookinbox.Runtime,
	webhookTaskPool interface{ StopAndWait() },
	botCloser interface{ Close() error },
	irisClient *iris.H2CClient,
	metrics *observability.Metrics,
	quotaDB *sql.DB,
	metadataPool *pgxpool.Pool,
) *App {
	app := &App{
		cfg:                   cfg,
		logger:                logger,
		logCloser:             logCloser,
		webhook:               wh,
		webhookInbox:          webhookInbox,
		webhookTaskPool:       webhookTaskPool,
		botCloser:             botCloser,
		metrics:               metrics,
		traceShutdown:         traceShutdown,
		startedAt:             time.Now().UTC(),
		sessionStore:          sessionStore,
		readyCache:            runtimekit.NewReadyStatusCache(cfg.ReadyCacheTTL),
		irisClient:            irisClient,
		irisDiagnosticsClient: irisClient,
		valkeyClient:          valkeyClient,
		writerGuard:           writerGuard,
		quotaDB:               quotaDB,
		metadataPool:          metadataPool,
	}
	bindWorkerDiagnostics(metrics, botCloser, sessionStore, webhookInbox)

	return app
}
