package config

import (
	"os"
	"path/filepath"
	"testing"
)

func TestGuardV3DefaultsUseEmbeddedPolicy(t *testing.T) {
	unsetEnvForTest(t, "GUARD_RULEPACKS_DIR")

	cfg := &Config{}
	if err := applySharedPromptAndGuardEnvConfig(cfg); err != nil {
		t.Fatalf("applySharedPromptAndGuardEnvConfig() error = %v", err)
	}

	if cfg.GuardRulepacksDir != "" {
		t.Fatalf("GuardRulepacksDir = %q, want empty optional overlay", cfg.GuardRulepacksDir)
	}
}

func TestGuardV3CleansOverlayPath(t *testing.T) {
	t.Setenv("GUARD_RULEPACKS_DIR", filepath.Join("overlays", "..", "approved-overlay"))

	cfg := &Config{}
	if err := applySharedPromptAndGuardEnvConfig(cfg); err != nil {
		t.Fatalf("applySharedPromptAndGuardEnvConfig() error = %v", err)
	}

	if cfg.GuardRulepacksDir != "approved-overlay" {
		t.Fatalf("GuardRulepacksDir = %q, want cleaned overlay path", cfg.GuardRulepacksDir)
	}
}

func unsetEnvForTest(t *testing.T, key string) {
	t.Helper()

	t.Setenv(key, os.Getenv(key))

	if err := os.Unsetenv(key); err != nil {
		t.Fatalf("Unsetenv(%s): %v", key, err)
	}
}
