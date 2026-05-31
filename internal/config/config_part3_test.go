package config

import (
	"os"
	"path/filepath"
	"strings"
	"testing"
	"time"
)

func applyValidCLIProxyRuntimeConfig(cfg *Config) {
	cfg.CLIProxyBaseURL = "http://proxy.example/v1"
	cfg.CLIProxyAPIKey = "proxy-key"
	cfg.CLIProxyModel = "gpt-test"
	cfg.CLIProxyMaxIdleConns = 20
	cfg.CLIProxyMaxIdleConnsPerHost = 20
	cfg.CLIProxyStreamTimeout = 3 * time.Minute
	cfg.StreamNotifyFirstDelay = 10 * time.Second
	cfg.StreamNotifySecondDelay = 40 * time.Second
	cfg.LawKeywordExtractionTimeout = 45 * time.Second
	cfg.ImageVisionTimeout = 90 * time.Second
	cfg.ImageVisionMinBudget = 30 * time.Second
	cfg.CLIProxyDialTimeout = 3 * time.Second
	cfg.CLIProxyResponseHeaderTimeout = 5 * time.Second
	cfg.CLIProxyIdleConnTimeout = 90 * time.Second
	cfg.CLIProxyBreakerEnabled = true
	cfg.CLIProxyBreakerInterval = time.Minute
	cfg.CLIProxyBreakerOpenTimeout = 30 * time.Second
	cfg.CLIProxyBreakerFailureCount = 5
	cfg.CLIProxyBreakerHalfOpenMax = 1
}

func applyValidMemoryServiceRuntimeConfig(cfg *Config) {
	cfg.MemoryServiceBaseURL = "http://memory-service:8080"
	cfg.MemoryServiceToken = "memory-service-token"
	cfg.MemoryServiceTimeout = 5 * time.Second
	cfg.MemoryServiceDialTimeout = 3 * time.Second
	cfg.MemoryServiceResponseHeaderTimeout = 5 * time.Second
	cfg.MemoryServiceIdleConnTimeout = 90 * time.Second
	cfg.MemoryServiceMaxIdleConns = 64
	cfg.MemoryServiceMaxIdleConnsPerHost = 64
}

func applyValidDatabaseRuntimeConfig(cfg *Config) {
	cfg.DatabaseURL = testPostgresURL
	cfg.DatabaseMaxOpenConns = 20
	cfg.DatabaseMaxIdleConns = 10
	cfg.DatabaseConnMaxLifetime = time.Hour
	cfg.DatabaseConnMaxIdleTime = 15 * time.Minute
}

func applyValidMemoryConfig(cfg *Config) {
	cfg.GeminiAPIKey = "gemini-key"
	cfg.GCPProject = "test-project"
	cfg.GCPLocation = testLocationUSCentral1
	cfg.GCPIndexLocation = testLocationGlobal
	cfg.GeminiIndexModel = testModelGeminiFlashLite
	cfg.GeminiEmbeddingModel = "gemini-embedding-2-preview"
	cfg.GeminiEmbeddingDim = 1536
	cfg.MemoryTopK = 5
	cfg.MemoryContextLimit = 3
	cfg.MemoryMinScore = 0.25
	cfg.MemoryScoreSemanticWeight = 0.8
	cfg.MemoryScoreImportanceWeight = 0.15
	cfg.MemoryScoreFreshnessWeight = 0.05
	cfg.MemoryFreshnessHalfLife = 30 * 24 * time.Hour
	cfg.MemorySearchCandidateMultiplier = 8
	cfg.MemoryHNSWEFSearch = 100
	cfg.MemoryHNSWIterativeScan = "relaxed_order"
	cfg.IndexingTimeout = 20 * time.Second
	cfg.MemoryIndexWorkers = 4
	cfg.MemoryIndexQueueSize = 256
	cfg.MemoryIndexRateLimit = 2
	cfg.MemoryIndexRateBurst = 1
	cfg.MemoryCaptureStreamKey = "chatbot:memory:capture"
	cfg.MemoryCaptureDLQStreamKey = "chatbot:memory:capture:dlq"
	cfg.MemoryCaptureConsumerGroup = "memory-service"
	cfg.MemoryCaptureConsumerCount = 2
	cfg.MemoryCaptureMaxRetries = 5
	cfg.MemoryCaptureClaimIdle = time.Minute
}

func newValidSplitBotConfig() *Config {
	cfg := newValidConfig()

	clearBotMemoryOnlyFields(cfg)

	return cfg
}

func newValidSplitMemoryConfig() *Config {
	cfg := newValidConfig()

	clearMemoryRuntimeOnlyFields(cfg)

	return cfg
}

