package config

import (
	"log/slog"
	"slices"
	"strings"
	"testing"
	"time"

	"github.com/park285/shared-go/pkg/workerconfig"
)

func assertLoadedIrisConfig(t *testing.T, cfg *Config) {
	t.Helper()

	if cfg.IrisWebhookToken != "test-webhook-token" {
		t.Fatalf("IrisWebhookToken = %q, want %q", cfg.IrisWebhookToken, "test-webhook-token")
	}

	if cfg.IrisBotToken != "test-bot-token" {
		t.Fatalf("IrisBotToken = %q, want %q", cfg.IrisBotToken, "test-bot-token")
	}

	if !strings.HasPrefix(cfg.IrisBaseURL, "http://127.0.0.1:") {
		t.Fatalf("IrisBaseURL = %q, want local diagnostics server URL", cfg.IrisBaseURL)
	}

	if !cfg.IrisRequireHTTP2 {
		t.Fatal("IrisRequireHTTP2 = false, want true")
	}

	if cfg.IrisMaxIdleConns != 30 || cfg.IrisMaxIdleConnsPerHost != 12 || cfg.IrisIdleConnTimeout != 75*time.Second {
		t.Fatalf("iris pool = (%d,%d,%v), want (30,12,75s)", cfg.IrisMaxIdleConns, cfg.IrisMaxIdleConnsPerHost, cfg.IrisIdleConnTimeout)
	}

	if cfg.ImageQuotaDaily != 9 {
		t.Fatalf("ImageQuotaDaily = %d, want %d", cfg.ImageQuotaDaily, 9)
	}

	if !cfg.ImageQuotaFailOpen {
		t.Fatal("ImageQuotaFailOpen = false, want true")
	}

	if got := strings.Join(cfg.ImageQuotaExemptRoomIDs, ","); got != "room-1,room-2" {
		t.Fatalf("ImageQuotaExemptRoomIDs = %q, want %q", got, "room-1,room-2")
	}

	if got := strings.Join(cfg.ImageQuotaExemptUserIDs, ","); got != "user-1,user-2" {
		t.Fatalf("ImageQuotaExemptUserIDs = %q, want %q", got, "user-1,user-2")
	}
}

func assertLoadedDrawConfig(t *testing.T, cfg *Config) {
	t.Helper()

	if cfg.DrawWorkers != 3 || cfg.DrawQueueSize != 24 {
		t.Fatalf("draw queue = (%d,%d), want (3,24)", cfg.DrawWorkers, cfg.DrawQueueSize)
	}

	if cfg.DrawWorkerProfile.Version != 1 || cfg.DrawWorkerProfile.ProfileID != "chatbotgo-draw-env" || cfg.DrawWorkerProfile.Hash == "" || cfg.DrawWorkerProfile.Source != "env" {
		t.Fatalf("draw worker profile = %#v, want env profile with hash", cfg.DrawWorkerProfile)
	}
}

func assertLoadedCLIProxyConfig(t *testing.T, cfg *Config) {
	t.Helper()

	assertLoadedCLIProxyTimeoutConfig(t, cfg)

	if cfg.CLIProxyTemperature != 1.0 {
		t.Fatalf("CLIProxyTemperature = %v, want %v", cfg.CLIProxyTemperature, 1.0)
	}

	if cfg.CLIProxyMaxIdleConns != 40 || cfg.CLIProxyMaxIdleConnsPerHost != 18 {
		t.Fatalf("cliproxy pool = (%d,%d), want (40,18)", cfg.CLIProxyMaxIdleConns, cfg.CLIProxyMaxIdleConnsPerHost)
	}

	if !cfg.CLIProxyBreakerEnabled || cfg.CLIProxyBreakerInterval != 45*time.Second || cfg.CLIProxyBreakerOpenTimeout != 25*time.Second || cfg.CLIProxyBreakerFailureCount != 7 || cfg.CLIProxyBreakerHalfOpenMax != 2 {
		t.Fatalf("cliproxy breaker = enabled:%t interval:%v timeout:%v failures:%d half-open:%d", cfg.CLIProxyBreakerEnabled, cfg.CLIProxyBreakerInterval, cfg.CLIProxyBreakerOpenTimeout, cfg.CLIProxyBreakerFailureCount, cfg.CLIProxyBreakerHalfOpenMax)
	}
}

