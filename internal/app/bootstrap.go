package app

import (
	"context"
	"fmt"

	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/observability"
	"github.com/kapu/chat-bot-go-kakao/internal/runtimekit"
)

type RuntimeBootstrap = runtimekit.RuntimeBootstrap

func BuildRuntimeBootstrap(ctx context.Context, cfg *config.Config) (*RuntimeBootstrap, error) {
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
