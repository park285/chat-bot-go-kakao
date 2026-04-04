package app

import (
	"context"
	"crypto/tls"
	"database/sql"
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

	//revive:disable-next-line:blank-imports pgx stdlib 드라이버 등록이 필요하다.
	_ "github.com/jackc/pgx/v5/stdlib"
	"github.com/lmittmann/tint"
	iris "github.com/park285/iris-client-go/iris"
	"github.com/valkey-io/valkey-go"
	"go.opentelemetry.io/contrib/instrumentation/net/http/otelhttp"
	"golang.org/x/net/http2"
	"golang.org/x/net/http2/h2c"
	"gopkg.in/natefinch/lumberjack.v2"
	"gopkg.in/yaml.v3"

	"github.com/kapu/chat-bot-go-kakao/internal/admin"
	"github.com/kapu/chat-bot-go-kakao/internal/beopmang"
	"github.com/kapu/chat-bot-go-kakao/internal/bot"
	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/dbpool"
	"github.com/kapu/chat-bot-go-kakao/internal/gemini"
	jsonx "github.com/kapu/chat-bot-go-kakao/internal/json"
	"github.com/kapu/chat-bot-go-kakao/internal/lawbot"
	"github.com/kapu/chat-bot-go-kakao/internal/lawindex"
	"github.com/kapu/chat-bot-go-kakao/internal/memoryhttp"
	"github.com/kapu/chat-bot-go-kakao/internal/memoryqueue"
	"github.com/kapu/chat-bot-go-kakao/internal/memorytransport"
	"github.com/kapu/chat-bot-go-kakao/internal/messageprovider"
	"github.com/kapu/chat-bot-go-kakao/internal/observability"
	"github.com/kapu/chat-bot-go-kakao/internal/prompt"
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
	irisClient    *iris.H2CClient
	memoryClient  *memoryhttp.Client
	valkeyClient  valkey.Client
	quotaDB       *sql.DB
}

var logKoreaStandardTime = time.FixedZone("KST", 9*60*60)

type appSessionManager interface {
	Load(ctx context.Context, roomID, threadID, userID string) (session.Session, error)
	Reset(ctx context.Context, roomID, threadID, userID string) error
}

type botMemoryContextClient struct {
	client *memoryhttp.Client
}

func (c *botMemoryContextClient) LoadContext(ctx context.Context, roomID, threadID, userID, query string) (bot.MemoryContext, error) {
	resp, err := c.client.LoadContext(ctx, memorytransport.ContextRequest{
		RoomID:   roomID,
		ThreadID: threadID,
		UserID:   userID,
		Query:    query,
	})
	if err != nil {
		return bot.MemoryContext{}, fmt.Errorf("load bot memory context: %w", err)
	}

	return bot.MemoryContext{
		PersonalHits:    mapHits(resp.Personal.Hits),
		PersonalRecords: mapRecords(resp.Personal.Records),
	}, nil
}

func (c *botMemoryContextClient) ResetMemory(ctx context.Context, roomID, userID string) error {
	_, err := c.client.ResetMemory(ctx, memorytransport.ResetRequest{
		RoomID: roomID,
		UserID: userID,
	})
	if err != nil {
		return fmt.Errorf("reset bot memory: %w", err)
	}

	return nil
}

func (c *botMemoryContextClient) IsMemoryEnabled(ctx context.Context, userID string) (bool, error) {
	resp, err := c.client.GetMemoryPreference(ctx, memorytransport.PreferenceRequest{
		UserID: userID,
	})
	if err != nil {
		return true, fmt.Errorf("get memory preference: %w", err)
	}

	return resp.MemoryEnabled, nil
}

func (c *botMemoryContextClient) SetMemoryEnabled(ctx context.Context, userID string, enabled bool) error {
	_, err := c.client.SetMemoryPreference(ctx, memorytransport.SetPreferenceRequest{
		UserID:        userID,
		MemoryEnabled: enabled,
	})
	if err != nil {
		return fmt.Errorf("set memory preference: %w", err)
	}

	return nil
}

type botAdminMemoryClient struct {
	client     *memoryhttp.Client
	adminToken string
}

