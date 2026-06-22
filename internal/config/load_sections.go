package config

import (
	"context"
	"fmt"
	"log/slog"
)

func loadConfigFromEnv(ctx context.Context, role string, level slog.Level) (*Config, error) {
	cfg := &Config{
		LogLevel: level,
	}

	applySharedRuntimeEnvConfig(cfg)

	if role == "memory" {
		if err := applyMemoryRuntimeEnvConfig(cfg); err != nil {
			return nil, fmt.Errorf("apply memory runtime env config: %w", err)
		}

		return cfg, nil
	}

	if err := applyBotRuntimeEnvConfig(ctx, cfg); err != nil {
		return nil, fmt.Errorf("apply bot runtime env config: %w", err)
	}

	applyLawBotEnvConfig(cfg)

	if err := applyMemoryRuntimeEnvConfig(cfg); err != nil {
		return nil, fmt.Errorf("apply memory runtime env config: %w", err)
	}

	return cfg, nil
}
