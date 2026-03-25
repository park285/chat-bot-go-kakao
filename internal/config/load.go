package config

import (
	"fmt"
	"log/slog"
)

func Load() (*Config, error) {
	cfg, err := LoadBot()
	if err != nil {
		return nil, fmt.Errorf("load default bot config: %w", err)
	}

	return cfg, nil
}

func LoadBot() (*Config, error) {
	cfg, err := load("bot")
	if err != nil {
		return nil, fmt.Errorf("load bot config: %w", err)
	}

	if err := cfg.ValidateBot(); err != nil {
		return nil, fmt.Errorf("validate loaded bot config: %w", err)
	}

	return cfg, nil
}

func LoadMemory() (*Config, error) {
	cfg, err := load("memory")
	if err != nil {
		return nil, fmt.Errorf("load memory config: %w", err)
	}

	if err := cfg.ValidateMemory(); err != nil {
		return nil, fmt.Errorf("validate loaded memory config: %w", err)
	}

	return cfg, nil
}

func LoadMemoryMigrate() (*Config, error) {
	cfg, err := load("memory")
	if err != nil {
		return nil, fmt.Errorf("load memory migrate config: %w", err)
	}

	return cfg, nil
}

func LoadFactorioBot() (*Config, error) {
	cfg, err := load("factorio-bot")
	if err != nil {
		return nil, fmt.Errorf("load factorio bot config: %w", err)
	}

	if err := cfg.ValidateFactorioBot(); err != nil {
		return nil, fmt.Errorf("validate loaded factorio bot config: %w", err)
	}

	return cfg, nil
}

func LoadFactorioIngest() (*Config, error) {
	cfg, err := load("factorio-ingest")
	if err != nil {
		return nil, fmt.Errorf("load factorio ingest config: %w", err)
	}

	if err := cfg.ValidateFactorioIngest(); err != nil {
		return nil, fmt.Errorf("validate loaded factorio ingest config: %w", err)
	}

	return cfg, nil
}

func load(role string) (*Config, error) {
	if err := loadDotEnvFile(".env"); err != nil {
		return nil, fmt.Errorf("load .env: %w", err)
	}

	level, err := parseLogLevel(env("LOG_LEVEL", "info"))
	if err != nil {
		return nil, fmt.Errorf("parse LOG_LEVEL: %w", err)
	}

	return loadRoleEnvConfig(role, level), nil
}

func loadRoleEnvConfig(role string, level slog.Level) *Config {
	cfg := loadConfigFromEnv(level)
	applyFactorioRoleEnvConfig(cfg, role)
	applyRoleDefaults(cfg, role)

	return cfg
}
