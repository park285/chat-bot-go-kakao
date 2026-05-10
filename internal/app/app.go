package app

import (
	"context"
	"database/sql"
	"fmt"
	"io"
	"log/slog"
	"net/http"
	"time"

	"github.com/jackc/pgx/v5/pgxpool"
	iris "github.com/park285/iris-client-go/iris"
	"github.com/quic-go/quic-go/http3"
	"github.com/valkey-io/valkey-go"

	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/memoryhttp"
	"github.com/kapu/chat-bot-go-kakao/internal/observability"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

type App struct {
	cfg            *config.Config
	logger         *slog.Logger
	logCloser      io.Closer
	server         *http.Server
	h3Server       *http3.Server
	webhook        *iris.WebhookHandler
	botCloser      interface{ Close() error }
	metrics        *observability.Metrics
	traceShutdown  func(context.Context) error
	startedAt      time.Time
	sessionStore   appSessionManager
	readyCache     *ReadyStatusCache
	irisClient     appIrisClient
	memoryClient   *memoryhttp.Client
	valkeyClient   valkey.Client
	quotaDB        *sql.DB
	metadataPool   *pgxpool.Pool      // 세션 메타데이터용 pgx pool (nil이면 비활성화)
	stopGhostPrune context.CancelFunc // ghost prune goroutine 중지 (nil이면 미실행)
	ghostPruneDone chan struct{}      // ghost prune goroutine 종료 신호
}

type appIrisClient interface {
	Ping(context.Context) bool
	Close() error
}

type appSessionManager interface {
	Load(ctx context.Context, roomID, threadID, userID string) (session.Session, error)
	Reset(ctx context.Context, roomID, threadID, userID string) error
}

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

	wh, err := buildIrisWebhookHandler(ctx, logger, metrics, valkeyClient, cfg, botRuntime.Handler)
	if err != nil {
		bundle.closeOnInitFailure(logger)
		CloseRuntimeOnInitError(ctx, runtime, logger)

		return nil, fmt.Errorf("create iris webhook handler: %w", err)
	}

	app := newApp(cfg, logger, logCloser, traceShutdown, bundle.sessionStore, valkeyClient, wh, botRuntime.Service, botRuntime.IrisClient, botRuntime.MemoryClient, metrics, bundle.quotaDB, bundle.metadataPool)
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
	botCloser interface{ Close() error },
	irisClient *iris.H2CClient,
	memoryClient *memoryhttp.Client,
	metrics *observability.Metrics,
	quotaDB *sql.DB,
	metadataPool *pgxpool.Pool,
) *App {
	app := &App{
		cfg:           cfg,
		logger:        logger,
		logCloser:     logCloser,
		webhook:       wh,
		botCloser:     botCloser,
		metrics:       metrics,
		traceShutdown: traceShutdown,
		startedAt:     time.Now().UTC(),
		sessionStore:  sessionStore,
		readyCache:    NewReadyStatusCache(cfg.ReadyCacheTTL),
		irisClient:    irisClient,
		memoryClient:  memoryClient,
		valkeyClient:  valkeyClient,
		quotaDB:       quotaDB,
		metadataPool:  metadataPool,
	}

	if cfg.HTTPTransportEnabled("h2c") {
		app.server = newBotHTTPServer(cfg, app.routes())
	}

	return app
}
