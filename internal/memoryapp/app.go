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
	consumers     []*memoryqueue.Consumer
	metrics       *observability.Metrics
	traceShutdown func(context.Context) error
	startedAt     time.Time
	valkeyClient  valkey.Client
	audit         admin.AuditLogger
	readyCache    *sharedapp.ReadyStatusCache
}

type contextLoader struct {
	personal *memory.Service
	store    *memory.Store
}

func (l *contextLoader) LoadContext(ctx context.Context, input memorytransport.ContextRequest) (memorytransport.ContextResponse, error) {
	var out memorytransport.ContextResponse

	if l.personal != nil {
		hits, records, err := l.personal.Retrieve(ctx, input.RoomID, input.UserID, input.Query)
		if err != nil {
			return out, fmt.Errorf("retrieve personal memory context: %w", err)
		}

		out.Personal = memorytransport.SearchBlock{Hits: mapHits(hits), Records: mapRecords(records)}
	}

	return out, nil
}

func (l *contextLoader) ResetMemory(ctx context.Context, input memorytransport.ResetRequest) (memorytransport.ResetResponse, error) {
	scopeKey := memory.LongTermScope(input.RoomID, input.UserID)

	deleted, err := l.store.DeleteByScope(ctx, scopeKey)
	if err != nil {
		return memorytransport.ResetResponse{}, fmt.Errorf("delete memory scope: %w", err)
	}

	return memorytransport.ResetResponse{
		ScopeKey: scopeKey,
		Deleted:  deleted,
	}, nil
}

func (l *contextLoader) IsMemoryEnabled(ctx context.Context, userID string) (bool, error) {
	enabled, err := l.store.IsMemoryEnabled(ctx, userID)
	if err != nil {
		return false, fmt.Errorf("check memory enabled preference: %w", err)
	}

	return enabled, nil
}

func (l *contextLoader) SetMemoryEnabled(ctx context.Context, userID string, enabled bool) error {
	if err := l.store.SetMemoryEnabled(ctx, userID, enabled); err != nil {
		return fmt.Errorf("set memory enabled preference: %w", err)
	}

	return nil
}

func (l *contextLoader) GetChatSettings(ctx context.Context, userID string) (memorytransport.ChatSettingsResponse, error) {
	settings, err := l.store.GetChatSettings(ctx, userID)
	if err != nil {
		return memorytransport.ChatSettingsResponse{}, fmt.Errorf("get chat settings: %w", err)
	}

	return memorytransport.ChatSettingsResponse{
		UserID:      strings.TrimSpace(userID),
		Model:       strings.TrimSpace(settings.Model),
		Temperature: settings.Temperature,
	}, nil
}

func (l *contextLoader) SetChatSettings(ctx context.Context, input memorytransport.SetChatSettingsRequest) (memorytransport.ChatSettingsResponse, error) {
	userID := strings.TrimSpace(input.UserID)

	settings, err := l.store.GetChatSettings(ctx, userID)
	if err != nil {
		return memorytransport.ChatSettingsResponse{}, fmt.Errorf("get current chat settings: %w", err)
	}

	if input.ClearModel {
		settings.Model = ""
	}

	if input.Model != nil {
		settings.Model = strings.TrimSpace(*input.Model)
	}

	if input.ClearTemperature {
		settings.Temperature = nil
	}

	if input.Temperature != nil {
		temp := *input.Temperature

		settings.Temperature = &temp
	}

	if err := l.store.SetChatSettings(ctx, userID, settings); err != nil {
		return memorytransport.ChatSettingsResponse{}, fmt.Errorf("set chat settings: %w", err)
	}

	return memorytransport.ChatSettingsResponse{
		UserID:      userID,
		Model:       settings.Model,
		Temperature: settings.Temperature,
	}, nil
}

type captureProcessor struct {
	service *memory.Service
	sink    promptImprovementSink
}

type appDependencyStatus struct {
	deps     admin.DependencyStatus
	problems []string
}

