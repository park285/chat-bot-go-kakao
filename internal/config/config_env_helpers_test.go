package config

import (
	"log/slog"
	"os"
	"path/filepath"
	"strings"
	"testing"
	"time"
)

func TestEnvStringHelpers(t *testing.T) {
	t.Setenv("STRING_KEY", "  value  ")

	if got := env("STRING_KEY", "fallback"); got != "value" {
		t.Fatalf("env() = %q, want %q", got, "value")
	}

	if got := env("MISSING_KEY", "fallback"); got != "fallback" {
		t.Fatalf("env() missing = %q, want %q", got, "fallback")
	}

	if got := envOrFile("MISSING_SECRET", "fallback"); got != "fallback" {
		t.Fatalf("envOrFile() missing = %q, want %q", got, "fallback")
	}
}

func TestEnvBoolAndNumberHelpers(t *testing.T) {
	t.Setenv("BOOL_TRUE", "on")
	t.Setenv("BOOL_INVALID", "maybe")
	t.Setenv("INT_KEY", "42")
	t.Setenv("INT_INVALID", "x")
	t.Setenv("FLOAT_KEY", "1.25")
	t.Setenv("FLOAT_INVALID", "x")

	if got := envBool("BOOL_TRUE", false); !got {
		t.Fatal("envBool() = false, want true")
	}

	if got := envBool("BOOL_INVALID", true); !got {
		t.Fatal("envBool() invalid = false, want fallback true")
	}

	if got := envInt("INT_KEY", 1); got != 42 {
		t.Fatalf("envInt() = %d, want %d", got, 42)
	}

	if got := envInt("INT_INVALID", 7); got != 7 {
		t.Fatalf("envInt() invalid = %d, want fallback %d", got, 7)
	}

	if got := envFloat("FLOAT_KEY", 0.1); got != 1.25 {
		t.Fatalf("envFloat() = %v, want %v", got, 1.25)
	}

	if got := envFloat("FLOAT_INVALID", 0.1); got != 0.1 {
		t.Fatalf("envFloat() invalid = %v, want fallback %v", got, 0.1)
	}
}

func TestEnvDurationAndMapHelpers(t *testing.T) {
	t.Setenv("DURATION_KEY", "15s")
	t.Setenv("DURATION_INVALID", "later")
	t.Setenv("MAP_KEY", "user-a=viewer,user-b:operator")

	if got := envDuration("DURATION_KEY", time.Second); got != 15*time.Second {
		t.Fatalf("envDuration() = %v, want %v", got, 15*time.Second)
	}

	if got := envDuration("DURATION_INVALID", time.Second); got != time.Second {
		t.Fatalf("envDuration() invalid = %v, want fallback %v", got, time.Second)
	}

	if got := envMap("MAP_KEY"); len(got) != 2 || got["user-a"] != "viewer" || got["user-b"] != "operator" {
		t.Fatalf("envMap() = %#v", got)
	}
}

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

func TestEnvOrFile(t *testing.T) {
	dir := t.TempDir()

	secretPath := filepath.Join(dir, "secret.txt")
	if err := os.WriteFile(secretPath, []byte("  secret-from-file  \n"), 0o600); err != nil {
		t.Fatalf("WriteFile(secret) error = %v", err)
	}

	t.Setenv("SECRET_FILE", secretPath)

	if got := envOrFile("SECRET", "fallback"); got != "secret-from-file" {
		t.Fatalf("envOrFile(file) = %q, want %q", got, "secret-from-file")
	}

	t.Setenv("SECRET", "inline-secret")

	if got := envOrFile("SECRET", "fallback"); got != "inline-secret" {
		t.Fatalf("envOrFile(env wins) = %q, want %q", got, "inline-secret")
	}

	t.Setenv("BROKEN_FILE", filepath.Join(dir, "missing.txt"))

	if got := envOrFile("BROKEN", "fallback"); got != "fallback" {
		t.Fatalf("envOrFile(broken file) = %q, want %q", got, "fallback")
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
