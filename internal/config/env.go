package config

import (
	"fmt"
	"log/slog"
	"strings"
)

func parseLogLevel(raw string) (slog.Level, error) {
	switch strings.ToLower(strings.TrimSpace(raw)) {
	case "debug":
		return slog.LevelDebug, nil
	case "info", "":
		return slog.LevelInfo, nil
	case "warn", "warning":
		return slog.LevelWarn, nil
	case "error":
		return slog.LevelError, nil
	default:
		return slog.LevelInfo, fmt.Errorf("invalid LOG_LEVEL %q", raw)
	}
}

func loadEnvInto[T any](parse func(key string, def T) (T, error), key string, def T, dst *T) error {
	value, err := parse(key, def)
	if err != nil {
		return fmt.Errorf("load %s: %w", key, err)
	}

	*dst = value

	return nil
}

func validAdminRole(value string) bool {
	switch strings.ToLower(strings.TrimSpace(value)) {
	case "viewer", "operator", "admin":
		return true
	default:
		return false
	}
}
