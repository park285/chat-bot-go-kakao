package config

import (
	"context"
	"fmt"
	"log/slog"
)

func loadConfigFromEnvWithOptions(ctx context.Context, role string, level slog.Level, _ loadRuntimeOptions) (*Config, error) {
	cfg := &Config{
		LogLevel: level,
	}

	if err := applySharedRuntimeEnvConfig(cfg); err != nil {
		return nil, fmt.Errorf("apply shared runtime env config: %w", err)
	}

	if role == "database" {
		if err := applyDatabaseMigrationEnvConfig(cfg); err != nil {
			return nil, fmt.Errorf("apply database migration env config: %w", err)
		}

		return cfg, nil
	}

	if err := applyBotRuntimeEnvConfig(ctx, cfg); err != nil {
		return nil, fmt.Errorf("apply bot runtime env config: %w", err)
	}

	applyLawBotEnvConfig(cfg)

	if err := applyDatabaseRuntimeEnvConfig(cfg); err != nil {
		return nil, fmt.Errorf("apply database runtime env config: %w", err)
	}

	if err := validateCommandAskTimeout(cfg.CommandAskJobTimeout, cfg.CLIProxyStreamTimeout, cfg.CommandCleanupTimeout, cfg.webSearchGroundingBudget()); err != nil {
		return nil, fmt.Errorf("validate command timeout budget: %w", err)
	}

	if err := validateCommandImageTimeout(cfg.CommandImageJobTimeout, cfg.ImageVisionTimeout); err != nil {
		return nil, fmt.Errorf("validate command image timeout budget: %w", err)
	}

	return cfg, nil
}