func (c *botAdminMemoryClient) ListMemories(ctx context.Context, adminUserID, roomID, userID string, limit int) (bot.AdminMemoryListResult, error) {
	if c == nil || c.client == nil {
		return bot.AdminMemoryListResult{}, errors.New("memory admin client unavailable")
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
		return errors.New("memory admin client unavailable")
	}

	if err := c.client.DeleteAdminMemory(ctx, c.adminToken, adminUserID, id); err != nil {
		return fmt.Errorf("delete admin memory: %w", err)
	}

	return nil
}

func (c *botAdminMemoryClient) MigrateMemoryScope(ctx context.Context, adminUserID, roomID, userID string) (bot.AdminMemoryMigrationResult, error) {
	if c == nil || c.client == nil {
		return bot.AdminMemoryMigrationResult{}, errors.New("memory admin client unavailable")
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
		return nil, errors.New("memory admin client unavailable")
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
		return errors.New("memory admin client unavailable")
	}

	if err := c.client.RequeueAdminCaptureDLQ(ctx, c.adminToken, adminUserID, id); err != nil {
		return fmt.Errorf("requeue admin capture dlq: %w", err)
	}

	return nil
}

type capturePublisherAdapter struct {
	publisher *memoryqueue.Publisher
}

func (p *capturePublisherAdapter) Publish(ctx context.Context, input *bot.MemoryCaptureRequest) error {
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
	newMetrics            = observability.NewMetrics
	createValkeyClient    = newValkeyClient
	buildBotRuntimeForApp = buildBotRuntime
)

func New(ctx context.Context, cfg *config.Config) (*App, error) {
	runtime, err := BuildRuntimeBootstrap(ctx, cfg)
	if err != nil {
		return nil, fmt.Errorf("build runtime bootstrap: %w", err)
	}

	logger, logCloser, metrics := runtime.Logger, runtime.LogCloser, runtime.Metrics
	traceShutdown, valkeyClient := runtime.TraceShutdown, runtime.ValkeyClient

	msgProvider, promptStore, err := loadBotStores(cfg)
	if err != nil {
		CloseRuntimeOnInitError(ctx, runtime, logger)
		return nil, fmt.Errorf("load bot stores: %w", err)
	}

	lawProvider := buildLawProvider(cfg, logger)
	lawSystemPrompt, lawKeywordExtractionPrompt, lawNoResultsMsg := loadLawPrompts()

	sessionStore := session.NewStore(valkeyClient, cfg.SessionTTL, cfg.SessionMaxTurns)

	quotaDB := openQuotaDB(ctx, cfg.DatabaseURL, cfg, logger)

	closeQuotaDB := func() {
		if quotaDB != nil {
			if closeErr := quotaDB.Close(); closeErr != nil {
				logger.Warn("quota_db_close_failed", slog.Any("error", closeErr))
			}
		}
	}

	botRuntime, err := buildBotRuntimeForApp(&botBuildInput{
		Ctx:                        ctx,
		Cfg:                        cfg,
		Logger:                     logger,
		Metrics:                    metrics,
		ValkeyClient:               valkeyClient,
		SessionStore:               sessionStore,
		MsgProvider:                msgProvider,
		PromptStore:                promptStore,
		QuotaDB:                    quotaDB,
		LawProvider:                lawProvider,
		LawSystemPrompt:            lawSystemPrompt,
		LawKeywordExtractionPrompt: lawKeywordExtractionPrompt,
		LawNoResultsMsg:            lawNoResultsMsg,
	})
	if err != nil {
		closeQuotaDB()
		CloseRuntimeOnInitError(ctx, runtime, logger)

		return nil, fmt.Errorf("build bot service: %w", err)
	}

	wh, err := buildIrisWebhookHandler(ctx, logger, metrics, valkeyClient, cfg, botRuntime.Handler)
	if err != nil {
		closeQuotaDB()
		CloseRuntimeOnInitError(ctx, runtime, logger)

		return nil, fmt.Errorf("create iris webhook handler: %w", err)
	}

	return newApp(cfg, logger, logCloser, traceShutdown, sessionStore, valkeyClient, wh, botRuntime.Service, botRuntime.IrisClient, botRuntime.MemoryClient, metrics, quotaDB), nil
}