func assertLoadedCLIProxyTimeoutConfig(t *testing.T, cfg *Config) {
	t.Helper()

	if cfg.CLIProxyStreamTimeout != 4*time.Minute {
		t.Fatalf("CLIProxyStreamTimeout = %v, want %v", cfg.CLIProxyStreamTimeout, 4*time.Minute)
	}

	if cfg.ImageVisionTimeout != 35*time.Second {
		t.Fatalf("ImageVisionTimeout = %v, want %v", cfg.ImageVisionTimeout, 35*time.Second)
	}

	if cfg.ImageVisionMinBudget != 25*time.Second {
		t.Fatalf("ImageVisionMinBudget = %v, want %v", cfg.ImageVisionMinBudget, 25*time.Second)
	}

	if cfg.StreamNotifyFirstDelay != 12*time.Second {
		t.Fatalf("StreamNotifyFirstDelay = %v, want %v", cfg.StreamNotifyFirstDelay, 12*time.Second)
	}

	if cfg.StreamNotifySecondDelay != 45*time.Second {
		t.Fatalf("StreamNotifySecondDelay = %v, want %v", cfg.StreamNotifySecondDelay, 45*time.Second)
	}

	if cfg.LawKeywordExtractionTimeout != 12*time.Second {
		t.Fatalf("LawKeywordExtractionTimeout = %v, want %v", cfg.LawKeywordExtractionTimeout, 12*time.Second)
	}

	if cfg.CLIProxyDialTimeout != 4*time.Second || cfg.CLIProxyResponseHeaderTimeout != 6*time.Second || cfg.CLIProxyIdleConnTimeout != 95*time.Second {
		t.Fatalf("cliproxy timeout trio = (%v,%v,%v)", cfg.CLIProxyDialTimeout, cfg.CLIProxyResponseHeaderTimeout, cfg.CLIProxyIdleConnTimeout)
	}
}

func assertLoadedSessionConfig(t *testing.T, cfg *Config) {
	t.Helper()

	if cfg.Session.TTL != 2*time.Hour || cfg.Session.MaxTurns != 20 {
		t.Fatalf("session base = (%v,%d), want (%v,%d)", cfg.Session.TTL, cfg.Session.MaxTurns, 2*time.Hour, 20)
	}

	if cfg.Session.MaxCount != 40 || cfg.Session.MaxPinned != 8 || cfg.Session.MaxListSize != 15 {
		t.Fatalf("session limits = (%d,%d,%d), want (40,8,15)", cfg.Session.MaxCount, cfg.Session.MaxPinned, cfg.Session.MaxListSize)
	}

	if cfg.Session.IndexPruneInterval != 30*time.Minute {
		t.Fatalf("Session.IndexPruneInterval = %v, want %v", cfg.Session.IndexPruneInterval, 30*time.Minute)
	}

	assertLoadedSessionModelConfig(t, cfg)
	assertLoadedSessionTemperatureConfig(t, cfg)
}

func assertLoadedSessionModelConfig(t *testing.T, cfg *Config) {
	t.Helper()

	want := []string{
		testModelGPT55,
		"gpt-5.4",
		testModelGPT54Mini,
		"gemini-3.1-pro-preview",
	}

	if !slices.Equal(cfg.Session.AllowedModels, want) {
		t.Fatalf("Session.AllowedModels = %v, want %v", cfg.Session.AllowedModels, want)
	}
}

func assertLoadedSessionTemperatureConfig(t *testing.T, cfg *Config) {
	t.Helper()

	if cfg.Session.TemperatureMin != 1.0 || cfg.Session.TemperatureMax != 1.0 {
		t.Fatalf("session temp = (%v,%v), want (1.0,1.0)", cfg.Session.TemperatureMin, cfg.Session.TemperatureMax)
	}
}

func assertLoadedSessionAndDatabaseConfig(t *testing.T, cfg *Config) {
	t.Helper()

	assertLoadedSessionConfig(t, cfg)

	if cfg.DatabaseBootstrapEnabled {
		t.Fatal("DatabaseBootstrapEnabled = true, want false")
	}

	if cfg.DatabaseMaxOpenConns != 30 || cfg.DatabaseMaxIdleConns != 12 {
		t.Fatalf("database pool size = (%d,%d), want (30,12)", cfg.DatabaseMaxOpenConns, cfg.DatabaseMaxIdleConns)
	}

	if cfg.DatabaseConnMaxLifetime != 2*time.Hour || cfg.DatabaseConnMaxIdleTime != 20*time.Minute {
		t.Fatalf("database pool duration = (%v,%v), want (%v,%v)", cfg.DatabaseConnMaxLifetime, cfg.DatabaseConnMaxIdleTime, 2*time.Hour, 20*time.Minute)
	}
}

func assertLoadedMemoryConfig(t *testing.T, cfg *Config) {
	t.Helper()

	for _, check := range []func(*testing.T, *Config){
		assertLoadedMemoryServiceConfig,
		assertLoadedMemoryCorpusConfig,
	} {
		check(t, cfg)
	}
}

