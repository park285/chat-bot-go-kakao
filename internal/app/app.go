package app

import (
	"context"
	"crypto/tls"
	"errors"
	"fmt"
	"io"
	"log/slog"
	"net"
	"net/http"
	"net/url"
	"os"
	"path/filepath"
	"strconv"
	"strings"
	"time"

	"github.com/valkey-io/valkey-go"
	"go.opentelemetry.io/contrib/instrumentation/net/http/otelhttp"
	"golang.org/x/net/http2"
	"golang.org/x/net/http2/h2c"

	"github.com/kapu/chat-bot-go-kakao/internal/admin"
	"github.com/kapu/chat-bot-go-kakao/internal/bot"
	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/iris"
	jsonx "github.com/kapu/chat-bot-go-kakao/internal/json"
	"github.com/kapu/chat-bot-go-kakao/internal/memoryhttp"
	"github.com/kapu/chat-bot-go-kakao/internal/memoryqueue"
	"github.com/kapu/chat-bot-go-kakao/internal/memorytransport"
	"github.com/kapu/chat-bot-go-kakao/internal/messageprovider"
	"github.com/kapu/chat-bot-go-kakao/internal/observability"
	"github.com/kapu/chat-bot-go-kakao/internal/prompt"
	"github.com/kapu/chat-bot-go-kakao/internal/security"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

type App struct {
	cfg           *config.Config
	logger        *slog.Logger
	logCloser     io.Closer
	server        *http.Server
	webhook       *iris.WebhookHandler
	botCloser     interface{ Close() error }
	metrics       *observability.Metrics
	traceShutdown func(context.Context) error
	startedAt     time.Time
	sessionStore  appSessionManager
	readyCache    *ReadyStatusCache
	irisClient    *iris.Client
	memoryClient  *memoryhttp.Client
	valkeyClient  valkey.Client
}

type appSessionManager interface {
	Load(ctx context.Context, roomID, threadID, userID string) (session.Session, error)
	Reset(ctx context.Context, roomID, threadID, userID string) error
}

type botMemoryContextClient struct {
	client           *memoryhttp.Client
	includeKnowledge bool
}

func (c *botMemoryContextClient) LoadContext(ctx context.Context, roomID, threadID, userID, query string) (bot.MemoryContext, error) {
	resp, err := c.client.LoadContext(ctx, memorytransport.ContextRequest{
		RoomID:           roomID,
		ThreadID:         threadID,
		UserID:           userID,
		Query:            query,
		IncludeKnowledge: c.includeKnowledge,
	})
	if err != nil {
		return bot.MemoryContext{}, fmt.Errorf("load bot memory context: %w", err)
	}
	return bot.MemoryContext{
		PersonalHits:    mapHits(resp.Personal.Hits),
		PersonalRecords: mapRecords(resp.Personal.Records),
		KnowledgeHits:   mapHits(resp.Knowledge.Hits),
		Knowledge:       mapRecords(resp.Knowledge.Records),
	}, nil
}

type botAdminMemoryClient struct {
	client     *memoryhttp.Client
	adminToken string
}

func (c *botAdminMemoryClient) ListMemories(ctx context.Context, adminUserID, roomID, userID string, limit int) (bot.AdminMemoryListResult, error) {
	if c == nil || c.client == nil {
		return bot.AdminMemoryListResult{}, fmt.Errorf("memory admin client unavailable")
	}
	resp, err := c.client.ListAdminMemories(ctx, c.adminToken, adminUserID, roomID, userID, limit)
	if err != nil {
		return bot.AdminMemoryListResult{}, fmt.Errorf("list admin memories: %w", err)
	}
	items := make([]bot.AdminMemoryItem, 0, len(resp.Items))
	for i := range resp.Items {
		item := resp.Items[i]
		items = append(items, bot.AdminMemoryItem{
			ID:          item.ID,
			ScopeKey:    item.ScopeKey,
			RoomID:      item.RoomID,
			UserID:      item.UserID,
			ThreadID:    item.ThreadID,
			Title:       item.Title,
			Summary:     item.Summary,
			BodyPreview: item.BodyPreview,
			BodyLength:  item.BodyLength,
			Tags:        append([]string(nil), item.Tags...),
			Importance:  item.Importance,
			SourceKind:  item.SourceKind,
			CreatedAt:   item.CreatedAt,
			UpdatedAt:   item.UpdatedAt,
		})
	}
	return bot.AdminMemoryListResult{ScopeKey: resp.ScopeKey, Items: items}, nil
}

func (c *botAdminMemoryClient) DeleteMemory(ctx context.Context, adminUserID, id string) error {
	if c == nil || c.client == nil {
		return fmt.Errorf("memory admin client unavailable")
	}
	if err := c.client.DeleteAdminMemory(ctx, c.adminToken, adminUserID, id); err != nil {
		return fmt.Errorf("delete admin memory: %w", err)
	}
	return nil
}

func (c *botAdminMemoryClient) MigrateMemoryScope(ctx context.Context, adminUserID, roomID, userID string) (bot.AdminMemoryMigrationResult, error) {
	if c == nil || c.client == nil {
		return bot.AdminMemoryMigrationResult{}, fmt.Errorf("memory admin client unavailable")
	}
	resp, err := c.client.MigrateAdminMemoryScope(ctx, c.adminToken, adminUserID, roomID, userID)
	if err != nil {
		return bot.AdminMemoryMigrationResult{}, fmt.Errorf("migrate admin memory scope: %w", err)
	}
	return bot.AdminMemoryMigrationResult{
		FromScope: resp.FromScope,
		ToScope:   resp.ToScope,
		Processed: resp.Processed,
		Deleted:   resp.Deleted,
	}, nil
}

func (c *botAdminMemoryClient) ListCaptureDLQ(ctx context.Context, adminUserID string, limit int) ([]bot.AdminDLQItem, error) {
	if c == nil || c.client == nil {
		return nil, fmt.Errorf("memory admin client unavailable")
	}
	items, err := c.client.ListAdminCaptureDLQ(ctx, c.adminToken, adminUserID, limit)
	if err != nil {
		return nil, fmt.Errorf("list admin capture dlq: %w", err)
	}
	out := make([]bot.AdminDLQItem, 0, len(items))
	for i := range items {
		item := items[i]
		out = append(out, bot.AdminDLQItem{
			ID:            item.ID,
			RoomID:        item.RoomID,
			UserID:        item.UserID,
			ThreadID:      item.ThreadID,
			PromptPreview: item.PromptPreview,
			PromptLength:  item.PromptLength,
			AnswerPreview: item.AnswerPreview,
			AnswerLength:  item.AnswerLength,
			Attempts:      item.Attempts,
			LastError:     item.LastError,
			FailedAt:      item.FailedAt,
		})
	}
	return out, nil
}

func (c *botAdminMemoryClient) RequeueCaptureDLQ(ctx context.Context, adminUserID, id string) error {
	if c == nil || c.client == nil {
		return fmt.Errorf("memory admin client unavailable")
	}
	if err := c.client.RequeueAdminCaptureDLQ(ctx, c.adminToken, adminUserID, id); err != nil {
		return fmt.Errorf("requeue admin capture dlq: %w", err)
	}
	return nil
}

type capturePublisherAdapter struct {
	publisher *memoryqueue.Publisher
}

func (p *capturePublisherAdapter) Publish(ctx context.Context, input bot.MemoryCaptureRequest) error {
	if err := p.publisher.Publish(ctx, memoryqueue.CaptureTask{
		RoomID:   input.RoomID,
		UserID:   input.UserID,
		ThreadID: input.ThreadID,
		Prompt:   input.Prompt,
		Answer:   input.Answer,
		When:     input.When,
	}); err != nil {
		return fmt.Errorf("publish memory capture task: %w", err)
	}
	return nil
}

var (
	newMetrics         = observability.NewMetrics
	createValkeyClient = newValkeyClient
	buildBotService    = func(
		ctx context.Context,
		cfg *config.Config,
		logger *slog.Logger,
		metrics *observability.Metrics,
		valkeyClient valkey.Client,
		msgProvider *messageprovider.Provider,
		promptStore *prompt.Store,
	) (iris.MessageHandler, *iris.Client, *memoryhttp.Client, error) {
		guard, err := security.NewGuard(security.Config{
			Enabled:      cfg.GuardEnabled,
			Threshold:    cfg.GuardThreshold,
			RulepacksDir: cfg.GuardRulepacksDir,
			CacheMaxSize: cfg.GuardCacheSize,
			CacheTTL:     cfg.GuardCacheTTL,
		}, logger)
		if err != nil {
			return nil, nil, nil, fmt.Errorf("create guard: %w", err)
		}

		sessionStore := session.NewStore(valkeyClient, cfg.SessionTTL, cfg.SessionMaxTurns)
		cliproxyClient := cliproxy.NewClient(
			cfg.CLIProxyBaseURL,
			cfg.CLIProxyAPIKey,
			cfg.CLIProxyModel,
			cfg.CLIProxyReasoningEffort,
			cfg.CLIProxyTemperature,
			cliproxy.ClientOptions{
				Logger:                logger,
				Timeout:               cfg.CLIProxyTimeout,
				DialTimeout:           cfg.CLIProxyDialTimeout,
				ResponseHeaderTimeout: cfg.CLIProxyResponseHeaderTimeout,
				IdleConnTimeout:       cfg.CLIProxyIdleConnTimeout,
				MaxIdleConns:          cfg.CLIProxyMaxIdleConns,
				MaxIdleConnsPerHost:   cfg.CLIProxyMaxIdleConnsPerHost,
				BreakerEnabled:        cfg.CLIProxyBreakerEnabled,
				BreakerInterval:       cfg.CLIProxyBreakerInterval,
				BreakerOpenTimeout:    cfg.CLIProxyBreakerOpenTimeout,
				BreakerFailureCount:   cfg.CLIProxyBreakerFailureCount,
				BreakerHalfOpenMax:    cfg.CLIProxyBreakerHalfOpenMax,
			},
		)
		irisClient := iris.NewClient(cfg.IrisBaseURL, cfg.IrisBotToken, logger, iris.ClientOptions{
			Transport:             cfg.IrisTransport,
			Timeout:               cfg.IrisClientTimeout,
			DialTimeout:           cfg.IrisDialTimeout,
			ResponseHeaderTimeout: cfg.IrisResponseHeaderTimeout,
			IdleConnTimeout:       cfg.IrisIdleConnTimeout,
			MaxIdleConns:          cfg.IrisMaxIdleConns,
			MaxIdleConnsPerHost:   cfg.IrisMaxIdleConnsPerHost,
		})
		memoryClient := memoryhttp.NewClient(cfg.MemoryServiceBaseURL, cfg.MemoryServiceToken, memoryhttp.ClientOptions{
			Timeout: cfg.MemoryServiceTimeout,
			Logger:  logger,
		})
		publisher := &capturePublisherAdapter{publisher: memoryqueue.NewPublisher(valkeyClient, cfg.MemoryCaptureStreamKey)}
		contextClient := &botMemoryContextClient{client: memoryClient, includeKnowledge: cfg.HololiveCorpusEnabled}
		adminAuditLog := admin.NewValkeyAuditLog(valkeyClient, cfg.AdminAuditMaxEntries, cfg.AdminAuditRetention)
		adminMemoryClient := &botAdminMemoryClient{client: memoryClient, adminToken: cfg.AdminToken}
		var adminAuthorizer *admin.Authorizer
		if cfg.AdminEnabled {
			adminAuthorizer = admin.NewAuthorizer(cfg.AdminToken, cfg.AdminUserIDs, cfg.AdminUserRoles, admin.NewRateLimiter(cfg.AdminRateLimit, cfg.AdminRateWindow))
		}

		botService, err := bot.NewService(sessionStore, contextClient, publisher, cliproxyClient, irisClient, guard, msgProvider, promptStore, metrics, bot.Options{
			BaseContext:       ctx,
			GenerationTimeout: cfg.CLIProxyTimeout,
			CaptureTimeout:    cfg.IndexingTimeout,
			CaptureWorkers:    cfg.MemoryIndexWorkers,
			CaptureQueueSize:  cfg.MemoryIndexQueueSize,
			CaptureRateLimit:  cfg.MemoryIndexRateLimit,
			CaptureRateBurst:  cfg.MemoryIndexRateBurst,
			Admin: &bot.AdminOptions{
				RoomIDs:    append([]string(nil), cfg.AdminRoomIDs...),
				Authorizer: adminAuthorizer,
				Runtime: admin.RuntimeSummary{
					TraceConfigured:    strings.TrimSpace(cfg.OTelExporterEndpoint) != "",
					MetricsEnabled:     metrics != nil,
					GuardEnabled:       cfg.GuardEnabled,
					WebhookWorkerCount: cfg.WebhookWorkerCount,
					WebhookQueueSize:   cfg.WebhookQueueSize,
					SessionMaxTurns:    cfg.SessionMaxTurns,
					MemoryTopK:         cfg.MemoryTopK,
					MemoryContextLimit: cfg.MemoryContextLimit,
					HandlerTimeout:     cfg.WebhookHandlerTimeout.String(),
					ShutdownTimeout:    cfg.HTTPShutdownTimeout.String(),
					MemoryIndexTimeout: cfg.IndexingTimeout.String(),
					IrisRequireHTTP2:   cfg.IrisRequireHTTP2,
					Transport:          cfg.IrisTransport,
				},
				DependencyStatus: func(checkCtx context.Context) (admin.DependencyStatus, []string) {
					report := admin.DependencyStatus{}
					var problems []string
					if valkeyClient != nil && valkeyClient.Do(checkCtx, valkeyClient.B().Ping().Build()).Error() == nil {
						report.Valkey = true
					} else {
						problems = append(problems, "valkey")
					}
					if memoryClient != nil && memoryClient.Ping(checkCtx) {
						report.MemoryService = true
					} else {
						problems = append(problems, "memory-service")
					}
					if irisClient != nil && irisClient.Ping(checkCtx) {
						report.Iris = true
					} else {
						problems = append(problems, "iris")
					}
					return report, problems
				},
				Audit:  adminAuditLog,
				Memory: adminMemoryClient,
			},
		}, logger)
		if err != nil {
			return nil, nil, nil, fmt.Errorf("create bot service: %w", err)
		}
		return botService, irisClient, memoryClient, nil
	}
)

//nolint:funlen // app wiring intentionally keeps boot sequence in one place
func New(ctx context.Context, cfg *config.Config) (*App, error) {
	logger, logCloser, err := newLogger(cfg.LogLevel, cfg.LogFormat, cfg.LogDir, cfg.LogFile)
	if err != nil {
		return nil, fmt.Errorf("create logger: %w", err)
	}
	var metrics *observability.Metrics
	if cfg.MetricsEnabled {
		metrics = newMetrics()
	}
	traceShutdown, err := observability.SetupTracing(ctx, observability.TracingConfig{
		ServiceName:      cfg.OTelServiceName,
		ServiceVersion:   cfg.OTelServiceVersion,
		Environment:      cfg.OTelEnvironment,
		ExporterEndpoint: cfg.OTelExporterEndpoint,
		ExporterInsecure: cfg.OTelExporterInsecure,
		SampleRatio:      cfg.OTelTraceSampleRatio,
	})
	if err != nil {
		if logCloser != nil {
			_ = logCloser.Close()
		}
		return nil, fmt.Errorf("setup tracing: %w", err)
	}
	closeLogger := func() {
		if logCloser != nil {
			_ = logCloser.Close()
		}
	}

	valkeyClient, err := createValkeyClient(cfg.ValkeyURL, cfg.ValkeyDisableCache)
	if err != nil {
		closeLogger()
		_ = traceShutdown(context.Background())
		return nil, fmt.Errorf("create valkey client: %w", err)
	}
	if pingErr := valkeyClient.Do(ctx, valkeyClient.B().Ping().Build()).Error(); pingErr != nil {
		valkeyClient.Close()
		closeLogger()
		_ = traceShutdown(context.Background())
		return nil, fmt.Errorf("ping valkey: %w", pingErr)
	}

	msgProvider, err := messageprovider.NewFromPath(cfg.MessagesPath)
	if err != nil {
		valkeyClient.Close()
		closeLogger()
		_ = traceShutdown(context.Background())
		return nil, fmt.Errorf("load messages: %w", err)
	}
	if requireErr := msgProvider.Require(
		"bot.usage",
		"bot.admin.usage",
		"bot.reset.done",
		"bot.errors.generation_failed",
		"bot.errors.safety_blocked",
		"bot.errors.template_failed",
		"bot.errors.session_reset_failed",
		"bot.errors.answer_blocked",
		"bot.admin.errors.disabled",
		"bot.admin.errors.room_only",
		"bot.admin.errors.forbidden",
		"bot.admin.errors.invalid",
		"bot.admin.errors.rate_limited",
		"bot.admin.errors.unavailable",
	); requireErr != nil {
		valkeyClient.Close()
		closeLogger()
		_ = traceShutdown(context.Background())
		return nil, fmt.Errorf("require bot messages: %w", requireErr)
	}

	promptStore, err := prompt.NewStoreFromPath(cfg.PromptsPath)
	if err != nil {
		valkeyClient.Close()
		closeLogger()
		_ = traceShutdown(context.Background())
		return nil, fmt.Errorf("load prompts: %w", err)
	}
	if requireErr := promptStore.RequireStatic("bot.system", "bot.final_output_rules"); requireErr != nil {
		valkeyClient.Close()
		closeLogger()
		_ = traceShutdown(context.Background())
		return nil, fmt.Errorf("require static bot prompts: %w", requireErr)
	}
	if requireErr := promptStore.Require(
		"bot.memory.header",
		"bot.memory.item",
		"bot.memory.item_with_body",
		"bot.knowledge.header",
		"bot.knowledge.item",
		"bot.knowledge.item_with_body",
	); requireErr != nil {
		valkeyClient.Close()
		closeLogger()
		_ = traceShutdown(context.Background())
		return nil, fmt.Errorf("require dynamic bot prompts: %w", requireErr)
	}

	sessionStore := session.NewStore(valkeyClient, cfg.SessionTTL, cfg.SessionMaxTurns)
	handler, irisClient, memoryClient, err := buildBotService(ctx, cfg, logger, metrics, valkeyClient, msgProvider, promptStore)
	if err != nil {
		valkeyClient.Close()
		closeLogger()
		_ = traceShutdown(context.Background())
		return nil, fmt.Errorf("build bot service: %w", err)
	}

	//nolint:contextcheck // webhook internals manage worker/request contexts separately from app startup
	webhook := iris.NewWebhookHandler(cfg.IrisWebhookToken, handler, valkeyClient, logger, metrics, iris.WebhookHandlerOptions{
		WorkerCount:    cfg.WebhookWorkerCount,
		QueueSize:      cfg.WebhookQueueSize,
		EnqueueTimeout: cfg.WebhookEnqueueTimeout,
		HandlerTimeout: cfg.WebhookHandlerTimeout,
		RequireHTTP2:   cfg.IrisRequireHTTP2,
		DedupTTL:       cfg.WebhookDedupTTL,
		DedupTimeout:   cfg.WebhookDedupTimeout,
		MaxBodyBytes:   cfg.WebhookMaxBodyBytes,
	})

	var botCloser interface{ Close() error }
	if closer, ok := handler.(interface{ Close() error }); ok {
		botCloser = closer
	}

	app := &App{
		cfg:           cfg,
		logger:        logger,
		logCloser:     logCloser,
		webhook:       webhook,
		botCloser:     botCloser,
		metrics:       metrics,
		traceShutdown: traceShutdown,
		startedAt:     time.Now().UTC(),
		sessionStore:  sessionStore,
		readyCache:    NewReadyStatusCache(cfg.ReadyCacheTTL),
		irisClient:    irisClient,
		memoryClient:  memoryClient,
		valkeyClient:  valkeyClient,
	}
	app.server = &http.Server{
		Addr:              fmt.Sprintf(":%d", cfg.ServerPort),
		Handler:           h2c.NewHandler(app.routes(), &http2.Server{}),
		ReadHeaderTimeout: cfg.HTTPReadHeaderTimeout,
		IdleTimeout:       cfg.HTTPIdleTimeout,
	}
	return app, nil
}

func (a *App) Run(ctx context.Context) error {
	errCh := make(chan error, 1)
	go func() {
		a.logger.Info("starting bot server", slog.Int("port", a.cfg.ServerPort))
		if err := a.server.ListenAndServe(); err != nil && !errors.Is(err, http.ErrServerClosed) {
			errCh <- err
			return
		}
		errCh <- nil
	}()

	select {
	case <-ctx.Done():
		shutdownCtx, cancel := context.WithTimeout(context.Background(), a.cfg.HTTPShutdownTimeout)
		defer cancel()
		return a.Close(shutdownCtx)
	case err := <-errCh:
		return err
	}
}

func (a *App) Close(ctx context.Context) error {
	var errs []string
	if a.webhook != nil {
		if err := a.webhook.Close(); err != nil {
			errs = append(errs, err.Error())
		}
	}
	if a.botCloser != nil {
		if err := a.botCloser.Close(); err != nil {
			errs = append(errs, err.Error())
		}
	}
	if a.server != nil {
		if err := a.server.Shutdown(ctx); err != nil && !errors.Is(err, http.ErrServerClosed) {
			errs = append(errs, err.Error())
		}
	}
	if a.traceShutdown != nil {
		if err := a.traceShutdown(ctx); err != nil {
			errs = append(errs, err.Error())
		}
	}
	if a.logCloser != nil {
		if err := a.logCloser.Close(); err != nil {
			errs = append(errs, err.Error())
		}
	}
	if a.valkeyClient != nil {
		a.valkeyClient.Close()
	}
	if len(errs) > 0 {
		return fmt.Errorf("close app: %s", strings.Join(errs, "; "))
	}
	return nil
}

func (a *App) routes() http.Handler {
	mux := http.NewServeMux()
	mux.Handle(iris.PathWebhook, a.webhook)
	if a.metrics != nil && (a.cfg == nil || a.cfg.MetricsPublicEnabled) {
		mux.Handle("/metrics", a.metrics.Handler())
	}
	if a.cfg != nil && a.cfg.AdminEnabled && a.sessionStore != nil {
		adminLimiter := admin.NewRateLimiter(a.cfg.AdminRateLimit, a.cfg.AdminRateWindow)
		adminAuthorizer := admin.NewAuthorizer(a.cfg.AdminToken, a.cfg.AdminUserIDs, a.cfg.AdminUserRoles, adminLimiter)
		if a.metrics != nil {
			mux.Handle("/admin/metrics", adminAuthorizer.Wrap(admin.RoleViewer, a.metrics.Handler()))
		}
		mux.Handle("/admin/", admin.NewHandlerWithAuthorizer(adminAuthorizer, a.startedAt, func(ctx context.Context) admin.StatusResponse {
			deps, problems := a.dependencyStatus(ctx)
			status := "ready"
			if len(problems) > 0 {
				status = "degraded"
			}
			return admin.StatusResponse{
				Status:       status,
				Dependencies: deps,
				Runtime: admin.RuntimeSummary{
					TraceConfigured:    strings.TrimSpace(a.cfg.OTelExporterEndpoint) != "",
					MetricsEnabled:     a.metrics != nil,
					GuardEnabled:       a.cfg.GuardEnabled,
					WebhookWorkerCount: a.cfg.WebhookWorkerCount,
					WebhookQueueSize:   a.cfg.WebhookQueueSize,
					SessionMaxTurns:    a.cfg.SessionMaxTurns,
					MemoryTopK:         a.cfg.MemoryTopK,
					MemoryContextLimit: a.cfg.MemoryContextLimit,
					HandlerTimeout:     a.cfg.WebhookHandlerTimeout.String(),
					ShutdownTimeout:    a.cfg.HTTPShutdownTimeout.String(),
					MemoryIndexTimeout: a.cfg.IndexingTimeout.String(),
					IrisRequireHTTP2:   a.cfg.IrisRequireHTTP2,
					Transport:          a.cfg.IrisTransport,
				},
			}
		}, a.sessionStore, nil, admin.NewValkeyAuditLog(a.valkeyClient, a.cfg.AdminAuditMaxEntries, a.cfg.AdminAuditRetention)))
	}
	RegisterHealthRoutes(mux, HealthRoutesOptions{
		DependencyStatus:       a.cachedDependencyStatus,
		ReadyTimeout:           2 * time.Second,
		ReadyIncludeDependency: false,
	})
	return otelhttp.NewHandler(mux, "http.server",
		otelhttp.WithFilter(func(r *http.Request) bool {
			switch r.URL.Path {
			case iris.PathHealth, iris.PathReady, "/metrics":
				return false
			default:
				return true
			}
		}),
	)
}

func (a *App) dependencyStatus(ctx context.Context) (admin.DependencyStatus, []string) {
	return EvaluateDependencyStatus(ctx,
		DependencyCheck{
			name: "valkey",
			ok: func(checkCtx context.Context) bool {
				return a.valkeyClient != nil && a.valkeyClient.Do(checkCtx, a.valkeyClient.B().Ping().Build()).Error() == nil
			},
			mark: func(report *admin.DependencyStatus) { report.Valkey = true },
		},
		DependencyCheck{
			name: "memory-service",
			ok: func(checkCtx context.Context) bool {
				return a.memoryClient != nil && a.memoryClient.Ping(checkCtx)
			},
			mark: func(report *admin.DependencyStatus) { report.MemoryService = true },
		},
		DependencyCheck{
			name: "iris",
			ok: func(checkCtx context.Context) bool {
				return a.irisClient != nil && a.irisClient.Ping(checkCtx)
			},
			mark: func(report *admin.DependencyStatus) { report.Iris = true },
		},
	)
}

func (a *App) cachedDependencyStatus(ctx context.Context) (admin.DependencyStatus, []string) {
	return CachedDependencyStatus(ctx, a.readyCache, a.dependencyStatus)
}

func mapHits(hits []memorytransport.SearchHit) []bot.MemoryHit {
	if len(hits) == 0 {
		return nil
	}
	out := make([]bot.MemoryHit, 0, len(hits))
	for _, hit := range hits {
		out = append(out, bot.MemoryHit{ID: hit.ID, Score: hit.Score})
	}
	return out
}

func mapRecords(records []memorytransport.Record) []bot.MemoryRecord {
	if len(records) == 0 {
		return nil
	}
	out := make([]bot.MemoryRecord, 0, len(records))
	for _, record := range records {
		out = append(out, bot.MemoryRecord{
			ID:         record.ID,
			Title:      record.Title,
			Summary:    record.Summary,
			Body:       record.Body,
			Importance: record.Importance,
			CreatedAt:  record.CreatedAt,
			UpdatedAt:  record.UpdatedAt,
		})
	}
	return out
}

func newLogger(level slog.Level, format, dir, fileName string) (*slog.Logger, io.Closer, error) {
	if strings.TrimSpace(dir) == "" {
		dir = "logs"
	}
	if strings.TrimSpace(fileName) == "" {
		fileName = "bot.log"
	}
	if err := os.MkdirAll(dir, 0o755); err != nil {
		return nil, nil, fmt.Errorf("create log dir: %w", err)
	}
	logFile, err := os.OpenFile(filepath.Join(dir, fileName), os.O_CREATE|os.O_APPEND|os.O_WRONLY, 0o644)
	if err != nil {
		return nil, nil, fmt.Errorf("open log file: %w", err)
	}
	writer := io.MultiWriter(os.Stdout, logFile)
	var handler slog.Handler
	switch strings.ToLower(strings.TrimSpace(format)) {
	case "", "json":
		handler = slog.NewJSONHandler(writer, &slog.HandlerOptions{Level: level})
	default:
		handler = slog.NewTextHandler(writer, &slog.HandlerOptions{Level: level})
	}
	return slog.New(handler), logFile, nil
}

func WriteJSON(w http.ResponseWriter, status int, payload any) {
	w.Header().Set("Content-Type", "application/json")
	w.WriteHeader(status)
	_ = jsonx.NewEncoder(w).Encode(payload)
}

func writeJSON(w http.ResponseWriter, status int, payload any) {
	WriteJSON(w, status, payload)
}

func newValkeyClient(rawURL string, disableCache bool) (valkey.Client, error) {
	u, err := url.Parse(strings.TrimSpace(rawURL))
	if err != nil {
		return nil, fmt.Errorf("parse valkey url: %w", err)
	}
	if u.Host == "" {
		return nil, fmt.Errorf("valkey url missing host")
	}
	addr := u.Host
	if !strings.Contains(addr, ":") {
		addr += ":6379"
	}
	db := 0
	if trimmedPath := strings.TrimPrefix(u.Path, "/"); trimmedPath != "" {
		db, err = strconv.Atoi(trimmedPath)
		if err != nil {
			return nil, fmt.Errorf("parse valkey db: %w", err)
		}
	}
	var tlsConfig *tls.Config
	if strings.EqualFold(u.Scheme, "rediss") {
		host, _, splitErr := net.SplitHostPort(addr)
		if splitErr != nil {
			host = addr
		}
		tlsConfig = &tls.Config{MinVersion: tls.VersionTLS12, ServerName: host}
	}
	opts := valkey.ClientOption{InitAddress: []string{addr}, DisableCache: disableCache, SelectDB: db, TLSConfig: tlsConfig}
	if u.User != nil {
		opts.Username = u.User.Username()
		password, _ := u.User.Password()
		opts.Password = password
	}
	return valkey.NewClient(opts)
}

func NewLoggerForReuse(level slog.Level, format, dir, fileName string) (*slog.Logger, io.Closer, error) {
	return newLogger(level, format, dir, fileName)
}

func NewValkeyClientForReuse(rawURL string, disableCache bool) (valkey.Client, error) {
	return newValkeyClient(rawURL, disableCache)
}