func clearBotMemoryOnlyFields(cfg *Config) {
	cfg.GeminiAPIKey = ""
	cfg.GeminiIndexModel = ""
	cfg.GeminiEmbeddingModel = ""
	cfg.GeminiEmbeddingDim = 0
	cfg.DatabaseURL = ""
	cfg.DatabaseMaxOpenConns = 0
	cfg.DatabaseMaxIdleConns = 0
	cfg.DatabaseConnMaxLifetime = 0
	cfg.DatabaseConnMaxIdleTime = 0
}

func clearMemoryRuntimeOnlyFields(cfg *Config) {
	clearMemoryRuntimeBotEndpointFields(cfg)
	clearMemoryRuntimeCLIProxyFields(cfg)
	clearMemoryRuntimeLocalServiceFields(cfg)
}

func clearMemoryRuntimeBotEndpointFields(cfg *Config) {
	cfg.ServerPort = 30002
	cfg.LogFile = "memory-service.log"
	cfg.OTelServiceName = "chat-bot-go-kakao-memory"
	cfg.AdminEnabled = false
	cfg.AdminToken = ""
	cfg.AdminUserIDs = nil
	cfg.AdminUserRoles = nil
	cfg.AdminRoomIDs = nil
	cfg.IrisMaxIdleConns = 0
	cfg.IrisMaxIdleConnsPerHost = 0
	cfg.IrisIdleConnTimeout = 0
}

func clearMemoryRuntimeCLIProxyFields(cfg *Config) {
	cfg.CLIProxyBaseURL = ""
	cfg.CLIProxyAPIKey = ""
	cfg.CLIProxyModel = ""
	cfg.CLIProxyMaxIdleConns = 0
	cfg.CLIProxyMaxIdleConnsPerHost = 0
	cfg.CLIProxyDialTimeout = 0
	cfg.CLIProxyResponseHeaderTimeout = 0
	cfg.CLIProxyIdleConnTimeout = 0
	cfg.CLIProxyBreakerEnabled = false
	cfg.CLIProxyBreakerInterval = 0
	cfg.CLIProxyBreakerOpenTimeout = 0
	cfg.CLIProxyBreakerFailureCount = 0
	cfg.CLIProxyBreakerHalfOpenMax = 0
}

func clearMemoryRuntimeLocalServiceFields(cfg *Config) {
	cfg.MessagesPath = ""
	cfg.MemoryServiceBaseURL = ""
	cfg.MemoryServiceTimeout = 0
	cfg.MemoryServiceDialTimeout = 0
	cfg.MemoryServiceResponseHeaderTimeout = 0
	cfg.MemoryServiceIdleConnTimeout = 0
	cfg.MemoryServiceMaxIdleConns = 0
	cfg.MemoryServiceMaxIdleConnsPerHost = 0
	cfg.MemoryIndexRateLimit = 0
}

func assertErrorContainsAll(t *testing.T, err error, wants ...string) {
	t.Helper()

	if err == nil {
		t.Fatal("expected error, got nil")
	}

	for _, want := range wants {
		if !strings.Contains(err.Error(), want) {
			t.Fatalf("error = %q, want substring %q", err.Error(), want)
		}
	}
}

func loadExampleEnvKeys(t *testing.T) map[string]struct{} {
	t.Helper()

	data, err := os.ReadFile(filepath.Join("..", "..", ".env.example"))
	if err != nil {
		t.Fatalf("read .env.example: %v", err)
	}

	keys := make(map[string]struct{})

	for line := range strings.SplitSeq(string(data), "\n") {
		line = strings.TrimSpace(line)
		if line == "" || strings.HasPrefix(line, "#") {
			continue
		}

		key, _, ok := strings.Cut(line, "=")
		if !ok {
			continue
		}

		key = strings.TrimSpace(key)
		if key == "" {
			continue
		}

		keys[key] = struct{}{}
	}

	return keys
}

func assertRuntimeFieldsUntouched(
	t *testing.T,
	cfg *Config,
	apply func(*Config),
	setEnv func(*testing.T),
	assertMutated func(*testing.T, *Config),
	assertUntouched func(*testing.T, *Config),
) {
	t.Helper()

	setEnv(t)
	apply(cfg)
	assertMutated(t, cfg)
	assertUntouched(t, cfg)
}

type stringFieldExpectation struct {
	label   string
	current func(*Config) string
	want    string
}

type stringFieldSpec struct {
	label string
	want  string
}

func assertStringFields(t *testing.T, cfg *Config, fields []stringFieldExpectation) {
	t.Helper()

	for _, field := range fields {
		if got := field.current(cfg); got != field.want {
			t.Fatalf("%s = %q, want %q", field.label, got, field.want)
		}
	}
}

