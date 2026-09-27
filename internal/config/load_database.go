package config

import (
	"errors"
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

	return errors.Join(
		loadEnvInto(envutil.IntE, "DATABASE_MAX_OPEN_CONNS", 8, &cfg.DatabaseMaxOpenConns),
		loadEnvInto(envutil.IntE, "DATABASE_QUOTA_MAX_OPEN_CONNS", 4, &cfg.DatabaseQuotaMaxOpenConns),
		loadEnvInto(envutil.DurationE, "DATABASE_CONN_MAX_LIFETIME", time.Hour, &cfg.DatabaseConnMaxLifetime),
		loadEnvInto(envutil.DurationE, "DATABASE_CONN_MAX_IDLE_TIME", 15*time.Minute, &cfg.DatabaseConnMaxIdleTime),
	)
}

func applyDatabaseMigrationEnvConfig(cfg *Config) error {
	databaseURL, err := envutil.StringOrSecretFile("DATABASE_MIGRATION_URL", "")
	if err != nil {
		return fmt.Errorf("load DATABASE_MIGRATION_URL: %w", err)
	}

	cfg.DatabaseURL = databaseURL

	return nil
}