func buildIrisWebhookHandler(ctx context.Context, logger *slog.Logger, metrics *observability.Metrics, valkeyClient valkey.Client, cfg *config.Config, handler iris.MessageHandler) (*iris.WebhookHandler, error) {
	webhookOptions := []iris.HandlerOption{
		iris.WithWebhookToken(strings.TrimSpace(cfg.IrisWebhookToken)),
		iris.WithWebhookLogger(logger),
		iris.WithContext(ctx),
		iris.WithMetrics(metrics),
		iris.WithWorkerCount(cfg.WebhookWorkerCount),
		iris.WithQueueSize(cfg.WebhookQueueSize),
		iris.WithEnqueueTimeout(cfg.WebhookEnqueueTimeout),
		iris.WithHandlerTimeout(cfg.WebhookHandlerTimeout),
		iris.WithRequireHTTP2(cfg.IrisRequireHTTP2),
		iris.WithDedupTTL(cfg.WebhookDedupTTL),
		iris.WithDedupTimeout(cfg.WebhookDedupTimeout),
		iris.WithMaxBodyBytes(cfg.WebhookMaxBodyBytes),
	}

	if valkeyClient != nil {
		webhookOptions = append(webhookOptions, iris.WithValkeyDedup(valkeyClient))
	}

	wh, err := iris.NewWebhookHandler(handler, webhookOptions...)
	if err != nil {
		return nil, fmt.Errorf("new iris webhook handler: %w", err)
	}

	return wh, nil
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
	}

	app.server = newBotHTTPServer(cfg, app.routes())

	return app
}

func buildLawProvider(cfg *config.Config, logger *slog.Logger) *lawbot.Provider {
	if cfg == nil || strings.TrimSpace(cfg.LawBotBeopmangURL) == "" {
		return nil
	}

	beopmangClient := beopmang.NewClient(cfg.LawBotBeopmangURL, &http.Client{Timeout: 3 * time.Minute})
	provider := lawbot.NewProvider(beopmangClient, cfg.LawBotMaxArticles, cfg.LawBotMaxCases, logger)

	if resolver := loadLawIndexResolver(logger); resolver != nil {
		provider.SetResolver(resolver)
		logger.Info("law_index_resolver_enabled")
	} else {
		logger.Warn("law_index_resolver_disabled")
	}

	return provider
}

func loadLawIndexResolver(logger *slog.Logger) lawbot.LawNameResolver {
	for _, path := range []string{"configs/law-index", filepath.Join("..", "..", "configs", "law-index")} {
		index, err := lawindex.LoadIndex(path)
		if err != nil {
			continue
		}

		return lawindex.NewResolver(index)
	}

	if logger != nil {
		logger.Warn("law_index_unavailable")
	}

	return nil
}

//nolint:gocritic // nonamedreturns 린터와의 충돌을 회피한다.
func loadLawPrompts() (string, string, string) {
	promptPaths := []string{"configs/prompts.law.yml", filepath.Join("..", "..", "configs", "prompts.law.yml")}

	var body []byte

	var err error

	for _, promptPath := range promptPaths {
		//nolint:gosec // 프롬프트 경로는 코드에서 하드코딩된 상수 후보 목록이다.
		body, err = os.ReadFile(promptPath)
		if err == nil {
			break
		}
	}

	if err != nil {
		return "", "", ""
	}

	var cfg struct {
		Law struct {
			System            string `yaml:"system"`
			KeywordExtraction string `yaml:"keyword_extraction"`
			NoResults         string `yaml:"no_results"`
		} `yaml:"law"`
	}

	if err := yaml.Unmarshal(body, &cfg); err != nil {
		return "", "", ""
	}

	return cfg.Law.System, cfg.Law.KeywordExtraction, cfg.Law.NoResults
}

