package app

import (
	"context"

	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/observability"
	"github.com/kapu/chat-bot-go-kakao/internal/runtimekit"
)

type RuntimeBootstrap = runtimekit.RuntimeBootstrap

func BuildRuntimeBootstrap(ctx context.Context, cfg *config.Config) (*RuntimeBootstrap, error) {
	return runtimekit.BuildRuntimeBootstrap(ctx, cfg,
		runtimekit.WithMetricsFactory(func(*config.Config) *observability.Metrics {
			return newMetrics()
		}),
		runtimekit.WithValkeyClientFactory(createValkeyClient),
	)
}
