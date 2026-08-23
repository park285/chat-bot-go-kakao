package runtimekit

import (
	"context"
	"errors"
	"fmt"
	"io"
	"log/slog"
	"strings"
	"time"

	"github.com/park285/shared-go/v2/pkg/telemetry"
	"github.com/valkey-io/valkey-go"

	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/observability"
)

type telemetryProvider interface {
	Shutdown(context.Context) error
}

type telemetryProviderFactory func(context.Context, telemetry.Config) (telemetryProvider, error)

var (
	createLogger                                     = NewLogger
	createValkeyClient                               = NewValkeyClient
	createTelemetryProvider telemetryProviderFactory = func(ctx context.Context, cfg telemetry.Config) (telemetryProvider, error) {
		return telemetry.NewProvider(ctx, cfg)
	}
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
	WriterGuard   *ValkeyWriterGuard
}

type buildConfig struct {
	metricsFactory func(*config.Config) *observability.Metrics
	valkeyFactory  func(rawURL string, disableCache bool) (valkey.Client, error)
	writerGuard    bool
}

type BuildOption func(*buildConfig)

func WithMetricsFactory(factory func(*config.Config) *observability.Metrics) BuildOption {
	return func(c *buildConfig) {
		c.metricsFactory = factory
	}
}

func WithValkeyClientFactory(factory func(rawURL string, disableCache bool) (valkey.Client, error)) BuildOption {
	return func(c *buildConfig) {
		c.valkeyFactory = factory
	}
}

func WithValkeyWriterGuard() BuildOption {
	return func(c *buildConfig) {
		c.writerGuard = true
	}
}

func defaultMetricsFactory(cfg *config.Config) *observability.Metrics {
	if cfg.MetricsEnabled {
		return observability.NewMetrics()
	}

	return nil
}

func BuildRuntimeBootstrap(ctx context.Context, cfg *config.Config, opts ...BuildOption) (*RuntimeBootstrap, error) {
	build := buildConfig{metricsFactory: defaultMetricsFactory, valkeyFactory: createValkeyClient}

	for _, opt := range opts {
		opt(&build)
	}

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

	runtime.Metrics = build.metricsFactory(cfg)

	traceProvider, err := createTelemetryProvider(ctx, telemetry.Config{
		Enabled:        strings.TrimSpace(cfg.OTelExporterEndpoint) != "",
		ServiceName:    cfg.OTelServiceName,
		ServiceVersion: cfg.OTelServiceVersion,
		Environment:    cfg.OTelEnvironment,
		OTLPEndpoint:   cfg.OTelExporterEndpoint,
		OTLPInsecure:   cfg.OTelExporterInsecure,
		SampleRate:     cfg.OTelTraceSampleRatio,
	})
	if err != nil {
		CloseRuntimeOnInitError(ctx, runtime, runtime.Logger)

		return nil, fmt.Errorf("setup tracing: %w", err)
	}

	if traceProvider != nil {
		runtime.TraceShutdown = traceProvider.Shutdown
	}

	valkeyClient, err := createBootstrapValkeyClient(ctx, build.valkeyFactory, runtime.Logger, cfg.ValkeyURL, cfg.ValkeyDisableCache)
	if err != nil {
		CloseRuntimeOnInitError(ctx, runtime, runtime.Logger)

		return nil, fmt.Errorf("bootstrap valkey: %w", err)
	}

	runtime.ValkeyClient = valkeyClient

	if build.writerGuard {
		guard, err := AcquireValkeyWriterGuard(ctx, valkeyClient, defaultWriterGuardKey, "", defaultWriterGuardTTL)
		if err != nil {
			CloseRuntimeOnInitError(ctx, runtime, runtime.Logger)

			return nil, fmt.Errorf("acquire valkey writer guard: %w", err)
		}

		runtime.WriterGuard = guard
	}

	return runtime, nil
}

func createBootstrapValkeyClient(ctx context.Context, factory func(string, bool) (valkey.Client, error), logger *slog.Logger, rawURL string, disableCache bool) (valkey.Client, error) {
	if factory == nil {
		factory = createValkeyClient
	}

	deadline := valkeyBootstrapNow().Add(valkeyBootstrapMaxWait)
	attempt := 0

	for {
		attempt++

		client, err := factory(rawURL, disableCache)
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

	if r.WriterGuard != nil {
		if err := r.WriterGuard.CloseContext(context.WithoutCancel(ctx)); err != nil {
			errs = append(errs, err.Error())
		}

		r.WriterGuard = nil
	}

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
