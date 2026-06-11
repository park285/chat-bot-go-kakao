package config

import (
	"context"
	"fmt"
	"log/slog"

	"github.com/park285/shared-go/pkg/envutil"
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
	if err := loadLocalDotEnvFileIfEnabled(); err != nil {
		return nil, fmt.Errorf("load local dotenv: %w", err)
	}

	level, err := parseLogLevel(envutil.String("LOG_LEVEL", "info"))
	if err != nil {
		return nil, fmt.Errorf("parse LOG_LEVEL: %w", err)
	}

	cfg, err := loadRoleEnvConfigWithError(ctx, role, level)
	if err != nil {
		return nil, fmt.Errorf("load role env config: %w", err)
	}

	return cfg, nil
}

func loadLocalDotEnvFileIfEnabled() error {
	if !envutil.Bool("CHATBOTGO_LOAD_DOTENV", false) {
		return nil
	}

	path := envutil.String("CHATBOTGO_DOTENV_PATH", ".env")
	if err := loadDotEnvFile(path); err != nil {
		return fmt.Errorf("load %s: %w", path, err)
	}

	return nil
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
