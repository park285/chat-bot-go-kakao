package config

import (
	"errors"
	"testing"

	"github.com/park285/shared-go/pkg/workerconfig"
)

func TestBuildIrisWorkerProfilePreflightRuntimeProfilePasses(t *testing.T) {
	profile := workerconfig.LegacyIrisBotWebhookWorkerProfile()

	profile.ProfileID = "prod-standard-2026-05-26"

	result := buildIrisWorkerProfilePreflight("strict", profile, nil)

	if !result.FetchOK {
		t.Fatal("FetchOK = false, want true")
	}

	if result.LegacyFallback {
		t.Fatal("LegacyFallback = true, want false for a distinct runtime profile")
	}

	if !result.StrictWouldPass {
		t.Fatalf("StrictWouldPass = false, problems = %v", result.StrictProblems)
	}
}

func TestBuildIrisWorkerProfilePreflightLegacyFallbackFails(t *testing.T) {
	result := buildIrisWorkerProfilePreflight("strict", workerconfig.LegacyIrisBotWebhookWorkerProfile(), nil)

	if !result.LegacyFallback {
		t.Fatal("LegacyFallback = false, want true for the legacy fallback profile")
	}

	if result.StrictWouldPass {
		t.Fatalf("StrictWouldPass = true, want false; problems = %v", result.StrictProblems)
	}

	if len(result.StrictProblems) == 0 {
		t.Fatal("StrictProblems empty, want a legacy-fallback problem")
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
}

func TestBuildIrisWorkerProfilePreflightZeroProfileFails(t *testing.T) {
	result := buildIrisWorkerProfilePreflight("strict", workerconfig.IrisBotWebhookWorkerProfile{}, nil)

	if result.StrictWouldPass {
		t.Fatalf("StrictWouldPass = true, want false for a version-0 profile; problems = %v", result.StrictProblems)
	}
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
