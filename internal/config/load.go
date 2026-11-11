package config

import (
	"context"
	"fmt"

	"github.com/park285/shared-go/v2/pkg/envutil"
)

func LoadBot() (*Config, error) {
	cfg, err := loadWithContext(context.Background(), "bot")
	if err != nil {
		return nil, fmt.Errorf("load bot config: %w", err)
	}

	if err := cfg.ValidateBot(); err != nil {
		return nil, fmt.Errorf("validate loaded bot config: %w", err)
	}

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

	if err := applyDatabaseRuntimeEnvConfig(cfg); err != nil {
		return nil, fmt.Errorf("apply database runtime env config: %w", err)
	}

	return cfg, nil
}
