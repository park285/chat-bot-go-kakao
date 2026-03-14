package memoryapp

import (
	"context"
	"errors"
	"fmt"
	"io"
	"log/slog"
	"net/http"
	"strings"
	"time"

	"github.com/valkey-io/valkey-go"
	"go.opentelemetry.io/contrib/instrumentation/net/http/otelhttp"
	"golang.org/x/net/http2"
	"golang.org/x/net/http2/h2c"

	"github.com/kapu/chat-bot-go-kakao/internal/admin"
	sharedapp "github.com/kapu/chat-bot-go-kakao/internal/app"
	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/gemini"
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
	readyCache    *sharedapp.ReadyStatusCache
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
			return out, fmt.Errorf("retrieve personal memory context: %w", err)
		}
		out.Personal = memorytransport.SearchBlock{Hits: mapHits(hits), Records: mapRecords(records)}
	}
	if input.IncludeKnowledge && l.knowledge != nil {
		hits, records, err := l.knowledge.Retrieve(ctx, input.RoomID, input.UserID, input.Query)
		if err != nil {
			return out, fmt.Errorf("retrieve knowledge memory context: %w", err)
		}
		out.Knowledge = memorytransport.SearchBlock{Hits: mapHits(hits), Records: mapRecords(records)}
	}
	return out, nil
}

type captureProcessor struct {
	service *memory.Service
}

func (p *captureProcessor) Process(ctx context.Context, task memoryqueue.CaptureTask) error {
	if err := p.service.Capture(ctx, memory.CaptureInput{RoomID: task.RoomID, UserID: task.UserID, ThreadID: task.ThreadID, Prompt: task.Prompt, Answer: task.Answer, When: task.When}); err != nil {
		return fmt.Errorf("capture memory task: %w", err)
	}
	return nil
}

