package config

import (
	"strings"
	"testing"
	"time"
)

func TestApplySharedRuntimeEnvConfigKeepsRoleRuntimeFieldsUntouched(t *testing.T) {
	t.Setenv("SERVER_PORT", "32000")
	t.Setenv("VALKEY_URL", "redis://127.0.0.1:6379/9")
	t.Setenv("PROMPTS_PATH", "shared-prompts.yml")

	cfg := &Config{DatabaseURL: "keep-db", MessagesPath: "keep-messages"}

	if err := applySharedRuntimeEnvConfig(cfg); err != nil {
		t.Fatalf("applySharedRuntimeEnvConfig() error = %v", err)
	}

	if cfg.ServerPort != 32000 {
		t.Fatalf("applySharedRuntimeEnvConfig() ServerPort = %d, want %d", cfg.ServerPort, 32000)
	}

	if cfg.ValkeyURL != "redis://127.0.0.1:6379/9" {
		t.Fatalf("applySharedRuntimeEnvConfig() ValkeyURL = %q, want %q", cfg.ValkeyURL, "redis://127.0.0.1:6379/9")
	}

	if cfg.PromptsPath != "shared-prompts.yml" {
		t.Fatalf("applySharedRuntimeEnvConfig() PromptsPath = %q, want %q", cfg.PromptsPath, "shared-prompts.yml")
	}

	if cfg.MessagesPath != "keep-messages" {
		t.Fatalf("applySharedRuntimeEnvConfig() MessagesPath = %q, want %q", cfg.MessagesPath, "keep-messages")
	}

	if cfg.DatabaseURL != "keep-db" {
		t.Fatalf("applySharedRuntimeEnvConfig() DatabaseURL = %q, want %q", cfg.DatabaseURL, "keep-db")
	}
}

func TestApplyMemoryDatabaseEnvConfigDefaultsPoolToEnvelope(t *testing.T) {
	t.Setenv("DATABASE_MAX_OPEN_CONNS", "")

	var cfg Config

	if err := applyDatabaseRuntimeEnvConfig(&cfg); err != nil {
		t.Fatalf("applyDatabaseRuntimeEnvConfig() error = %v", err)
	}

	if cfg.DatabaseMaxOpenConns != 8 {
		t.Fatalf("database pool default = %d, want 8", cfg.DatabaseMaxOpenConns)
	}
}

func TestApplyBotClientTimeoutEnvConfigUsesNewSecondVars(t *testing.T) {
	cfg := &Config{}

	t.Setenv("IRIS_HTTP_TIMEOUT_SECONDS", "12")
	t.Setenv("IRIS_HTTP_DIAL_TIMEOUT_SECONDS", "4")
	t.Setenv("IRIS_HTTP_RESP_HEADER_TIMEOUT_SECONDS", "8")

	if err := applyBotClientTimeoutEnvConfig(cfg); err != nil {
		t.Fatalf("applyBotClientTimeoutEnvConfig() error = %v", err)
	}

	if cfg.IrisClientTimeout != 12*time.Second || cfg.IrisDialTimeout != 4*time.Second || cfg.IrisResponseHeaderTimeout != 8*time.Second {
		t.Fatalf("iris timeouts = (%v,%v,%v), want (12s,4s,8s)", cfg.IrisClientTimeout, cfg.IrisDialTimeout, cfg.IrisResponseHeaderTimeout)
	}
}

