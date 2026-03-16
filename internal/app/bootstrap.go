package app

import (
	"context"
	"errors"
	"fmt"
	"io"
	"log/slog"
	"strings"

	"github.com/valkey-io/valkey-go"

	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/observability"
)

var (
	createLogger     = newLogger
	setupTracing     = observability.SetupTracing
	pingValkeyClient = func(ctx context.Context, client valkey.Client) error {
		if client == nil {
			return errors.New("valkey client unavailable")
		}

		return client.Do(ctx, client.B().Ping().Build()).Error()
	}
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

	logger, logCloser, err := createLogger(cfg.LogLevel, cfg.LogFormat, cfg.LogDir, cfg.LogFile)
	if err != nil {
		return nil, fmt.Errorf("create logger: %w", err)
	}

	runtime.Logger = logger
	runtime.LogCloser = logCloser

	if cfg.MetricsEnabled {
		runtime.Metrics = newMetrics()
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

	valkeyClient, err := createValkeyClient(cfg.ValkeyURL, cfg.ValkeyDisableCache)
	if err != nil {
		CloseRuntimeOnInitError(ctx, runtime, runtime.Logger)
		return nil, fmt.Errorf("create valkey client: %w", err)
	}

	runtime.ValkeyClient = valkeyClient

	if err := pingValkeyClient(ctx, valkeyClient); err != nil {
		CloseRuntimeOnInitError(ctx, runtime, runtime.Logger)
		return nil, fmt.Errorf("ping valkey: %w", err)
	}

	return runtime, nil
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
