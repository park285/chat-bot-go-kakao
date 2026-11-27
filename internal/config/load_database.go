package config

import (
	"fmt"

	"github.com/park285/shared-go/core/envutil"
)

func StateDBPathFromEnv() string {
	return envutil.String("STATE_DB_PATH", "")
}

func applyDatabaseMigrationEnvConfig(cfg *Config) error {
	databaseURL, err := envutil.StringOrSecretFile("DATABASE_MIGRATION_URL")
	if err != nil {
		return fmt.Errorf("load DATABASE_MIGRATION_URL: %w", err)
	}

	cfg.DatabaseURL = databaseURL

	return nil
}
