package app

import (
	"context"
	"crypto/tls"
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
	"sync"
	"time"

	"github.com/valkey-io/valkey-go"
	"go.opentelemetry.io/contrib/instrumentation/net/http/otelhttp"

	"github.com/kapu/chat-bot-go-kakao/internal/admin"
	"github.com/kapu/chat-bot-go-kakao/internal/bot"
	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/gemini"
	"github.com/kapu/chat-bot-go-kakao/internal/iris"
	jsonx "github.com/kapu/chat-bot-go-kakao/internal/json"
	"github.com/kapu/chat-bot-go-kakao/internal/memory"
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
	guard         appPromptGuard
	readyCache    *readyStatusCache

	valkeyClient valkey.Client
	memoryStore  appMemoryStore
}

type readyStatusCache struct {
	mu        sync.Mutex
	deps      admin.DependencyStatus
	problems  []string
	expiresAt time.Time
	ttl       time.Duration
}

func newReadyStatusCache(ttl time.Duration) *readyStatusCache {
	if ttl <= 0 {
		return nil
	}
	return &readyStatusCache{ttl: ttl}
}

func (c *readyStatusCache) Load(now time.Time) (admin.DependencyStatus, []string, bool) {
	if c == nil {
		return admin.DependencyStatus{}, nil, false
	}
	c.mu.Lock()
	defer c.mu.Unlock()
	if now.After(c.expiresAt) || c.expiresAt.IsZero() {
		return admin.DependencyStatus{}, nil, false
	}
	return c.deps, append([]string(nil), c.problems...), true
}

func (c *readyStatusCache) Store(now time.Time, deps admin.DependencyStatus, problems []string) {
	if c == nil {
		return
	}
	c.mu.Lock()
	defer c.mu.Unlock()
	c.deps = deps
	c.problems = append([]string(nil), problems...)
	c.expiresAt = now.Add(c.ttl)
}

type appMemoryStore interface {
	Ping(ctx context.Context) error
	Close()
	ListByScope(ctx context.Context, scopeKey string, limit int) ([]memory.Record, error)
	DeleteByID(ctx context.Context, id string) error
	MigrateScope(ctx context.Context, fromScope, toScope string) (memory.MigrationResult, error)
}

type appSessionManager interface {
	Load(ctx context.Context, roomID, threadID, userID string) (session.Session, error)
	Reset(ctx context.Context, roomID, threadID, userID string) error
	LoadPreferences(ctx context.Context, roomID, userID string) (session.Preferences, error)
	SaveCustomPrompt(ctx context.Context, roomID, userID, customPrompt string) (session.Preferences, error)
	ClearCustomPrompt(ctx context.Context, roomID, userID string) error
}

type appPromptGuard interface {
	EnsureSafe(input string) error
}

