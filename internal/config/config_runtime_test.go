package config

import (
	"log/slog"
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

	t.Setenv("CHATBOTGO_HTTP_TRANSPORTS", "h2c,h3")
	t.Setenv("CHATBOTGO_H2C_ADDR", ":30001")
	t.Setenv("CHATBOTGO_H3_ADDR", ":31001")
	t.Setenv("CHATBOTGO_H3_CERT_FILE", "/run/chatbotgo/h3.crt")
	t.Setenv("CHATBOTGO_H3_KEY_FILE", "/run/chatbotgo/h3.key")
	t.Setenv("CHATBOTGO_H3_CLIENT_CA_FILE", "/run/chatbotgo/client-ca.crt")
	t.Setenv("CHATBOTGO_H3_REQUIRE_WEBHOOK", "1")
	t.Setenv("CHATBOTGO_H3_QLOG_DIR", "/var/log/chatbotgo/qlog")

	applyBotHTTPTransportEnvConfig(cfg)

	if got, want := cfg.HTTPTransports, []string{"h2c", "h3"}; len(got) != len(want) || got[0] != want[0] || got[1] != want[1] {
		t.Fatalf("HTTPTransports = %#v, want %#v", got, want)
	}

	if cfg.H2CAddr != ":30001" {
		t.Fatalf("H2CAddr = %q, want %q", cfg.H2CAddr, ":30001")
	}

	if cfg.H3Addr != ":31001" {
		t.Fatalf("H3Addr = %q, want %q", cfg.H3Addr, ":31001")
	}

	if cfg.H3CertFile != "/run/chatbotgo/h3.crt" {
		t.Fatalf("H3CertFile = %q", cfg.H3CertFile)
	}

	if cfg.H3KeyFile != "/run/chatbotgo/h3.key" {
		t.Fatalf("H3KeyFile = %q", cfg.H3KeyFile)
	}

	if cfg.H3ClientCAFile != "/run/chatbotgo/client-ca.crt" {
		t.Fatalf("H3ClientCAFile = %q", cfg.H3ClientCAFile)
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

	if cfg.H2CAddr != ":30001" {
		t.Fatalf("H2CAddr = %q, want %q", cfg.H2CAddr, ":30001")
	}
}

func TestApplyBotIrisEnvConfigLoadsH3Settings(t *testing.T) {
	cfg := &Config{}

	t.Setenv("IRIS_H3_CA_CERT_FILE", "/run/iris/h3-ca.crt")
	t.Setenv("IRIS_H3_SERVER_NAME", "iris.internal")

	applyBotIrisEnvConfig(cfg)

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

	applyBotCLIProxyEnvConfig(cfg)

	if cfg.CLIProxyTemperature != 1.0 {
		t.Fatalf("CLIProxyTemperature = %v, want %v", cfg.CLIProxyTemperature, 1.0)
	}
}

func TestApplyBotCLIProxyEnvConfig_DefaultModel(t *testing.T) {
	t.Setenv("CHAT_MODEL", "")

	cfg := &Config{}

	applyBotCLIProxyEnvConfig(cfg)

	if cfg.CLIProxyModel != "gpt-5.5" {
		t.Fatalf("CLIProxyModel = %q, want %q", cfg.CLIProxyModel, "gpt-5.5")
	}
}

func TestApplyBotCLIProxyEnvConfig_LoadsProvider(t *testing.T) {
	cfg := &Config{}

	t.Setenv("CLIPROXY_PROVIDER", "google_chat_completions")

	applyBotCLIProxyEnvConfig(cfg)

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

	applyBotCLIProxyEnvConfig(cfg)

	if cfg.CLIProxyBaseURL != "https://api.moonshot.ai" {
		t.Fatalf("CLIProxyBaseURL = %q, want %q", cfg.CLIProxyBaseURL, "https://api.moonshot.ai")
	}

	if cfg.CLIProxyAPIKey != "kimi-key" {
		t.Fatalf("CLIProxyAPIKey = %q, want %q", cfg.CLIProxyAPIKey, "kimi-key")
	}

	if cfg.CLIProxyModel != "kimi-k2.6" {
		t.Fatalf("CLIProxyModel = %q, want %q", cfg.CLIProxyModel, "kimi-k2.6")
	}

	if cfg.CLIProxyProvider != "moonshot_chat_completions" {
		t.Fatalf("CLIProxyProvider = %q, want %q", cfg.CLIProxyProvider, "moonshot_chat_completions")
	}
}

func TestApplyMemoryGeminiEnvConfigUsesGlobalIndexDefault(t *testing.T) {
	cfg := &Config{}

	applyMemoryGeminiEnvConfig(cfg)

	if cfg.GeminiIndexModel != "gemini-3.1-flash-lite-preview" {
		t.Fatalf("GeminiIndexModel = %q, want %q", cfg.GeminiIndexModel, "gemini-3.1-flash-lite-preview")
	}

	if cfg.GCPIndexLocation != "global" {
		t.Fatalf("GCPIndexLocation = %q, want %q", cfg.GCPIndexLocation, "global")
	}
}

func TestApplyMemoryGeminiEnvConfigLoadsIndexLocationOverride(t *testing.T) {
	cfg := &Config{}

	t.Setenv("MEMORY_INDEX_LOCATION", "us-central1")

	applyMemoryGeminiEnvConfig(cfg)

	if cfg.GCPIndexLocation != "us-central1" {
		t.Fatalf("GCPIndexLocation = %q, want %q", cfg.GCPIndexLocation, "us-central1")
	}
}

func TestApplyMemoryDatabaseEnvConfigDisablesBootstrapByDefault(t *testing.T) {
	cfg := &Config{}

	applyMemoryDatabaseEnvConfig(cfg)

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

func TestLoadRoleEnvConfigAppliesMemoryDefaults(t *testing.T) {
	t.Setenv("OTEL_SERVICE_NAME", "")
	t.Setenv("LOG_FILE", "")

	cfg := loadRoleEnvConfig("memory", slog.LevelWarn)

	if cfg.LogLevel != slog.LevelWarn {
		t.Fatalf("loadRoleEnvConfig() LogLevel = %v, want %v", cfg.LogLevel, slog.LevelWarn)
	}

	if cfg.OTelServiceName != "chat-bot-go-kakao-memory" {
		t.Fatalf("loadRoleEnvConfig() OTelServiceName = %q, want %q", cfg.OTelServiceName, "chat-bot-go-kakao-memory")
	}

	if cfg.LogFile != "memory-service.log" {
		t.Fatalf("loadRoleEnvConfig() LogFile = %q, want %q", cfg.LogFile, "memory-service.log")
	}
}

func TestLoadRoleEnvConfigKeepsExplicitMemoryOverrides(t *testing.T) {
	t.Setenv("OTEL_SERVICE_NAME", "custom-memory-service")
	t.Setenv("LOG_FILE", "custom-memory.log")

	cfg := loadRoleEnvConfig("memory", slog.LevelInfo)

	if cfg.OTelServiceName != "custom-memory-service" {
		t.Fatalf("loadRoleEnvConfig() OTelServiceName = %q, want %q", cfg.OTelServiceName, "custom-memory-service")
	}

	if cfg.LogFile != "custom-memory.log" {
		t.Fatalf("loadRoleEnvConfig() LogFile = %q, want %q", cfg.LogFile, "custom-memory.log")
	}
}

func TestApplySharedRuntimeEnvConfigKeepsRoleRuntimeFieldsUntouched(t *testing.T) {
	t.Setenv("SERVER_PORT", "32000")
	t.Setenv("VALKEY_URL", "redis://127.0.0.1:6379/9")
	t.Setenv("PROMPTS_PATH", "shared-prompts.yml")
	t.Setenv("MEMORY_CAPTURE_STREAM_KEY", "chatbot:test:capture")

	cfg := &Config{
		MessagesPath: "keep-messages",
		GeminiAPIKey: "keep-gemini",
		GCPProject:   "keep-project",
		GCPLocation:  "keep-location",
		DatabaseURL:  "keep-db",
	}

	applySharedRuntimeEnvConfig(cfg)

	if cfg.ServerPort != 32000 {
		t.Fatalf("applySharedRuntimeEnvConfig() ServerPort = %d, want %d", cfg.ServerPort, 32000)
	}

	if cfg.ValkeyURL != "redis://127.0.0.1:6379/9" {
		t.Fatalf("applySharedRuntimeEnvConfig() ValkeyURL = %q, want %q", cfg.ValkeyURL, "redis://127.0.0.1:6379/9")
	}

	if cfg.PromptsPath != "shared-prompts.yml" {
		t.Fatalf("applySharedRuntimeEnvConfig() PromptsPath = %q, want %q", cfg.PromptsPath, "shared-prompts.yml")
	}

	if cfg.MemoryCaptureStreamKey != "chatbot:test:capture" {
		t.Fatalf("applySharedRuntimeEnvConfig() MemoryCaptureStreamKey = %q, want %q", cfg.MemoryCaptureStreamKey, "chatbot:test:capture")
	}

	if cfg.MessagesPath != "keep-messages" {
		t.Fatalf("applySharedRuntimeEnvConfig() MessagesPath = %q, want %q", cfg.MessagesPath, "keep-messages")
	}

	if cfg.GeminiAPIKey != "keep-gemini" {
		t.Fatalf("applySharedRuntimeEnvConfig() GeminiAPIKey = %q, want %q", cfg.GeminiAPIKey, "keep-gemini")
	}

	if cfg.GCPProject != "keep-project" {
		t.Fatalf("applySharedRuntimeEnvConfig() GCPProject = %q, want %q", cfg.GCPProject, "keep-project")
	}

	if cfg.GCPLocation != "keep-location" {
		t.Fatalf("applySharedRuntimeEnvConfig() GCPLocation = %q, want %q", cfg.GCPLocation, "keep-location")
	}

	if cfg.DatabaseURL != "keep-db" {
		t.Fatalf("applySharedRuntimeEnvConfig() DatabaseURL = %q, want %q", cfg.DatabaseURL, "keep-db")
	}
}

func TestApplyRuntimeEnvConfigKeepsRoleBoundaries(t *testing.T) {
	t.Run("bot keeps memory runtime fields untouched", func(t *testing.T) {
		tc := newBotRuntimeBoundaryTestCase()
		assertRuntimeEnvLeavesUntouched(t, tc.cfg, tc.apply, tc.env, tc.mutated, tc.untouched)
	})

	t.Run("memory keeps bot runtime fields untouched", func(t *testing.T) {
		tc := newMemoryRuntimeBoundaryTestCase()
		assertRuntimeEnvLeavesUntouched(t, tc.cfg, tc.apply, tc.env, tc.mutated, tc.untouched)
	})
}

func TestApplyMemoryGeminiEnvConfigSupportsLegacyAPIKeyEnv(t *testing.T) {
	t.Setenv("GEMINI_APIKEY", "")
	t.Setenv("GEMINI_API_KEY", "legacy-gemini-key")

	var cfg Config
	applyMemoryGeminiEnvConfig(&cfg)

	if got, want := cfg.GeminiAPIKey, "legacy-gemini-key"; got != want {
		t.Fatalf("applyMemoryGeminiEnvConfig() GeminiAPIKey = %q, want %q", got, want)
	}
}

func TestApplyMemoryGeminiEnvConfigUsesSharedGeminiAPIKeyForImages(t *testing.T) {
	t.Setenv("GEMINI_APIKEY", "shared-gemini-key")
	t.Setenv("GEMINI_API_KEY", "")
	t.Setenv("GEMINI_IMAGE_API_KEY", "")
	t.Setenv("GEMINI_IMAGE_APIKEY", "")

	var cfg Config
	applyMemoryGeminiEnvConfig(&cfg)

	if got, want := cfg.GeminiImageAPIKey, "shared-gemini-key"; got != want {
		t.Fatalf("applyMemoryGeminiEnvConfig() GeminiImageAPIKey = %q, want %q", got, want)
	}
}

func TestApplyMemoryGeminiEnvConfigIgnoresImageSpecificAPIKeyEnv(t *testing.T) {
	t.Setenv("GEMINI_APIKEY", "shared-gemini-key")
	t.Setenv("GEMINI_API_KEY", "")
	t.Setenv("GEMINI_IMAGE_API_KEY", "image-only-key")
	t.Setenv("GEMINI_IMAGE_APIKEY", "legacy-image-key")

	var cfg Config
	applyMemoryGeminiEnvConfig(&cfg)

	if got, want := cfg.GeminiImageAPIKey, "shared-gemini-key"; got != want {
		t.Fatalf("applyMemoryGeminiEnvConfig() GeminiImageAPIKey = %q, want %q", got, want)
	}
}
