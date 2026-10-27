package config

import (
	"strings"
	"testing"
	"time"
)

func TestSessionAppendTimeoutDefaultsAndRejectsNonPositive(t *testing.T) {
	t.Setenv("SESSION_APPEND_TIMEOUT", "")

	cfg := &Config{}
	if err := applyBotSessionAndMessageEnvConfig(cfg); err != nil {
		t.Fatalf("applyBotSessionAndMessageEnvConfig() error = %v", err)
	}

	if cfg.Session.AppendTimeout != 3*time.Second {
		t.Fatalf("SESSION_APPEND_TIMEOUT default = %v, want 3s", cfg.Session.AppendTimeout)
	}

	invalid := newValidConfig()

	invalid.Session.AppendTimeout = 0

	if err := invalid.ValidateBot(); err == nil || !strings.Contains(err.Error(), "SESSION_APPEND_TIMEOUT must be > 0") {
		t.Fatalf("ValidateBot() error = %v, want SESSION_APPEND_TIMEOUT rejection", err)
	}
}
