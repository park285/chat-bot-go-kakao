package config

import (
	"strings"
	"testing"
	"time"
)

func TestApplySharedServerTimeoutEnvConfig(t *testing.T) {
	cfg := &Config{}

	t.Setenv("HTTP_READ_HEADER_TIMEOUT", "7s")
	t.Setenv("HTTP_READ_TIMEOUT", "31s")
	t.Setenv("HTTP_WRITE_TIMEOUT", "33s")
	t.Setenv("HTTP_IDLE_TIMEOUT", "77s")
	t.Setenv("HTTP_SHUTDOWN_TIMEOUT", "11s")
	applySharedServerTimeoutEnvConfig(cfg)

	if cfg.HTTPReadHeaderTimeout != 7*time.Second {
		t.Fatalf("HTTPReadHeaderTimeout = %v, want %v", cfg.HTTPReadHeaderTimeout, 7*time.Second)
	}

	if cfg.HTTPReadTimeout != 31*time.Second {
		t.Fatalf("HTTPReadTimeout = %v, want %v", cfg.HTTPReadTimeout, 31*time.Second)
	}

	if cfg.HTTPWriteTimeout != 33*time.Second {
		t.Fatalf("HTTPWriteTimeout = %v, want %v", cfg.HTTPWriteTimeout, 33*time.Second)
	}

	if cfg.HTTPIdleTimeout != 77*time.Second {
		t.Fatalf("HTTPIdleTimeout = %v, want %v", cfg.HTTPIdleTimeout, 77*time.Second)
	}

	if cfg.HTTPShutdownTimeout != 11*time.Second {
		t.Fatalf("HTTPShutdownTimeout = %v, want %v", cfg.HTTPShutdownTimeout, 11*time.Second)
	}

	if cfg.WorkerShutdownTimeout != 0 {
		t.Fatalf("WorkerShutdownTimeout = %v, want profile-owned zero before profile load", cfg.WorkerShutdownTimeout)
	}
}

func TestApplyBotHTTPTransportEnvConfigLoadsH3Settings(t *testing.T) {
	cfg := &Config{ServerPort: 30001}

	t.Setenv("CHATBOTGO_HTTP_TRANSPORTS", "h3")
	t.Setenv("CHATBOTGO_H3_ADDR", ":31001")
	t.Setenv("CHATBOTGO_H3_CERT_FILE", "/run/chatbotgo/certs/chatbotgo-h3.crt")
	t.Setenv("CHATBOTGO_H3_KEY_FILE", "/run/chatbotgo/certs/chatbotgo-h3.key")
	t.Setenv("CHATBOTGO_H3_REQUIRE_WEBHOOK", "1")
	t.Setenv("CHATBOTGO_H3_QLOG_DIR", "/var/log/chatbotgo/qlog")

	if err := applyBotHTTPTransportEnvConfig(cfg); err != nil {
		t.Fatalf("applyBotHTTPTransportEnvConfig() error = %v", err)
	}

	if got, want := cfg.HTTPTransports, []string{"h3"}; len(got) != len(want) || got[0] != want[0] {
		t.Fatalf("HTTPTransports = %#v, want %#v", got, want)
	}

	if cfg.H3Addr != ":31001" {
		t.Fatalf("H3Addr = %q, want %q", cfg.H3Addr, ":31001")
	}

	if cfg.H3CertFile != "/run/chatbotgo/certs/chatbotgo-h3.crt" {
		t.Fatalf("H3CertFile = %q", cfg.H3CertFile)
	}

	if cfg.H3KeyFile != "/run/chatbotgo/certs/chatbotgo-h3.key" {
		t.Fatalf("H3KeyFile = %q", cfg.H3KeyFile)
	}

	if !cfg.H3RequireWebhook {
		t.Fatal("H3RequireWebhook = false, want true")
	}

	if cfg.H3QlogDir != "/var/log/chatbotgo/qlog" {
		t.Fatalf("H3QlogDir = %q", cfg.H3QlogDir)
	}
}

func TestApplyBotHTTPTransportEnvConfigDefaultsToH3(t *testing.T) {
	cfg := &Config{ServerPort: 30001}

	if err := applyBotHTTPTransportEnvConfig(cfg); err != nil {
		t.Fatalf("applyBotHTTPTransportEnvConfig() error = %v", err)
	}

	if got, want := cfg.HTTPTransports, []string{"h3"}; len(got) != len(want) || got[0] != want[0] {
		t.Fatalf("HTTPTransports = %#v, want %#v", got, want)
	}
}

