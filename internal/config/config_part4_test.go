package config

import (
	"context"
	"os"
	"path/filepath"
	"testing"
	"time"
)

func applyInvalidMemoryValidationFields(cfg *Config) {
	cfg.GeminiEmbeddingModel = "text-embedding"
	cfg.MemoryScoreFreshnessWeight = -0.1
	cfg.MemoryFreshnessHalfLife = 0
	cfg.MemorySearchCandidateMultiplier = 0
	cfg.MemoryHNSWEFSearch = 0
	cfg.MemoryHNSWIterativeScan = "random"
	cfg.MemoryIndexWorkers = 0
	cfg.MemoryIndexQueueSize = -1
	cfg.MemoryIndexRateBurst = 0
}

func clearCaptureConsumerSettings(cfg *Config) {
	cfg.MemoryCaptureDLQStreamKey = ""
	cfg.MemoryCaptureConsumerGroup = ""
	cfg.MemoryCaptureConsumerCount = 0
	cfg.MemoryCaptureMaxRetries = 0
	cfg.MemoryCaptureClaimIdle = 0
}

func writeStructuredOutputSchemaFixtureDir(t *testing.T, files map[string]string) string {
	t.Helper()

	dir := filepath.Join(t.TempDir(), "schemas")
	if err := os.MkdirAll(dir, 0o750); err != nil {
		t.Fatalf("MkdirAll(%q) error = %v", dir, err)
	}

	for name, content := range files {
		path := filepath.Join(dir, name+".json")
		if err := os.WriteFile(path, []byte(content), 0o600); err != nil {
			t.Fatalf("WriteFile(%q) error = %v", path, err)
		}
	}

	return dir
}

func writeStructuredOutputFixtureFile(t *testing.T, name, content string) string {
	t.Helper()

	path := filepath.Join(t.TempDir(), name)
	if err := os.WriteFile(path, []byte(content), 0o600); err != nil {
		t.Fatalf("WriteFile(%q) error = %v", path, err)
	}

	return path
}

func invalidateCaptureProducerSettings(cfg *Config) {
	cfg.IndexingTimeout = 0
	cfg.MemoryIndexWorkers = 0
	cfg.MemoryIndexQueueSize = -1
	cfg.MemoryIndexRateLimit = -1
	cfg.MemoryIndexRateBurst = 0
}

func applyBotRuntimeEnvConfigForBoundaryTest(cfg *Config) {
	_ = applyBotRuntimeEnvConfig(context.Background(), cfg)
}

func newBotRuntimeBoundaryTestCase() runtimeBoundaryTestCase {
	return newRuntimeBoundaryTestCase(
		"bot keeps memory runtime fields untouched",
		&Config{GeminiConfig: GeminiConfig{GeminiAPIKey: "keep-gemini", GCPProject: "keep-project", GCPLocation: "keep-location"}, MemoryStoreConfig: MemoryStoreConfig{DatabaseURL: "keep-db"}},
		applyBotRuntimeEnvConfigForBoundaryTest,
		map[string]string{
			"CLIPROXY_API_KEY":        "proxy-key",
			"MESSAGES_PATH":           "messages.bot.yml",
			"MEMORY_SERVICE_BASE_URL": "http://memory.example",
		},
		runtimeFieldExpectations("bot-mutated"),
		runtimeFieldExpectations("bot-untouched"),
	)
}

func newMemoryRuntimeBoundaryTestCase() runtimeBoundaryTestCase {
	return newRuntimeBoundaryTestCase(
		"memory keeps bot runtime fields untouched",
		&Config{CLIProxyConfig: CLIProxyConfig{CLIProxyAPIKey: "keep-proxy"}, AssetPathsConfig: AssetPathsConfig{MessagesPath: "keep-messages"}},
		applyMemoryRuntimeEnvConfig,
		map[string]string{
			"GEMINI_APIKEY":         "gemini-key",
			"GCP_PROJECT":           "test-project",
			"GCP_LOCATION":          testLocationUSCentral1,
			"DATABASE_URL":          testPostgresURL,
			"MEMORY_INDEX_LOCATION": testLocationGlobal,
			"MEMORY_INDEX_MODEL":    testModelGeminiFlashLite,
		},
		runtimeFieldExpectations("memory-mutated"),
		runtimeFieldExpectations("memory-untouched"),
	)
}

