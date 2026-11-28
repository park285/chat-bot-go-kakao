package config

import (
	"log/slog"
	"os"
	"path/filepath"
	"strings"
	"testing"
)

func TestParseLogLevel(t *testing.T) {
	level, err := parseLogLevel("warning")
	if err != nil {
		t.Fatalf("parseLogLevel() error = %v", err)
	}

	if level != slog.LevelWarn {
		t.Fatalf("parseLogLevel() = %v, want %v", level, slog.LevelWarn)
	}

	if _, err := parseLogLevel("loud"); err == nil {
		t.Fatal("parseLogLevel() error = nil, want error")
	}
}

func TestLoadWithContextLoadsSharedDotEnvParser(t *testing.T) {
	setLoadTestEnv(t)
	t.Setenv("EXISTING_KEY", "keep")
	clearTestEnvKeys(t, "LOG_LEVEL", "FROM_DOT_ENV", "QUOTED_DOUBLE", "QUOTED_SINGLE", "EXPORTED_KEY")

	dir := t.TempDir()
	path := filepath.Join(dir, ".env")

	if err := os.WriteFile(path, []byte(strings.Join([]string{
		"",
		"# comment",
		"LOG_LEVEL=debug",
		"FROM_DOT_ENV=value",
		"QUOTED_DOUBLE=\"quoted\"",
		"QUOTED_SINGLE='single-quoted'",
		"export EXPORTED_KEY=exported",
		"EXISTING_KEY=override-attempt",
		"INVALID_LINE",
	}, "\n")), 0o600); err != nil {
		t.Fatalf("WriteFile(.env) error = %v", err)
	}

	t.Setenv("CHATBOTGO_LOAD_DOTENV", "true")
	t.Setenv("CHATBOTGO_DOTENV_PATH", path)

	cfg, err := loadWithContext(t.Context())
	if err != nil {
		t.Fatalf("loadWithContext() error = %v", err)
	}

	if cfg.LogLevel != slog.LevelDebug {
		t.Fatalf("LogLevel = %v, want %v with shared dotenv parser", cfg.LogLevel, slog.LevelDebug)
	}

	if got := os.Getenv("FROM_DOT_ENV"); got != "value" {
		t.Fatalf("FROM_DOT_ENV = %q, want %q", got, "value")
	}

	if got := os.Getenv("QUOTED_DOUBLE"); got != "quoted" {
		t.Fatalf("QUOTED_DOUBLE = %q, want %q", got, "quoted")
	}

	if got := os.Getenv("QUOTED_SINGLE"); got != "single-quoted" {
		t.Fatalf("QUOTED_SINGLE = %q, want %q", got, "single-quoted")
	}

	if got := os.Getenv("EXPORTED_KEY"); got != "exported" {
		t.Fatalf("EXPORTED_KEY = %q, want %q", got, "exported")
	}

	if got := os.Getenv("EXISTING_KEY"); got != "keep" {
		t.Fatalf("EXISTING_KEY = %q, want %q", got, "keep")
	}
}

func clearTestEnvKeys(t *testing.T, keys ...string) {
	t.Helper()

	for _, key := range keys {
		if err := os.Unsetenv(key); err != nil {
			t.Fatalf("Unsetenv(%s) error = %v", key, err)
		}

		t.Cleanup(func() {
			if err := os.Unsetenv(key); err != nil {
				t.Errorf("Unsetenv(%s) error = %v", key, err)
			}
		})
	}
}

func TestLoadWithContextDoesNotLoadDotEnvByDefault(t *testing.T) {
	setLoadTestEnv(t)
	clearTestEnvKeys(t, "LOG_LEVEL", "CHATBOTGO_LOAD_DOTENV")

	path := filepath.Join(t.TempDir(), ".env")
	if err := os.WriteFile(path, []byte("LOG_LEVEL=debug\n"), 0o600); err != nil {
		t.Fatalf("WriteFile(.env) error = %v", err)
	}

	t.Setenv("CHATBOTGO_DOTENV_PATH", path)

	cfg, err := loadWithContext(t.Context())
	if err != nil {
		t.Fatalf("loadWithContext() error = %v", err)
	}

	if cfg.LogLevel != slog.LevelInfo {
		t.Fatalf("LogLevel = %v, want default %v without dotenv opt-in", cfg.LogLevel, slog.LevelInfo)
	}
}

func TestLoadWithContextLoadsDotEnvWithExplicitOptIn(t *testing.T) {
	setLoadTestEnv(t)
	clearTestEnvKeys(t, "LOG_LEVEL")

	path := filepath.Join(t.TempDir(), "local.env")
	if err := os.WriteFile(path, []byte("LOG_LEVEL=debug\n"), 0o600); err != nil {
		t.Fatalf("WriteFile(local.env) error = %v", err)
	}

	t.Setenv("CHATBOTGO_LOAD_DOTENV", "true")
	t.Setenv("CHATBOTGO_DOTENV_PATH", path)

	cfg, err := loadWithContext(t.Context())
	if err != nil {
		t.Fatalf("loadWithContext() error = %v", err)
	}

	if cfg.LogLevel != slog.LevelDebug {
		t.Fatalf("LogLevel = %v, want %v with dotenv opt-in", cfg.LogLevel, slog.LevelDebug)
	}
}
