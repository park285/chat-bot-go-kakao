package config

import (
	"strings"
	"testing"

	"github.com/park285/shared-go/pkg/workerconfig"
)

func TestValidateIrisWorkerProfileFadeoutRejectsRetiredPinnedLegacyModes(t *testing.T) {
	for _, mode := range []string{irisWorkerProfileModeLegacy, "off", "disabled"} {
		t.Run(mode, func(t *testing.T) {
			t.Setenv(irisWorkerProfileModeEnv, mode)

			problems := (&Config{}).validateIrisWorkerProfileFadeout()
			if len(problems) != 1 {
				t.Fatalf("problems = %v, want one retirement problem", problems)
			}

			if !strings.Contains(problems[0], "is retired") {
				t.Fatalf("problem = %q, want retired message", problems[0])
			}
		})
	}
}

func TestValidateIrisWorkerProfileFadeoutAllowsAutoModes(t *testing.T) {
	for _, mode := range []string{"", irisWorkerProfileModeAuto} {
		t.Run("mode="+mode, func(t *testing.T) {
			t.Setenv(irisWorkerProfileModeEnv, mode)

			if problems := (&Config{}).validateIrisWorkerProfileFadeout(); len(problems) != 0 {
				t.Fatalf("problems = %v, want none", problems)
			}
		})
	}
}

func TestValidateIrisWorkerProfileFadeoutRejectsUnknownMode(t *testing.T) {
	t.Setenv(irisWorkerProfileModeEnv, "shadow")

	problems := (&Config{}).validateIrisWorkerProfileFadeout()
	if len(problems) != 1 {
		t.Fatalf("problems = %v, want one unsupported mode problem", problems)
	}

	if !strings.Contains(problems[0], "allowed values are auto or strict") {
		t.Fatalf("problem = %q, want allowed values message", problems[0])
	}
}

func TestValidateIrisWorkerProfileFadeoutRejectsStrictLegacyFallback(t *testing.T) {
	t.Setenv(irisWorkerProfileModeEnv, irisWorkerProfileModeStrict)

	legacyProfile := workerconfig.LegacyIrisBotWebhookWorkerProfile()
	cfg := &Config{
		WebhookConfig: WebhookConfig{
			WorkerProfileVersion: legacyProfile.Version,
			WorkerProfileHash:    legacyProfile.ProfileHash(),
		},
	}

	problems := cfg.validateIrisWorkerProfileFadeout()
	if len(problems) != 1 {
		t.Fatalf("problems = %v, want one strict fallback problem", problems)
	}

	if !strings.Contains(problems[0], "legacy fallback profile is still active") {
		t.Fatalf("problem = %q, want legacy fallback message", problems[0])
	}
}

func TestValidateIrisWorkerProfileFadeoutAllowsStrictRuntimeProfile(t *testing.T) {
	t.Setenv(irisWorkerProfileModeEnv, irisWorkerProfileModeStrict)

	cfg := &Config{
		WebhookConfig: WebhookConfig{
			WorkerProfileVersion: 999,
			WorkerProfileHash:    "runtime-profile-hash",
		},
	}

	if problems := cfg.validateIrisWorkerProfileFadeout(); len(problems) != 0 {
		t.Fatalf("problems = %v, want none", problems)
	}
}
