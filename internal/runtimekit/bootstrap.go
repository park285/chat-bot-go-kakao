package runtimekit

import (
	"context"
	"errors"
	"fmt"
	"io"
	"log/slog"
	"time"

	"github.com/park285/shared-go/v2/pkg/runtime/lifecycle"
	"github.com/valkey-io/valkey-go"

	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/observability"
)

var errValkeyBootstrapBudget = errors.New("valkey bootstrap time budget exhausted")

const (
	valkeyBootstrapMaxWait       = 45 * time.Second
	valkeyBootstrapRetryInterval = time.Second
)

type RuntimeBootstrap struct {
	Logger       *slog.Logger
	LogCloser    io.Closer
	Metrics      *observability.Metrics
	ValkeyClient valkey.Client
	WriterGuard  *ValkeyWriterGuard
}

// 도중에 실패하면 이미 만든 자원을 닫고 nil을 돌려준다.
func BuildRuntimeBootstrap(ctx context.Context, cfg *config.Config) (*RuntimeBootstrap, error) {
	runtime := &RuntimeBootstrap{}

	logger, logCloser, err := NewLogger(cfg.LogLevel, cfg.LogFormat, cfg.LogDir, cfg.LogFile, LogRotation{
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

	runtime.Metrics = observability.NewMetrics()

	valkeyClient, err := createBootstrapValkeyClient(ctx, runtime.Logger, func(attemptCtx context.Context) (valkey.Client, error) {
		return connectBootstrapValkey(attemptCtx, cfg.ValkeyConfig)
	})
	if err != nil {
		return nil, errors.Join(fmt.Errorf("bootstrap valkey: %w", err), runtime.Close(ctx))
	}

	runtime.ValkeyClient = valkeyClient

	guard, err := AcquireValkeyWriterGuard(ctx, valkeyClient, defaultWriterGuardKey, "", defaultWriterGuardTTL)
	if err != nil {
		return nil, errors.Join(fmt.Errorf("acquire valkey writer guard: %w", err), runtime.Close(ctx))
	}

	runtime.WriterGuard = guard

	return runtime, nil
}

// 연결 설정 오류(errValkeyConfiguration)는 재시도해도 바뀌지 않으므로 바로 돌려준다.
func createBootstrapValkeyClient(
	ctx context.Context,
	logger *slog.Logger,
	connect func(context.Context) (valkey.Client, error),
) (valkey.Client, error) {
	deadline := time.Now().Add(valkeyBootstrapMaxWait)

	bootstrapCtx, cancel := context.WithTimeoutCause(ctx, valkeyBootstrapMaxWait, errValkeyBootstrapBudget)
	defer cancel()

	attempt := 0

	var lastErr error

	for {
		if bootstrapCtx.Err() != nil || !time.Now().Before(deadline) {
			return nil, fmt.Errorf("finish valkey bootstrap: %w", valkeyBootstrapExhaustedError(bootstrapCtx, lastErr))
		}

		attempt++

		client, err := connect(bootstrapCtx)
		if err == nil {
			return client, nil
		}

		lastErr = err

		if ctx.Err() != nil {
			return nil, fmt.Errorf("valkey bootstrap canceled after %d attempt(s): %w", attempt, context.Cause(ctx))
		}

		if errors.Is(err, errValkeyConfiguration) {
			return nil, err
		}

		if bootstrapCtx.Err() != nil {
			return nil, fmt.Errorf("valkey bootstrap attempt reached deadline: %w", err)
		}

		if !time.Now().Before(deadline) {
			return nil, fmt.Errorf("valkey bootstrap attempt exhausted retry budget: %w", err)
		}

		logger.Warn("valkey_bootstrap_retrying",
			slog.Int("attempt", attempt),
			slog.Duration("retry_in", valkeyBootstrapRetryInterval),
			slog.String("error", err.Error()),
		)

		if waitErr := waitValkeyBootstrap(bootstrapCtx, valkeyBootstrapRetryInterval); waitErr != nil {
			if ctx.Err() != nil {
				return nil, fmt.Errorf("valkey bootstrap canceled after %d attempt(s): %w", attempt, context.Cause(ctx))
			}

			return nil, lastErr
		}
	}
}

func connectBootstrapValkey(ctx context.Context, cfg config.ValkeyConfig) (valkey.Client, error) {
	client, err := NewValkeyClient(cfg)
	if err != nil {
		return nil, err
	}

	if err := client.Do(ctx, client.B().Ping().Build()).Error(); err != nil {
		client.Close()

		return nil, fmt.Errorf("ping valkey: %w", err)
	}

	return client, nil
}

func valkeyBootstrapExhaustedError(ctx context.Context, lastErr error) error {
	if lastErr != nil {
		return lastErr
	}

	return fmt.Errorf("valkey bootstrap budget ended before first attempt: %w", context.Cause(ctx))
}

func waitValkeyBootstrap(ctx context.Context, duration time.Duration) error {
	timer := time.NewTimer(duration)
	defer timer.Stop()

	select {
	case <-ctx.Done():
		return fmt.Errorf("wait for valkey bootstrap retry: %w", context.Cause(ctx))
	case <-timer.C:
		return nil
	}
}

func (r *RuntimeBootstrap) Close(ctx context.Context) error {
	if r == nil {
		return nil
	}

	steps := []lifecycle.CloseStep{
		{Name: "writer guard", Close: func(ctx context.Context) error {
			if r.WriterGuard == nil {
				return nil
			}

			err := r.WriterGuard.CloseContext(context.WithoutCancel(ctx))

			r.WriterGuard = nil

			return err
		}},
		{Name: "valkey client", Close: func(context.Context) error {
			if r.ValkeyClient != nil {
				r.ValkeyClient.Close()

				r.ValkeyClient = nil
			}

			return nil
		}},
		{Name: "log closer", Close: func(context.Context) error {
			if r.LogCloser == nil {
				return nil
			}

			err := r.LogCloser.Close()

			r.LogCloser = nil

			return err
		}},
	}

	// logger도 정리 대상이므로 종료 오류는 닫힌 logger에 쓰지 않고 호출자에게 반환한다.
	if err := lifecycle.RunCloseSteps(ctx, slog.New(slog.DiscardHandler), steps); err != nil {
		return fmt.Errorf("close runtime bootstrap: %w", err)
	}

	return nil
}