func TestApplyBotIrisEnvConfigLoadsH3Settings(t *testing.T) {
	cfg := &Config{}

	t.Setenv("IRIS_H3_CA_FILE", "/run/iris/h3-ca.crt")
	t.Setenv("IRIS_H3_SERVER_NAME", "iris.internal")
	t.Setenv("IRIS_WEBHOOK_REQUIRE_HMAC", "1")

	if err := applyBotIrisEnvConfig(cfg); err != nil {
		t.Fatalf("applyBotIrisEnvConfig() error = %v", err)
	}

	if cfg.IrisH3CACertFile != "/run/iris/h3-ca.crt" {
		t.Fatalf("IrisH3CACertFile = %q", cfg.IrisH3CACertFile)
	}

	if cfg.IrisH3ServerName != "iris.internal" {
		t.Fatalf("IrisH3ServerName = %q", cfg.IrisH3ServerName)
	}

	if cfg.IrisTransport != "h3" {
		t.Fatalf("IrisTransport = %q, want h3", cfg.IrisTransport)
	}

	if !cfg.IrisWebhookRequireHMAC {
		t.Fatal("IrisWebhookRequireHMAC = false, want true")
	}
}

func TestApplyBotIrisEnvConfigDefaultsWebhookRequireHMACTrue(t *testing.T) {
	cfg := &Config{}

	t.Setenv("IRIS_WEBHOOK_REQUIRE_HMAC", "")

	if err := applyBotIrisEnvConfig(cfg); err != nil {
		t.Fatalf("applyBotIrisEnvConfig() error = %v", err)
	}

	if !cfg.IrisWebhookRequireHMAC {
		t.Fatal("IrisWebhookRequireHMAC = false, want true")
	}
}

func TestApplyBotIrisEnvConfigUsesH3CAFile(t *testing.T) {
	cfg := &Config{}

	t.Setenv("IRIS_H3_CA_FILE", "  /run/iris/h3-ca.crt  ")

	if err := applyBotIrisEnvConfig(cfg); err != nil {
		t.Fatalf("applyBotIrisEnvConfig() error = %v", err)
	}

	if cfg.IrisH3CACertFile != "/run/iris/h3-ca.crt" {
		t.Fatalf("IrisH3CACertFile = %q", cfg.IrisH3CACertFile)
	}
}

func TestApplySharedPromptAndGuardEnvConfigLoadsStructuredOutputAssetPaths(t *testing.T) {
	cfg := &Config{}

	t.Setenv("PROMPTS_PATH", "shared-prompts.yml")
	t.Setenv("PROMPTS_STRUCTURED_OUTPUTS", "1")
	t.Setenv("RESPONSE_SCHEMA_DIR", "configs/structured/schemas")
	t.Setenv("UI_LABELS_PATH", "configs/ui.labels.yml")
	t.Setenv("RESPONSE_RENDERER_PATH", "configs/renderer.yml")
	t.Setenv("USER_TEMPLATES_DIR", "configs/user-templates")
	t.Setenv("GUARD_RULEPACKS_DIR", "configs/guard-overlay")

	applySharedPromptAndGuardEnvConfig(cfg)

	if cfg.PromptsPath != "shared-prompts.yml" {
		t.Fatalf("PromptsPath = %q, want %q", cfg.PromptsPath, "shared-prompts.yml")
	}

	if !cfg.PromptsStructuredOutputs {
		t.Fatal("PromptsStructuredOutputs = false, want true")
	}

	if cfg.ResponseSchemaDir != "configs/structured/schemas" {
		t.Fatalf("ResponseSchemaDir = %q, want %q", cfg.ResponseSchemaDir, "configs/structured/schemas")
	}

	if cfg.UILabelsPath != "configs/ui.labels.yml" {
		t.Fatalf("UILabelsPath = %q, want %q", cfg.UILabelsPath, "configs/ui.labels.yml")
	}

	if cfg.ResponseRendererPath != "configs/renderer.yml" {
		t.Fatalf("ResponseRendererPath = %q, want %q", cfg.ResponseRendererPath, "configs/renderer.yml")
	}

	if cfg.UserTemplatesDir != "configs/user-templates" {
		t.Fatalf("UserTemplatesDir = %q, want %q", cfg.UserTemplatesDir, "configs/user-templates")
	}
}

func TestApplySharedPromptAndGuardEnvConfigDefaultsStructuredOutputsEnabled(t *testing.T) {
	cfg := &Config{}

	t.Setenv("PROMPTS_STRUCTURED_OUTPUTS", "")

	applySharedPromptAndGuardEnvConfig(cfg)

	if !cfg.PromptsStructuredOutputs {
		t.Fatal("PromptsStructuredOutputs = false, want true by default")
	}

	t.Setenv("PROMPTS_STRUCTURED_OUTPUTS", "0")
	applySharedPromptAndGuardEnvConfig(cfg)

	if cfg.PromptsStructuredOutputs {
		t.Fatal("PromptsStructuredOutputs = true, want false when explicitly disabled")
	}
}

