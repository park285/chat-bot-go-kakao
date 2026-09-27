package config

import "testing"

func TestApplySharedPromptAndGuardEnvConfigResolvesSkillsDir(t *testing.T) {
	tests := []struct {
		name  string
		value string
		want  string
	}{
		{name: "default", value: "", want: "configs/skills"},
		{name: "override", value: "configs/custom-skills", want: "configs/custom-skills"},
	}

	for _, test := range tests {
		t.Run(test.name, func(t *testing.T) {
			t.Setenv("SKILLS_DIR", test.value)

			cfg := &Config{}
			if err := applySharedPromptAndGuardEnvConfig(cfg); err != nil {
				t.Fatalf("applySharedPromptAndGuardEnvConfig() error = %v", err)
			}

			if cfg.SkillsDir != test.want {
				t.Fatalf("SkillsDir = %q, want %q", cfg.SkillsDir, test.want)
			}
		})
	}
}
