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

func TestLoadDotEnvFile(t *testing.T) {
	t.Setenv("EXISTING_KEY", "keep")

	dir := t.TempDir()

	path := filepath.Join(dir, ".env")
	if err := os.WriteFile(path, []byte(strings.Join([]string{
		"",
		"# comment",
		"FROM_DOT_ENV=value",
		"QUOTED_DOUBLE=\"quoted\"",
		"QUOTED_SINGLE='single-quoted'",
		"export EXPORTED_KEY=exported",
		"EXISTING_KEY=override-attempt",
		"INVALID_LINE",
	}, "\n")), 0o600); err != nil {
		t.Fatalf("WriteFile(.env) error = %v", err)
	}

	if err := loadDotEnvFile(path); err != nil {
		t.Fatalf("loadDotEnvFile() error = %v", err)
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

func TestLoadWithContextDoesNotLoadDotEnvByDefault(t *testing.T) {
	t.Setenv("CHATBOTGO_LOAD_DOTENV", "")

	if err := os.Unsetenv("CHATBOTGO_LOAD_DOTENV"); err != nil {
		t.Fatalf("Unsetenv(CHATBOTGO_LOAD_DOTENV) error = %v", err)
	}

	t.Chdir(t.TempDir())

	if err := os.WriteFile(".env", []byte("LOG_LEVEL=debug\n"), 0o600); err != nil {
		t.Fatalf("WriteFile(.env) error = %v", err)
	}

	cfg, err := loadWithContext(t.Context(), "memory")
	if err != nil {
		t.Fatalf("loadWithContext() error = %v", err)
	}

	if cfg.LogLevel != slog.LevelInfo {
		t.Fatalf("LogLevel = %v, want default %v without dotenv opt-in", cfg.LogLevel, slog.LevelInfo)
	}
}

func TestLoadWithContextFailsClosedOnInsecureSecretFile(t *testing.T) {
	t.Chdir(t.TempDir())

	secretPath := filepath.Join(t.TempDir(), "database_url")
	if err := os.WriteFile(secretPath, []byte("postgres://chatbot@localhost:5432/chatbot\n"), 0o600); err != nil {
		t.Fatalf("WriteFile(secret) error = %v", err)
	}

	if err := os.Chmod(secretPath, 0o644); err != nil { //nolint:gosec // regression test intentionally creates an insecure secret-file mode.
		t.Fatalf("Chmod(secret) error = %v", err)
	}

	t.Setenv("DATABASE_URL", "")

	if err := os.Unsetenv("DATABASE_URL"); err != nil {
		t.Fatalf("Unsetenv(DATABASE_URL) error = %v", err)
	}

	t.Setenv("DATABASE_URL_FILE", secretPath)

	_, err := loadWithContext(t.Context(), "memory")
	if err == nil {
		t.Fatal("loadWithContext() error = nil, want fail-closed error for insecure DATABASE_URL_FILE")
	}

	if !strings.Contains(err.Error(), "insecure permissions") {
		t.Fatalf("loadWithContext() error = %q, want substring %q", err.Error(), "insecure permissions")
	}
}

func TestLoadWithContextLoadsDotEnvWithExplicitOptIn(t *testing.T) {
	t.Setenv("CHATBOTGO_LOAD_DOTENV", "true")
	t.Setenv("CHATBOTGO_DOTENV_PATH", "local.env")
	t.Chdir(t.TempDir())

	if err := os.WriteFile("local.env", []byte("LOG_LEVEL=debug\n"), 0o600); err != nil {
		t.Fatalf("WriteFile(local.env) error = %v", err)
	}

	cfg, err := loadWithContext(t.Context(), "memory")
	if err != nil {
		t.Fatalf("loadWithContext() error = %v", err)
	}

	if cfg.LogLevel != slog.LevelDebug {
		t.Fatalf("LogLevel = %v, want %v with dotenv opt-in", cfg.LogLevel, slog.LevelDebug)
	}
}
