package config

import (
	"context"
	"fmt"
	"log/slog"

	"github.com/park285/shared-go/v2/pkg/envutil"
)

func Load() (*Config, error) {
	cfg, err := loadWithContext(context.Background(), "bot")
	if err != nil {
		return nil, fmt.Errorf("load default bot config: %w", err)
	}

	if err := cfg.ValidateBot(); err != nil {
		return nil, fmt.Errorf("validate loaded default bot config: %w", err)
	}

	cfg.warnSharedListenerHardening(slog.Default())

	return cfg, nil
}

func LoadBot() (*Config, error) {
	cfg, err := loadWithContext(context.Background(), "bot")
	if err != nil {
		return nil, fmt.Errorf("load bot config: %w", err)
	}

	if err := cfg.ValidateBot(); err != nil {
		return nil, fmt.Errorf("validate loaded bot config: %w", err)
	}

	cfg.warnSharedListenerHardening(slog.Default())

	return cfg, nil
}

func LoadDatabaseMigrateContext(ctx context.Context) (*Config, error) {
	cfg, err := loadWithContext(ctx, "database")
	if err != nil {
		return nil, fmt.Errorf("load database migrate config: %w", err)
	}

	return cfg, nil
}

func loadWithContext(ctx context.Context, role string) (*Config, error) {
	cfg, err := loadWithContextOptions(ctx, role, loadRuntimeOptions{})
	if err != nil {
		return nil, fmt.Errorf("load config with context options: %w", err)
	}

	return cfg, nil
}

type loadRuntimeOptions struct {
	SkipBotWebhookProfile bool
}

func loadWithContextOptions(ctx context.Context, role string, options loadRuntimeOptions) (*Config, error) {
	if err := envutil.LoadDotenv(envutil.DotenvOptions{
		LocalEnableKey: "CHATBOTGO_LOAD_DOTENV",
		LocalPathKey:   "CHATBOTGO_DOTENV_PATH",
	}); err != nil {
		return nil, fmt.Errorf("load local dotenv: %w", err)
	}

	level, err := parseLogLevel(envutil.String("LOG_LEVEL", "info"))
	if err != nil {
		return nil, fmt.Errorf("parse LOG_LEVEL: %w", err)
	}

	cfg, err := loadRoleEnvConfigWithErrorOptions(ctx, role, level, options)
	if err != nil {
		return nil, fmt.Errorf("load role env config: %w", err)
	}

	return cfg, nil
}

func loadRoleEnvConfigWithErrorOptions(ctx context.Context, role string, level slog.Level, options loadRuntimeOptions) (*Config, error) {
	cfg, err := loadConfigFromEnvWithOptions(ctx, role, level, options)
	if err != nil {
		return nil, fmt.Errorf("load config from env: %w", err)
	}

	return cfg, nil
}
