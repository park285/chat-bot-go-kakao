package config

import (
	"strings"
	"testing"
)

func TestValidateIrisWorkerProfileRequiresRuntimeProfile(t *testing.T) {
	problems := (&Config{}).validateIrisWorkerProfile()
	if len(problems) != 1 {
		t.Fatalf("problems = %v, want one missing-profile problem", problems)
	}

	if !strings.Contains(problems[0], "requires a worker profile") {
		t.Fatalf("problem = %q, want strict profile requirement", problems[0])
	}
}

func TestValidateIrisWorkerProfileAcceptsAppliedRuntimeProfile(t *testing.T) {
	cfg := &Config{WebhookConfig: WebhookConfig{
		WorkerProfileVersion: 999,
		WorkerProfileHash:    "runtime-profile-hash",
	}}

	if problems := cfg.validateIrisWorkerProfile(); len(problems) != 0 {
		t.Fatalf("problems = %v, want none", problems)
	}
}
