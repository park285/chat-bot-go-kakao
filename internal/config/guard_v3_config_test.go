package config

import (
	"os"
	"path/filepath"
	"strings"
	"testing"
)

func TestGuardV3DefaultsUseEmbeddedPolicy(t *testing.T) {
	unsetEnvForTest(t, "GUARD_RULEPACKS_DIR")

	cfg := &Config{}
	applySharedPromptAndGuardEnvConfig(cfg)

	if cfg.GuardRulepacksDir != "" {
		t.Fatalf("GuardRulepacksDir = %q, want empty optional overlay", cfg.GuardRulepacksDir)
	}
}

func TestGuardV3CleansOverlayPath(t *testing.T) {
	t.Setenv("GUARD_RULEPACKS_DIR", filepath.Join("overlays", "..", "approved-overlay"))

	cfg := &Config{}
	applySharedPromptAndGuardEnvConfig(cfg)

	if cfg.GuardRulepacksDir != "approved-overlay" {
		t.Fatalf("GuardRulepacksDir = %q, want cleaned overlay path", cfg.GuardRulepacksDir)
	}
}

func TestLongTermMemoryRequiresGuard(t *testing.T) {
	t.Parallel()

	cfg := &Config{LongTermMemoryEnabled: true}

	cfg.GuardEnabled = false

	problems := strings.Join(cfg.validateMemorySpecific(), "\n")

	if !strings.Contains(problems, "GUARD_ENABLED must be true when LONG_TERM_MEMORY_ENABLED is true") {
		t.Fatalf("validation problems = %q", problems)
	}

	cfg.LongTermMemoryEnabled = false
	if problems := cfg.validateMemorySpecific(); len(problems) != 0 {
		t.Fatalf("disabled memory validation problems = %#v, want none", problems)
	}
}

func unsetEnvForTest(t *testing.T, key string) {
	t.Helper()

	t.Setenv(key, os.Getenv(key))

	if err := os.Unsetenv(key); err != nil {
		t.Fatalf("Unsetenv(%s): %v", key, err)
	}
}
