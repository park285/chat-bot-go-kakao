package runtimekit

import (
	"context"
	"errors"
	"fmt"
	"io"
	"log/slog"
	"strings"
	"time"

	"github.com/valkey-io/valkey-go"

	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/observability"
)

var (
	createLogger     = NewLogger
	setupTracing     = observability.SetupTracing
	pingValkeyClient = func(ctx context.Context, client valkey.Client) error {
		if client == nil {
			return errors.New("valkey client unavailable")
		}

		return client.Do(ctx, client.B().Ping().Build()).Error()
	}
	valkeyBootstrapMaxWait       = 45 * time.Second
	valkeyBootstrapRetryInterval = time.Second
	valkeyBootstrapNow           = time.Now
	valkeyBootstrapSleep         = time.Sleep
)

type RuntimeBootstrap struct {
	Logger        *slog.Logger
	LogCloser     io.Closer
	Metrics       *observability.Metrics
	TraceShutdown func(context.Context) error
	ValkeyClient  valkey.Client
}

func BuildRuntimeBootstrap(ctx context.Context, cfg *config.Config) (*RuntimeBootstrap, error) {
	runtime := &RuntimeBootstrap{}

	logger, logCloser, err := createLogger(cfg.LogLevel, cfg.LogFormat, cfg.LogDir, cfg.LogFile, LogRotation{
		MaxSizeMB:  cfg.LogMaxSizeMB,
		MaxBackups: cfg.LogMaxBackups,
		MaxAgeDays: cfg.LogMaxAgeDays,
		Compress:   cfg.LogCompress,
	})
	if err != nil {
		return nil, fmt.Errorf("create logger: %w", err)
	}

	runtime.Logger = logger
	runtime.LogCloser = logCloser

	if cfg.MetricsEnabled {
		runtime.Metrics = observability.NewMetrics()
	}

	traceShutdown, err := setupTracing(ctx, observability.TracingConfig{
		ServiceName:      cfg.OTelServiceName,
		ServiceVersion:   cfg.OTelServiceVersion,
		Environment:      cfg.OTelEnvironment,
		ExporterEndpoint: cfg.OTelExporterEndpoint,
		ExporterInsecure: cfg.OTelExporterInsecure,
		SampleRatio:      cfg.OTelTraceSampleRatio,
	})
	if err != nil {
		CloseRuntimeOnInitError(ctx, runtime, runtime.Logger)

		return nil, fmt.Errorf("setup tracing: %w", err)
	}

	runtime.TraceShutdown = traceShutdown

	valkeyClient, err := createBootstrapValkeyClient(ctx, runtime.Logger, cfg.ValkeyURL, cfg.ValkeyDisableCache)
	if err != nil {
		CloseRuntimeOnInitError(ctx, runtime, runtime.Logger)

		return nil, fmt.Errorf("bootstrap valkey: %w", err)
	}

	runtime.ValkeyClient = valkeyClient

	return runtime, nil
}

func createBootstrapValkeyClient(ctx context.Context, logger *slog.Logger, rawURL string, disableCache bool) (valkey.Client, error) {
	deadline := valkeyBootstrapNow().Add(valkeyBootstrapMaxWait)
	attempt := 0

	for {
		attempt++

		client, err := NewValkeyClient(rawURL, disableCache)
		if err == nil {
			pingErr := pingValkeyClient(ctx, client)
			if pingErr == nil {
				return client, nil
			}

			client.Close()

			err = fmt.Errorf("ping valkey: %w", pingErr)
		} else {
			err = fmt.Errorf("create valkey client: %w", err)
		}

		if ctx.Err() != nil {
			return nil, fmt.Errorf("valkey bootstrap canceled after %d attempt(s): %w", attempt, ctx.Err())
		}

		if !shouldRetryValkeyBootstrap(deadline) {
			return nil, err
		}

		if logger != nil {
			logger.Warn("valkey_bootstrap_retrying",
				slog.Int("attempt", attempt),
				slog.Duration("retry_in", normalizedValkeyBootstrapRetryInterval()),
				slog.String("error", err.Error()),
			)
		}

		valkeyBootstrapSleep(normalizedValkeyBootstrapRetryInterval())
	}
}

func shouldRetryValkeyBootstrap(deadline time.Time) bool {
	if valkeyBootstrapMaxWait <= 0 {
		return false
	}

	return valkeyBootstrapNow().Before(deadline)
}

func normalizedValkeyBootstrapRetryInterval() time.Duration {
	if valkeyBootstrapRetryInterval <= 0 {
		return 100 * time.Millisecond
	}

	return valkeyBootstrapRetryInterval
}

func (r *RuntimeBootstrap) Close(ctx context.Context) error {
	if r == nil {
		return nil
	}

	var errs []string

	if r.ValkeyClient != nil {
		r.ValkeyClient.Close()

		r.ValkeyClient = nil
	}

	if r.TraceShutdown != nil {
		if err := r.TraceShutdown(context.WithoutCancel(ctx)); err != nil {
			errs = append(errs, err.Error())
		}

		r.TraceShutdown = nil
	}

	if r.LogCloser != nil {
		if err := r.LogCloser.Close(); err != nil {
			errs = append(errs, err.Error())
		}

		r.LogCloser = nil
	}

	if len(errs) > 0 {
		return fmt.Errorf("close runtime bootstrap: %s", strings.Join(errs, "; "))
	}

	return nil
}

func CloseRuntimeOnInitError(ctx context.Context, runtime *RuntimeBootstrap, logger *slog.Logger) {
	if runtime == nil {
		return
	}

	activeLogger := logger
	if activeLogger == nil {
		activeLogger = runtime.Logger
	}

	closeCtx := context.WithoutCancel(ctx)

	if err := runtime.Close(closeCtx); err != nil && activeLogger != nil {
		activeLogger.Warn("runtime_bootstrap_close_failed", slog.Any("error", err))
	}
}
