package app

import (
	"context"
	"fmt"

	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/observability"
	"github.com/kapu/chat-bot-go-kakao/internal/runtimekit"
)

func BuildRuntimeBootstrap(ctx context.Context, cfg *config.Config) (*runtimekit.RuntimeBootstrap, error) {
	runtime, err := runtimekit.BuildRuntimeBootstrap(ctx, cfg,
		runtimekit.WithMetricsFactory(func(*config.Config) *observability.Metrics {
			return newMetrics()
		}),
		runtimekit.WithValkeyClientFactory(createValkeyClient),
		runtimekit.WithValkeyWriterGuard(),
	)
	if err != nil {
		return nil, fmt.Errorf("build runtime bootstrap: %w", err)
	}

	return runtime, nil
}
