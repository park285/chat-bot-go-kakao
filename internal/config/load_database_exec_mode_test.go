package config

import (
	"os"
	"path/filepath"
	"strings"
	"testing"
)

func TestApplyDatabaseRuntimeEnvConfigRejectsQueryExecModeOverride(t *testing.T) {
	cases := []struct {
		name string
		dsn  string
	}{
		{"url query param", "postgres://bot@localhost:5432/bot?default_query_exec_mode=exec"},
		{"url query param non-exec value", "postgres://bot@localhost:5432/bot?default_query_exec_mode=simple_protocol"},
		{"keyword form", "host=localhost port=5432 dbname=bot user=bot default_query_exec_mode=exec"},
	}

	for _, tc := range cases {
		t.Run(tc.name, func(t *testing.T) {
			t.Setenv("DATABASE_URL", tc.dsn)

			cfg := &Config{}

			err := applyDatabaseRuntimeEnvConfig(cfg)
			if err == nil {
				t.Fatal("applyDatabaseRuntimeEnvConfig() = nil, want default_query_exec_mode rejection")
			}

			if !strings.Contains(err.Error(), "default_query_exec_mode") {
				t.Fatalf("applyDatabaseRuntimeEnvConfig() error = %v, want mention of default_query_exec_mode", err)
			}

			if cfg.DatabaseURL != "" {
				t.Fatalf("cfg.DatabaseURL = %q, want empty after rejection", cfg.DatabaseURL)
			}
		})
	}
}

func TestApplyDatabaseRuntimeEnvConfigRejectsQueryExecModeOverrideFromSecretFile(t *testing.T) {
	dsnPath := filepath.Join(t.TempDir(), "database-url")

	if err := os.WriteFile(dsnPath, []byte("postgres://bot@localhost:5432/bot?default_query_exec_mode=exec"), 0o600); err != nil {
		t.Fatalf("write secret file: %v", err)
	}

	t.Setenv("DATABASE_URL_FILE", dsnPath)

	err := applyDatabaseRuntimeEnvConfig(&Config{})
	if err == nil {
		t.Fatal("applyDatabaseRuntimeEnvConfig() = nil, want default_query_exec_mode rejection for file-delivered DSN")
	}

	if !strings.Contains(err.Error(), "default_query_exec_mode") {
		t.Fatalf("applyDatabaseRuntimeEnvConfig() error = %v, want mention of default_query_exec_mode", err)
	}
}

func TestApplyDatabaseRuntimeEnvConfigAcceptsPlainDSN(t *testing.T) {
	const dsn = "postgres://bot@localhost:5432/bot?sslmode=disable"

	t.Setenv("DATABASE_URL", dsn)

	cfg := &Config{}
	if err := applyDatabaseRuntimeEnvConfig(cfg); err != nil {
		t.Fatalf("applyDatabaseRuntimeEnvConfig() error = %v", err)
	}

	if cfg.DatabaseURL != dsn {
		t.Fatalf("cfg.DatabaseURL = %q, want %q", cfg.DatabaseURL, dsn)
	}
}