func TestApplyBotCLIProxyEnvConfig_DefaultTemperature(t *testing.T) {
	cfg := &Config{}

	if err := applyBotCLIProxyEnvConfig(cfg); err != nil {
		t.Fatalf("applyBotCLIProxyEnvConfig() error = %v", err)
	}

	if cfg.CLIProxyTemperature != 1.0 {
		t.Fatalf("CLIProxyTemperature = %v, want %v", cfg.CLIProxyTemperature, 1.0)
	}
}

func TestApplyBotCLIProxyEnvConfig_DefaultModel(t *testing.T) {
	t.Setenv("CHAT_MODEL", "")

	cfg := &Config{}

	if err := applyBotCLIProxyEnvConfig(cfg); err != nil {
		t.Fatalf("applyBotCLIProxyEnvConfig() error = %v", err)
	}

	if cfg.CLIProxyModel != "gpt-5.6-terra" {
		t.Fatalf("CLIProxyModel = %q, want gpt-5.6-terra", cfg.CLIProxyModel)
	}
}

func TestApplyBotCLIProxyEnvConfig_ConfiguredModel(t *testing.T) {
	t.Setenv("CHAT_MODEL", "gpt-5.6-sol")

	cfg := &Config{}

	if err := applyBotCLIProxyEnvConfig(cfg); err != nil {
		t.Fatalf("applyBotCLIProxyEnvConfig() error = %v", err)
	}

	if cfg.CLIProxyModel != "gpt-5.6-sol" {
		t.Fatalf("CLIProxyModel = %q, want gpt-5.6-sol", cfg.CLIProxyModel)
	}
}

func TestApplyBotCLIProxyEnvConfig_LoadsProvider(t *testing.T) {
	cfg := &Config{}

	t.Setenv("CLIPROXY_PROVIDER", "google_chat_completions")

	if err := applyBotCLIProxyEnvConfig(cfg); err != nil {
		t.Fatalf("applyBotCLIProxyEnvConfig() error = %v", err)
	}

	if cfg.CLIProxyProvider != "google_chat_completions" {
		t.Fatalf("CLIProxyProvider = %q, want %q", cfg.CLIProxyProvider, "google_chat_completions")
	}
}

func TestApplyBotImageEnvConfig_DefaultsQuotaDisabled(t *testing.T) {
	var cfg Config

	t.Setenv("IMAGE_QUOTA_DAILY", "")
	t.Setenv("IMAGE_QUOTA_EXEMPT_ROOM_IDS", "")
	t.Setenv("IMAGE_QUOTA_EXEMPT_USER_IDS", "")

	if err := applyBotImageEnvConfig(&cfg); err != nil {
		t.Fatalf("applyBotImageEnvConfig() error = %v", err)
	}

	if cfg.ImageQuotaDaily != 0 {
		t.Fatalf("ImageQuotaDaily = %d, want %d", cfg.ImageQuotaDaily, 0)
	}

	if len(cfg.ImageQuotaExemptUserIDs) != 0 {
		t.Fatalf("ImageQuotaExemptUserIDs = %#v, want empty", cfg.ImageQuotaExemptUserIDs)
	}
}

func TestApplyBotImageEnvConfigRejectsRetiredQuotaFailOpen(t *testing.T) {
	t.Setenv("IMAGE_QUOTA_FAIL_OPEN", "false")

	err := applyBotImageEnvConfig(&Config{})
	if err == nil || !strings.Contains(err.Error(), "IMAGE_QUOTA_FAIL_OPEN is not supported") {
		t.Fatalf("applyBotImageEnvConfig() error = %v, want retired env rejection", err)
	}
}

func TestApplyBotImageEnvConfig_LoadsVisionModel(t *testing.T) {
	var cfg Config

	t.Setenv("IMAGE_VISION_MODEL", "  deepseek-v4-flash-vision-exp  ")

	if err := applyBotImageEnvConfig(&cfg); err != nil {
		t.Fatalf("applyBotImageEnvConfig() error = %v", err)
	}

	if cfg.ImageVisionModel != "deepseek-v4-flash-vision-exp" {
		t.Fatalf("ImageVisionModel = %q, want trimmed deepseek-v4-flash-vision-exp", cfg.ImageVisionModel)
	}
}

func TestApplyBotCLIProxyEnvConfig_LoadsDeepSeekProvider(t *testing.T) {
	cfg := &Config{}

	t.Setenv("CLIPROXY_PROVIDER", "deepseek_chat_completions")

	if err := applyBotCLIProxyEnvConfig(cfg); err != nil {
		t.Fatalf("applyBotCLIProxyEnvConfig() error = %v", err)
	}

	if cfg.CLIProxyProvider != "deepseek_chat_completions" {
		t.Fatalf("CLIProxyProvider = %q, want %q", cfg.CLIProxyProvider, "deepseek_chat_completions")
	}
}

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
