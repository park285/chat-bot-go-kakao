package config

import (
	"context"
	"fmt"
	"log/slog"
)

func loadConfigFromEnvWithOptions(ctx context.Context, role string, level slog.Level, options loadRuntimeOptions) (*Config, error) {
	cfg := &Config{
		LogLevel: level,
	}

	if err := applySharedRuntimeEnvConfig(cfg); err != nil {
		return nil, fmt.Errorf("apply shared runtime env config: %w", err)
	}

	if role == "database" {
		if err := applyDatabaseRuntimeEnvConfig(cfg); err != nil {
			return nil, fmt.Errorf("apply database runtime env config: %w", err)
		}

		return cfg, nil
	}

	if err := applyBotRuntimeEnvConfigWithOptions(ctx, cfg, botRuntimeEnvConfigOptions{
		SkipWebhookWorkerProfile: options.SkipBotWebhookProfile,
	}); err != nil {
		return nil, fmt.Errorf("apply bot runtime env config: %w", err)
	}

	applyLawBotEnvConfig(cfg)

	if err := applyDatabaseRuntimeEnvConfig(cfg); err != nil {
		return nil, fmt.Errorf("apply database runtime env config: %w", err)
	}

	applyChatBotJobProfile(cfg)

	if err := validateCommandAskTimeout(cfg.CommandAskJobTimeout, cfg.CLIProxyStreamTimeout, cfg.CommandCleanupTimeout); err != nil {
		return nil, fmt.Errorf("validate command timeout budget: %w", err)
	}

	if err := validateCommandImageTimeout(cfg.CommandImageJobTimeout, cfg.ImageVisionTimeout); err != nil {
		return nil, fmt.Errorf("validate command image timeout budget: %w", err)
	}

	return cfg, nil
}