func TestDurationSecondsEnv(t *testing.T) {
	const key = "TEST_DURATION_SECONDS_ENV"

	tests := []struct {
		name     string
		value    string
		set      bool
		fallback time.Duration
		want     time.Duration
		wantErr  []string
	}{
		{name: "unset uses fallback", fallback: 7 * time.Second, want: 7 * time.Second},
		{name: "unset keeps sub-second fallback", fallback: 500 * time.Millisecond, want: 500 * time.Millisecond},
		{name: "blank uses fallback", set: true, value: "  ", fallback: 7 * time.Second, want: 7 * time.Second},
		{name: "positive integer", set: true, value: "12", fallback: 7 * time.Second, want: 12 * time.Second},
		{name: "max representable seconds", set: true, value: "9223372036", fallback: 7 * time.Second, want: 9223372036 * time.Second},
		{name: "overflow rejected", set: true, value: "9223372037", wantErr: []string{"must be <= 9223372036 seconds, got 9223372037"}},
		{name: "zero rejected", set: true, value: "0", wantErr: []string{"must be > 0 seconds, got 0"}},
		{name: "negative rejected", set: true, value: "-3", wantErr: []string{"must be > 0 seconds, got -3"}},
		{name: "non-integer rejected", set: true, value: "abc", wantErr: []string{"parse seconds", "invalid int env " + key}},
		{name: "duration syntax rejected", set: true, value: "10s", wantErr: []string{"parse seconds", "invalid int env " + key}},
	}

	for _, tc := range tests {
		t.Run(tc.name, func(t *testing.T) {
			if tc.set {
				t.Setenv(key, tc.value)
			}

			got, err := durationSecondsEnv(key, tc.fallback)

			if len(tc.wantErr) != 0 {
				assertErrorContainsAll(t, err, tc.wantErr...)

				return
			}

			if err != nil {
				t.Fatalf("durationSecondsEnv() error = %v", err)
			}

			if got != tc.want {
				t.Fatalf("durationSecondsEnv() = %v, want %v", got, tc.want)
			}
		})
	}
}

func TestApplyBotClientTimeoutEnvConfigRejectsInvalidSeconds(t *testing.T) {
	tests := []struct {
		key   string
		value string
		want  string
	}{
		{key: "IRIS_HTTP_TIMEOUT_SECONDS", value: "0", want: "must be > 0 seconds"},
		{key: "IRIS_HTTP_DIAL_TIMEOUT_SECONDS", value: "-3", want: "must be > 0 seconds"},
		{key: "IRIS_HTTP_RESP_HEADER_TIMEOUT_SECONDS", value: "five", want: "invalid int env"},
	}

	for _, tc := range tests {
		t.Run(tc.key, func(t *testing.T) {
			t.Setenv(tc.key, tc.value)

			err := applyBotClientTimeoutEnvConfig(&Config{})
			assertErrorContainsAll(t, err, "load "+tc.key+": ", tc.want)
		})
	}
}

func TestApplyBotClientTimeoutEnvConfigUnsetSecondsUseDefaults(t *testing.T) {
	cfg := &Config{}

	t.Setenv("IRIS_HTTP_RESP_HEADER_TIMEOUT_SECONDS", "")

	if err := applyBotClientTimeoutEnvConfig(cfg); err != nil {
		t.Fatalf("applyBotClientTimeoutEnvConfig() error = %v", err)
	}

	if cfg.IrisClientTimeout != 10*time.Second || cfg.IrisDialTimeout != 3*time.Second || cfg.IrisResponseHeaderTimeout != 10*time.Second {
		t.Fatalf("unset timeouts = (%v,%v,%v), want defaults (10s,3s,10s)", cfg.IrisClientTimeout, cfg.IrisDialTimeout, cfg.IrisResponseHeaderTimeout)
	}
}

func TestApplyBotClientTimeoutEnvConfig_DefaultsLawKeywordTimeoutToCLIProxyTimeout(t *testing.T) {
	cfg := &Config{}

	t.Setenv("CLIPROXY_TIMEOUT", "17s")

	if err := applyBotClientTimeoutEnvConfig(cfg); err != nil {
		t.Fatalf("applyBotClientTimeoutEnvConfig() error = %v", err)
	}

	if cfg.CLIProxyTimeout != 17*time.Second {
		t.Fatalf("CLIProxyTimeout = %v, want %v", cfg.CLIProxyTimeout, 17*time.Second)
	}

	if cfg.LawKeywordExtractionTimeout != 17*time.Second {
		t.Fatalf("LawKeywordExtractionTimeout = %v, want %v", cfg.LawKeywordExtractionTimeout, 17*time.Second)
	}
}

