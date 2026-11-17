package app

import (
	"context"
	"errors"
	"fmt"
	"time"

	"github.com/park285/shared-go/v2/pkg/workercontract"

	"github.com/kapu/chat-bot-go-kakao/internal/admin/audit"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/mentioninbox"
	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/observability"
	"github.com/kapu/chat-bot-go-kakao/internal/runtimekit"
	"github.com/kapu/chat-bot-go-kakao/internal/storage/webhookinbox"
)

func New(ctx context.Context, cfg *config.Config) (*App, error) {
	runtime, err := prepareRuntimeBootstrap(ctx, cfg)
	if err != nil {
		return nil, err
	}

	app := newBootstrappedApp(cfg, runtime)
	logger, metrics, valkeyClient := app.logger, app.metrics, app.valkeyClient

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

	botRuntime, err := buildBotRuntime(ctx, bundle.toBotBuildInput(app))

	if botRuntime.Service != nil {
		app.botCloser = botRuntime.Service
	}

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

	mentionPrune, err := app.newMentionInboxPruneLoop(bundle.metadataPool)
	if err != nil {
		return nil, fail("build mention inbox prune loop", err)
	}

	bindAppMetrics(metrics, workerRegistry, inboxRuntime, bundle)

	app.startedAt = time.Now().UTC()
	app.sessionTargets = botRuntime.Service.SessionTargets()
	app.workerRegistry = workerRegistry
	startAppBackgroundLoops(ctx, app, bundle, checker, mentionPrune)

	return app, nil
}

func prepareRuntimeBootstrap(ctx context.Context, cfg *config.Config) (*runtimekit.RuntimeBootstrap, error) {
	if cfg == nil {
		return nil, errors.New("app config is required")
	}

	if err := cfg.PreflightRuntimePools(); err != nil {
		return nil, fmt.Errorf("preflight app database config: %w", err)
	}

	runtime, err := runtimekit.BuildRuntimeBootstrap(ctx, cfg)
	if err != nil {
		return nil, fmt.Errorf("build runtime bootstrap: %w", err)
	}

	return runtime, nil
}

// 관리 표면(HTTP admin·/ready/runtime·pprof·채팅 명령)은 여기서 한 번 만든 Authorizer의 한도와 감사 로그를 함께 쓴다.
func newBootstrappedApp(cfg *config.Config, runtime *runtimekit.RuntimeBootstrap) *App {
	return &App{
		cfg: cfg, logger: runtime.Logger, logCloser: runtime.LogCloser, metrics: runtime.Metrics,
		valkeyClient: runtime.ValkeyClient, writerGuard: runtime.WriterGuard,
		readyCache:      runtimekit.NewReadyStatusCache(cfg.ReadyCacheTTL),
		adminAuthorizer: newAdminAuthorizer(cfg),
		adminAudit:      audit.NewValkeyAuditLog(runtime.ValkeyClient, cfg.AdminAuditMaxEntries, cfg.AdminAuditRetention),
	}
}

func bindAppMetrics(metrics *observability.Metrics, registry *workercontract.Registry, inbox *webhookinbox.Runtime, bundle botInitBundle) {
	metrics.SetStackWorkerRegistry(registry)
	bindInboxDiagnostics(metrics, inbox.Diagnostics)
	metrics.SetDatabasePools(bundle.metadataPool, bundle.quotaPool)
}

func startAppBackgroundLoops(
	ctx context.Context,
	app *App,
	bundle botInitBundle,
	checker *workercontract.ProfileFileChecker,
	mentionPrune mentioninbox.PruneLoop,
) {
	cfg, logger, metrics := app.cfg, app.logger, app.metrics

	app.workerProfileLoop = startBackgroundLoop(ctx, logger, "worker_profile_checker", checker.Run)
	startGhostPruneLoopIfEnabled(ctx, app, cfg, bundle.sessionCatalog, bundle.metadataRepo, logger, metrics)
	app.startReadyCacheWarmer(ctx)
	app.startValkeySampler(ctx)

	app.mentionPrune = startBackgroundLoop(ctx, logger, "mention_inbox_prune_loop", mentionPrune.Run)

	app.startAnalyticsPruneLoop(ctx)
}