//nolint:funlen,gocyclo // startup wiring is kept linear to preserve initialization order
func New(ctx context.Context, cfg *config.Config) (*App, error) {
	logger, logCloser, err := sharedapp.NewLoggerForReuse(cfg.LogLevel, cfg.LogFormat, cfg.LogDir, cfg.LogFile)
	if err != nil {
		return nil, fmt.Errorf("create logger: %w", err)
	}
	cleanupLog := true
	//nolint:contextcheck // cleanup must run even when the parent context is already canceled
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
		return nil, fmt.Errorf("setup tracing: %w", err)
	}
	cleanupTrace := true
	defer func(shutdownCtx context.Context) {
		if cleanupTrace && traceShutdown != nil {
			_ = traceShutdown(context.WithoutCancel(shutdownCtx))
		}
	}(ctx)

	valkeyClient, err := sharedapp.NewValkeyClientForReuse(cfg.ValkeyURL, cfg.ValkeyDisableCache)
	if err != nil {
		return nil, fmt.Errorf("create valkey client: %w", err)
	}
	cleanupValkey := true
	defer func() {
		if cleanupValkey && valkeyClient != nil {
			valkeyClient.Close()
		}
	}()
	if pingErr := valkeyClient.Do(ctx, valkeyClient.B().Ping().Build()).Error(); pingErr != nil {
		return nil, fmt.Errorf("ping valkey: %w", pingErr)
	}

	store, err := memory.NewStore(ctx, cfg.DatabaseURL, cfg.GeminiEmbeddingDim, memory.StoreOptions{
		BootstrapEnabled: cfg.DatabaseBootstrapEnabled,
		MaxOpenConns:     cfg.DatabaseMaxOpenConns,
		MaxIdleConns:     cfg.DatabaseMaxIdleConns,
		ConnMaxLifetime:  cfg.DatabaseConnMaxLifetime,
		ConnMaxIdleTime:  cfg.DatabaseConnMaxIdleTime,
	}, logger)
	if err != nil {
		return nil, fmt.Errorf("create memory store: %w", err)
	}
	cleanupStore := true
	defer func() {
		if cleanupStore && store != nil {
			store.Close()
		}
	}()
	if pingErr := store.Ping(ctx); pingErr != nil {
		return nil, fmt.Errorf("ping postgres: %w", pingErr)
	}

	promptStore, err := prompt.NewStoreFromPath(cfg.PromptsPath)
	if err != nil {
		return nil, fmt.Errorf("load prompts: %w", err)
	}
	if requireErr := promptStore.RequireStatic("memory.extract.system"); requireErr != nil {
		return nil, fmt.Errorf("require memory extract system prompt: %w", requireErr)
	}
	if requireErr := promptStore.Require("memory.extract.user"); requireErr != nil {
		return nil, fmt.Errorf("require memory extract user prompt: %w", requireErr)
	}
	guard, err := security.NewGuard(security.Config{Enabled: cfg.GuardEnabled, Threshold: cfg.GuardThreshold, RulepacksDir: cfg.GuardRulepacksDir, CacheMaxSize: cfg.GuardCacheSize, CacheTTL: cfg.GuardCacheTTL}, logger)
	if err != nil {
		return nil, fmt.Errorf("create guard: %w", err)
	}
	geminiClient, err := gemini.NewClient(ctx, cfg.GeminiAPIKey, cfg.GeminiIndexModel, cfg.GeminiEmbeddingModel, cfg.GeminiEmbeddingDim, cfg.GeminiTimeout, promptStore, logger)
	if err != nil {
		return nil, fmt.Errorf("create gemini client: %w", err)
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
	app := &App{cfg: cfg, logger: logger, logCloser: logCloser, store: store, consumer: consumer, metrics: metrics, traceShutdown: traceShutdown, startedAt: time.Now().UTC(), valkeyClient: valkeyClient, audit: admin.NewValkeyAuditLog(valkeyClient, cfg.AdminAuditMaxEntries, cfg.AdminAuditRetention), readyCache: sharedapp.NewReadyStatusCache(cfg.ReadyCacheTTL)}
	loader := &contextLoader{personal: personal, knowledge: knowledge}
	memoryHandler := memoryhttp.NewHandler(cfg.MemoryServiceToken, loader)
	adminHandler := newAdminHandler(app, guard, consumer)
	mux := http.NewServeMux()
	mux.Handle("/internal/memory/context", memoryHandler)
	mux.Handle("/admin/", adminHandler)
	if metrics != nil && (cfg == nil || cfg.MetricsPublicEnabled) {
		mux.Handle("/metrics", metrics.Handler())
	}
	sharedapp.RegisterHealthRoutes(mux, sharedapp.HealthRoutesOptions{
		DependencyStatus:       app.cachedDependencyStatus,
		ReadyIncludeDependency: true,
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
		if err := a.server.Shutdown(ctx); err != nil && !errors.Is(err, http.ErrServerClosed) {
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
	return sharedapp.EvaluateDependencyStatus(ctx,
		sharedapp.NewDependencyCheck("valkey", func(checkCtx context.Context) bool {
			return a.valkeyClient != nil && a.valkeyClient.Do(checkCtx, a.valkeyClient.B().Ping().Build()).Error() == nil
		}, func(report *admin.DependencyStatus) { report.Valkey = true }),
		sharedapp.NewDependencyCheck("postgres", func(checkCtx context.Context) bool {
			return a.store != nil && a.store.Ping(checkCtx) == nil
		}, func(report *admin.DependencyStatus) { report.Postgres = true }),
	)
}

func (a *App) cachedDependencyStatus(ctx context.Context) (admin.DependencyStatus, []string) {
	return sharedapp.CachedDependencyStatus(ctx, a.readyCache, a.dependencyStatus)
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
	for i := range records {
		record := &records[i]
		out = append(out, memorytransport.Record{ID: record.ID, Title: record.Title, Summary: record.Summary, Body: record.Body, Importance: record.Importance, CreatedAt: record.CreatedAt, UpdatedAt: record.UpdatedAt})
	}
	return out
}

func writeJSON(w http.ResponseWriter, status int, payload any) {
	sharedapp.WriteJSON(w, status, payload)
}
