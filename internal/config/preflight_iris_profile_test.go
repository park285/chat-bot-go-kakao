package config

import (
	"context"
	"errors"
	"strings"
	"testing"
	"time"

	"github.com/park285/shared-go/pkg/workerconfig"
)

func TestBuildIrisWorkerProfilePreflightRuntimeProfilePasses(t *testing.T) {
	profile := workerconfig.DefaultIrisBotWebhookWorkerProfile()

	profile.ProfileID = "prod-standard-2026-05-26"

	result := buildIrisWorkerProfilePreflight("strict", profile, nil)

	if !result.FetchOK {
		t.Fatal("FetchOK = false, want true")
	}

	if !result.StrictWouldPass {
		t.Fatalf("StrictWouldPass = false, problems = %v", result.StrictProblems)
	}
}

func TestBuildIrisWorkerProfilePreflightFetchErrorFails(t *testing.T) {
	result := buildIrisWorkerProfilePreflight("strict", workerconfig.IrisBotWebhookWorkerProfile{}, errors.New("dial iris: connection refused"))

	if result.FetchOK {
		t.Fatal("FetchOK = true, want false on fetch error")
	}

	if result.StrictWouldPass {
		t.Fatal("StrictWouldPass = true, want false on fetch error")
	}

	if result.FetchError == "" {
		t.Fatal("FetchError empty, want the fetch error message")
	}

	if result.ProfileHash != "" {
		t.Fatalf("ProfileHash = %q, want empty when fetch fails", result.ProfileHash)
	}
}

func TestBuildIrisWorkerProfilePreflightZeroProfileFails(t *testing.T) {
	result := buildIrisWorkerProfilePreflight("strict", workerconfig.IrisBotWebhookWorkerProfile{}, nil)

	if result.StrictWouldPass {
		t.Fatalf("StrictWouldPass = true, want false for a version-0 profile; problems = %v", result.StrictProblems)
	}
}

func TestLoadBotForPreflightDoesNotRequireLiveWorkerProfile(t *testing.T) {
	setLoadTestEnv(t)
	t.Setenv("IRIS_BASE_URL", "http://127.0.0.1:1")
	t.Setenv("IRIS_CLIENT_TIMEOUT", "20ms")
	t.Setenv("IRIS_DIAL_TIMEOUT", "1ms")
	t.Setenv("IRIS_RESPONSE_HEADER_TIMEOUT", "1ms")

	cfg, err := LoadBotForPreflight(t.Context())
	if err != nil {
		t.Fatalf("LoadBotForPreflight() error = %v, want config for diagnostics", err)
	}

	ctx := t.Context()
	if deadline, ok := ctx.Deadline(); !ok || time.Until(deadline) > time.Second {
		var cancel func()

		ctx, cancel = contextWithTimeout(t, 100*time.Millisecond)

		defer cancel()
	}

	result := cfg.PreflightIrisWorkerProfile(ctx)
	if result.FetchOK {
		t.Fatal("FetchOK = true, want failed diagnostics fetch")
	}

	if result.StrictWouldPass {
		t.Fatal("StrictWouldPass = true, want false when diagnostics fetch fails")
	}

	if !strings.Contains(result.FetchError, "get Iris runtime diagnostics") {
		t.Fatalf("FetchError = %q, want diagnostics fetch error", result.FetchError)
	}
}

func contextWithTimeout(t *testing.T, timeout time.Duration) (context.Context, context.CancelFunc) {
	t.Helper()

	return context.WithTimeout(t.Context(), timeout)
}

func TestForceIrisWorkerProfileModeEnv(t *testing.T) {
	t.Setenv(irisWorkerProfileModeEnv, irisWorkerProfileModeStrict)

	restore := forceIrisWorkerProfileModeEnv(irisWorkerProfileModeAuto)

	if got := resolveIrisWorkerProfileMode(); got != irisWorkerProfileModeAuto {
		t.Fatalf("mode during preflight load = %q, want %q", got, irisWorkerProfileModeAuto)
	}

	restore()

	if got := resolveIrisWorkerProfileMode(); got != irisWorkerProfileModeStrict {
		t.Fatalf("mode after restore = %q, want %q", got, irisWorkerProfileModeStrict)
	}
}
