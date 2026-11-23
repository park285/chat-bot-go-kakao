package app

import (
	"context"
	"errors"
	"fmt"
	"time"

	"github.com/jackc/pgx/v5/pgxpool"
	"github.com/park285/shared-go/postgres/pgstore"
	"github.com/park285/shared-go/v2/pkg/workercontract"

	"github.com/kapu/chat-bot-go-kakao/internal/admin/audit"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/mentioninbox"
	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/observability"
	"github.com/kapu/chat-bot-go-kakao/internal/runtimekit"
	"github.com/kapu/chat-bot-go-kakao/internal/storage/webhookinbox"
)

func New(ctx context.Context, cfg *config.Config) (*App, error) {
	if cfg == nil {
		return nil, errors.New("app config is required")
	}

	if err := cfg.PreflightRuntimePools(); err != nil {
		return nil, fmt.Errorf("preflight app database config: %w", err)
	}

	workCtx, cancel := context.WithCancel(ctx)

	runtime, err := runtimekit.BuildRuntimeBootstrap(workCtx, cfg)
	if err != nil {
		cancel()

		return nil, fmt.Errorf("build runtime bootstrap: %w", err)
	}

	app := newBootstrappedApp(cfg, runtime)

	app.runtimeCancel = cancel
	app.runtimeErrors = make(chan error, 5)

	if err := app.initialize(workCtx, cfg); err != nil {
		cancel()

		return nil, errors.Join(err, app.Close(context.WithoutCancel(ctx)))
	}

	if err := app.writerGuard.Err(); err != nil {
		cancel()

		return nil, errors.Join(fmt.Errorf("writer guard lost during app initialization: %w", err), app.Close(context.WithoutCancel(ctx)))
	}

	return app, nil
}

func (a *App) initialize(ctx context.Context, cfg *config.Config) error {
	logger, metrics := a.logger, a.metrics

	bundle, err := prepareBotInit(ctx, cfg, logger)
	if err != nil {
		return fmt.Errorf("prepare bot init: %w", err)
	}

	a.sessionStore = bundle.sessionStore
	a.metadataPool = bundle.metadataPool
	a.quotaPool = bundle.quotaPool

	if authorityErr := a.acquireStateAuthority(ctx, cfg, bundle.metadataPool); authorityErr != nil {
		return authorityErr
	}

	botRuntime, err := buildBotRuntime(ctx, bundle.toBotBuildInput(a))

	if botRuntime.Service != nil {
		a.botCloser = botRuntime.Service
	}

	if botRuntime.IrisClient != nil {
		a.irisClient = botRuntime.IrisClient
	}

	a.analytics = botRuntime.Analytics

	if err != nil {
		return fmt.Errorf("build bot service: %w", err)
	}

	inboxRuntime, err := buildWebhookInboxRuntime(ctx, bundle.metadataPool, botRuntime.Handler, cfg, logger, botRuntime.Analytics, metrics)
	if err != nil {
		return fmt.Errorf("build durable webhook inbox: %w", err)
	}

	a.webhookInbox = inboxRuntime

	if webhookErr := a.initializeWebhook(ctx, cfg, bundle.metadataPool, inboxRuntime); webhookErr != nil {
		return webhookErr
	}

	workerRegistry, checker, err := buildStackWorkerRegistry(cfg, botRuntime.Service, bundle.sessionStore, inboxRuntime)
	if err != nil {
		return fmt.Errorf("build stack worker registry: %w", err)
	}

	mentionPrune, err := a.newMentionInboxPruneLoop(bundle.metadataPool)
	if err != nil {
		return fmt.Errorf("build mention inbox prune loop: %w", err)
	}

	bindAppMetrics(metrics, workerRegistry, inboxRuntime, bundle)

	a.startedAt = time.Now().UTC()
	a.sessionTargets = botRuntime.Service.SessionTargets()
	a.workerRegistry = workerRegistry
	startAppBackgroundLoops(ctx, a, checker, mentionPrune)

	return nil
}

func (a *App) acquireStateAuthority(ctx context.Context, cfg *config.Config, pool *pgxpool.Pool) error {
	if err := requireStateCutover(ctx, pool); err != nil {
		return err
	}

	guard, err := runtimekit.AcquireWriterGuard(ctx, pool, 0)
	if err != nil {
		return fmt.Errorf("acquire writer lease: %w", err)
	}

	a.writerGuard = guard
	a.startWriterGuardMonitor(a.runtimeErrors)

	a.adminAudit = audit.NewPostgresAuditLog(pool, cfg.AdminAuditMaxEntries, cfg.AdminAuditRetention)

	return nil
}

func (a *App) initializeWebhook(ctx context.Context, cfg *config.Config, pool *pgxpool.Pool, inbox *webhookinbox.Runtime) error {
	nonce, err := pgstore.New(pool, pgstore.Options{Scope: webhookinbox.Scope})
	if err != nil {
		return fmt.Errorf("create webhook nonce store: %w", err)
	}

	wh, err := buildIrisDurableWebhookHandler(ctx, a.logger, a.metrics, webhookReplayStore{nonce}, cfg, inbox)
	if err != nil {
		return fmt.Errorf("create iris webhook handler: %w", err)
	}

	a.webhook = wh

	bindWebhookSignatureDiagnostics(a.metrics, wh)

	return nil
}

func newBootstrappedApp(cfg *config.Config, runtime *runtimekit.RuntimeBootstrap) *App {
	return &App{
		cfg: cfg, logger: runtime.Logger, logCloser: runtime.LogCloser, metrics: runtime.Metrics,
		valkeyClient:    runtime.ValkeyClient,
		readyCache:      runtimekit.NewReadyStatusCache(cfg.ReadyCacheTTL),
		adminAuthorizer: newAdminAuthorizer(cfg),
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
	checker *workercontract.ProfileFileChecker,
	mentionPrune mentioninbox.PruneLoop,
) {
	logger := app.logger

	app.workerProfileLoop = startBackgroundLoop(ctx, logger, "worker_profile_checker", checker.Run)
	app.statePrune = startBackgroundLoop(ctx, logger, "state_expiry", app.pruneExpiredState)
	app.startReadyCacheWarmer(ctx)
	app.startValkeySampler(ctx)

	app.mentionPrune = startBackgroundLoop(ctx, logger, "mention_inbox_prune_loop", mentionPrune.Run)

	app.startAnalyticsPruneLoop(ctx)
}
