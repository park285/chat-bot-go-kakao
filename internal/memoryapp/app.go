package memoryapp

import (
	"context"
	"errors"
	"fmt"
	"io"
	"log/slog"
	"net/http"
	"strings"
	"sync"
	"time"

	"github.com/valkey-io/valkey-go"
	"go.opentelemetry.io/contrib/instrumentation/net/http/otelhttp"
	"golang.org/x/net/http2"
	"golang.org/x/net/http2/h2c"

	"github.com/kapu/chat-bot-go-kakao/internal/admin"
	sharedapp "github.com/kapu/chat-bot-go-kakao/internal/app"
	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/gemini"
	jsonx "github.com/kapu/chat-bot-go-kakao/internal/json"
	"github.com/kapu/chat-bot-go-kakao/internal/memory"
	"github.com/kapu/chat-bot-go-kakao/internal/memoryhttp"
	"github.com/kapu/chat-bot-go-kakao/internal/memoryqueue"
	"github.com/kapu/chat-bot-go-kakao/internal/memorytransport"
	"github.com/kapu/chat-bot-go-kakao/internal/observability"
	"github.com/kapu/chat-bot-go-kakao/internal/prompt"
	"github.com/kapu/chat-bot-go-kakao/internal/security"
)

type App struct {
	cfg           *config.Config
	logger        *slog.Logger
	logCloser     io.Closer
	server        *http.Server
	store         *memory.Store
	consumer      *memoryqueue.Consumer
	metrics       *observability.Metrics
	traceShutdown func(context.Context) error
	startedAt     time.Time
	valkeyClient  valkey.Client
	audit         admin.AuditLogger
	readyCache    *readyStatusCache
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

type contextLoader struct {
	personal  *memory.Service
	knowledge *memory.Service
}

func (l *contextLoader) LoadContext(r *http.Request, input memorytransport.ContextRequest) (memorytransport.ContextResponse, error) {
	ctx := context.Background()
	if r != nil {
		ctx = r.Context()
	}
	var out memorytransport.ContextResponse
	if l.personal != nil {
		hits, records, err := l.personal.Retrieve(ctx, input.RoomID, input.UserID, input.Query)
		if err != nil {
			return out, err
		}
		out.Personal = memorytransport.SearchBlock{Hits: mapHits(hits), Records: mapRecords(records)}
	}
	if input.IncludeKnowledge && l.knowledge != nil {
		hits, records, err := l.knowledge.Retrieve(ctx, input.RoomID, input.UserID, input.Query)
		if err != nil {
			return out, err
		}
		out.Knowledge = memorytransport.SearchBlock{Hits: mapHits(hits), Records: mapRecords(records)}
	}
	return out, nil
}

type captureProcessor struct {
	service *memory.Service
}

func (p *captureProcessor) Process(ctx context.Context, task memoryqueue.CaptureTask) error {
	return p.service.Capture(ctx, memory.CaptureInput{RoomID: task.RoomID, UserID: task.UserID, ThreadID: task.ThreadID, Prompt: task.Prompt, Answer: task.Answer, When: task.When})
}

func New(ctx context.Context, cfg *config.Config) (*App, error) {
	logger, logCloser, err := sharedapp.NewLoggerForReuse(cfg.LogLevel, cfg.LogFormat, cfg.LogDir, cfg.LogFile)
	if err != nil {
		return nil, err
	}
	cleanupLog := true
	defer func() {
		if cleanupLog && logCloser != nil {
			_ = logCloser.Close()
		}
	}()

	var metrics *observability.Metrics
	if cfg.MetricsEnabled {
		metrics = observability.NewMetrics()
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
		return nil, err
	}
	cleanupTrace := true
	defer func() {
		if cleanupTrace && traceShutdown != nil {
			_ = traceShutdown(context.Background())
		}
	}()

	valkeyClient, err := sharedapp.NewValkeyClientForReuse(cfg.ValkeyURL, cfg.ValkeyDisableCache)
	if err != nil {
		return nil, err
	}
	cleanupValkey := true
	defer func() {
		if cleanupValkey && valkeyClient != nil {
			valkeyClient.Close()
		}
	}()
	if err := valkeyClient.Do(ctx, valkeyClient.B().Ping().Build()).Error(); err != nil {
		return nil, fmt.Errorf("ping valkey: %w", err)
	}

	store, err := memory.NewStore(ctx, cfg.DatabaseURL, cfg.GeminiEmbeddingDim, memory.StoreOptions{
		BootstrapEnabled: cfg.DatabaseBootstrapEnabled,
		MaxOpenConns:     cfg.DatabaseMaxOpenConns,
		MaxIdleConns:     cfg.DatabaseMaxIdleConns,
		ConnMaxLifetime:  cfg.DatabaseConnMaxLifetime,
		ConnMaxIdleTime:  cfg.DatabaseConnMaxIdleTime,
	}, logger)
	if err != nil {
		return nil, err
	}
	cleanupStore := true
	defer func() {
		if cleanupStore && store != nil {
			store.Close()
		}
	}()
	if err := store.Ping(ctx); err != nil {
		return nil, fmt.Errorf("ping postgres: %w", err)
	}

	promptStore, err := prompt.NewStoreFromPath(cfg.PromptsPath)
	if err != nil {
		return nil, err
	}
	if err := promptStore.RequireStatic("memory.extract.system"); err != nil {
		return nil, err
	}
	if err := promptStore.Require("memory.extract.user"); err != nil {
		return nil, err
	}
	guard, err := security.NewGuard(security.Config{Enabled: cfg.GuardEnabled, Threshold: cfg.GuardThreshold, RulepacksDir: cfg.GuardRulepacksDir, CacheMaxSize: cfg.GuardCacheSize, CacheTTL: cfg.GuardCacheTTL}, logger)
	if err != nil {
		return nil, err
	}
	geminiClient, err := gemini.NewClient(ctx, cfg.GeminiAPIKey, cfg.GeminiIndexModel, cfg.GeminiEmbeddingModel, cfg.GeminiEmbeddingDim, cfg.GeminiTimeout, promptStore, logger)
	if err != nil {
		return nil, err
	}
	personal := memory.NewService(store, geminiClient, memory.Options{TopK: cfg.MemoryTopK, MinScore: cfg.MemoryMinScore, ContextLimit: cfg.MemoryContextLimit, SemanticWeight: cfg.MemoryScoreSemanticWeight, ImportanceWeight: cfg.MemoryScoreImportanceWeight, FreshnessWeight: cfg.MemoryScoreFreshnessWeight, FreshnessHalfLife: cfg.MemoryFreshnessHalfLife, CandidateMultiplier: cfg.MemorySearchCandidateMultiplier, HNSWEFSearch: cfg.MemoryHNSWEFSearch, HNSWIterativeScan: cfg.MemoryHNSWIterativeScan, CandidateValidator: guard}, logger)
	var knowledge *memory.Service
	if cfg.HololiveCorpusEnabled {
		knowledge = memory.NewService(store, geminiClient, memory.Options{TopK: cfg.HololiveCorpusTopK, MinScore: cfg.HololiveCorpusMinScore, ContextLimit: cfg.HololiveCorpusContextLimit, ScopeOverride: cfg.HololiveCorpusScope, SemanticWeight: cfg.MemoryScoreSemanticWeight, ImportanceWeight: cfg.MemoryScoreImportanceWeight, FreshnessWeight: cfg.MemoryScoreFreshnessWeight, FreshnessHalfLife: cfg.MemoryFreshnessHalfLife, CandidateMultiplier: cfg.MemorySearchCandidateMultiplier, HNSWEFSearch: cfg.MemoryHNSWEFSearch, HNSWIterativeScan: cfg.MemoryHNSWIterativeScan, CandidateValidator: guard}, logger)
	}
	consumer := memoryqueue.NewConsumer(valkeyClient, &captureProcessor{service: personal}, memoryqueue.ConsumerOptions{
		StreamKey:  cfg.MemoryCaptureStreamKey,
		DLQKey:     cfg.MemoryCaptureDLQStreamKey,
		Group:      cfg.MemoryCaptureConsumerGroup,
		Consumer:   cfg.MemoryCaptureConsumerGroup,
		Block:      time.Second,
		MaxRetries: cfg.MemoryCaptureMaxRetries,
		ClaimIdle:  cfg.MemoryCaptureClaimIdle,
		Logger:     logger,
	})
	app := &App{cfg: cfg, logger: logger, logCloser: logCloser, store: store, consumer: consumer, metrics: metrics, traceShutdown: traceShutdown, startedAt: time.Now().UTC(), valkeyClient: valkeyClient, audit: admin.NewValkeyAuditLog(valkeyClient, cfg.AdminAuditMaxEntries, cfg.AdminAuditRetention), readyCache: newReadyStatusCache(cfg.ReadyCacheTTL)}
	loader := &contextLoader{personal: personal, knowledge: knowledge}
	memoryHandler := memoryhttp.NewHandler(cfg.MemoryServiceToken, loader)
	adminHandler := newAdminHandler(app, guard, consumer)
	mux := http.NewServeMux()
	mux.Handle("/internal/memory/context", memoryHandler)
	mux.Handle("/admin/", adminHandler)
	if metrics != nil && (cfg == nil || cfg.MetricsPublicEnabled) {
		mux.Handle("/metrics", metrics.Handler())
	}
	mux.HandleFunc("/health", func(w http.ResponseWriter, _ *http.Request) {
		writeJSON(w, http.StatusOK, map[string]any{"status": "ok"})
	})
	mux.HandleFunc("/ready", func(w http.ResponseWriter, r *http.Request) {
		deps, problems := app.cachedDependencyStatus(r.Context())
		status := http.StatusOK
		if len(problems) > 0 {
			status = http.StatusServiceUnavailable
		}
		writeJSON(w, status, map[string]any{"status": func() string {
			if status == http.StatusOK {
				return "ready"
			}
			return "degraded"
		}(), "dependencies": deps})
	})
	app.server = &http.Server{Addr: fmt.Sprintf(":%d", cfg.ServerPort), Handler: h2c.NewHandler(otelhttp.NewHandler(mux, "http.server"), &http2.Server{}), ReadHeaderTimeout: cfg.HTTPReadHeaderTimeout, IdleTimeout: cfg.HTTPIdleTimeout}
	cleanupStore = false
	cleanupValkey = false
	cleanupTrace = false
	cleanupLog = false
	return app, nil
}

func (a *App) Run(ctx context.Context) error {
	errCh := make(chan error, 2)
	go func() { errCh <- a.consumer.Run(ctx) }()
	go func() {
		a.logger.Info("starting memory service", slog.Int("port", a.cfg.ServerPort))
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
		if err == nil || errors.Is(err, context.Canceled) {
			return nil
		}
		if strings.Contains(strings.ToLower(err.Error()), "context canceled") {
			return nil
		}
		return err
	}
}

func (a *App) Close(ctx context.Context) error {
	var errs []string
	if a.server != nil {
		if err := a.server.Shutdown(ctx); err != nil && err != http.ErrServerClosed {
			errs = append(errs, err.Error())
		}
	}
	if a.store != nil {
		a.store.Close()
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
		return fmt.Errorf("close memory app: %s", strings.Join(errs, "; "))
	}
	return nil
}

func (a *App) dependencyStatus(ctx context.Context) (admin.DependencyStatus, []string) {
	report := admin.DependencyStatus{}
	var problems []string
	if a.valkeyClient != nil && a.valkeyClient.Do(ctx, a.valkeyClient.B().Ping().Build()).Error() == nil {
		report.Valkey = true
	} else {
		problems = append(problems, "valkey")
	}
	if a.store != nil && a.store.Ping(ctx) == nil {
		report.Postgres = true
	} else {
		problems = append(problems, "postgres")
	}
	return report, problems
}

func (a *App) cachedDependencyStatus(ctx context.Context) (admin.DependencyStatus, []string) {
	now := time.Now().UTC()
	if deps, problems, ok := a.readyCache.Load(now); ok {
		return deps, problems
	}
	deps, problems := a.dependencyStatus(ctx)
	a.readyCache.Store(now, deps, problems)
	return deps, problems
}

func mapHits(hits []memory.Hit) []memorytransport.SearchHit {
	if len(hits) == 0 {
		return nil
	}
	out := make([]memorytransport.SearchHit, 0, len(hits))
	for _, hit := range hits {
		out = append(out, memorytransport.SearchHit{ID: hit.ID, Score: hit.Score})
	}
	return out
}

func mapRecords(records []memory.Record) []memorytransport.Record {
	if len(records) == 0 {
		return nil
	}
	out := make([]memorytransport.Record, 0, len(records))
	for _, record := range records {
		out = append(out, memorytransport.Record{ID: record.ID, Title: record.Title, Summary: record.Summary, Body: record.Body, Importance: record.Importance, CreatedAt: record.CreatedAt, UpdatedAt: record.UpdatedAt})
	}
	return out
}

func writeJSON(w http.ResponseWriter, status int, payload any) {
	w.Header().Set("Content-Type", "application/json")
	w.WriteHeader(status)
	_ = jsonx.NewEncoder(w).Encode(payload)
}
