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

	"github.com/kapu/chat-bot-go-kakao/internal/admin"
	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/memory"
	"github.com/kapu/chat-bot-go-kakao/internal/memoryqueue"
	"github.com/kapu/chat-bot-go-kakao/internal/observability"
	"github.com/kapu/chat-bot-go-kakao/internal/runtimekit"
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
	readyCache    *runtimekit.ReadyStatusCache
}

//nolint:funlen // 런타임 부트스트랩과 저장소 초기화를 한 경로에서 유지한다.
func New(ctx context.Context, cfg *config.Config) (*App, error) {
	runtime, err := runtimekit.BuildRuntimeBootstrap(ctx, cfg)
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
			runtimekit.CloseRuntimeOnInitError(ctx, runtime, logger)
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
	app := &App{cfg: cfg, logger: logger, logCloser: logCloser, store: store, consumers: consumers, metrics: metrics, traceShutdown: traceShutdown, startedAt: time.Now().UTC(), valkeyClient: valkeyClient, audit: admin.NewValkeyAuditLog(valkeyClient, cfg.AdminAuditMaxEntries, cfg.AdminAuditRetention), readyCache: runtimekit.NewReadyStatusCache(cfg.ReadyCacheTTL)}

	var adminConsumer *memoryqueue.Consumer

	if len(consumers) > 0 {
		adminConsumer = consumers[0]
	}

	app.server = newMemoryHTTPServer(cfg, app, services, adminConsumer, metrics)
	cleanupStore = false
	cleanupRuntime = false

	return app, nil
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

	errs = append(errs, runtimekit.CollectRuntimeTailCloseErrors(ctx, a.traceShutdown, a.logCloser, func() {
		if a.valkeyClient != nil {
			a.valkeyClient.Close()
		}
	})...)
	if len(errs) > 0 {
		return fmt.Errorf("close memory app: %s", strings.Join(errs, "; "))
	}

	return nil
}

func writeJSON(w http.ResponseWriter, status int, payload any) {
	runtimekit.WriteJSON(w, status, payload)
}