func assertLoadedMemoryServiceConfig(t *testing.T, cfg *Config) {
	t.Helper()

	assertLoadedMemoryWindowConfig(t, cfg)
	assertLoadedMemoryScoringWeights(t, cfg)
	assertLoadedMemorySearchTuning(t, cfg)
	assertLoadedMemoryIndexingConfig(t, cfg)
}

func assertLoadedMemoryWindowConfig(t *testing.T, cfg *Config) {
	t.Helper()

	if cfg.MemoryServiceTimeout != 7*time.Second {
		t.Fatalf("MemoryServiceTimeout = %v, want %v", cfg.MemoryServiceTimeout, 7*time.Second)
	}

	if cfg.MemoryServiceDialTimeout != 2*time.Second {
		t.Fatalf("MemoryServiceDialTimeout = %v, want %v", cfg.MemoryServiceDialTimeout, 2*time.Second)
	}

	if cfg.MemoryServiceResponseHeaderTimeout != 6*time.Second {
		t.Fatalf("MemoryServiceResponseHeaderTimeout = %v, want %v", cfg.MemoryServiceResponseHeaderTimeout, 6*time.Second)
	}

	if cfg.MemoryServiceIdleConnTimeout != 95*time.Second {
		t.Fatalf("MemoryServiceIdleConnTimeout = %v, want %v", cfg.MemoryServiceIdleConnTimeout, 95*time.Second)
	}

	if cfg.MemoryServiceMaxIdleConns != 48 || cfg.MemoryServiceMaxIdleConnsPerHost != 24 {
		t.Fatalf("memory service pool = (%d,%d), want (48,24)", cfg.MemoryServiceMaxIdleConns, cfg.MemoryServiceMaxIdleConnsPerHost)
	}

	if cfg.MemoryTopK != 7 || cfg.MemoryContextLimit != 4 {
		t.Fatalf("memory window = (%d,%d), want (7,4)", cfg.MemoryTopK, cfg.MemoryContextLimit)
	}
}

func assertLoadedMemoryScoringWeights(t *testing.T, cfg *Config) {
	t.Helper()

	if cfg.MemoryScoreSemanticWeight != 0.7 || cfg.MemoryScoreImportanceWeight != 0.2 || cfg.MemoryScoreFreshnessWeight != 0.1 {
		t.Fatalf("memory score weights = (%v,%v,%v), want (0.7,0.2,0.1)", cfg.MemoryScoreSemanticWeight, cfg.MemoryScoreImportanceWeight, cfg.MemoryScoreFreshnessWeight)
	}

	if cfg.MemoryFreshnessHalfLife != 240*time.Hour {
		t.Fatalf("MemoryFreshnessHalfLife = %v, want %v", cfg.MemoryFreshnessHalfLife, 240*time.Hour)
	}
}

func assertLoadedMemorySearchTuning(t *testing.T, cfg *Config) {
	t.Helper()

	if cfg.MemorySearchCandidateMultiplier != 12 || cfg.MemoryHNSWEFSearch != 120 || cfg.MemoryHNSWIterativeScan != "strict_order" {
		t.Fatalf("memory recall tuning = (%d,%d,%q)", cfg.MemorySearchCandidateMultiplier, cfg.MemoryHNSWEFSearch, cfg.MemoryHNSWIterativeScan)
	}
}

func assertLoadedMemoryIndexingConfig(t *testing.T, cfg *Config) {
	t.Helper()

	if cfg.MemoryIndexWorkers != 6 || cfg.MemoryIndexQueueSize != 512 {
		t.Fatalf("memory indexing = (%d,%d), want (6,512)", cfg.MemoryIndexWorkers, cfg.MemoryIndexQueueSize)
	}

	if cfg.MemoryIndexRateLimit != 3.5 || cfg.MemoryIndexRateBurst != 2 {
		t.Fatalf("memory index rate = (%v,%d), want (3.5,2)", cfg.MemoryIndexRateLimit, cfg.MemoryIndexRateBurst)
	}

	if cfg.MemoryCaptureConsumerCount != 3 {
		t.Fatalf("MemoryCaptureConsumerCount = %d, want %d", cfg.MemoryCaptureConsumerCount, 3)
	}
}

