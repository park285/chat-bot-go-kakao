package config

import (
	"context"
	"fmt"
	"log/slog"
)

func loadConfigFromEnv(ctx context.Context, level slog.Level) (*Config, error) {
	cfg := &Config{
		LogLevel: level,
	}

	applySharedRuntimeEnvConfig(cfg)

	if err := applyBotRuntimeEnvConfig(ctx, cfg); err != nil {
		return nil, fmt.Errorf("apply bot runtime env config: %w", err)
	}

	applyLawBotEnvConfig(cfg)
	applyMemoryRuntimeEnvConfig(cfg)

	return cfg, nil
}
