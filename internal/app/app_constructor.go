package app

import (
	"context"
	"errors"
	"fmt"
	"io"
	"log/slog"
	"time"

	"github.com/jackc/pgx/v5/pgxpool"
	"github.com/park285/iris-client-go/v3/webhook"
	"github.com/valkey-io/valkey-go"

	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/observability"
	"github.com/kapu/chat-bot-go-kakao/internal/runtimekit"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
	"github.com/kapu/chat-bot-go-kakao/internal/storage/webhookinbox"
)

func New(ctx context.Context, cfg *config.Config) (*App, error) {
	runtime, err := BuildRuntimeBootstrap(ctx, cfg)
	if err != nil {
		return nil, fmt.Errorf("build runtime bootstrap: %w", err)
	}

	logger, logCloser, metrics := runtime.Logger, runtime.LogCloser, runtime.Metrics
	traceShutdown, valkeyClient, writerGuard := runtime.TraceShutdown, runtime.ValkeyClient, runtime.WriterGuard

	owned := &App{
		cfg: cfg, logger: logger, logCloser: logCloser, metrics: metrics,
		traceShutdown: traceShutdown, valkeyClient: valkeyClient, writerGuard: writerGuard,
	}
	fail := func(step string, err error) error {
		return errors.Join(fmt.Errorf("%s: %w", step, err), owned.Close(context.WithoutCancel(ctx)))
	}

	bundle, err := prepareBotInit(ctx, cfg, logger, valkeyClient)
	if err != nil {
		return nil, fail("prepare bot init", err)
	}

	owned.sessionStore = bundle.sessionStore
	owned.metadataPool = bundle.metadataPool
	owned.quotaPool = bundle.quotaPool

	botRuntime, err := buildBotRuntimeForApp(ctx, bundle.toBotBuildInput(cfg, logger, metrics, valkeyClient))

	owned.botCloser = botRuntime.Service

	if botRuntime.IrisClient != nil {
		owned.irisClient = botRuntime.IrisClient
	}

	owned.analytics = botRuntime.Analytics

	if err != nil {
		return nil, fail("build bot service", err)
	}

	inboxRuntime, err := buildWebhookInboxRuntime(ctx, bundle.metadataPool, botRuntime.Handler, cfg, logger, botRuntime.Analytics, metrics)
	if err != nil {
		return nil, fail("build durable webhook inbox", err)
	}

	owned.webhookInbox = inboxRuntime

	wh, err := buildIrisDurableWebhookHandler(ctx, logger, metrics, valkeyClient, cfg, inboxRuntime)
	if err != nil {
		return nil, fail("create iris webhook handler", err)
	}

	owned.webhook = wh

	bindWebhookSignatureDiagnostics(metrics, wh)

	workerRegistry, checker, err := buildStackWorkerRegistry(cfg, botRuntime.Service, bundle.sessionStore, inboxRuntime)
	if err != nil {
		return nil, fail("build stack worker registry", err)
	}

	metrics.SetStackWorkerRegistry(workerRegistry)

	app := newApp(cfg, logger, logCloser, traceShutdown, bundle.sessionStore, valkeyClient, writerGuard, wh, inboxRuntime, botRuntime, metrics, bundle.quotaPool, bundle.metadataPool)

	app.workerRegistry = workerRegistry
	app.startWorkerProfileChecker(ctx, checker)
	startAppBackgroundLoops(ctx, app, cfg, bundle, valkeyClient, logger, metrics)

	return app, nil
}

func startAppBackgroundLoops(ctx context.Context, app *App, cfg *config.Config, bundle botInitBundle, valkeyClient valkey.Client, logger *slog.Logger, metrics *observability.Metrics) {
	startGhostPruneLoopIfEnabled(ctx, app, cfg, bundle.sessionCatalog, bundle.metadataRepo, valkeyClient, logger, metrics)
	app.startReadyCacheWarmer(ctx)
	app.startValkeySampler(ctx)
}

func newApp(
	cfg *config.Config,
	logger *slog.Logger,
	logCloser io.Closer,
	traceShutdown func(context.Context) error,
	sessionStore *session.Store,
	valkeyClient valkey.Client,
	writerGuard *runtimekit.ValkeyWriterGuard,
	wh *webhook.Handler,
	webhookInbox *webhookinbox.Runtime,
	botRuntime builtBotRuntime,
	metrics *observability.Metrics,
	quotaPool *pgxpool.Pool,
	metadataPool *pgxpool.Pool,
) *App {
	app := &App{
		cfg:            cfg,
		logger:         logger,
		logCloser:      logCloser,
		webhook:        wh,
		webhookInbox:   webhookInbox,
		botCloser:      botRuntime.Service,
		analytics:      botRuntime.Analytics,
		metrics:        metrics,
		traceShutdown:  traceShutdown,
		startedAt:      time.Now().UTC(),
		sessionStore:   sessionStore,
		sessionTargets: botRuntime.Service.SessionTargets(),
		readyCache:     runtimekit.NewReadyStatusCache(cfg.ReadyCacheTTL),
		irisClient:     botRuntime.IrisClient,
		valkeyClient:   valkeyClient,
		writerGuard:    writerGuard,
		quotaPool:      quotaPool,
		metadataPool:   metadataPool,
	}
	bindInboxDiagnostics(metrics, webhookInbox.Diagnostics)
	metrics.SetDatabasePools(metadataPool, quotaPool)

	return app
}
