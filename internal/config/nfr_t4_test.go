package config

import (
	"testing"
)

const testListenerAddr = ":31001"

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

func TestShouldWarnSharedListenerNoClientCert(t *testing.T) {
	t.Parallel()

	cases := []struct {
		name          string
		adminEnabled  bool
		h3Addr        string
		requireClient bool
		want          bool
	}{
		{"admin off", false, testListenerAddr, false, false},
		{"loopback bind", true, "127.0.0.1:31001", false, false},
		{"loopback host", true, "localhost:31001", false, false},
		{"ipv6 loopback", true, "[::1]:31001", false, false},
		{"client cert required", true, testListenerAddr, true, false},
		{"wildcard non-loopback no cert", true, testListenerAddr, false, true},
		{"explicit non-loopback no cert", true, "0.0.0.0:31001", false, true},
		{"public ip no cert", true, "10.0.0.5:31001", false, true},
	}

	for _, tc := range cases {
		t.Run(tc.name, func(t *testing.T) {
			t.Parallel()

			got := shouldWarnSharedListenerNoClientCert(tc.adminEnabled, tc.h3Addr, tc.requireClient)
			if got != tc.want {
				t.Fatalf("shouldWarnSharedListenerNoClientCert(%v,%q,%v) = %v, want %v",
					tc.adminEnabled, tc.h3Addr, tc.requireClient, got, tc.want)
			}
		})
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
