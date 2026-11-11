package app

import (
	"context"
	"errors"
	"fmt"
	"time"

	"github.com/park285/shared-go/v2/pkg/workercontract"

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

	logger, metrics, valkeyClient := runtime.Logger, runtime.Metrics, runtime.ValkeyClient

	app := &App{
		cfg: cfg, logger: logger, logCloser: runtime.LogCloser, metrics: metrics,
		valkeyClient: valkeyClient, writerGuard: runtime.WriterGuard,
		readyCache: runtimekit.NewReadyStatusCache(cfg.ReadyCacheTTL),
	}
	fail := func(step string, err error) error {
		return errors.Join(fmt.Errorf("%s: %w", step, err), app.Close(context.WithoutCancel(ctx)))
	}

	bundle, err := prepareBotInit(ctx, cfg, logger, valkeyClient)
	if err != nil {
		return nil, fail("prepare bot init", err)
	}

	app.sessionStore = bundle.sessionStore
	app.metadataPool = bundle.metadataPool
	app.quotaPool = bundle.quotaPool

	botRuntime, err := buildBotRuntimeForApp(ctx, bundle.toBotBuildInput(cfg, logger, metrics, valkeyClient))

	app.botCloser = botRuntime.Service

	if botRuntime.IrisClient != nil {
		app.irisClient = botRuntime.IrisClient
	}

	app.analytics = botRuntime.Analytics

	if err != nil {
		return nil, fail("build bot service", err)
	}

	inboxRuntime, err := buildWebhookInboxRuntime(ctx, bundle.metadataPool, botRuntime.Handler, cfg, logger, botRuntime.Analytics, metrics)
	if err != nil {
		return nil, fail("build durable webhook inbox", err)
	}

	app.webhookInbox = inboxRuntime

	wh, err := buildIrisDurableWebhookHandler(ctx, logger, metrics, valkeyClient, cfg, inboxRuntime)
	if err != nil {
		return nil, fail("create iris webhook handler", err)
	}

	app.webhook = wh

	bindWebhookSignatureDiagnostics(metrics, wh)

	workerRegistry, checker, err := buildStackWorkerRegistry(cfg, botRuntime.Service, bundle.sessionStore, inboxRuntime)
	if err != nil {
		return nil, fail("build stack worker registry", err)
	}

	bindAppMetrics(metrics, workerRegistry, inboxRuntime, bundle)

	app.startedAt = time.Now().UTC()
	app.sessionTargets = botRuntime.Service.SessionTargets()
	app.workerRegistry = workerRegistry
	startAppBackgroundLoops(ctx, app, bundle, checker)

	return app, nil
}

func bindAppMetrics(metrics *observability.Metrics, registry *workercontract.Registry, inbox *webhookinbox.Runtime, bundle botInitBundle) {
	metrics.SetStackWorkerRegistry(registry)
	bindInboxDiagnostics(metrics, inbox.Diagnostics)
	metrics.SetDatabasePools(bundle.metadataPool, bundle.quotaPool)
}

func startAppBackgroundLoops(ctx context.Context, app *App, bundle botInitBundle, checker *workercontract.ProfileFileChecker) {
	cfg, logger, metrics := app.cfg, app.logger, app.metrics

	app.workerProfileLoop = startBackgroundLoop(ctx, logger, "worker_profile_checker", checker.Run)
	startGhostPruneLoopIfEnabled(ctx, app, cfg, bundle.sessionCatalog, bundle.metadataRepo, logger, metrics)
	app.startReadyCacheWarmer(ctx)
	app.startValkeySampler(ctx)
	app.startMentionInboxPruneLoop(ctx, bundle.metadataPool)
	app.startAnalyticsPruneLoop(ctx)
}