func (p *captureProcessor) Process(ctx context.Context, task memoryqueue.CaptureTask) error { //nolint:gocritic // CaptureTask는 변경 불필요 — 값 전달 의도적.
	if p.sink != nil {
		if err := p.sink.Append(task); err != nil {
			return fmt.Errorf("append prompt improvement log: %w", err)
		}
	}

	input := memory.CaptureInput{}

	input.CaptureID = task.CaptureID
	input.RoomID = task.RoomID
	input.UserID = task.UserID
	input.ThreadID = task.ThreadID
	input.Prompt = task.Prompt
	input.Answer = task.Answer
	input.ModelAnswer = task.ModelAnswer
	input.Model = task.Model
	input.When = task.When

	if err := p.service.Capture(ctx, input); err != nil {
		return fmt.Errorf("capture memory task: %w", err)
	}

	return nil
}

//nolint:funlen // 런타임 부트스트랩과 저장소 초기화를 한 경로에서 유지한다.
func New(ctx context.Context, cfg *config.Config) (*App, error) {
	runtime, err := sharedapp.BuildRuntimeBootstrap(ctx, cfg)
	if err != nil {
		return nil, fmt.Errorf("build runtime bootstrap: %w", err)
	}

	logger := runtime.Logger
	logCloser := runtime.LogCloser
	metrics := runtime.Metrics
	traceShutdown := runtime.TraceShutdown
	valkeyClient := runtime.ValkeyClient
	cleanupRuntime := true

	defer func() {
		if cleanupRuntime {
			sharedapp.CloseRuntimeOnInitError(ctx, runtime, logger)
		}
	}()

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

	services, err := buildMemoryAppServices(ctx, cfg, logger, metrics, store)
	if err != nil {
		return nil, fmt.Errorf("build memory app services: %w", err)
	}

	sink := newPromptImprovementSink(cfg.PromptImprovementLogPath)
	consumers := newMemoryConsumers(cfg, logger, valkeyClient, services.personal, sink)
	app := &App{cfg: cfg, logger: logger, logCloser: logCloser, store: store, consumers: consumers, metrics: metrics, traceShutdown: traceShutdown, startedAt: time.Now().UTC(), valkeyClient: valkeyClient, audit: admin.NewValkeyAuditLog(valkeyClient, cfg.AdminAuditMaxEntries, cfg.AdminAuditRetention), readyCache: sharedapp.NewReadyStatusCache(cfg.ReadyCacheTTL)}

	var adminConsumer *memoryqueue.Consumer

	if len(consumers) > 0 {
		adminConsumer = consumers[0]
	}

	app.server = newMemoryHTTPServer(cfg, app, services, adminConsumer, metrics)
	cleanupStore = false
	cleanupRuntime = false

	return app, nil
}

type memoryAppServices struct {
	guard    *security.Guard
	personal *memory.Service
}

func buildMemoryAppServices(ctx context.Context, cfg *config.Config, logger *slog.Logger, metrics *observability.Metrics, store *memory.Store) (memoryAppServices, error) {
	if cfg != nil && !cfg.LongTermMemoryEnabled {
		return memoryAppServices{}, nil
	}

	promptStore, err := loadMemoryPromptStore(cfg)
	if err != nil {
		return memoryAppServices{}, fmt.Errorf("load memory prompt store: %w", err)
	}

	guard, err := newMemoryGuard(cfg, logger, metrics)
	if err != nil {
		return memoryAppServices{}, fmt.Errorf("create memory guard: %w", err)
	}

	var opts []gemini.ClientOption

	if cfg.GCPIndexLocation != "" && cfg.GCPIndexLocation != cfg.GCPLocation {
		indexAPI, indexAPIErr := gemini.NewIndexModelAPI(ctx, cfg.GCPProject, cfg.GCPIndexLocation, cfg.GeminiTimeout, logger)
		if indexAPIErr != nil {
			return memoryAppServices{}, fmt.Errorf("create gemini index model api: %w", indexAPIErr)
		}

		opts = append(opts, gemini.WithIndexModels(indexAPI))
	}

	if cfg.GeminiAPIKey != "" {
		apiKeyAPI, apiKeyErr := gemini.NewAPIKeyModelAPI(ctx, cfg.GeminiAPIKey, cfg.GeminiTimeout, logger)
		if apiKeyErr != nil {
			return memoryAppServices{}, fmt.Errorf("create gemini api-key model api: %w", apiKeyErr)
		}

		opts = append(opts, gemini.WithEmbedModels(apiKeyAPI), gemini.WithIndexModels(apiKeyAPI))
	}

	geminiClient, err := gemini.NewClient(ctx, cfg.GCPProject, cfg.GCPLocation, cfg.GeminiIndexModel, cfg.GeminiEmbeddingModel, cfg.GeminiEmbeddingDim, "", "", cfg.GeminiTimeout, promptStore, logger, opts...)
	if err != nil {
		return memoryAppServices{}, fmt.Errorf("create gemini client: %w", err)
	}

	services := newMemoryServices(cfg, logger, store, geminiClient, guard)

	return memoryAppServices{guard: guard, personal: services.personal}, nil
}

