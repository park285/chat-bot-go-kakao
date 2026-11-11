package config

import (
	"testing"
)

func TestApplySharedPromptAndGuardEnvConfigResolvesPersonasPath(t *testing.T) {
	tests := []struct {
		name  string
		value string
		want  string
	}{
		{name: "default", value: "", want: "configs/personas.yml"},
		{name: "override", value: "configs/personas.custom.yml", want: "configs/personas.custom.yml"},
	}

	for _, tc := range tests {
		t.Run(tc.name, func(t *testing.T) {
			t.Setenv("PERSONAS_PATH", tc.value)

			cfg := &Config{}
			if err := applySharedPromptAndGuardEnvConfig(cfg); err != nil {
				t.Fatalf("applySharedPromptAndGuardEnvConfig() error = %v", err)
			}

			if cfg.PersonasPath != tc.want {
				t.Fatalf("PersonasPath = %q, want %q", cfg.PersonasPath, tc.want)
			}
		})
	}
}

func TestValidateRequiresPersonasPath(t *testing.T) {
	t.Parallel()

	cfg := newValidConfig()

	cfg.PersonasPath = ""

	assertErrorContainsAll(t, cfg.ValidateBot(), "PERSONAS_PATH is required")
}
