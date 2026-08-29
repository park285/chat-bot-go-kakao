package config

import (
	"os"
	"path/filepath"
	"strings"
	"testing"
	"time"
)

func TestLoadBotRequiresStrictLocalWorkerProfile(t *testing.T) {
	setLoadTestEnv(t)

	t.Setenv(workerProfileFileEnv, "")

	if _, err := LoadBot(); err == nil || !strings.Contains(err.Error(), "STACK_WORKER_PROFILE_FILE is required") {
		t.Fatalf("LoadBot() error = %v", err)
	}
}

func TestLoadBotAppliesExactWorkerProfile(t *testing.T) {
	setLoadTestEnv(t)

	cfg, err := LoadBot()
	if err != nil {
		t.Fatal(err)
	}

	if cfg.WorkerProfile == nil || cfg.WorkerProfile.Loaded.Profile.ProfileID != "chatbotgo-test" {
		t.Fatalf("WorkerProfile = %#v", cfg.WorkerProfile)
	}

	if cfg.InboxWorkers != 16 || cfg.InboxQueueSize != 128 || cfg.InboxJobTimeout != 2*time.Minute {
		t.Fatalf("inbox = %d/%d/%v", cfg.InboxWorkers, cfg.InboxQueueSize, cfg.InboxJobTimeout)
	}

	if cfg.CommandWorkers != 10 || cfg.CommandQueueSize != 100 || cfg.CommandAskJobTimeout != 255*time.Second || cfg.CommandStockJobTimeout != 4*time.Minute {
		t.Fatalf("command = %d/%d/%v/%v", cfg.CommandWorkers, cfg.CommandQueueSize, cfg.CommandAskJobTimeout, cfg.CommandStockJobTimeout)
	}

	if cfg.DrawFinalizeConcurrency != 2 || cfg.DrawFinalizeCapacity != 34 || cfg.WorkerShutdownTimeout != 30*time.Second {
		t.Fatalf("draw finalizer/shutdown = %d/%d/%v", cfg.DrawFinalizeConcurrency, cfg.DrawFinalizeCapacity, cfg.WorkerShutdownTimeout)
	}
}

func TestLoadBotRejectsUnknownWorkerSettings(t *testing.T) {
	setLoadTestEnv(t)

	raw, err := os.ReadFile(filepath.Join("testdata", "stack-worker-profile.json"))
	if err != nil {
		t.Fatal(err)
	}

	mutated := strings.Replace(string(raw), `"cleanup_timeout_ms": 5000`, `"cleanup_timeout_ms": 5000, "fallback_timeout_ms": 1`, 1)
	path := filepath.Join(t.TempDir(), "worker-profile.json")

	// #nosec G703 -- path is rooted in the test-owned temporary directory.
	if err := os.WriteFile(path, []byte(mutated), 0o600); err != nil {
		t.Fatal(err)
	}

	t.Setenv(workerProfileFileEnv, path)

	if _, err := LoadBot(); err == nil || !strings.Contains(err.Error(), "fallback_timeout_ms") {
		t.Fatalf("LoadBot() error = %v", err)
	}
}

func TestLoadBotRejectsStockTimeoutBelowRequestBudget(t *testing.T) {
	setLoadTestEnv(t)

	raw, err := os.ReadFile(filepath.Join("testdata", "stack-worker-profile.json"))
	if err != nil {
		t.Fatal(err)
	}

	mutated := strings.Replace(string(raw), `"stock_timeout_ms": 240000`, `"stock_timeout_ms": 239999`, 1)
	path := filepath.Join(t.TempDir(), "worker-profile.json")

	// #nosec G703 -- path is rooted in the test-owned temporary directory.
	if err := os.WriteFile(path, []byte(mutated), 0o600); err != nil {
		t.Fatal(err)
	}

	t.Setenv(workerProfileFileEnv, path)

	if _, err := LoadBot(); err == nil || !strings.Contains(err.Error(), "must cover the 240000ms") {
		t.Fatalf("LoadBot() error = %v, want stock timeout budget failure", err)
	}
}

func TestLoadDatabaseMigrateDoesNotRequireWorkerProfile(t *testing.T) {
	if err := os.Unsetenv(workerProfileFileEnv); err != nil {
		t.Fatalf("Unsetenv(%s) error = %v", workerProfileFileEnv, err)
	}

	t.Setenv("DATABASE_URL", testPostgresURL)

	if _, err := LoadDatabaseMigrateContext(t.Context()); err != nil {
		t.Fatalf("LoadDatabaseMigrateContext() error = %v", err)
	}
}
