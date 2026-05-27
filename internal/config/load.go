package config

import (
	"context"
	"fmt"
	"log/slog"
)

func Load() (*Config, error) {
	cfg, err := loadWithContext(context.Background(), "bot")
	if err != nil {
		return nil, fmt.Errorf("load default bot config: %w", err)
	}

	if err := cfg.ValidateBot(); err != nil {
		return nil, fmt.Errorf("validate loaded default bot config: %w", err)
	}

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

	return cfg, nil
}

func LoadMemory() (*Config, error) {
	cfg, err := loadWithContext(context.Background(), "memory")
	if err != nil {
		return nil, fmt.Errorf("load memory config: %w", err)
	}

	if err := cfg.ValidateMemory(); err != nil {
		return nil, fmt.Errorf("validate loaded memory config: %w", err)
	}

	return cfg, nil
}

func LoadMemoryMigrate() (*Config, error) {
	cfg, err := LoadMemoryMigrateContext(context.Background())
	if err != nil {
		return nil, fmt.Errorf("load memory migrate config: %w", err)
	}

	return cfg, nil
}

func LoadMemoryMigrateContext(ctx context.Context) (*Config, error) {
	cfg, err := loadWithContext(ctx, "memory")
	if err != nil {
		return nil, fmt.Errorf("load memory migrate config: %w", err)
	}

	return cfg, nil
}

func loadWithContext(ctx context.Context, role string) (*Config, error) {
	if err := loadDotEnvFile(".env"); err != nil {
		return nil, fmt.Errorf("load .env: %w", err)
	}

	level, err := parseLogLevel(env("LOG_LEVEL", "info"))
	if err != nil {
		return nil, fmt.Errorf("parse LOG_LEVEL: %w", err)
	}

	cfg, err := loadRoleEnvConfigWithError(ctx, role, level)
	if err != nil {
		return nil, fmt.Errorf("load role env config: %w", err)
	}

	return cfg, nil
}

func loadRoleEnvConfig(role string, level slog.Level) *Config {
	cfg, err := loadRoleEnvConfigWithError(context.Background(), role, level)
	if err != nil {
		return &Config{LogLevel: level}
	}

	return cfg
}

func loadRoleEnvConfigWithError(ctx context.Context, role string, level slog.Level) (*Config, error) {
	cfg, err := loadConfigFromEnv(ctx, role, level)
	if err != nil {
		return nil, fmt.Errorf("load config from env: %w", err)
	}

	applyRoleDefaults(cfg, role)

	return cfg, nil
}
