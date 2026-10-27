package config

import (
	jsonv2 "encoding/json/v2"
	"os"
	"path/filepath"
	"strings"
	"testing"
	"time"

	"github.com/park285/shared-go/v2/pkg/workercontract"
)

func TestLoadBotRequiresStrictLocalWorkerProfile(t *testing.T) {
	setLoadTestEnv(t)

	t.Setenv(workercontract.ProfileFileEnv, "")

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

	if !cfg.DrawEnabled {
		t.Fatal("enabled draw profile did not enable draw execution")
	}

	if cfg.DrawFinalizeConcurrency != 2 || cfg.DrawFinalizeCapacity != 34 || cfg.WorkerShutdownTimeout != 30*time.Second {
		t.Fatalf("draw finalizer/shutdown = %d/%d/%v", cfg.DrawFinalizeConcurrency, cfg.DrawFinalizeCapacity, cfg.WorkerShutdownTimeout)
	}
}

func TestLoadBotRejectsRemovedFinalizerCapacity(t *testing.T) {
	setLoadTestEnv(t)

	raw, err := os.ReadFile(filepath.Join("testdata", "stack-worker-profile.json"))
	if err != nil {
		t.Fatal(err)
	}

	mutated := strings.Replace(string(raw), `"cleanup_timeout_ms": 5000`, `"cleanup_timeout_ms": 5000, "finalize_capacity": 66`, 1)
	path := filepath.Join(t.TempDir(), "worker-profile.json")

	// #nosec G703 -- 테스트가 소유한 임시 디렉터리 내부 경로다.
	if err := os.WriteFile(path, []byte(mutated), 0o600); err != nil {
		t.Fatal(err)
	}

	t.Setenv(workercontract.ProfileFileEnv, path)

	if _, err := LoadBot(); err == nil || !strings.Contains(err.Error(), "finalize_capacity") {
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

	// #nosec G703 -- 테스트가 소유한 임시 디렉터리 내부 경로다.
	if err := os.WriteFile(path, []byte(mutated), 0o600); err != nil {
		t.Fatal(err)
	}

	t.Setenv(workercontract.ProfileFileEnv, path)

	if _, err := LoadBot(); err == nil || !strings.Contains(err.Error(), "must cover the 240000ms") {
		t.Fatalf("LoadBot() error = %v, want stock timeout budget failure", err)
	}
}

func TestLoadBotRequiresProcessingLeaseStrictlyAboveCompleteEnvelope(t *testing.T) {
	for _, test := range []struct {
		name      string
		leaseMS   string
		wantError bool
	}{
		{name: "one millisecond above", leaseMS: "1875001"},
		{name: "previously accepted parent-only envelope", leaseMS: "735001", wantError: true},
		{name: "parent plus child without finalizer queue", leaseMS: "1380001", wantError: true},
		{name: "equal", leaseMS: "1875000", wantError: true},
		{name: "one millisecond below", leaseMS: "1874999", wantError: true},
	} {
		t.Run(test.name, func(t *testing.T) {
			setLoadTestEnv(t)

			raw, err := os.ReadFile(filepath.Join("testdata", "stack-worker-profile.json"))
			if err != nil {
				t.Fatal(err)
			}

			mutated := strings.Replace(string(raw), `"processing_lease_ms": 1920000`, `"processing_lease_ms": `+test.leaseMS, 1)
			path := filepath.Join(t.TempDir(), "worker-profile.json")

			// #nosec G703 -- 테스트가 소유한 임시 디렉터리 내부 경로다.
			if writeErr := os.WriteFile(path, []byte(mutated), 0o600); writeErr != nil {
				t.Fatal(writeErr)
			}

			t.Setenv(workercontract.ProfileFileEnv, path)

			_, loadErr := LoadBot()

			if test.wantError {
				if loadErr == nil || !strings.Contains(loadErr.Error(), "must exceed the longest queue plus attempt plus cleanup envelope") {
					t.Fatalf("LoadBot() error = %v, want processing lease envelope failure", loadErr)
				}

				return
			}

			if loadErr != nil {
				t.Fatalf("LoadBot() error = %v", loadErr)
			}
		})
	}
}

func TestLoadDatabaseMigrateDoesNotRequireWorkerProfile(t *testing.T) {
	if err := os.Unsetenv(workercontract.ProfileFileEnv); err != nil {
		t.Fatalf("Unsetenv(%s) error = %v", workercontract.ProfileFileEnv, err)
	}

	t.Setenv("DATABASE_URL", testPostgresURL)

	if _, err := LoadDatabaseMigrateContext(t.Context()); err != nil {
		t.Fatalf("LoadDatabaseMigrateContext() error = %v", err)
	}
}

func TestWorkerProfileRejectsDrawCleanupBelowDetachedQuotaRelease(t *testing.T) {
	setLoadTestEnv(t)

	profile, err := loadBotWorkerProfile()
	if err != nil {
		t.Fatal(err)
	}

	profile.Draw.CleanupTimeoutMS = 1
	if err := validateBotWorkerProfile(profile); err == nil || !strings.Contains(err.Error(), "must cover the quota release timeout") {
		t.Fatalf("unsafe quota cleanup accepted: %v", err)
	}
}

func TestWorkerProfileRejectsTerminalRetentionWithinIrisAdmissionRetention(t *testing.T) {
	setLoadTestEnv(t)

	profile, err := loadBotWorkerProfile()
	if err != nil {
		t.Fatal(err)
	}

	// 168h와 같은 값은 inbox 저장소 생성에서 거절되므로 사전 검증도 거절해야 한다.
	profile.WebhookInbox.TerminalRetentionMS = 604800000
	if err := validateBotWorkerProfile(profile); err == nil || !strings.Contains(err.Error(), "terminal_retention_ms must be in 604800001..2592000000") {
		t.Fatalf("terminal retention within Iris admission retention accepted: %v", err)
	}

	profile.WebhookInbox.TerminalRetentionMS = 604800001
	if err := validateBotWorkerProfile(profile); err != nil {
		t.Fatalf("terminal retention above Iris admission retention rejected: %v", err)
	}
}

func TestLoadBotRejectsUnsupportedDisabledWorkers(t *testing.T) {
	for _, workerID := range []string{"webhook_inbox", "command", "summary", "compaction"} {
		t.Run(workerID, func(t *testing.T) {
			setLoadTestEnv(t)
			setWorkerEnabledForTest(t, workerID, false)

			if _, err := LoadBot(); err == nil || !strings.Contains(err.Error(), workerID+".executor.enabled must be true") {
				t.Fatalf("LoadBot() error=%v, want disabled worker rejection", err)
			}
		})
	}
}

func TestLoadBotAllowsDisabledDrawWithDeepSeek(t *testing.T) {
	setLoadTestEnv(t)
	setWorkerEnabledForTest(t, "draw", false)
	t.Setenv("CHAT_PROVIDER", string(ChatProviderDeepSeek))
	t.Setenv("DEEPSEEK_API_KEY", "deepseek-test-key")
	t.Setenv(testOpenAIKeySetting, "")
	t.Setenv("CHAT_MODEL", "deepseek-v4-flash")
	t.Setenv("WEB_SEARCH_MODE", "disabled")
	t.Setenv("IMAGE_QUOTA_DAILY", "0")
	t.Setenv("IMAGE_GENERATION_SIZE", "not-an-image-size")
	t.Setenv("IMAGE_GENERATION_GROUNDING_TIMEOUT", "0s")
	t.Setenv("IMAGE_GENERATION_GROUNDING_RESPONSE_HEADER_TIMEOUT", "0s")

	cfg, err := LoadBot()
	if err != nil {
		t.Fatalf("LoadBot() error=%v", err)
	}

	if cfg.DrawEnabled || cfg.WorkerProfile.Loaded.Profile.Workers["draw"].Executor.Enabled {
		t.Fatal("disabled draw was enabled during profile application")
	}

	if cfg.DrawWorkers != 2 || cfg.DrawQueueSize != 32 {
		t.Fatalf("disabled profile bounds changed: workers=%d capacity=%d", cfg.DrawWorkers, cfg.DrawQueueSize)
	}
}

func setWorkerEnabledForTest(t *testing.T, workerID string, enabled bool) {
	t.Helper()

	profile, err := loadBotWorkerProfile()
	if err != nil {
		t.Fatal(err)
	}

	worker := profile.Loaded.Profile.Workers[workerID]

	worker.Executor.Enabled = enabled
	profile.Loaded.Profile.Workers[workerID] = worker

	raw, err := jsonv2.Marshal(profile.Loaded.Profile)
	if err != nil {
		t.Fatal(err)
	}

	path := filepath.Join(t.TempDir(), "worker-profile.json")
	// #nosec G703 -- 테스트가 소유한 임시 디렉터리 내부 경로다.
	if err := os.WriteFile(path, raw, 0o600); err != nil {
		t.Fatal(err)
	}

	t.Setenv(workercontract.ProfileFileEnv, path)
}

func TestCompactionTimeoutMinimumIsValidatedWithoutClamping(t *testing.T) {
	setLoadTestEnv(t)

	profile, err := loadBotWorkerProfile()
	if err != nil {
		t.Fatal(err)
	}

	for _, milliseconds := range []int64{14999, 15000, 15001} {
		worker := profile.Loaded.Profile.Workers[WorkerCompaction]

		worker.Executor.AttemptTimeout.Milliseconds = new(milliseconds)
		profile.Loaded.Profile.Workers[WorkerCompaction] = worker

		err := validateBotWorkerProfile(profile)

		if milliseconds < 15000 {
			if err == nil {
				t.Fatal("compaction below minimum accepted")
			}

			continue
		}

		if err != nil {
			t.Fatal(err)
		}

		var cfg Config

		applyBotWorkerProfile(&cfg, profile)

		if cfg.CompactionJobTimeout != workercontract.Milliseconds(milliseconds) {
			t.Fatalf("timeout changed: %v", cfg.CompactionJobTimeout)
		}
	}
}

func TestFinalizerCapacityCoversQueueAndRunningWorkers(t *testing.T) {
	setLoadTestEnv(t)

	profile, err := loadBotWorkerProfile()
	if err != nil {
		t.Fatal(err)
	}

	for id, worker := range profile.Loaded.Profile.Workers {
		queueCapacity := profile.WebhookInbox.PrefetchCapacity

		if id != WorkerWebhookInbox {
			queueCapacity = *worker.Queue.Capacity.Items
		}

		if got := finalizerCapacity(profile, id); got != int(queueCapacity)+worker.Executor.ConfiguredWorkers {
			t.Fatalf("%s finalizer capacity = %d", id, got)
		}

		if _, fixed := worker.Queue.MaxAge.FixedDuration(); !fixed {
			t.Fatalf("%s lost enforced max age", id)
		}
	}

	profile.Compaction.FinalizeConcurrency = finalizerCapacity(profile, WorkerCompaction) + 1
	if err := validateBotWorkerProfile(profile); err == nil {
		t.Fatal("finalizer concurrency exceeding derived capacity accepted")
	}
}