func loadMemoryPromptStore(cfg *config.Config) (*prompt.Store, error) {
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

	return promptStore, nil
}

func newMemoryGuard(cfg *config.Config, logger *slog.Logger, metrics *observability.Metrics) (*security.Guard, error) {
	guard, err := security.NewGuard(security.Config{
		Enabled:      cfg.GuardEnabled,
		Threshold:    cfg.GuardThreshold,
		RulepacksDir: cfg.GuardRulepacksDir,
		CacheMaxSize: cfg.GuardCacheSize,
		CacheTTL:     cfg.GuardCacheTTL,
		OnReview: func(security.Evaluation) {
			if metrics != nil {
				metrics.ObserveGuardReview()
			}
		},
	}, logger)
	if err != nil {
		return nil, fmt.Errorf("create guard: %w", err)
	}

	return guard, nil
}

func newMemoryServices(cfg *config.Config, logger *slog.Logger, store *memory.Store, geminiClient *gemini.Client, guard *security.Guard) memoryAppServices {
	personal := memory.NewService(store, geminiClient, &memory.Options{TopK: cfg.MemoryTopK, MinScore: cfg.MemoryMinScore, ContextLimit: cfg.MemoryContextLimit, SemanticWeight: cfg.MemoryScoreSemanticWeight, ImportanceWeight: cfg.MemoryScoreImportanceWeight, FreshnessWeight: cfg.MemoryScoreFreshnessWeight, FreshnessHalfLife: cfg.MemoryFreshnessHalfLife, CandidateMultiplier: cfg.MemorySearchCandidateMultiplier, HNSWEFSearch: cfg.MemoryHNSWEFSearch, HNSWIterativeScan: cfg.MemoryHNSWIterativeScan, CandidateValidator: guard}, logger)

	return memoryAppServices{personal: personal}
}

func newMemoryConsumers(cfg *config.Config, logger *slog.Logger, valkeyClient valkey.Client, personal *memory.Service, sink promptImprovementSink) []*memoryqueue.Consumer {
	if cfg == nil {
		cfg = &config.Config{}
	}

	if !cfg.LongTermMemoryEnabled || personal == nil {
		return nil
	}

	count := 1

	if cfg.MemoryCaptureConsumerCount > 0 {
		count = cfg.MemoryCaptureConsumerCount
	}

	consumers := make([]*memoryqueue.Consumer, 0, count)
	for i := range count {
		consumers = append(consumers, memoryqueue.NewConsumer(valkeyClient, &captureProcessor{service: personal, sink: sink}, memoryqueue.ConsumerOptions{
			StreamKey:  cfg.MemoryCaptureStreamKey,
			DLQKey:     cfg.MemoryCaptureDLQStreamKey,
			Group:      cfg.MemoryCaptureConsumerGroup,
			Consumer:   memoryConsumerName(cfg.MemoryCaptureConsumerGroup, i, count),
			Block:      time.Second,
			MaxRetries: cfg.MemoryCaptureMaxRetries,
			ClaimIdle:  cfg.MemoryCaptureClaimIdle,
			Logger:     logger,
		}))
	}

	return consumers
}

func memoryConsumerName(group string, index, total int) string {
	name := strings.TrimSpace(group)
	if name == "" {
		name = "memory-consumer"
	}

	if total <= 1 {
		return name
	}

	return fmt.Sprintf("%s-%d", name, index+1)
}