func runApplyRuntimeEnvConfigTest(
	t *testing.T,
	cfg *Config,
	apply func(*Config),
	setEnv func(*testing.T),
	assertMutated func(*testing.T, *Config),
	untouched []stringFieldExpectation,
) {
	t.Helper()

	assertRuntimeFieldsUntouched(t, cfg, apply, setEnv, assertMutated, func(t *testing.T, cfg *Config) {
		t.Helper()
		assertStringFields(t, cfg, untouched)
	})
}

func envSetter(env map[string]string) func(*testing.T) {
	return func(t *testing.T) {
		t.Helper()

		for key, value := range env {
			t.Setenv(key, value)
		}
	}
}

func newStringFieldExpectation(label string, current func(*Config) string, want string) stringFieldExpectation {
	return stringFieldExpectation{label: label, current: current, want: want}
}

type runtimeBoundaryTestCase struct {
	name      string
	cfg       *Config
	apply     func(*Config)
	env       map[string]string
	mutated   []stringFieldExpectation
	untouched []stringFieldExpectation
}

func newRuntimeBoundaryTestCase(
	name string,
	cfg *Config,
	apply func(*Config),
	env map[string]string,
	mutated []stringFieldExpectation,
	untouched []stringFieldExpectation,
) runtimeBoundaryTestCase {
	return runtimeBoundaryTestCase{
		name:      name,
		cfg:       cfg,
		apply:     apply,
		env:       env,
		mutated:   mutated,
		untouched: untouched,
	}
}

func newStringFieldExpectations(specs ...stringFieldSpec) []stringFieldExpectation {
	fields := make([]stringFieldExpectation, 0, len(specs))
	for _, spec := range specs {
		fields = append(fields, newStringFieldExpectation(spec.label, configStringField(spec.label), spec.want))
	}

	return fields
}

func configStringField(label string) func(*Config) string {
	switch label {
	case "CLIProxyAPIKey":
		return func(cfg *Config) string { return cfg.CLIProxyAPIKey }
	case "MessagesPath":
		return func(cfg *Config) string { return cfg.MessagesPath }
	case "MemoryServiceBaseURL":
		return func(cfg *Config) string { return cfg.MemoryServiceBaseURL }
	case "DatabaseURL":
		return func(cfg *Config) string { return cfg.DatabaseURL }
	case "GeminiAPIKey":
		return func(cfg *Config) string { return cfg.GeminiAPIKey }
	case "GCPProject":
		return func(cfg *Config) string { return cfg.GCPProject }
	case "GCPLocation":
		return func(cfg *Config) string { return cfg.GCPLocation }
	case "GCPIndexLocation":
		return func(cfg *Config) string { return cfg.GCPIndexLocation }
	case "GeminiIndexModel":
		return func(cfg *Config) string { return cfg.GeminiIndexModel }
	default:
		panic("unknown config field label: " + label)
	}
}

func invalidConfigForValidation(valid *Config) *Config {
	invalid := *valid

	applyInvalidValidationFields(&invalid)

	return &invalid
}

func applyInvalidValidationFields(cfg *Config) {
	applyInvalidSharedValidationFields(cfg)
	applyInvalidBotValidationFields(cfg)
	applyInvalidMemoryValidationFields(cfg)
}

func applyInvalidSharedValidationFields(cfg *Config) {
	cfg.MemoryContextLimit = 6
	cfg.MemoryTopK = 5
	cfg.MemoryMinScore = 2
	cfg.LogFormat = "yaml"
	cfg.LogDir = ""
	cfg.LogFile = ""
	cfg.ResponseSchemaDir = ""
	cfg.UILabelsPath = ""
	cfg.ResponseRendererPath = ""
	cfg.UserTemplatesDir = ""
	cfg.OTelTraceSampleRatio = 2
	cfg.ReadyCacheTTL = -time.Second
	cfg.ReadyTimeout = -time.Second
	cfg.AdminToken = ""
	cfg.AdminUserIDs = nil
	cfg.AdminUserRoles = map[string]string{"admin-2": "super"}
	cfg.AdminRateLimit = 0
	cfg.AdminRateWindow = 0
	cfg.AdminAuditMaxEntries = 0
	cfg.AdminAuditRetention = 0
}

func applyInvalidBotValidationFields(cfg *Config) {
	cfg.IrisMaxIdleConnsPerHost = 11
	cfg.CLIProxyBreakerHalfOpenMax = 0
	cfg.WebhookMaxBodyBytes = 0
	cfg.LawKeywordExtractionTimeout = 0
	cfg.CLIProxyIdleConnTimeout = 0
	cfg.MemoryServiceDialTimeout = 0
	cfg.MemoryServiceResponseHeaderTimeout = 0
	cfg.MemoryServiceIdleConnTimeout = 0
	cfg.MemoryServiceMaxIdleConns = 0
	cfg.MemoryServiceMaxIdleConnsPerHost = 2
}
