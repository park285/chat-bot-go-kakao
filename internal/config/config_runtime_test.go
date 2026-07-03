package config

import (
	"bytes"
	"log/slog"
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
}

func TestApplyBotHTTPTransportEnvConfigLoadsH3Settings(t *testing.T) {
	cfg := &Config{ServerPort: 30001}

	t.Setenv("CHATBOTGO_HTTP_TRANSPORTS", "h3")
	t.Setenv("CHATBOTGO_H3_ADDR", ":31001")
	t.Setenv("CHATBOTGO_H3_CERT_FILE", "/run/chatbotgo/certs/chatbotgo-h3.crt")
	t.Setenv("CHATBOTGO_H3_KEY_FILE", "/run/chatbotgo/certs/chatbotgo-h3.key")
	t.Setenv("CHATBOTGO_H3_CLIENT_CA_FILE", "/run/chatbotgo/client-ca.crt")
	t.Setenv("CHATBOTGO_H3_REQUIRE_CLIENT_CERT", "1")
	t.Setenv("CHATBOTGO_H3_REQUIRE_WEBHOOK", "1")
	t.Setenv("CHATBOTGO_H3_QLOG_DIR", "/var/log/chatbotgo/qlog")

	applyBotHTTPTransportEnvConfig(cfg)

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

	if cfg.H3ClientCAFile != "/run/chatbotgo/client-ca.crt" {
		t.Fatalf("H3ClientCAFile = %q", cfg.H3ClientCAFile)
	}

	if !cfg.H3RequireClientCert {
		t.Fatal("H3RequireClientCert = false, want true")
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

	applyBotHTTPTransportEnvConfig(cfg)

	if got, want := cfg.HTTPTransports, []string{"h3"}; len(got) != len(want) || got[0] != want[0] {
		t.Fatalf("HTTPTransports = %#v, want %#v", got, want)
	}
}

func TestApplyBotIrisEnvConfigLoadsH3Settings(t *testing.T) {
	cfg := &Config{}

	t.Setenv("IRIS_H3_CA_FILE", "/run/iris/h3-ca.crt")
	t.Setenv("IRIS_H3_SERVER_NAME", "iris.internal")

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
}

func TestApplyBotIrisEnvConfigFallsBackToLegacyH3CAFile(t *testing.T) {
	var logs bytes.Buffer

	previous := slog.Default()

	t.Cleanup(func() { slog.SetDefault(previous) })
	slog.SetDefault(slog.New(slog.NewJSONHandler(&logs, &slog.HandlerOptions{Level: slog.LevelWarn})))

	cfg := &Config{}

	t.Setenv("IRIS_H3_CA_CERT_FILE", "  /run/iris/legacy-h3-ca.crt  ")

	if err := applyBotIrisEnvConfig(cfg); err != nil {
		t.Fatalf("applyBotIrisEnvConfig() error = %v", err)
	}

	if cfg.IrisH3CACertFile != "/run/iris/legacy-h3-ca.crt" {
		t.Fatalf("IrisH3CACertFile = %q", cfg.IrisH3CACertFile)
	}

	assertLogContains(t, logs.String(), "IRIS_H3_CA_CERT_FILE", "IRIS_H3_CA_FILE")
}

func TestApplyBotClientTimeoutEnvConfigUsesNewSecondVars(t *testing.T) {
	cfg := &Config{}

	t.Setenv("IRIS_HTTP_TIMEOUT_SECONDS", "12")
	t.Setenv("IRIS_HTTP_DIAL_TIMEOUT_SECONDS", "4")
	t.Setenv("IRIS_HTTP_RESP_HEADER_TIMEOUT_SECONDS", "8")
	t.Setenv("IRIS_CLIENT_TIMEOUT", "1ms")
	t.Setenv("IRIS_DIAL_TIMEOUT", "1ms")
	t.Setenv("IRIS_RESPONSE_HEADER_TIMEOUT", "1ms")

	applyBotClientTimeoutEnvConfig(cfg)

	if cfg.IrisClientTimeout != 12*time.Second || cfg.IrisDialTimeout != 4*time.Second || cfg.IrisResponseHeaderTimeout != 8*time.Second {
		t.Fatalf("iris timeouts = (%v,%v,%v), want (12s,4s,8s)", cfg.IrisClientTimeout, cfg.IrisDialTimeout, cfg.IrisResponseHeaderTimeout)
	}
}

func TestApplyBotClientTimeoutEnvConfigFallsBackToLegacyDurationVars(t *testing.T) {
	var logs bytes.Buffer

	previous := slog.Default()

	t.Cleanup(func() { slog.SetDefault(previous) })
	slog.SetDefault(slog.New(slog.NewJSONHandler(&logs, &slog.HandlerOptions{Level: slog.LevelWarn})))

	cfg := &Config{}

	t.Setenv("IRIS_HTTP_TIMEOUT_SECONDS", "")
	t.Setenv("IRIS_HTTP_DIAL_TIMEOUT_SECONDS", "")
	t.Setenv("IRIS_HTTP_RESP_HEADER_TIMEOUT_SECONDS", "")
	t.Setenv("IRIS_CLIENT_TIMEOUT", "1500ms")
	t.Setenv("IRIS_DIAL_TIMEOUT", "250ms")
	t.Setenv("IRIS_RESPONSE_HEADER_TIMEOUT", "750ms")

	applyBotClientTimeoutEnvConfig(cfg)

	if cfg.IrisClientTimeout != 1500*time.Millisecond || cfg.IrisDialTimeout != 250*time.Millisecond || cfg.IrisResponseHeaderTimeout != 750*time.Millisecond {
		t.Fatalf("iris legacy timeouts = (%v,%v,%v)", cfg.IrisClientTimeout, cfg.IrisDialTimeout, cfg.IrisResponseHeaderTimeout)
	}

	got := logs.String()
	assertLogContains(t, got, "IRIS_CLIENT_TIMEOUT", "IRIS_HTTP_TIMEOUT_SECONDS")
	assertLogContains(t, got, "IRIS_DIAL_TIMEOUT", "IRIS_HTTP_DIAL_TIMEOUT_SECONDS")
	assertLogContains(t, got, "IRIS_RESPONSE_HEADER_TIMEOUT", "IRIS_HTTP_RESP_HEADER_TIMEOUT_SECONDS")

	if count := strings.Count(got, "deprecated Iris environment variable used"); count != 3 {
		t.Fatalf("legacy timeout warning count = %d, want 3; logs=%s", count, got)
	}
}

func TestApplyBotClientTimeoutEnvConfigRejectsNonPositiveValues(t *testing.T) {
	cfg := &Config{}

	t.Setenv("IRIS_HTTP_TIMEOUT_SECONDS", "0")
	t.Setenv("IRIS_HTTP_DIAL_TIMEOUT_SECONDS", "-3")
	t.Setenv("IRIS_HTTP_RESP_HEADER_TIMEOUT_SECONDS", "")
	t.Setenv("IRIS_RESPONSE_HEADER_TIMEOUT", "0s")

	applyBotClientTimeoutEnvConfig(cfg)

	if cfg.IrisClientTimeout != 10*time.Second || cfg.IrisDialTimeout != 3*time.Second || cfg.IrisResponseHeaderTimeout != 10*time.Second {
		t.Fatalf("non-positive timeouts = (%v,%v,%v), want defaults (10s,3s,10s)", cfg.IrisClientTimeout, cfg.IrisDialTimeout, cfg.IrisResponseHeaderTimeout)
	}
}

func assertLogContains(t *testing.T, logs string, values ...string) {
	t.Helper()

	for _, value := range values {
		if !strings.Contains(logs, value) {
			t.Fatalf("logs = %s, want substring %q", logs, value)
		}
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
	t.Setenv("GUARD_RULEPACKS_DIR", "configs/rulepacks")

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

func TestApplyBotClientTimeoutEnvConfig_DefaultsLawKeywordTimeoutToCLIProxyTimeout(t *testing.T) {
	cfg := &Config{}

	t.Setenv("CLIPROXY_TIMEOUT", "17s")

	applyBotClientTimeoutEnvConfig(cfg)

	if cfg.CLIProxyTimeout != 17*time.Second {
		t.Fatalf("CLIProxyTimeout = %v, want %v", cfg.CLIProxyTimeout, 17*time.Second)
	}

	if cfg.LawKeywordExtractionTimeout != 17*time.Second {
		t.Fatalf("LawKeywordExtractionTimeout = %v, want %v", cfg.LawKeywordExtractionTimeout, 17*time.Second)
	}
}

func TestApplyBotClientTimeoutEnvConfig_DefaultTimeoutIsOneMinute(t *testing.T) {
	cfg := &Config{}

	applyBotClientTimeoutEnvConfig(cfg)

	if cfg.CLIProxyTimeout != time.Minute {
		t.Fatalf("CLIProxyTimeout = %v, want %v", cfg.CLIProxyTimeout, time.Minute)
	}

	if cfg.LawKeywordExtractionTimeout != time.Minute {
		t.Fatalf("LawKeywordExtractionTimeout = %v, want %v", cfg.LawKeywordExtractionTimeout, time.Minute)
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

	applyBotClientTimeoutEnvConfig(cfg)

	if cfg.ImageVisionTimeout != 88*time.Second {
		t.Fatalf("ImageVisionTimeout = %v, want %v", cfg.ImageVisionTimeout, 88*time.Second)
	}

	if cfg.ImageVisionMinBudget != 33*time.Second {
		t.Fatalf("ImageVisionMinBudget = %v, want %v", cfg.ImageVisionMinBudget, 33*time.Second)
	}
}

func TestApplyBotClientTimeoutEnvConfig_StreamTimeoutDefaults(t *testing.T) {
	cfg := &Config{}

	applyBotClientTimeoutEnvConfig(cfg)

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

	if cfg.CLIProxyModel != testModelGPT54Mini {
		t.Fatalf("CLIProxyModel = %q, want %q", cfg.CLIProxyModel, testModelGPT54Mini)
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

func TestApplyBotCLIProxyEnvConfigFallsBackToKimiSettings(t *testing.T) {
	cfg := &Config{}

	t.Setenv("CLIPROXY_BASE_URL", "")
	t.Setenv("CLIPROXY_API_KEY", "")
	t.Setenv("CLIPROXY_API_KEY_FILE", "")
	t.Setenv("CLIPROXY_PROVIDER", "")
	t.Setenv("CHAT_MODEL", "")
	t.Setenv("KIMI_API_KEY", "kimi-key")
	t.Setenv("KIMI_BASE_URL", "")

	if err := applyBotCLIProxyEnvConfig(cfg); err != nil {
		t.Fatalf("applyBotCLIProxyEnvConfig() error = %v", err)
	}

	if cfg.CLIProxyBaseURL != "https://api.moonshot.ai" {
		t.Fatalf("CLIProxyBaseURL = %q, want %q", cfg.CLIProxyBaseURL, "https://api.moonshot.ai")
	}

	if cfg.CLIProxyAPIKey != "kimi-key" {
		t.Fatalf("CLIProxyAPIKey = %q, want %q", cfg.CLIProxyAPIKey, "kimi-key")
	}

	if cfg.CLIProxyModel != testModelKimiK26 {
		t.Fatalf("CLIProxyModel = %q, want %q", cfg.CLIProxyModel, testModelKimiK26)
	}

	if cfg.CLIProxyProvider != "moonshot_chat_completions" {
		t.Fatalf("CLIProxyProvider = %q, want %q", cfg.CLIProxyProvider, "moonshot_chat_completions")
	}
}

func TestApplyMemoryGeminiEnvConfigUsesGlobalIndexDefault(t *testing.T) {
	cfg := &Config{}

	if err := applyMemoryGeminiEnvConfig(cfg); err != nil {
		t.Fatalf("applyMemoryGeminiEnvConfig() error = %v", err)
	}

	if cfg.GeminiIndexModel != testModelGeminiFlashLite {
		t.Fatalf("GeminiIndexModel = %q, want %q", cfg.GeminiIndexModel, testModelGeminiFlashLite)
	}

	if cfg.GCPIndexLocation != testLocationGlobal {
		t.Fatalf("GCPIndexLocation = %q, want %q", cfg.GCPIndexLocation, testLocationGlobal)
	}
}

func TestApplyMemoryGeminiEnvConfigLoadsIndexLocationOverride(t *testing.T) {
	cfg := &Config{}

	t.Setenv("MEMORY_INDEX_LOCATION", testLocationUSCentral1)

	if err := applyMemoryGeminiEnvConfig(cfg); err != nil {
		t.Fatalf("applyMemoryGeminiEnvConfig() error = %v", err)
	}

	if cfg.GCPIndexLocation != testLocationUSCentral1 {
		t.Fatalf("GCPIndexLocation = %q, want %q", cfg.GCPIndexLocation, testLocationUSCentral1)
	}
}

func TestApplyMemoryDatabaseEnvConfigDisablesBootstrapByDefault(t *testing.T) {
	cfg := &Config{}

	if err := applyMemoryDatabaseEnvConfig(cfg); err != nil {
		t.Fatalf("applyMemoryDatabaseEnvConfig() error = %v", err)
	}

	if cfg.DatabaseBootstrapEnabled {
		t.Fatal("DatabaseBootstrapEnabled = true, want false")
	}
}

func TestApplyBotImageEnvConfig_DefaultsQuotaDisabled(t *testing.T) {
	var cfg Config

	t.Setenv("IMAGE_QUOTA_DAILY", "")
	t.Setenv("IMAGE_QUOTA_FAIL_OPEN", "")
	t.Setenv("IMAGE_QUOTA_EXEMPT_ROOM_IDS", "")
	t.Setenv("IMAGE_QUOTA_EXEMPT_USER_IDS", "")

	applyBotImageEnvConfig(&cfg)

	if cfg.ImageQuotaDaily != 0 {
		t.Fatalf("ImageQuotaDaily = %d, want %d", cfg.ImageQuotaDaily, 0)
	}

	if len(cfg.ImageQuotaExemptUserIDs) != 0 {
		t.Fatalf("ImageQuotaExemptUserIDs = %#v, want empty", cfg.ImageQuotaExemptUserIDs)
	}
}
