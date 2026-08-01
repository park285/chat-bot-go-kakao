package config

import (
	"errors"
	"fmt"
	"strings"
	"time"

	"github.com/park285/shared-go/pkg/envutil"
)

func applyDatabaseRuntimeEnvConfig(cfg *Config) error {
	databaseURL, err := envutil.StringOrSecretFile("DATABASE_URL", "")
	if err != nil {
		return fmt.Errorf("load DATABASE_URL: %w", err)
	}

	if err := rejectQueryExecModeOverride(databaseURL); err != nil {
		return fmt.Errorf("load DATABASE_URL: %w", err)
	}

	cfg.DatabaseURL = databaseURL
	cfg.DatabaseMaxOpenConns = envutil.Int("DATABASE_MAX_OPEN_CONNS", 8)
	cfg.DatabaseQuotaMaxOpenConns = envutil.Int("DATABASE_QUOTA_MAX_OPEN_CONNS", 4)
	cfg.DatabaseMaxIdleConns = envutil.Int("DATABASE_MAX_IDLE_CONNS", 8)
	cfg.DatabaseConnMaxLifetime = envutil.Duration("DATABASE_CONN_MAX_LIFETIME", time.Hour)
	cfg.DatabaseConnMaxIdleTime = envutil.Duration("DATABASE_CONN_MAX_IDLE_TIME", 15*time.Minute)

	return nil
}

// pgx는 DSN의 default_query_exec_mode를 그대로 적용해 파라미터 인코딩을 바꾼다 — exec 계열이면
// []byte→bytea text·time.Time UTC 정규화로 ::jsonb/DATE 바인딩이 깨진다(2026-08-01 hololive 장애 클래스).
// 이 저장소의 바인딩은 pgx 기본 cache_statement로만 검증되었으므로 키 유입 자체를 막는다.
func rejectQueryExecModeOverride(databaseURL string) error {
	if strings.Contains(databaseURL, "default_query_exec_mode") {
		return errors.New("DATABASE_URL must not set default_query_exec_mode; chat-bot-go-kakao supports only the pgx default cache_statement")
	}

	return nil
}
