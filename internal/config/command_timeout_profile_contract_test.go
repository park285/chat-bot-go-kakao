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

func TestLoadRejectsExplicitImageTimeoutWithoutExecutionMargin(t *testing.T) {
	setLoadTestEnv(t)
	t.Setenv("CLIPROXY_STREAM_TIMEOUT", "3m")
	t.Setenv("IMAGE_VISION_TIMEOUT", "90s")
	setExplicitImageTimeoutProfile(t, 134999)

	_, err := Load()
	if err == nil {
		t.Fatal("Load() error = nil")
	}

	for _, fragment := range []string{
		"command.image_timeout_ms must be >= cumulative_image_download_budget + IMAGE_VISION_TIMEOUT + execution_margin",
		"actual=134999",
		"required=135000",
	} {
		if !strings.Contains(err.Error(), fragment) {
			t.Fatalf("Load() error %q does not contain %q", err, fragment)
		}
	}
}

func TestLoadPreservesExactExplicitImageTimeoutBudget(t *testing.T) {
	setLoadTestEnv(t)
	t.Setenv("CLIPROXY_STREAM_TIMEOUT", "3m")
	t.Setenv("IMAGE_VISION_TIMEOUT", "90s")
	setExplicitImageTimeoutProfile(t, 135000)

	cfg, err := Load()
	if err != nil {
		t.Fatalf("Load() error = %v", err)
	}

	if cfg.CommandImageJobTimeout != 135*time.Second || cfg.DrawWorkerProfile.Command.ImageTimeoutMS != 135000 {
		t.Fatalf(
			"image timeout = (%v, %d), want (135s, 135000)",
			cfg.CommandImageJobTimeout,
			cfg.DrawWorkerProfile.Command.ImageTimeoutMS,
		)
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

	wantImageTimeout := 30*time.Second + cfg.ImageVisionTimeout + 15*time.Second
	wantImageTimeoutMS := int(wantImageTimeout / time.Millisecond)

	if cfg.CommandImageJobTimeout != wantImageTimeout || cfg.DrawWorkerProfile.Command.ImageTimeoutMS != wantImageTimeoutMS {
		t.Fatalf(
			"legacy image timeout = (%v, %d), want (%v, %d)",
			cfg.CommandImageJobTimeout,
			cfg.DrawWorkerProfile.Command.ImageTimeoutMS,
			wantImageTimeout,
			wantImageTimeoutMS,
		)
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

func setExplicitImageTimeoutProfile(t *testing.T, imageTimeoutMS int) {
	t.Helper()

	profile := newEnvDrawWorkerProfile(1, 8)

	profile.ProfileID = "chatbotgo-image-timeout-contract"
	profile.Command.AskTimeoutMS = 195000
	profile.Command.ImageTimeoutMS = imageTimeoutMS

	raw, err := json.Marshal(profile)
	if err != nil {
		t.Fatalf("marshal worker profile: %v", err)
	}

	t.Setenv("CHATBOTGO_WORKER_PROFILE_JSON", string(raw))
	t.Setenv("CHATBOTGO_WORKER_PROFILE_JSON_FILE", "")
}