var requiredBotMessageKeys = []string{
	"bot.usage",
	"bot.admin.usage",
	"bot.reset.done",
	"bot.sim.reset.done",
	"bot.sim.terminal.done",
	"bot.sim.save.empty",
	"bot.sim.save.done",
	"bot.sim.save.recommended",
	"bot.sim.errors.state_update_failed",
	"bot.hangang.error",
	"bot.errors.generation_failed",
	"bot.errors.safety_blocked",
	"bot.errors.template_failed",
	"bot.errors.session_reset_failed",
	"bot.errors.answer_blocked",
	"bot.errors.already_processing",
	"bot.image.usage",
	"bot.image.waiting",
	"bot.image.download_failed",
	"bot.image.vision_unavailable",
	"bot.draw.usage",
	"bot.draw.unavailable",
	"bot.draw.failed",
	"bot.draw.no_image",
	"bot.draw.image_send_failed",
	"bot.draw.quota_unavailable",
	"bot.draw.quota_exceeded",
	"bot.draw.quota_remaining",
	"bot.admin.errors.disabled",
	"bot.admin.errors.room_only",
	"bot.admin.errors.forbidden",
	"bot.admin.errors.invalid",
	"bot.admin.errors.rate_limited",
	"bot.admin.errors.unavailable",
	"bot.notify.progress",
	"bot.notify.progress_extended",
	"bot.convert.usage",
}

var requiredDynamicBotPromptKeys = []string{
	"bot.time_context",
	"bot.memory.header",
	"bot.memory.item",
	"bot.memory.item_with_body",
	"sim.time_context",
	"sim.state.header",
	"sim.state.item",
	"sim.save.system",
	"sim.save.user",
	"sim.state_update.system",
	"sim.state_update.user",
}

func loadBotStores(cfg *config.Config) (*messageprovider.Provider, *prompt.Store, error) {
	msgProvider, err := messageprovider.NewFromPath(cfg.MessagesPath)
	if err != nil {
		return nil, nil, fmt.Errorf("load messages: %w", err)
	}

	if requireErr := msgProvider.Require(requiredBotMessageKeys...); requireErr != nil {
		return nil, nil, fmt.Errorf("require bot messages: %w", requireErr)
	}

	promptStore, err := prompt.NewStoreFromPath(cfg.PromptsPath)
	if err != nil {
		return nil, nil, fmt.Errorf("load prompts: %w", err)
	}

	if requireErr := promptStore.RequireStatic("bot.system", "bot.final_output_rules", "sim.system", "sim.final_output_rules"); requireErr != nil {
		return nil, nil, fmt.Errorf("require static bot prompts: %w", requireErr)
	}

	if requireErr := promptStore.Require(requiredDynamicBotPromptKeys...); requireErr != nil {
		return nil, nil, fmt.Errorf("require dynamic bot prompts: %w", requireErr)
	}

	return msgProvider, promptStore, nil
}

func newBotHTTPServer(cfg *config.Config, handler http.Handler) *http.Server {
	return &http.Server{
		Addr:              fmt.Sprintf(":%d", cfg.ServerPort),
		Handler:           h2c.NewHandler(handler, &http2.Server{}),
		ReadHeaderTimeout: cfg.HTTPReadHeaderTimeout,
		ReadTimeout:       cfg.HTTPReadTimeout,
		WriteTimeout:      cfg.HTTPWriteTimeout,
		IdleTimeout:       cfg.HTTPIdleTimeout,
	}
}

func (a *App) Run(ctx context.Context) error {
	errCh := make(chan error, 1)

	go func() {
		a.logger.Info("bot_server_started", slog.Int("port", a.cfg.ServerPort))

		if err := a.server.ListenAndServe(); err != nil && !errors.Is(err, http.ErrServerClosed) {
			errCh <- err
			return
		}

		errCh <- nil
	}()

	select {
	case <-ctx.Done():
		shutdownCtx, cancel := context.WithTimeout(context.WithoutCancel(ctx), a.cfg.HTTPShutdownTimeout)
		defer cancel()

		if err := a.Close(shutdownCtx); err != nil {
			return fmt.Errorf("close app after run context cancellation: %w", err)
		}

		return nil
	case err := <-errCh:
		return err
	}
}

