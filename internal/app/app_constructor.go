package app

import (
	"context"
	"fmt"
	"io"
	"log/slog"
	"slices"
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

	cleanups := []func(){func() { runtimekit.CloseRuntimeOnInitError(ctx, runtime, logger) }}
	fail := func(step string, err error) error {
		for _, cleanup := range slices.Backward(cleanups) {
			cleanup()
		}

		return fmt.Errorf("%s: %w", step, err)
	}

	bundle, err := prepareBotInit(ctx, cfg, logger, valkeyClient)
	if err != nil {
		return nil, fail("prepare bot init", err) //nolint:wrapcheck // fail이 단계명으로 이미 래핑한다.
	}

	cleanups = append(cleanups, bundle.closeOnInitFailure)

	botRuntime, err := buildBotRuntimeForApp(ctx, bundle.toBotBuildInput(cfg, logger, metrics, valkeyClient))
	if err != nil {
		return nil, fail("build bot service", err) //nolint:wrapcheck // fail이 단계명으로 이미 래핑한다.
	}

	cleanups = append(cleanups, func() { //nolint:contextcheck // 기동 실패 unwind는 호출 ctx 취소와 무관하게 Close해야 한다.
		warnInitUnwindClose(logger, "bot_service", botRuntime.Service.CloseContext(context.Background()))
		warnInitUnwindClose(logger, "iris_client", botRuntime.IrisClient.Close())
	})

	inboxRuntime, err := buildWebhookInboxRuntime(ctx, bundle.metadataPool, botRuntime.Handler, cfg, logger, metrics)
	if err != nil {
		return nil, fail("build durable webhook inbox", err) //nolint:wrapcheck // fail이 단계명으로 이미 래핑한다.
	}

	cleanups = append(cleanups, func() { //nolint:contextcheck // 기동 실패 unwind는 호출 ctx 취소와 무관하게 Close해야 한다.
		if inboxRuntime != nil {
			warnInitUnwindClose(logger, "webhook_inbox", inboxRuntime.CloseContext(context.Background()))
		}
	})

	wh, err := buildIrisDurableWebhookHandler(ctx, logger, metrics, valkeyClient, cfg, inboxRuntime)
	if err != nil {
		return nil, fail("create iris webhook handler", err) //nolint:wrapcheck // fail이 단계명으로 이미 래핑한다.
	}

	cleanups = append(cleanups, func() { //nolint:contextcheck // 기동 실패 unwind는 호출 ctx 취소와 무관하게 Close해야 한다.
		warnInitUnwindClose(logger, "iris_webhook_handler", wh.CloseContext(context.Background()))
	})

	bindWebhookSignatureDiagnostics(metrics, wh)

	workerRegistry, err := buildStackWorkerRegistry(ctx, cfg, botRuntime.Service, bundle.sessionStore, inboxRuntime)
	if err != nil {
		return nil, fail("build stack worker registry", err) //nolint:wrapcheck // fail이 단계명으로 이미 래핑한다.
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
	irisClient *iris.APIClient,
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
	bindInboxDiagnostics(metrics, webhookInbox)

	return app
}

func warnInitUnwindClose(logger *slog.Logger, component string, err error) {
	if err == nil || logger == nil {
		return
	}

	logger.Warn("init_unwind_close_failed", slog.String("component", component), slog.Any("error", err))
}
