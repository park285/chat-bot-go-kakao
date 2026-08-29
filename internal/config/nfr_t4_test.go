package config

import (
	"testing"
)

func TestApplyMemoryDatabaseEnvConfigDefaultsQuotaMaxOpenConns(t *testing.T) {
	t.Setenv("DATABASE_QUOTA_MAX_OPEN_CONNS", "")

	var cfg Config

	if err := applyDatabaseRuntimeEnvConfig(&cfg); err != nil {
		t.Fatalf("applyDatabaseRuntimeEnvConfig() error = %v", err)
	}

	if cfg.DatabaseQuotaMaxOpenConns != 4 {
		t.Fatalf("DatabaseQuotaMaxOpenConns default = %d, want 4", cfg.DatabaseQuotaMaxOpenConns)
	}
}

func TestApplyMemoryDatabaseEnvConfigOverridesQuotaMaxOpenConns(t *testing.T) {
	t.Setenv("DATABASE_QUOTA_MAX_OPEN_CONNS", "6")

	var cfg Config

	if err := applyDatabaseRuntimeEnvConfig(&cfg); err != nil {
		t.Fatalf("applyDatabaseRuntimeEnvConfig() error = %v", err)
	}

	if cfg.DatabaseQuotaMaxOpenConns != 6 {
		t.Fatalf("DatabaseQuotaMaxOpenConns override = %d, want 6", cfg.DatabaseQuotaMaxOpenConns)
	}
}

func TestValidateBotRejectsZeroQuotaMaxOpenConns(t *testing.T) {
	t.Parallel()

	cfg := newValidConfig()

	cfg.DatabaseQuotaMaxOpenConns = 0

	assertErrorContainsAll(t, cfg.ValidateBot(),
		"DATABASE_QUOTA_MAX_OPEN_CONNS must be >= 1",
	)
}

func TestValidateBotAcceptsPositiveQuotaMaxOpenConns(t *testing.T) {
	t.Parallel()

	cfg := newValidConfig()

	cfg.DatabaseQuotaMaxOpenConns = 4

	if err := cfg.ValidateBot(); err != nil {
		t.Fatalf("ValidateBot() with positive quota conns error = %v, want nil", err)
	}
}

func TestValidateBotRejectsZeroQuotaConnsWhenDatabaseConfigured(t *testing.T) {
	t.Parallel()

	cfg := newValidConfig()

	cfg.DatabaseURL = "postgres://localhost:5432/chatbot"
	cfg.DatabaseQuotaMaxOpenConns = 0

	assertErrorContainsAll(t, cfg.ValidateBot(),
		"DATABASE_QUOTA_MAX_OPEN_CONNS must be >= 1",
	)
}
