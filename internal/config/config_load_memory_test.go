package config

import (
	"net/http"
	"net/http/httptest"
	"sync/atomic"
	"testing"
)

func TestLoadMemoryMigrateDoesNotFetchIrisDiagnostics(t *testing.T) {
	t.Chdir(t.TempDir())
	setMemoryRoleEnvWithFailingIrisDiagnostics(t)

	cfg, err := LoadMemoryMigrateContext(t.Context())
	if err != nil {
		t.Fatalf("LoadMemoryMigrateContext() error = %v", err)
	}

	if cfg.DatabaseURL != testPostgresURL {
		t.Fatalf("DatabaseURL = %q, want %q", cfg.DatabaseURL, testPostgresURL)
	}
}

func TestLoadMemoryDoesNotFetchIrisDiagnostics(t *testing.T) {
	t.Chdir(t.TempDir())
	setMemoryRoleEnvWithFailingIrisDiagnostics(t)

	cfg, err := LoadMemory()
	if err != nil {
		t.Fatalf("LoadMemory() error = %v", err)
	}

	if cfg.DatabaseURL != testPostgresURL {
		t.Fatalf("DatabaseURL = %q, want %q", cfg.DatabaseURL, testPostgresURL)
	}
}

func setMemoryRoleEnvWithFailingIrisDiagnostics(t *testing.T) {
	t.Helper()

	for key, value := range loadTestEnvValues() {
		t.Setenv(key, value)
	}

	var calls atomic.Int32

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		calls.Add(1)
		http.Error(w, "memory role must not call Iris diagnostics", http.StatusInternalServerError)
	}))
	t.Cleanup(server.Close)

	t.Setenv("IRIS_BASE_URL", server.URL)
	t.Setenv("IRIS_TRANSPORT", protocolHTTP1)
	t.Setenv("IRIS_BOT_TOKEN", "memory-role-bot-token")
	t.Cleanup(func() {
		if got := calls.Load(); got != 0 {
			t.Fatalf("Iris diagnostics calls = %d, want 0", got)
		}
	})
}