func assertLoadedMemoryCorpusConfig(t *testing.T, cfg *Config) {
	t.Helper()

	if cfg.GCPIndexLocation != testLocationGlobal {
		t.Fatalf("GCPIndexLocation = %q, want %q", cfg.GCPIndexLocation, testLocationGlobal)
	}

	if cfg.WebhookMaxBodyBytes != 131072 {
		t.Fatalf("WebhookMaxBodyBytes = %d, want %d", cfg.WebhookMaxBodyBytes, int64(131072))
	}

	if cfg.WebhookWorkerCount != 18 {
		t.Fatalf("WebhookWorkerCount = %d, want 18", cfg.WebhookWorkerCount)
	}

	if cfg.WebhookQueueSize != 512 {
		t.Fatalf("WebhookQueueSize = %d, want 512", cfg.WebhookQueueSize)
	}

	if cfg.WebhookEnqueueTimeout != 75*time.Millisecond {
		t.Fatalf("WebhookEnqueueTimeout = %v, want 75ms", cfg.WebhookEnqueueTimeout)
	}

	if cfg.WebhookHandlerTimeout != 35*time.Second {
		t.Fatalf("WebhookHandlerTimeout = %v, want 35s", cfg.WebhookHandlerTimeout)
	}

	if cfg.WorkerProfileVersion != workerconfig.CurrentVersion {
		t.Fatalf("WorkerProfileVersion = %d, want %d", cfg.WorkerProfileVersion, workerconfig.CurrentVersion)
	}

	if cfg.WorkerProfileHash == "" {
		t.Fatal("WorkerProfileHash is empty")
	}
}

func assertLoadedGuardConfig(t *testing.T, cfg *Config) {
	t.Helper()

	if cfg.GuardCacheSize != 123 || cfg.GuardCacheTTL != 30*time.Minute {
		t.Fatalf("guard cache = (%d,%v), want (%d,%v)", cfg.GuardCacheSize, cfg.GuardCacheTTL, 123, 30*time.Minute)
	}
}

func newValidConfig() *Config {
	cfg := newValidSharedConfig()
	applyValidRuntimeConfig(cfg)
	applyValidMemoryConfig(cfg)

	return cfg
}

func newValidSharedConfig() *Config {
	return &Config{
		ServerPort: 30001,
		LogLevel:   slog.LevelInfo,
		LogFormat:  "json",
		LogDir:     "logs",
		LogFile:    "bot.log",

		ValkeyURL: "redis://127.0.0.1:6379/0",

		PromptsStructuredOutputs: true,

		LongTermMemoryEnabled: true,
		Session: SessionConfig{
			TTL:                24 * time.Hour,
			MaxTurns:           12,
			MaxCount:           50,
			MaxPinned:          10,
			MaxListSize:        20,
			IndexPruneInterval: time.Hour,
			TemperatureMax:     1.5,
		}, ObservabilityConfig: ObservabilityConfig{
			OTelServiceName:      "chat-bot-go-kakao",
			OTelTraceSampleRatio: 0.1,
			MetricsEnabled:       true,
			ReadyCacheTTL:        time.Second,
		}, AdminConfig: AdminConfig{
			AdminEnabled:         true,
			AdminToken:           "secret",
			AdminUserIDs:         []string{"admin-1"},
			AdminUserRoles:       map[string]string{"admin-1": "viewer"},
			AdminRoomIDs:         []string{"room-admin-1"},
			AdminRateLimit:       10,
			AdminRateWindow:      time.Minute,
			AdminAuditMaxEntries: 100,
			AdminAuditRetention:  24 * time.Hour,
		}, MemoryStoreConfig: MemoryStoreConfig{DatabaseBootstrapEnabled: true}, WebhookConfig: WebhookConfig{
			WebhookWorkerCount:    16,
			WebhookQueueSize:      1000,
			WebhookEnqueueTimeout: 50 * time.Millisecond,
			WebhookHandlerTimeout: 120 * time.Second,
			WebhookDedupTTL:       60 * time.Second,
			WebhookDedupTimeout:   200 * time.Millisecond,
			WebhookMaxBodyBytes:   64 << 10,
		}, HTTPServerConfig: HTTPServerConfig{
			HTTPReadHeaderTimeout: 5 * time.Second,
			HTTPReadTimeout:       30 * time.Second,
			HTTPWriteTimeout:      130 * time.Second,
			HTTPIdleTimeout:       120 * time.Second,
			HTTPShutdownTimeout:   10 * time.Second,
		}, AssetPathsConfig: AssetPathsConfig{
			MessagesPath: "messages.yml",
			PromptsPath:  "prompts.yml",

			ResponseSchemaDir:    testResponseSchemaDir(),
			UILabelsPath:         testUILabelsPath(),
			ResponseRendererPath: testResponseRendererPath(),
			UserTemplatesDir:     testUserTemplatesDir(),
		}, GuardConfig: GuardConfig{
			GuardEnabled:      true,
			GuardRulepacksDir: "rulepacks",
		},
	}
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