func TestApplyBotClientTimeoutEnvConfigRejectsInvalidCLIProxyTimeout(t *testing.T) {
	for _, value := range []string{"not-a-duration", "0s", "-1s"} {
		t.Run(value, func(t *testing.T) {
			t.Setenv("CLIPROXY_TIMEOUT", value)

			err := applyBotClientTimeoutEnvConfig(&Config{})
			if err == nil || !strings.Contains(err.Error(), "CLIPROXY_TIMEOUT") {
				t.Fatalf("applyBotClientTimeoutEnvConfig() error = %v, want strict positive timeout failure", err)
			}
		})
	}
}

func TestApplyBotClientTimeoutEnvConfig_DefaultTimeoutIsThreeMinutes(t *testing.T) {
	cfg := &Config{}

	if err := applyBotClientTimeoutEnvConfig(cfg); err != nil {
		t.Fatalf("applyBotClientTimeoutEnvConfig() error = %v", err)
	}

	if cfg.CLIProxyTimeout != DefaultCLIProxyTimeout {
		t.Fatalf("CLIProxyTimeout = %v, want %v", cfg.CLIProxyTimeout, DefaultCLIProxyTimeout)
	}

	if cfg.LawKeywordExtractionTimeout != DefaultCLIProxyTimeout {
		t.Fatalf("LawKeywordExtractionTimeout = %v, want %v", cfg.LawKeywordExtractionTimeout, DefaultCLIProxyTimeout)
	}

	if cfg.ImageVisionTimeout != 90*time.Second {
		t.Fatalf("ImageVisionTimeout = %v, want %v", cfg.ImageVisionTimeout, 90*time.Second)
	}

	if cfg.ImageVisionMinBudget != 30*time.Second {
		t.Fatalf("ImageVisionMinBudget = %v, want %v", cfg.ImageVisionMinBudget, 30*time.Second)
	}
}

func TestApplyBotClientTimeoutEnvConfig_ImageVisionTimeoutLoadsCurrentNames(t *testing.T) {
	cfg := &Config{}

	t.Setenv("IMAGE_VISION_TIMEOUT", "88s")
	t.Setenv("IMAGE_VISION_MIN_BUDGET", "33s")

	if err := applyBotClientTimeoutEnvConfig(cfg); err != nil {
		t.Fatalf("applyBotClientTimeoutEnvConfig() error = %v", err)
	}

	if cfg.ImageVisionTimeout != 88*time.Second {
		t.Fatalf("ImageVisionTimeout = %v, want %v", cfg.ImageVisionTimeout, 88*time.Second)
	}

	if cfg.ImageVisionMinBudget != 33*time.Second {
		t.Fatalf("ImageVisionMinBudget = %v, want %v", cfg.ImageVisionMinBudget, 33*time.Second)
	}
}

func TestApplyBotClientTimeoutEnvConfig_StreamTimeoutDefaults(t *testing.T) {
	cfg := &Config{}

	if err := applyBotClientTimeoutEnvConfig(cfg); err != nil {
		t.Fatalf("applyBotClientTimeoutEnvConfig() error = %v", err)
	}

	if cfg.CLIProxyStreamTimeout != 3*time.Minute {
		t.Fatalf("CLIProxyStreamTimeout = %v, want %v", cfg.CLIProxyStreamTimeout, 3*time.Minute)
	}

	if cfg.StreamNotifyFirstDelay != 10*time.Second {
		t.Fatalf("StreamNotifyFirstDelay = %v, want %v", cfg.StreamNotifyFirstDelay, 10*time.Second)
	}

	if cfg.StreamNotifySecondDelay != 40*time.Second {
		t.Fatalf("StreamNotifySecondDelay = %v, want %v", cfg.StreamNotifySecondDelay, 40*time.Second)
	}
}
