package config

import "log/slog"

func loadConfigFromEnv(level slog.Level) *Config {
	cfg := &Config{
		LogLevel: level,
	}
	applySharedRuntimeEnvConfig(cfg)
	applyBotRuntimeEnvConfig(cfg)
	applyLawBotEnvConfig(cfg)
	applyMemoryRuntimeEnvConfig(cfg)

	return cfg
}
