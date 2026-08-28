package config

import (
	"fmt"
	"time"

	"github.com/park285/shared-go/v2/pkg/envutil"
)

func applyDatabaseRuntimeEnvConfig(cfg *Config) error {
	databaseURL, err := envutil.StringOrSecretFile("DATABASE_URL", "")
	if err != nil {
		return fmt.Errorf("load DATABASE_URL: %w", err)
	}

	cfg.DatabaseURL = databaseURL
	cfg.DatabaseMaxOpenConns = envutil.Int("DATABASE_MAX_OPEN_CONNS", 8)
	cfg.DatabaseQuotaMaxOpenConns = envutil.Int("DATABASE_QUOTA_MAX_OPEN_CONNS", 4)
	cfg.DatabaseConnMaxLifetime = envutil.Duration("DATABASE_CONN_MAX_LIFETIME", time.Hour)
	cfg.DatabaseConnMaxIdleTime = envutil.Duration("DATABASE_CONN_MAX_IDLE_TIME", 15*time.Minute)

	return nil
}

func applyDatabaseMigrationEnvConfig(cfg *Config) error {
	databaseURL, err := envutil.StringOrSecretFile("DATABASE_MIGRATION_URL", "")
	if err != nil {
		return fmt.Errorf("load DATABASE_MIGRATION_URL: %w", err)
	}

	cfg.DatabaseURL = databaseURL

	return nil
}
