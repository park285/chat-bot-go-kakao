package app

import (
	"context"
	"fmt"
	"io"
	"log/slog"
	"time"

	"github.com/jackc/pgx/v5/pgxpool"
	iris "github.com/park285/iris-client-go/v2/iris"
	"github.com/park285/iris-client-go/v2/webhook"
	"github.com/valkey-io/valkey-go"

	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/observability"
	"github.com/kapu/chat-bot-go-kakao/internal/runtimekit"
	"github.com/kapu/chat-bot-go-kakao/internal/storage/webhookinbox"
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
		runtimekit.CloseRuntimeOnInitError(ctx, runtime, logger)

		return nil, fmt.Errorf("prepare bot init: %w", err)
	}

	botRuntime, err := buildBotRuntimeForApp(ctx, bundle.toBotBuildInput(cfg, logger, metrics, valkeyClient))
	if err != nil {
		bundle.closeOnInitFailure()
		runtimekit.CloseRuntimeOnInitError(ctx, runtime, logger)

		return nil, fmt.Errorf("build bot service: %w", err)
	}

	inboxRuntime, err := buildWebhookInboxRuntime(ctx, bundle.metadataPool, botRuntime.Handler, cfg, logger, metrics)
	if err != nil {
		_ = botRuntime.Service.CloseContext(ctx)
		_ = botRuntime.IrisClient.Close()

		bundle.closeOnInitFailure()
		runtimekit.CloseRuntimeOnInitError(ctx, runtime, logger)

		return nil, fmt.Errorf("build durable webhook inbox: %w", err)
	}

	wh, err := buildIrisDurableWebhookHandler(ctx, logger, metrics, valkeyClient, cfg, inboxRuntime)
	if err != nil {
		if inboxRuntime != nil {
			_ = inboxRuntime.CloseContext(context.Background())
		}

		_ = botRuntime.Service.CloseContext(ctx)
		_ = botRuntime.IrisClient.Close()

		bundle.closeOnInitFailure()
		runtimekit.CloseRuntimeOnInitError(ctx, runtime, logger)

		return nil, fmt.Errorf("create iris webhook handler: %w", err)
	}

	bindWebhookSignatureDiagnostics(metrics, wh)

	workerRegistry, err := buildStackWorkerRegistry(ctx, cfg, botRuntime.Service, bundle.sessionStore, inboxRuntime)
	if err != nil {
		_ = wh.CloseContext(context.Background())
		_ = inboxRuntime.CloseContext(context.Background())
		_ = botRuntime.Service.CloseContext(context.Background())
		_ = botRuntime.IrisClient.Close()

		bundle.closeOnInitFailure()
		runtimekit.CloseRuntimeOnInitError(ctx, runtime, logger)

		return nil, fmt.Errorf("build stack worker registry: %w", err)
	}

	metrics.SetStackWorkerRegistry(workerRegistry)

	app := newApp(cfg, logger, logCloser, traceShutdown, bundle.sessionStore, valkeyClient, writerGuard, wh, inboxRuntime, nil, botRuntime.Service, botRuntime.IrisClient, metrics, bundle.quotaPool, bundle.metadataPool)

	app.workerRegistry = workerRegistry
	startAppBackgroundLoops(ctx, app, cfg, bundle, valkeyClient, logger, metrics)

	return app, nil
}

func startAppBackgroundLoops(ctx context.Context, app *App, cfg *config.Config, bundle botInitBundle, valkeyClient valkey.Client, logger *slog.Logger, metrics *observability.Metrics) {
	startGhostPruneLoopIfEnabled(ctx, app, cfg, bundle.sessionCatalog, bundle.metadataRepo, valkeyClient, logger, metrics)
	app.startReadyCacheWarmer(ctx)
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
	quotaPool *pgxpool.Pool,
	metadataPool *pgxpool.Pool,
) *App {
	app := &App{
		cfg:             cfg,
		logger:          logger,
		logCloser:       logCloser,
		webhook:         wh,
		webhookInbox:    webhookInbox,
		webhookTaskPool: webhookTaskPool,
		botCloser:       botCloser,
		metrics:         metrics,
		traceShutdown:   traceShutdown,
		startedAt:       time.Now().UTC(),
		sessionStore:    sessionStore,
		readyCache:      runtimekit.NewReadyStatusCache(cfg.ReadyCacheTTL),
		irisClient:      irisClient,
		valkeyClient:    valkeyClient,
		writerGuard:     writerGuard,
		quotaPool:       quotaPool,
		metadataPool:    metadataPool,
	}
	bindWorkerDiagnostics(metrics, botCloser, sessionStore, webhookInbox)

	return app
}