var (
	newMetrics         = observability.NewMetrics
	createValkeyClient = newValkeyClient
	newMemoryStore     = func(ctx context.Context, databaseURL string, embeddingDim int, opts memory.StoreOptions, logger *slog.Logger) (appMemoryStore, error) {
		return memory.NewStore(ctx, databaseURL, embeddingDim, opts, logger)
	}
	buildBotService = func(
		ctx context.Context,
		cfg *config.Config,
		logger *slog.Logger,
		metrics *observability.Metrics,
		valkeyClient valkey.Client,
		memoryStore appMemoryStore,
		msgProvider *messageprovider.Provider,
		promptStore *prompt.Store,
	) (iris.MessageHandler, *iris.Client, error) {
		concreteStore, ok := memoryStore.(*memory.Store)
		if !ok {
			return nil, nil, fmt.Errorf("unexpected memory store type %T", memoryStore)
		}

		guard, err := security.NewGuard(security.Config{
			Enabled:      cfg.GuardEnabled,
			Threshold:    cfg.GuardThreshold,
			RulepacksDir: cfg.GuardRulepacksDir,
			CacheMaxSize: cfg.GuardCacheSize,
			CacheTTL:     cfg.GuardCacheTTL,
		}, logger)
		if err != nil {
			return nil, nil, err
		}

		geminiClient, err := gemini.NewClient(ctx, cfg.GeminiAPIKey, cfg.GeminiIndexModel, cfg.GeminiEmbeddingModel, cfg.GeminiEmbeddingDim, cfg.GeminiTimeout, promptStore, logger)
		if err != nil {
			return nil, nil, err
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
		memoryService := memory.NewService(concreteStore, geminiClient, memory.Options{
			TopK:                cfg.MemoryTopK,
			MinScore:            cfg.MemoryMinScore,
			ContextLimit:        cfg.MemoryContextLimit,
			SemanticWeight:      cfg.MemoryScoreSemanticWeight,
			ImportanceWeight:    cfg.MemoryScoreImportanceWeight,
			FreshnessWeight:     cfg.MemoryScoreFreshnessWeight,
			FreshnessHalfLife:   cfg.MemoryFreshnessHalfLife,
			CandidateMultiplier: cfg.MemorySearchCandidateMultiplier,
			HNSWEFSearch:        cfg.MemoryHNSWEFSearch,
			HNSWIterativeScan:   cfg.MemoryHNSWIterativeScan,
			CandidateValidator:  guard,
		}, logger)
		botService, err := bot.NewService(sessionStore, memoryService, cliproxyClient, irisClient, guard, msgProvider, promptStore, metrics, bot.Options{
			BaseContext:     ctx,
			IndexingTimeout: cfg.IndexingTimeout,
			IndexWorkers:    cfg.MemoryIndexWorkers,
			IndexQueueSize:  cfg.MemoryIndexQueueSize,
			IndexRateLimit:  cfg.MemoryIndexRateLimit,
			IndexRateBurst:  cfg.MemoryIndexRateBurst,
		}, logger)
		if err != nil {
			return nil, nil, err
		}
		return botService, irisClient, nil
	}
)

func New(ctx context.Context, cfg *config.Config) (*App, error) {
	logger, logCloser, err := newLogger(cfg.LogLevel, cfg.LogFormat, cfg.LogDir, cfg.LogFile)
	if err != nil {
		return nil, err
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
		return nil, err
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
	if err := valkeyClient.Do(ctx, valkeyClient.B().Ping().Build()).Error(); err != nil {
		valkeyClient.Close()
		closeLogger()
		_ = traceShutdown(context.Background())
		return nil, fmt.Errorf("ping valkey: %w", err)
	}

	memoryStore, err := newMemoryStore(ctx, cfg.DatabaseURL, cfg.GeminiEmbeddingDim, memory.StoreOptions{
		BootstrapEnabled: cfg.DatabaseBootstrapEnabled,
		MaxOpenConns:     cfg.DatabaseMaxOpenConns,
		MaxIdleConns:     cfg.DatabaseMaxIdleConns,
		ConnMaxLifetime:  cfg.DatabaseConnMaxLifetime,
		ConnMaxIdleTime:  cfg.DatabaseConnMaxIdleTime,
	}, logger)
	if err != nil {
		valkeyClient.Close()
		closeLogger()
		_ = traceShutdown(context.Background())
		return nil, err
	}
	if err := memoryStore.Ping(ctx); err != nil {
		memoryStore.Close()
		valkeyClient.Close()
		closeLogger()
		_ = traceShutdown(context.Background())
		return nil, fmt.Errorf("ping postgres: %w", err)
	}

	msgProvider, err := messageprovider.NewFromPath(cfg.MessagesPath)
	if err != nil {
		memoryStore.Close()
		valkeyClient.Close()
		closeLogger()
		_ = traceShutdown(context.Background())
		return nil, err
	}
	if err := msgProvider.Require(
		"bot.usage",
		"bot.reset.done",
		"bot.custom.usage",
		"bot.custom.requires_user",
		"bot.custom.saved",
		"bot.custom.cleared",
		"bot.custom.empty",
		"bot.custom.current",
		"bot.custom.too_long",
		"bot.custom.restricted",
		"bot.errors.generation_failed",
		"bot.errors.safety_blocked",
		"bot.errors.template_failed",
		"bot.errors.session_reset_failed",
		"bot.errors.custom_failed",
		"bot.errors.answer_blocked",
	); err != nil {
		memoryStore.Close()
		valkeyClient.Close()
		closeLogger()
		_ = traceShutdown(context.Background())
		return nil, err
	}

	promptStore, err := prompt.NewStoreFromPath(cfg.PromptsPath)
	if err != nil {
		memoryStore.Close()
		valkeyClient.Close()
		closeLogger()
		_ = traceShutdown(context.Background())
		return nil, err
	}
	if err := promptStore.RequireStatic("bot.system", "memory.extract.system"); err != nil {
		memoryStore.Close()
		valkeyClient.Close()
		closeLogger()
		_ = traceShutdown(context.Background())
		return nil, err
	}
	if err := promptStore.Require("bot.custom.system", "bot.memory.header", "bot.memory.item", "bot.memory.item_with_body", "memory.extract.user"); err != nil {
		memoryStore.Close()
		valkeyClient.Close()
		closeLogger()
		_ = traceShutdown(context.Background())
		return nil, err
	}

	adminGuard, err := security.NewGuard(security.Config{
		Enabled:      cfg.GuardEnabled,
		Threshold:    cfg.GuardThreshold,
		RulepacksDir: cfg.GuardRulepacksDir,
		CacheMaxSize: cfg.GuardCacheSize,
		CacheTTL:     cfg.GuardCacheTTL,
	}, logger)
	if err != nil {
		memoryStore.Close()
		valkeyClient.Close()
		closeLogger()
		_ = traceShutdown(context.Background())
		return nil, err
	}

	sessionStore := session.NewStore(valkeyClient, cfg.SessionTTL, cfg.SessionMaxTurns)

	handler, irisClient, err := buildBotService(ctx, cfg, logger, metrics, valkeyClient, memoryStore, msgProvider, promptStore)
	if err != nil {
		memoryStore.Close()
		valkeyClient.Close()
		closeLogger()
		_ = traceShutdown(context.Background())
		return nil, err
	}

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
		guard:         adminGuard,
		readyCache:    newReadyStatusCache(cfg.ReadyCacheTTL),
		valkeyClient:  valkeyClient,
		memoryStore:   memoryStore,
	}
	app.server = &http.Server{
		Addr:              fmt.Sprintf(":%d", cfg.ServerPort),
		Handler:           app.routes(irisClient),
		ReadHeaderTimeout: cfg.HTTPReadHeaderTimeout,
		IdleTimeout:       cfg.HTTPIdleTimeout,
	}
	return app, nil
}

func (a *App) Run(ctx context.Context) error {
	errCh := make(chan error, 1)
	go func() {
		a.logger.Info("starting server", slog.Int("port", a.cfg.ServerPort))
		if err := a.server.ListenAndServe(); err != nil && err != http.ErrServerClosed {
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
		if err := a.server.Shutdown(ctx); err != nil && err != http.ErrServerClosed {
			errs = append(errs, err.Error())
		}
	}
	if a.memoryStore != nil {
		a.memoryStore.Close()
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

func (a *App) routes(irisClient *iris.Client) http.Handler {
	mux := http.NewServeMux()
	mux.Handle(iris.PathWebhook, a.webhook)
	if a.metrics != nil && (a.cfg == nil || a.cfg.MetricsPublicEnabled) {
		mux.Handle("/metrics", a.metrics.Handler())
	}
	if a.cfg != nil && a.cfg.AdminEnabled && a.sessionStore != nil && a.guard != nil {
		adminLimiter := admin.NewRateLimiter(a.cfg.AdminRateLimit, a.cfg.AdminRateWindow)
		adminAuthorizer := admin.NewAuthorizer(a.cfg.AdminToken, a.cfg.AdminUserIDs, a.cfg.AdminUserRoles, adminLimiter)
		if a.metrics != nil {
			mux.Handle("/admin/metrics", adminAuthorizer.Wrap(admin.RoleViewer, a.metrics.Handler()))
		}
		mux.Handle("/admin/", admin.NewHandlerWithAuthorizer(adminAuthorizer, a.startedAt, func(ctx context.Context) admin.StatusResponse {
			deps, problems := a.dependencyStatus(ctx, irisClient)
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
		}, a.sessionStore, a.memoryStore, admin.NewValkeyAuditLog(a.valkeyClient, a.cfg.AdminAuditMaxEntries, a.cfg.AdminAuditRetention), a.guard))
	}
	mux.HandleFunc(iris.PathHealth, func(w http.ResponseWriter, _ *http.Request) {
		writeJSON(w, http.StatusOK, map[string]any{"status": "ok"})
	})
	mux.HandleFunc(iris.PathReady, func(w http.ResponseWriter, r *http.Request) {
		checkCtx, cancel := context.WithTimeout(r.Context(), 2*time.Second)
		defer cancel()

		_, problems := a.cachedDependencyStatus(checkCtx, irisClient)
		if len(problems) > 0 {
			writeJSON(w, http.StatusServiceUnavailable, map[string]any{"status": "degraded"})
			return
		}
		writeJSON(w, http.StatusOK, map[string]any{"status": "ready"})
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

func (a *App) dependencyStatus(ctx context.Context, irisClient *iris.Client) (admin.DependencyStatus, []string) {
	report := admin.DependencyStatus{}
	var problems []string

	if a.valkeyClient != nil && a.valkeyClient.Do(ctx, a.valkeyClient.B().Ping().Build()).Error() == nil {
		report.Valkey = true
	} else {
		problems = append(problems, "valkey")
	}
	if a.memoryStore != nil && a.memoryStore.Ping(ctx) == nil {
		report.Postgres = true
	} else {
		problems = append(problems, "postgres")
	}
	if irisClient != nil && irisClient.Ping(ctx) {
		report.Iris = true
	} else {
		problems = append(problems, "iris")
	}
	return report, problems
}

func (a *App) cachedDependencyStatus(ctx context.Context, irisClient *iris.Client) (admin.DependencyStatus, []string) {
	now := time.Now().UTC()
	if deps, problems, ok := a.readyCache.Load(now); ok {
		return deps, problems
	}
	deps, problems := a.dependencyStatus(ctx, irisClient)
	a.readyCache.Store(now, deps, problems)
	return deps, problems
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

func writeJSON(w http.ResponseWriter, status int, payload any) {
	w.Header().Set("Content-Type", "application/json")
	w.WriteHeader(status)
	_ = jsonx.NewEncoder(w).Encode(payload)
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

	opts := valkey.ClientOption{
		InitAddress:  []string{addr},
		DisableCache: disableCache,
		SelectDB:     db,
		TLSConfig:    tlsConfig,
	}
	if u.User != nil {
		opts.Username = u.User.Username()
		password, _ := u.User.Password()
		opts.Password = password
	}
	return valkey.NewClient(opts)
}
