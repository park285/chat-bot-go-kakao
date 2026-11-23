package config

import (
	"path/filepath"
	"strings"
	"testing"
)

func TestValidateBotPreflightsRuntimeDatabasePools(t *testing.T) {
	for _, tc := range []struct {
		name      string
		configure func(*Config)
		want      string
	}{
		{name: "missing TLS mode", configure: func(cfg *Config) { cfg.DatabaseURL = "postgres://user:synthetic-password@127.0.0.1:1/chatbot" }, want: "sslmode"},
		{name: "missing CA", configure: func(cfg *Config) {
			cfg.DatabaseURL = "postgres://127.0.0.1:1/chatbot?sslmode=verify-full&sslrootcert=" + filepath.Join(t.TempDir(), "missing-ca.pem")
		}, want: "preflight chatbotgo-metadata"},
	} {
		t.Run(tc.name, func(t *testing.T) {
			cfg := newValidConfig()
			tc.configure(cfg)

			err := cfg.ValidateBot()
			if err == nil || !strings.Contains(err.Error(), tc.want) {
				t.Fatalf("ValidateBot() = %v, want %q", err, tc.want)
			}

			if strings.Contains(err.Error(), "synthetic-password") {
				t.Fatal("database preflight exposed a password")
			}
		})
	}
}

func TestPreflightRuntimePoolsNamesOversizedPool(t *testing.T) {
	for _, tc := range []struct {
		name      string
		configure func(*Config)
		want      string
	}{
		{name: "metadata capacity", configure: func(cfg *Config) { cfg.DatabaseMaxOpenConns = 2147483648 }, want: "chatbotgo-metadata"},
		{name: "quota capacity", configure: func(cfg *Config) { cfg.DatabaseQuotaMaxOpenConns = 2147483648 }, want: "chatbotgo-quota"},
	} {
		t.Run(tc.name, func(t *testing.T) {
			cfg := newValidConfig()
			tc.configure(cfg)

			if err := cfg.PreflightRuntimePools(); err == nil || !strings.Contains(err.Error(), tc.want) {
				t.Fatalf("PreflightRuntimePools() = %v, want %q", err, tc.want)
			}
		})
	}
}

func TestValidateBotDatabasePreflightDoesNotConnect(t *testing.T) {
	cfg := newValidConfig()

	cfg.DatabaseURL = "postgres://127.0.0.1:1/chatbot?sslmode=disable"

	if err := cfg.ValidateBot(); err != nil {
		t.Fatalf("ValidateBot() rejected locally valid unreachable database: %v", err)
	}
}
