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

// loadEnvInto는 envutil strict 파서(IntE·BoolE·FloatE·DurationE 등)로 key를 읽어 dst에 쓴다.
// 빈 값은 def로 두고, 파싱할 수 없는 값은 기본값으로 대체하지 않고 key가 담긴 설정 오류로
// 돌려 기동을 실패시킨다. 실패 시 dst는 건드리지 않으며 오류에 원문 값을 싣지 않는다.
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
