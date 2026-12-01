package config

import (
	"context"
	"fmt"

	"github.com/park285/shared-go/core/envutil"
)

func LoadBot(ctx context.Context) (*Config, error) {
	cfg, err := loadWithContext(ctx)
	if err != nil {
		return nil, fmt.Errorf("load bot config: %w", err)
	}

	if err := cfg.ValidateBot(); err != nil {
		return nil, fmt.Errorf("validate loaded bot config: %w", err)
	}

	return cfg, nil
}

func loadWithContext(ctx context.Context) (*Config, error) {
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

	if err := applyBotRuntimeEnvConfig(ctx, cfg); err != nil {
		return nil, fmt.Errorf("apply bot runtime env config: %w", err)
	}

	cfg.StateDBPath = StateDBPathFromEnv()

	return cfg, nil
}