func newMemoryHTTPServer(cfg *config.Config, app *App, services memoryAppServices, consumer *memoryqueue.Consumer, metrics *observability.Metrics) *http.Server {
	loader := &contextLoader{personal: services.personal, store: app.store}
	memoryHandler := memoryhttp.NewHandler(cfg.MemoryServiceToken, loader)
	adminHandler := newAdminHandler(app, services.guard, consumer)
	mux := http.NewServeMux()
	mux.Handle("/internal/memory/", memoryHandler)
	mux.Handle("/admin/", adminHandler)

	if metrics != nil && (cfg == nil || cfg.MetricsPublicEnabled) {
		mux.Handle("/metrics", metrics.Handler())
	}

	sharedapp.RegisterHealthRoutes(mux, sharedapp.HealthRoutesOptions{
		DependencyStatus: func(ctx context.Context) (admin.DependencyStatus, []string) {
			status := app.cachedDependencyStatus(ctx)
			return status.deps, status.problems
		},
		ReadyIncludeDependency: true,
		DependencyPayload:      memoryReadyDependencyPayload,
	})

	return &http.Server{
		Addr:              fmt.Sprintf(":%d", cfg.ServerPort),
		Handler:           h2c.NewHandler(otelhttp.NewHandler(mux, "http.server"), &http2.Server{}),
		ReadHeaderTimeout: cfg.HTTPReadHeaderTimeout,
		ReadTimeout:       cfg.HTTPReadTimeout,
		WriteTimeout:      cfg.HTTPWriteTimeout,
		IdleTimeout:       cfg.HTTPIdleTimeout,
	}
}

func memoryReadyDependencyPayload(deps admin.DependencyStatus) any {
	return map[string]bool{
		"valkey":   deps.Valkey,
		"postgres": deps.Postgres,
	}
}

func (a *App) Run(ctx context.Context) error {
	errCh := make(chan error, len(a.consumers)+1)

	for i := range a.consumers {
		consumer := a.consumers[i]

		go func() { errCh <- consumer.Run(ctx) }()
	}

	go func() {
		a.logger.Info("memory_service_started", slog.Int("port", a.cfg.ServerPort))

		if err := a.server.ListenAndServe(); err != nil && err != http.ErrServerClosed {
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
			return fmt.Errorf("close memory app after run context cancellation: %w", err)
		}

		return nil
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

	errs = append(errs, sharedapp.CollectRuntimeTailCloseErrors(ctx, a.traceShutdown, a.logCloser, func() {
		if a.valkeyClient != nil {
			a.valkeyClient.Close()
		}
	})...)
	if len(errs) > 0 {
		return fmt.Errorf("close memory app: %s", strings.Join(errs, "; "))
	}

	return nil
}

func (a *App) dependencyStatus(ctx context.Context) appDependencyStatus {
	status := sharedapp.EvaluateDependencyStatus(ctx,
		sharedapp.NewValkeyDependencyCheck(a.valkeyClient),
		sharedapp.NewErrorPingDependencyCheck("postgres", a.store, func(report *admin.DependencyStatus) { report.Postgres = true }),
	)

	for _, consumer := range a.consumers {
		if consumer == nil {
			continue
		}

		if !consumer.IsHealthy(2 * time.Minute) {
			status.Problems = append(status.Problems, "memory capture consumer unhealthy")

			break
		}
	}

	return appDependencyStatus{deps: status.Deps, problems: status.Problems}
}

func (a *App) cachedDependencyStatus(ctx context.Context) appDependencyStatus {
	status := sharedapp.CachedDependencyStatus(ctx, a.readyCache, func(ctx context.Context) sharedapp.DependencyStatusSnapshot {
		deps := a.dependencyStatus(ctx)
		return sharedapp.DependencyStatusSnapshot{Deps: deps.deps, Problems: deps.problems}
	})

	return appDependencyStatus{deps: status.Deps, problems: status.Problems}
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

		out = append(out, memorytransport.Record{ID: record.ID, Title: record.Title, Summary: record.Summary, Body: record.Body, Tags: record.Tags, Importance: record.Importance, CreatedAt: record.CreatedAt, UpdatedAt: record.UpdatedAt})
	}

	return out
}

func writeJSON(w http.ResponseWriter, status int, payload any) {
	sharedapp.WriteJSON(w, status, payload)
}
