package cmdutil

import (
	"os"
	"path/filepath"
	"testing"
	"time"
)

func TestEnvHelpers(t *testing.T) {
	t.Setenv("CMDUTIL_STRING", " value ")
	t.Setenv("CMDUTIL_INT", "42")
	t.Setenv("CMDUTIL_INT_BAD", "oops")
	t.Setenv("CMDUTIL_DURATION", "15s")
	t.Setenv("CMDUTIL_DURATION_BAD", "later")

	if got := Env("CMDUTIL_STRING", "fallback"); got != "value" {
		t.Fatalf("Env() = %q, want %q", got, "value")
	}

	if got := Env("CMDUTIL_MISSING", "fallback"); got != "fallback" {
		t.Fatalf("Env() missing = %q, want fallback", got)
	}

	if got := EnvInt("CMDUTIL_INT", 7); got != 42 {
		t.Fatalf("EnvInt() = %d, want 42", got)
	}

	if got := EnvInt("CMDUTIL_INT_BAD", 7); got != 7 {
		t.Fatalf("EnvInt() invalid = %d, want fallback 7", got)
	}

	if got := EnvDuration("CMDUTIL_DURATION", time.Second); got != 15*time.Second {
		t.Fatalf("EnvDuration() = %v, want 15s", got)
	}

	if got := EnvDuration("CMDUTIL_DURATION_BAD", time.Second); got != time.Second {
		t.Fatalf("EnvDuration() invalid = %v, want fallback 1s", got)
	}
}

func TestLoadDotEnvFile(t *testing.T) {
	dir := t.TempDir()
	path := filepath.Join(dir, ".env")

	content := "# comment\nexport FIRST = value-one\nSECOND=\"value two\"\nTHIRD='value three'\nINVALID\nEXISTING=should-not-win\n"
	if err := os.WriteFile(path, []byte(content), 0o600); err != nil {
		t.Fatalf("WriteFile() error = %v", err)
	}

	t.Setenv("EXISTING", "already-set")

	if err := LoadDotEnvFile(path); err != nil {
		t.Fatalf("LoadDotEnvFile() error = %v", err)
	}

	if got := os.Getenv("FIRST"); got != "value-one" {
		t.Fatalf("FIRST = %q, want value-one", got)
	}

	if got := os.Getenv("SECOND"); got != "value two" {
		t.Fatalf("SECOND = %q, want value two", got)
	}

	if got := os.Getenv("THIRD"); got != "value three" {
		t.Fatalf("THIRD = %q, want value three", got)
	}

	if got := os.Getenv("EXISTING"); got != "already-set" {
		t.Fatalf("EXISTING = %q, want already-set", got)
	}
}

func TestLoadDotEnvFileMissingIsIgnored(t *testing.T) {
	t.Parallel()

	if err := LoadDotEnvFile(filepath.Join(t.TempDir(), "missing.env")); err != nil {
		t.Fatalf("LoadDotEnvFile() missing error = %v, want nil", err)
	}
}