func runtimeFieldExpectations(kind string) []stringFieldExpectation {
	switch kind {
	case "bot-mutated":
		return newStringFieldExpectations(
			stringFieldSpec{label: "CLIProxyAPIKey", want: "proxy-key"},
			stringFieldSpec{label: "MessagesPath", want: "messages.bot.yml"},
			stringFieldSpec{label: "MemoryServiceBaseURL", want: "http://memory.example"},
		)
	case "bot-untouched":
		return newStringFieldExpectations(
			stringFieldSpec{label: "DatabaseURL", want: "keep-db"},
			stringFieldSpec{label: "GeminiAPIKey", want: "keep-gemini"},
			stringFieldSpec{label: "GCPProject", want: "keep-project"},
			stringFieldSpec{label: "GCPLocation", want: "keep-location"},
		)
	case "memory-mutated":
		return newStringFieldExpectations(
			stringFieldSpec{label: "GeminiAPIKey", want: "gemini-key"},
			stringFieldSpec{label: "GCPProject", want: "test-project"},
			stringFieldSpec{label: "GCPLocation", want: testLocationUSCentral1},
			stringFieldSpec{label: "GCPIndexLocation", want: testLocationGlobal},
			stringFieldSpec{label: "DatabaseURL", want: testPostgresURL},
			stringFieldSpec{label: "GeminiIndexModel", want: testModelGeminiFlashLite},
		)
	case "memory-untouched":
		return newStringFieldExpectations(
			stringFieldSpec{label: "CLIProxyAPIKey", want: "keep-proxy"},
			stringFieldSpec{label: "MessagesPath", want: "keep-messages"},
		)
	default:
		panic("unknown runtime field expectation kind: " + kind)
	}
}

func assertRuntimeEnvLeavesUntouched(
	t *testing.T,
	cfg *Config,
	apply func(*Config),
	env map[string]string,
	mutated []stringFieldExpectation,
	untouched []stringFieldExpectation,
) {
	t.Helper()

	runApplyRuntimeEnvConfigTest(
		t,
		cfg,
		apply,
		envSetter(env),
		func(t *testing.T, cfg *Config) {
			t.Helper()
			assertStringFields(t, cfg, mutated)
		},
		untouched,
	)
}

func applyValidRuntimeConfig(cfg *Config) {
	applyValidObservabilityRuntimeConfig(cfg)
	applyValidIrisRuntimeConfig(cfg)
	applyValidCLIProxyRuntimeConfig(cfg)
	applyValidMemoryServiceRuntimeConfig(cfg)
	applyValidDatabaseRuntimeConfig(cfg)
}

func applyValidObservabilityRuntimeConfig(cfg *Config) {
	cfg.OTelServiceName = "chat-bot-go-kakao"
	cfg.OTelTraceSampleRatio = 0.1
	cfg.MetricsEnabled = true
	cfg.ReadyCacheTTL = time.Second
}

func applyValidIrisRuntimeConfig(cfg *Config) {
	cfg.IrisBaseURL = "https://iris.example"
	cfg.IrisTransport = "h3"
	cfg.HTTPTransports = []string{"h3"}
	cfg.H3Addr = ":31001"
	cfg.H3CertFile = "/run/chatbotgo/h3.crt"
	cfg.H3KeyFile = "/run/chatbotgo/h3.key"
	cfg.IrisWebhookToken = "test-webhook-token"
	cfg.IrisBotToken = "test-bot-token"
	cfg.IrisMaxIdleConns = 10
	cfg.IrisMaxIdleConnsPerHost = 10
	cfg.IrisIdleConnTimeout = 90 * time.Second
	cfg.ImageQuotaDaily = 0
	cfg.ImageQuotaExemptRoomIDs = []string{"room-1"}
	cfg.ImageQuotaExemptUserIDs = []string{"user-1"}
	cfg.DrawWorkers = 2
	cfg.DrawQueueSize = 32
}
