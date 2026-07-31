package config

import (
	"testing"
	"time"
)

func TestApplySharedBaseEnvConfigLoadsReadyTimeout(t *testing.T) {
	t.Setenv("READY_TIMEOUT", "4500ms")

	cfg := &Config{}
	if err := applySharedBaseEnvConfig(cfg); err != nil {
		t.Fatalf("applySharedBaseEnvConfig() error = %v", err)
	}

	if cfg.ReadyTimeout != 4500*time.Millisecond {
		t.Fatalf("ReadyTimeout = %v, want %v", cfg.ReadyTimeout, 4500*time.Millisecond)
	}
}

func TestApplySharedBaseEnvConfigDefaultsReadyTimeout(t *testing.T) {
	cfg := &Config{}
	if err := applySharedBaseEnvConfig(cfg); err != nil {
		t.Fatalf("applySharedBaseEnvConfig() error = %v", err)
	}

	if cfg.ReadyTimeout != 4*time.Second {
		t.Fatalf("ReadyTimeout = %v, want 4s", cfg.ReadyTimeout)
	}
}
