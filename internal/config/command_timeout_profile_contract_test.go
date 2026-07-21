package config

import (
	"encoding/json"
	"strings"
	"testing"
	"time"
)

func TestLoadRejectsExplicitAskTimeoutBelowProviderCleanupBudget(t *testing.T) {
	setLoadTestEnv(t)
	t.Setenv("CLIPROXY_STREAM_TIMEOUT", "10m")
	setExplicitCommandTimeoutProfile(t, 614999)

	_, err := Load()
	if err == nil {
		t.Fatal("Load() error = nil")
	}

	for _, fragment := range []string{
		"command.ask_timeout_ms must be >= CLIPROXY_STREAM_TIMEOUT + command.cleanup_timeout_ms",
		"actual=614999",
		"required=615000",
		"CLIPROXY_STREAM_TIMEOUT=600000",
		"command.cleanup_timeout_ms=15000",
	} {
		if !strings.Contains(err.Error(), fragment) {
			t.Fatalf("Load() error %q does not contain %q", err, fragment)
		}
	}
}

func TestLoadPreservesExactExplicitAskTimeoutBudget(t *testing.T) {
	setLoadTestEnv(t)
	t.Setenv("CLIPROXY_STREAM_TIMEOUT", "10m")
	setExplicitCommandTimeoutProfile(t, 615000)

	cfg, err := Load()
	if err != nil {
		t.Fatalf("Load() error = %v", err)
	}

	if cfg.CommandAskJobTimeout != 615*time.Second {
		t.Fatalf("CommandAskJobTimeout = %v, want 615s", cfg.CommandAskJobTimeout)
	}

	if cfg.DrawWorkerProfile.Command.AskTimeoutMS != 615000 {
		t.Fatalf("explicit profile ask_timeout_ms = %d, want unchanged 615000", cfg.DrawWorkerProfile.Command.AskTimeoutMS)
	}

	if cfg.DrawWorkerProfile.Source != "profile-json" {
		t.Fatalf("worker profile source = %q, want profile-json", cfg.DrawWorkerProfile.Source)
	}
}

func TestLoadLegacyEnvDerivesTenMinuteProviderBudget(t *testing.T) {
	setLoadTestEnv(t)
	t.Setenv("CLIPROXY_STREAM_TIMEOUT", "10m")
	t.Setenv("CHATBOTGO_WORKER_PROFILE_JSON", "")
	t.Setenv("CHATBOTGO_WORKER_PROFILE_JSON_FILE", "")

	cfg, err := Load()
	if err != nil {
		t.Fatalf("Load() error = %v", err)
	}

	if cfg.CommandAskJobTimeout != 615*time.Second {
		t.Fatalf("legacy CommandAskJobTimeout = %v, want 615s", cfg.CommandAskJobTimeout)
	}

	if cfg.DrawWorkerProfile.Command.AskTimeoutMS != 615000 {
		t.Fatalf("legacy profile ask_timeout_ms = %d, want 615000", cfg.DrawWorkerProfile.Command.AskTimeoutMS)
	}
}

func setExplicitCommandTimeoutProfile(t *testing.T, askTimeoutMS int) {
	t.Helper()

	profile := newEnvDrawWorkerProfile(1, 8)

	profile.ProfileID = "chatbotgo-command-timeout-contract"
	profile.Command.AskTimeoutMS = askTimeoutMS

	raw, err := json.Marshal(profile)
	if err != nil {
		t.Fatalf("marshal worker profile: %v", err)
	}

	t.Setenv("CHATBOTGO_WORKER_PROFILE_JSON", string(raw))
	t.Setenv("CHATBOTGO_WORKER_PROFILE_JSON_FILE", "")
}