//nolint:gocognit // Shutdown sequence checks each resource individually so all errors are surfaced.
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

	if a.quotaDB != nil {
		if err := a.quotaDB.Close(); err != nil {
			errs = append(errs, err.Error())
		}
	}

	errs = append(errs, CollectRuntimeTailCloseErrors(ctx, a.traceShutdown, a.logCloser, func() {
		if a.valkeyClient != nil {
			a.valkeyClient.Close()
		}
	})...)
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
			status := a.dependencyStatus(ctx)
			return admin.BuildStatusResponse(a.cfg, a.metrics, status.Deps, status.Problems)
		}, a.sessionStore, nil, admin.NewValkeyAuditLog(a.valkeyClient, a.cfg.AdminAuditMaxEntries, a.cfg.AdminAuditRetention)))
	}

	RegisterHealthRoutes(mux, HealthRoutesOptions{
		DependencyStatus: func(ctx context.Context) (admin.DependencyStatus, []string) {
			status := a.cachedDependencyStatus(ctx)
			return status.Deps, status.Problems
		},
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

func (a *App) dependencyStatus(ctx context.Context) DependencyStatusSnapshot {
	checks := []DependencyCheck{
		NewValkeyDependencyCheck(a.valkeyClient),
		NewBoolPingDependencyCheck("memory-service", a.memoryClient, func(report *admin.DependencyStatus) { report.MemoryService = true }),
		NewBoolPingDependencyCheck("iris", a.irisClient, func(report *admin.DependencyStatus) { report.Iris = true }),
	}

	// quota DB가 설정되어 있으면 ping 체크를 추가한다.
	if a.quotaDB != nil {
		checks = append(checks, NewDependencyCheck("quota-db", func(checkCtx context.Context) bool {
			return a.quotaDB.PingContext(checkCtx) == nil
		}, func(report *admin.DependencyStatus) {
			report.QuotaDB = true
		}))
	}

	return EvaluateDependencyStatus(ctx, checks...)
}

func (a *App) cachedDependencyStatus(ctx context.Context) DependencyStatusSnapshot {
	return CachedDependencyStatus(ctx, a.readyCache, a.dependencyStatus)
}

func openQuotaDB(ctx context.Context, databaseURL string, cfg *config.Config, logger *slog.Logger) *sql.DB {
	if databaseURL == "" {
		return nil
	}

	db, err := sql.Open("pgx", databaseURL)
	if err != nil {
		logger.Warn("quota_db_open_failed", slog.Any("error", err))

		return nil
	}

	// config에 정의된 DB pool 설정을 적용한다.
	dbpool.Configure(db, dbpool.PoolConfig{
		MaxOpenConns:    cfg.DatabaseMaxOpenConns,
		MaxIdleConns:    cfg.DatabaseMaxIdleConns,
		ConnMaxLifetime: cfg.DatabaseConnMaxLifetime,
		ConnMaxIdleTime: cfg.DatabaseConnMaxIdleTime,
	})

	if pingErr := db.PingContext(ctx); pingErr != nil {
		logger.Warn("quota_db_ping_failed", slog.Any("error", pingErr))

		if closeErr := db.Close(); closeErr != nil {
			logger.Warn("quota_db_close_failed", slog.Any("error", closeErr))
		}

		return nil
	}

	return db
}

func evaluateBotDependencyStatus(ctx context.Context, valkeyClient valkey.Client, memoryClient *memoryhttp.Client, irisClient *iris.H2CClient, quotaDB *sql.DB) DependencyStatusSnapshot {
	checks := []DependencyCheck{
		NewValkeyDependencyCheck(valkeyClient),
		NewBoolPingDependencyCheck("memory-service", memoryClient, func(report *admin.DependencyStatus) { report.MemoryService = true }),
		NewBoolPingDependencyCheck("iris", irisClient, func(report *admin.DependencyStatus) { report.Iris = true }),
	}

	if quotaDB != nil {
		checks = append(checks, NewDependencyCheck("quota-db", func(checkCtx context.Context) bool {
			return quotaDB.PingContext(checkCtx) == nil
		}, func(report *admin.DependencyStatus) {
			report.QuotaDB = true
		}))
	}

	return EvaluateDependencyStatus(ctx, checks...)
}

func buildGeminiClient(ctx context.Context, cfg *config.Config, promptStore *prompt.Store, logger *slog.Logger) (*gemini.Client, error) {
	var opts []gemini.ClientOption

	if cfg.GCPImageLocation != "" && cfg.GCPImageLocation != cfg.GCPLocation {
		imageAPI, err := gemini.NewImageModelAPI(ctx, cfg.GCPProject, cfg.GCPImageLocation, cfg.GeminiTimeout, logger)
		if err != nil {
			logger.Warn("gemini_image_model_api_init_failed", slog.Any("error", err))
		} else {
			opts = append(opts, gemini.WithImageModels(imageAPI))
		}
	}

	client, err := gemini.NewClient(
		ctx, cfg.GCPProject, cfg.GCPLocation,
		cfg.GeminiIndexModel, cfg.GeminiEmbeddingModel, cfg.GeminiEmbeddingDim,
		cfg.GeminiVisionModel, cfg.GeminiImageGenModel,
		cfg.GeminiTimeout, promptStore, logger,
		opts...,
	)
	if err != nil {
		return nil, fmt.Errorf("create gemini client: %w", err)
	}

	return client, nil
}

// imageCreatorIface mirrors bot.imageCreator for use in the app wiring layer.
type imageCreatorIface interface {
	GenerateImage(ctx context.Context, prompt, systemInstruction string) (*bot.DrawImageResult, error)
}

type geminiImageCreatorAdapter struct {
	client *gemini.Client
}

func (a *geminiImageCreatorAdapter) GenerateImage(ctx context.Context, userPrompt, systemInstruction string) (*bot.DrawImageResult, error) {
	result, err := a.client.GenerateImage(ctx, userPrompt, systemInstruction)
	if err != nil {
		return nil, fmt.Errorf("generate image: %w", err)
	}

	return &bot.DrawImageResult{
		Text:      result.Text,
		ImageData: result.ImageData,
		MIMEType:  result.MIMEType,
	}, nil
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
	for i := range records {
		out = append(out, bot.MemoryRecord{
			ID:         records[i].ID,
			Title:      records[i].Title,
			Summary:    records[i].Summary,
			Body:       records[i].Body,
			Tags:       records[i].Tags,
			Importance: records[i].Importance,
			CreatedAt:  records[i].CreatedAt,
			UpdatedAt:  records[i].UpdatedAt,
		})
	}

	return out
}

func newLogger(level slog.Level, _, dir, fileName string) (*slog.Logger, io.Closer, error) {
	if strings.TrimSpace(dir) == "" {
		dir = "logs"
	}

	if strings.TrimSpace(fileName) == "" {
		fileName = "bot.log"
	}

	if err := os.MkdirAll(dir, 0o750); err != nil {
		return nil, nil, fmt.Errorf("create log dir: %w", err)
	}

	logFile := &lumberjack.Logger{
		Filename:   filepath.Join(dir, fileName),
		MaxSize:    50,
		MaxBackups: 3,
		MaxAge:     14,
		Compress:   true,
	}

	writer := io.MultiWriter(os.Stdout, logFile)
	handler := tint.NewHandler(writer, &tint.Options{
		Level:      level,
		TimeFormat: time.RFC3339,
		AddSource:  true,
		NoColor:    true,
		ReplaceAttr: func(_ []string, attr slog.Attr) slog.Attr {
			if attr.Key != slog.TimeKey || attr.Value.Kind() != slog.KindTime {
				return attr
			}

			return slog.Attr{
				Key:   attr.Key,
				Value: slog.TimeValue(attr.Value.Time().In(logKoreaStandardTime)),
			}
		},
	})
	logger := slog.New(handler)
	slog.SetDefault(logger)
	logger.Info("file_logging_enabled", slog.String("path", logFile.Filename))

	return logger, logFile, nil
}

func WriteJSON(w http.ResponseWriter, status int, payload any) {
	w.Header().Set("Content-Type", "application/json")
	w.WriteHeader(status)

	if err := jsonx.NewEncoder(w).Encode(payload); err != nil {
		slog.Error("encode json response", "error", err)
	}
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
		return nil, errors.New("valkey url missing host")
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

	vc, err := valkey.NewClient(opts)
	if err != nil {
		return nil, fmt.Errorf("create valkey client: %w", err)
	}

	return vc, nil
}

func NewLoggerForReuse(level slog.Level, format, dir, fileName string) (*slog.Logger, io.Closer, error) {
	logger, closer, err := newLogger(level, format, dir, fileName)
	if err != nil {
		return nil, nil, fmt.Errorf("create reusable logger: %w", err)
	}

	return logger, closer, nil
}

func NewValkeyClientForReuse(rawURL string, disableCache bool) (valkey.Client, error) {
	vc, err := newValkeyClient(rawURL, disableCache)
	if err != nil {
		return nil, fmt.Errorf("create reusable valkey client: %w", err)
	}

	return vc, nil
}
