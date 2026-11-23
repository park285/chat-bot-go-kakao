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
		"DATABASE_QUOTA_MAX_OPEN_CONNS must be >= 2",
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
		"DATABASE_QUOTA_MAX_OPEN_CONNS must be >= 2",
	)
}

func TestValidateBotRejectsRuntimePoolsOverPostgresBudget(t *testing.T) {
	t.Parallel()

	for metadata, wantErr := range map[int]bool{25: false, 26: true} {
		cfg := newValidConfig()

		cfg.DatabaseMaxOpenConns = metadata
		cfg.DatabaseQuotaMaxOpenConns = 4

		if !wantErr {
			if err := cfg.ValidateBot(); err != nil {
				t.Fatalf("ValidateBot() with %d+4 pools: %v", metadata, err)
			}

			continue
		}

		assertErrorContainsAll(t, cfg.ValidateBot(), "DATABASE_MAX_OPEN_CONNS + DATABASE_QUOTA_MAX_OPEN_CONNS must be <= 29")
	}
}

func TestValidateBotRequiresControlReserveInBothPools(t *testing.T) {
	t.Parallel()

	for _, maximum := range []int{1, 2, 4, 8} {
		cfg := newValidConfig()

		cfg.DatabaseMaxOpenConns = maximum
		cfg.DatabaseQuotaMaxOpenConns = maximum

		if maximum == 1 {
			assertErrorContainsAll(t, cfg.ValidateBot(),
				"DATABASE_MAX_OPEN_CONNS must be >= 2",
				"DATABASE_QUOTA_MAX_OPEN_CONNS must be >= 2",
			)
		} else if err := cfg.ValidateBot(); err != nil {
			t.Fatalf("ValidateBot() with max=%d: %v", maximum, err)
		}
	}
}
