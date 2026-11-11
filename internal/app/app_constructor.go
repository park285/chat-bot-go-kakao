package app

import (
	"context"
	"errors"
	"fmt"
	"time"

	"github.com/park285/shared-go/v2/pkg/workercontract"

	"github.com/kapu/chat-bot-go-kakao/internal/admin/audit"
	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/observability"
	"github.com/kapu/chat-bot-go-kakao/internal/runtimekit"
	"github.com/kapu/chat-bot-go-kakao/internal/storage/webhookinbox"
)

func New(ctx context.Context, cfg *config.Config) (*App, error) {
	runtime, err := runtimekit.BuildRuntimeBootstrap(ctx, cfg)
	if err != nil {
		// 접두어 두 번은 지운 app wrapper가 붙이던 것까지 포함한 기존 기동 오류 문구다.
		return nil, fmt.Errorf("build runtime bootstrap: build runtime bootstrap: %w", err)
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

// newBootstrappedApp은 bootstrap 자원을 소유하는 App을 만든다. 관리 표면(HTTP admin·/ready/runtime·pprof·채팅 명령)은
// 여기서 한 번 만든 Authorizer의 한도와 감사 로그를 함께 쓴다.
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

func startAppBackgroundLoops(ctx context.Context, app *App, bundle botInitBundle, checker *workercontract.ProfileFileChecker) {
	cfg, logger, metrics := app.cfg, app.logger, app.metrics

	app.workerProfileLoop = startBackgroundLoop(ctx, logger, "worker_profile_checker", checker.Run)
	startGhostPruneLoopIfEnabled(ctx, app, cfg, bundle.sessionCatalog, bundle.metadataRepo, logger, metrics)
	app.startReadyCacheWarmer(ctx)
	app.startValkeySampler(ctx)
	app.startMentionInboxPruneLoop(ctx, bundle.metadataPool)
	app.startAnalyticsPruneLoop(ctx)
}
