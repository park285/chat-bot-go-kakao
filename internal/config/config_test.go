package config

import (
	"log/slog"
	"maps"
	"os"
	"path/filepath"
	"slices"
	"strings"
	"testing"
	"time"
)

func loadTestEnvValues() map[string]string {
	values := map[string]string{}

	for _, group := range []map[string]string{
		loadCoreEnvValues(),
		loadAdminEnvValues(),
		loadRuntimeEnvValues(),
		loadPromptAssetEnvValues(),
		loadMemoryEnvValues(),
		loadGuardEnvValues(),
	} {
		maps.Copy(values, group)
	}

	return values
}

func loadCoreEnvValues() map[string]string {
	return map[string]string{
		"SERVER_PORT":                 "31000",
		"LOG_LEVEL":                   "warn",
		"LOG_FORMAT":                  "text",
		"LOG_DIR":                     "test-logs",
		"LOG_FILE":                    "test.log",
		"OTEL_SERVICE_NAME":           "chat-bot",
		"OTEL_SERVICE_VERSION":        "1.2.3",
		"OTEL_ENVIRONMENT":            "staging",
		"OTEL_EXPORTER_OTLP_ENDPOINT": "localhost:4317",
		"OTEL_EXPORTER_OTLP_INSECURE": "true",
		"OTEL_TRACE_SAMPLE_RATIO":     "0.25",
		"METRICS_ENABLED":             "true",
		"METRICS_PUBLIC_ENABLED":      "true",
		"READY_CACHE_TTL":             "1500ms",
	}
}

func loadAdminEnvValues() map[string]string {
	return map[string]string{
		"ADMIN_ENABLED":            "true",
		"ADMIN_TOKEN":              "admin-secret",
		"ADMIN_USER_IDS":           "admin-1,admin-2",
		"ADMIN_USER_ROLES":         "admin-1:viewer,admin-2:operator",
		"ADMIN_ROOM_IDS":           "room-admin-1,room-admin-2",
		"BANNED_USER_IDS":          "banned-1,banned-2",
		"IMAGE_THREAD_GRAFT_READY": "true",
		"ADMIN_RATE_LIMIT":         "15",
		"ADMIN_RATE_WINDOW":        "2m",
		"ADMIN_AUDIT_MAX_ENTRIES":  "250",
		"ADMIN_AUDIT_RETENTION":    "168h",
		"LONG_TERM_MEMORY_ENABLED": "true",
	}
}

func loadRuntimeEnvValues() map[string]string {
	//nolint:gosec // 테스트용 webhook/API 토큰 fixture다.
	return map[string]string{
		"IRIS_BASE_URL":                           "http://iris.example",
		"IRIS_REQUIRE_HTTP2":                      "yes",
		"IRIS_WEBHOOK_TOKEN":                      "test-webhook-token",
		"IRIS_BOT_TOKEN":                          "test-bot-token",
		"IRIS_MAX_IDLE_CONNS":                     "30",
		"IRIS_MAX_IDLE_CONNS_PER_HOST":            "12",
		"IRIS_IDLE_CONN_TIMEOUT":                  "75s",
		"IMAGE_QUOTA_DAILY":                       "9",
		"IMAGE_QUOTA_FAIL_OPEN":                   "true",
		"IMAGE_QUOTA_EXEMPT_ROOM_IDS":             "room-1,room-2",
		"IMAGE_QUOTA_EXEMPT_USER_IDS":             "user-1,user-2",
		"DRAW_WORKERS":                            "3",
		"DRAW_QUEUE_SIZE":                         "17",
		"CLIPROXY_BASE_URL":                       "http://proxy.example/v1",
		"CLIPROXY_API_KEY":                        "proxy-key",
		"CHAT_MODEL":                              "gpt-test",
		"CLIPROXY_TEMPERATURE":                    "0.75",
		"CLIPROXY_MAX_IDLE_CONNS":                 "40",
		"CLIPROXY_MAX_IDLE_CONNS_PER_HOST":        "18",
		"CLIPROXY_STREAM_TIMEOUT":                 "4m",
		"LAW_KEYWORD_EXTRACTION_TIMEOUT":          "12s",
		"GEMINI_VISION_TIMEOUT":                   "35s",
		"CLIPROXY_DIAL_TIMEOUT":                   "4s",
		"CLIPROXY_RESPONSE_HEADER_TIMEOUT":        "6s",
		"CLIPROXY_IDLE_CONN_TIMEOUT":              "95s",
		"STREAM_NOTIFY_FIRST_DELAY":               "12s",
		"STREAM_NOTIFY_SECOND_DELAY":              "45s",
		"CLIPROXY_BREAKER_ENABLED":                "true",
		"CLIPROXY_BREAKER_INTERVAL":               "45s",
		"CLIPROXY_BREAKER_OPEN_TIMEOUT":           "25s",
		"CLIPROXY_BREAKER_FAILURE_COUNT":          "7",
		"CLIPROXY_BREAKER_HALF_OPEN_MAX_REQUESTS": "2",
		"GEMINI_APIKEY":                           "gemini-key",
		"GCP_PROJECT":                             "test-project",
		"GCP_LOCATION":                            "us-central1",
		"MEMORY_INDEX_LOCATION":                   "global",
		"MEMORY_INDEX_MODEL":                      "gemini-3.1-flash-lite-preview",
		"MEMORY_EMBED_MODEL":                      "gemini-embedding-2-preview",
		"MEMORY_EMBED_DIM":                        "1536",
		"VALKEY_URL":                              "redis://127.0.0.1:6379/1",
		"VALKEY_DISABLE_CACHE":                    "false",
		"SESSION_TTL":                             "2h",
		"SESSION_MAX_TURNS":                       "20",
		"SESSION_MAX_COUNT":                       "40",
		"SESSION_MAX_PINNED":                      "8",
		"SESSION_MAX_LIST_SIZE":                   "15",
		"SESSION_INDEX_PRUNE_INTERVAL":            "30m",
		"SESSION_ALLOWED_MODELS":                  "gpt-5.5,gpt-5.4,gpt-5.4-mini,gemini-3.1-pro-preview",
		"SESSION_TEMPERATURE_MIN":                 "0.1",
		"SESSION_TEMPERATURE_MAX":                 "1.2",
		"DATABASE_URL":                            "postgres://localhost/chatbot",
	}
}

func loadPromptAssetEnvValues() map[string]string {
	return map[string]string{
		"PROMPTS_STRUCTURED_OUTPUTS": "true",
		"RESPONSE_SCHEMA_DIR":        testResponseSchemaDir(),
		"UI_LABELS_PATH":             testUILabelsPath(),
		"RESPONSE_RENDERER_PATH":     testResponseRendererPath(),
		"USER_TEMPLATES_DIR":         testUserTemplatesDir(),
	}
}

func testResponseSchemaDir() string {
	return filepath.Join("..", "..", "configs", "schemas")
}

func testUILabelsPath() string {
	return filepath.Join("..", "..", "configs", "ui_labels.yml")
}

func testResponseRendererPath() string {
	return filepath.Join("..", "..", "configs", "response_renderer.yml")
}

func testUserTemplatesDir() string {
	return filepath.Join("..", "..", "configs", "user_templates")
}

func loadMemoryEnvValues() map[string]string {
	return map[string]string{
		"MEMORY_SERVICE_BASE_URL":                "http://memory-service:8080",
		"MEMORY_SERVICE_TOKEN":                   "memory-service-token",
		"MEMORY_SERVICE_TIMEOUT":                 "7s",
		"MEMORY_SERVICE_DIAL_TIMEOUT":            "2s",
		"MEMORY_SERVICE_RESPONSE_HEADER_TIMEOUT": "6s",
		"MEMORY_SERVICE_IDLE_CONN_TIMEOUT":       "95s",
		"MEMORY_SERVICE_MAX_IDLE_CONNS":          "48",
		"MEMORY_SERVICE_MAX_IDLE_CONNS_PER_HOST": "24",
		"MEMORY_CAPTURE_STREAM_KEY":              "chatbot:memory:capture",
		"MEMORY_CAPTURE_DLQ_STREAM_KEY":          "chatbot:memory:capture:dlq",
		"MEMORY_CAPTURE_CONSUMER_GROUP":          "memory-service",
		"MEMORY_CAPTURE_CONSUMER_COUNT":          "3",
		"MEMORY_CAPTURE_MAX_RETRIES":             "5",
		"MEMORY_CAPTURE_CLAIM_IDLE":              "1m",
		"WEBHOOK_WORKER_COUNT":                   "16",
		"WEBHOOK_QUEUE_SIZE":                     "1000",
		"WEBHOOK_ENQUEUE_TIMEOUT":                "50ms",
		"WEBHOOK_HANDLER_TIMEOUT":                "30s",
		"WEBHOOK_DEDUP_TTL":                      "60s",
		"WEBHOOK_DEDUP_TIMEOUT":                  "200ms",
		"DATABASE_BOOTSTRAP_ENABLED":             "false",
		"DATABASE_MAX_OPEN_CONNS":                "30",
		"DATABASE_MAX_IDLE_CONNS":                "12",
		"DATABASE_CONN_MAX_LIFETIME":             "2h",
		"DATABASE_CONN_MAX_IDLE_TIME":            "20m",
		"MEMORY_TOP_K":                           "7",
		"MEMORY_MIN_SCORE":                       "0.5",
		"MEMORY_CONTEXT_LIMIT":                   "4",
		"MEMORY_SCORE_SEMANTIC_WEIGHT":           "0.7",
		"MEMORY_SCORE_IMPORTANCE_WEIGHT":         "0.2",
		"MEMORY_SCORE_FRESHNESS_WEIGHT":          "0.1",
		"MEMORY_FRESHNESS_HALF_LIFE":             "240h",
		"MEMORY_SEARCH_CANDIDATE_MULTIPLIER":     "12",
		"MEMORY_HNSW_EF_SEARCH":                  "120",
		"MEMORY_HNSW_ITERATIVE_SCAN":             "strict_order",
		"MEMORY_INDEX_TIMEOUT":                   "25s",
		"MEMORY_INDEX_WORKERS":                   "6",
		"MEMORY_INDEX_QUEUE_SIZE":                "512",
		"MEMORY_INDEX_RATE_LIMIT":                "3.5",
		"MEMORY_INDEX_RATE_BURST":                "2",
		"WEBHOOK_MAX_BODY_BYTES":                 "131072",
		"MESSAGES_PATH":                          "messages.yml",
		"PROMPTS_PATH":                           "prompts.yml",
	}
}

func loadGuardEnvValues() map[string]string {
	return map[string]string{
		"GUARD_ENABLED":       "true",
		"GUARD_THRESHOLD":     "0.8",
		"GUARD_RULEPACKS_DIR": "rulepacks",
		"GUARD_CACHE_SIZE":    "123",
		"GUARD_CACHE_TTL":     "30m",
	}
}

func setLoadTestEnv(t *testing.T) {
	t.Helper()

	for key, value := range loadTestEnvValues() {
		t.Setenv(key, value)
	}
}

func assertConfigLoad(t *testing.T, cfg *Config) {
	t.Helper()

	assertLoadedCoreConfig(t, cfg)
	assertLoadedPromptAssetConfig(t, cfg)
	assertLoadedAdminConfig(t, cfg)
	assertLoadedRuntimeConfig(t, cfg)
	assertLoadedMemoryConfig(t, cfg)
	assertLoadedGuardConfig(t, cfg)
}

func assertLoadedCoreConfig(t *testing.T, cfg *Config) {
	t.Helper()

	assertLoadedCoreLoggingConfig(t, cfg)
	assertLoadedCoreObservabilityConfig(t, cfg)
	assertLoadedCoreMetricsConfig(t, cfg)
}

func assertLoadedCoreLoggingConfig(t *testing.T, cfg *Config) {
	t.Helper()

	if cfg.ServerPort != 31000 {
		t.Fatalf("ServerPort = %d, want %d", cfg.ServerPort, 31000)
	}

	if cfg.LogLevel != slog.LevelWarn {
		t.Fatalf("LogLevel = %v, want %v", cfg.LogLevel, slog.LevelWarn)
	}

	if cfg.LogFormat != "text" {
		t.Fatalf("LogFormat = %q, want %q", cfg.LogFormat, "text")
	}

	if cfg.LogDir != "test-logs" || cfg.LogFile != "test.log" {
		t.Fatalf("log output = (%q,%q), want (%q,%q)", cfg.LogDir, cfg.LogFile, "test-logs", "test.log")
	}
}

func assertLoadedCoreObservabilityConfig(t *testing.T, cfg *Config) {
	t.Helper()

	if cfg.OTelServiceName != "chat-bot" || cfg.OTelServiceVersion != "1.2.3" || cfg.OTelEnvironment != "staging" {
		t.Fatalf("otel identity = (%q,%q,%q)", cfg.OTelServiceName, cfg.OTelServiceVersion, cfg.OTelEnvironment)
	}

	if cfg.OTelExporterEndpoint != "localhost:4317" || !cfg.OTelExporterInsecure || cfg.OTelTraceSampleRatio != 0.25 {
		t.Fatalf("otel exporter = (%q,%t,%v)", cfg.OTelExporterEndpoint, cfg.OTelExporterInsecure, cfg.OTelTraceSampleRatio)
	}
}

func assertLoadedCoreMetricsConfig(t *testing.T, cfg *Config) {
	t.Helper()

	if !cfg.MetricsEnabled || !cfg.MetricsPublicEnabled {
		t.Fatalf("metrics enabled = (%t,%t), want (true,true)", cfg.MetricsEnabled, cfg.MetricsPublicEnabled)
	}

	if cfg.ReadyCacheTTL != 1500*time.Millisecond {
		t.Fatalf("ReadyCacheTTL = %v, want %v", cfg.ReadyCacheTTL, 1500*time.Millisecond)
	}
}

func assertLoadedPromptAssetConfig(t *testing.T, cfg *Config) {
	t.Helper()

	if !cfg.PromptsStructuredOutputs {
		t.Fatal("PromptsStructuredOutputs = false, want true")
	}

	if cfg.ResponseSchemaDir != testResponseSchemaDir() {
		t.Fatalf("ResponseSchemaDir = %q, want %q", cfg.ResponseSchemaDir, testResponseSchemaDir())
	}

	if cfg.UILabelsPath != testUILabelsPath() {
		t.Fatalf("UILabelsPath = %q, want %q", cfg.UILabelsPath, testUILabelsPath())
	}

	if cfg.ResponseRendererPath != testResponseRendererPath() {
		t.Fatalf("ResponseRendererPath = %q, want %q", cfg.ResponseRendererPath, testResponseRendererPath())
	}

	if cfg.UserTemplatesDir != testUserTemplatesDir() {
		t.Fatalf("UserTemplatesDir = %q, want %q", cfg.UserTemplatesDir, testUserTemplatesDir())
	}
}

func assertLoadedAdminConfig(t *testing.T, cfg *Config) {
	t.Helper()

	assertLoadedAdminIdentityConfig(t, cfg)
	assertLoadedAdminListConfig(t, cfg)
	assertLoadedAdminRateConfig(t, cfg)
	assertLoadedAdminRoleConfig(t, cfg)
	assertLoadedAdminAuditConfig(t, cfg)
}

func assertLoadedAdminIdentityConfig(t *testing.T, cfg *Config) {
	t.Helper()

	if !cfg.AdminEnabled || cfg.AdminToken != "admin-secret" || len(cfg.AdminUserIDs) != 2 || cfg.AdminUserIDs[0] != "admin-1" || cfg.AdminUserIDs[1] != "admin-2" {
		t.Fatalf("admin config = (%t,%q,%#v)", cfg.AdminEnabled, cfg.AdminToken, cfg.AdminUserIDs)
	}
}

func assertLoadedAdminListConfig(t *testing.T, cfg *Config) {
	t.Helper()

	if len(cfg.AdminRoomIDs) != 2 || cfg.AdminRoomIDs[0] != "room-admin-1" || cfg.AdminRoomIDs[1] != "room-admin-2" {
		t.Fatalf("admin room config = %#v", cfg.AdminRoomIDs)
	}

	if len(cfg.BannedUserIDs) != 2 || cfg.BannedUserIDs[0] != "banned-1" || cfg.BannedUserIDs[1] != "banned-2" {
		t.Fatalf("banned user config = %#v", cfg.BannedUserIDs)
	}

	if !cfg.ImageThreadGraftReady {
		t.Fatal("ImageThreadGraftReady = false, want true")
	}

	if !cfg.LongTermMemoryEnabled {
		t.Fatal("LongTermMemoryEnabled = false, want true")
	}
}

func assertLoadedAdminRateConfig(t *testing.T, cfg *Config) {
	t.Helper()

	if cfg.AdminRateLimit != 15 || cfg.AdminRateWindow != 2*time.Minute {
		t.Fatalf("admin rate config = (%d,%v)", cfg.AdminRateLimit, cfg.AdminRateWindow)
	}
}

func assertLoadedAdminRoleConfig(t *testing.T, cfg *Config) {
	t.Helper()

	if got := cfg.AdminUserRoles["admin-1"]; got != "viewer" {
		t.Fatalf("AdminUserRoles[admin-1] = %q, want %q", got, "viewer")
	}

	if got := cfg.AdminUserRoles["admin-2"]; got != "operator" {
		t.Fatalf("AdminUserRoles[admin-2] = %q, want %q", got, "operator")
	}
}

func assertLoadedAdminAuditConfig(t *testing.T, cfg *Config) {
	t.Helper()

	if cfg.AdminAuditMaxEntries != 250 || cfg.AdminAuditRetention != 168*time.Hour {
		t.Fatalf("admin audit config = (%d,%v)", cfg.AdminAuditMaxEntries, cfg.AdminAuditRetention)
	}
}

func assertLoadedRuntimeConfig(t *testing.T, cfg *Config) {
	t.Helper()

	for _, check := range []func(*testing.T, *Config){
		assertLoadedIrisConfig,
		assertLoadedDrawConfig,
		assertLoadedCLIProxyConfig,
		assertLoadedSessionAndDatabaseConfig,
	} {
		check(t, cfg)
	}
}

func assertLoadedIrisConfig(t *testing.T, cfg *Config) {
	t.Helper()

	if cfg.IrisWebhookToken != "test-webhook-token" {
		t.Fatalf("IrisWebhookToken = %q, want %q", cfg.IrisWebhookToken, "test-webhook-token")
	}

	if cfg.IrisBotToken != "test-bot-token" {
		t.Fatalf("IrisBotToken = %q, want %q", cfg.IrisBotToken, "test-bot-token")
	}

	if cfg.IrisBaseURL != "http://iris.example" {
		t.Fatalf("IrisBaseURL = %q, want %q", cfg.IrisBaseURL, "http://iris.example")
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

	if cfg.DrawWorkers != 3 || cfg.DrawQueueSize != 17 {
		t.Fatalf("draw queue = (%d,%d), want (3,17)", cfg.DrawWorkers, cfg.DrawQueueSize)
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

	if cfg.GeminiVisionTimeout != 35*time.Second {
		t.Fatalf("GeminiVisionTimeout = %v, want %v", cfg.GeminiVisionTimeout, 35*time.Second)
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
		"gpt-5.5",
		"gpt-5.4",
		"gpt-5.4-mini",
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

	if cfg.GCPIndexLocation != "global" {
		t.Fatalf("GCPIndexLocation = %q, want %q", cfg.GCPIndexLocation, "global")
	}

	if cfg.WebhookMaxBodyBytes != 131072 {
		t.Fatalf("WebhookMaxBodyBytes = %d, want %d", cfg.WebhookMaxBodyBytes, int64(131072))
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
		ServerPort:               30001,
		LogLevel:                 slog.LevelInfo,
		LogFormat:                "json",
		LogDir:                   "logs",
		LogFile:                  "bot.log",
		OTelServiceName:          "chat-bot-go-kakao",
		OTelTraceSampleRatio:     0.1,
		MetricsEnabled:           true,
		ReadyCacheTTL:            time.Second,
		AdminEnabled:             true,
		AdminToken:               "secret",
		AdminUserIDs:             []string{"admin-1"},
		AdminUserRoles:           map[string]string{"admin-1": "viewer"},
		AdminRoomIDs:             []string{"room-admin-1"},
		AdminRateLimit:           10,
		AdminRateWindow:          time.Minute,
		AdminAuditMaxEntries:     100,
		AdminAuditRetention:      24 * time.Hour,
		ValkeyURL:                "redis://127.0.0.1:6379/0",
		MessagesPath:             "messages.yml",
		PromptsPath:              "prompts.yml",
		PromptsStructuredOutputs: true,
		ResponseSchemaDir:        testResponseSchemaDir(),
		UILabelsPath:             testUILabelsPath(),
		ResponseRendererPath:     testResponseRendererPath(),
		UserTemplatesDir:         testUserTemplatesDir(),
		GuardEnabled:             true,
		GuardRulepacksDir:        "rulepacks",
		LongTermMemoryEnabled:    true,
		Session: SessionConfig{
			TTL:                24 * time.Hour,
			MaxTurns:           12,
			MaxCount:           50,
			MaxPinned:          10,
			MaxListSize:        20,
			IndexPruneInterval: time.Hour,
			TemperatureMax:     1.5,
		},
		DatabaseBootstrapEnabled: true,
		WebhookWorkerCount:       16,
		WebhookQueueSize:         1000,
		WebhookEnqueueTimeout:    50 * time.Millisecond,
		WebhookHandlerTimeout:    120 * time.Second,
		WebhookDedupTTL:          60 * time.Second,
		WebhookDedupTimeout:      200 * time.Millisecond,
		WebhookMaxBodyBytes:      64 << 10,
		HTTPReadHeaderTimeout:    5 * time.Second,
		HTTPReadTimeout:          30 * time.Second,
		HTTPWriteTimeout:         130 * time.Second,
		HTTPIdleTimeout:          120 * time.Second,
		HTTPShutdownTimeout:      10 * time.Second,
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
	cfg.IrisBaseURL = "http://iris.example"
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
	cfg.DatabaseURL = "postgres://localhost/chatbot"
	cfg.DatabaseMaxOpenConns = 20
	cfg.DatabaseMaxIdleConns = 10
	cfg.DatabaseConnMaxLifetime = time.Hour
	cfg.DatabaseConnMaxIdleTime = 15 * time.Minute
}

func applyValidMemoryConfig(cfg *Config) {
	cfg.GeminiAPIKey = "gemini-key"
	cfg.GCPProject = "test-project"
	cfg.GCPLocation = "us-central1"
	cfg.GCPIndexLocation = "global"
	cfg.GeminiIndexModel = "gemini-3.1-flash-lite-preview"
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

func TestLoad(t *testing.T) {
	setLoadTestEnv(t)

	cfg, err := Load()
	if err != nil {
		t.Fatalf("Load() error = %v", err)
	}

	assertConfigLoad(t, cfg)
}

func TestLoadDefaultsImageBackends(t *testing.T) {
	setLoadTestEnv(t)
	t.Setenv("IMAGE_BACKENDS", "")

	cfg, err := Load()
	if err != nil {
		t.Fatalf("Load() error = %v", err)
	}

	want := []string{
		ImageBackendCLIProxy,
		ImageBackendGeminiAPI,
		ImageBackendGeminiVertex,
	}
	if !slices.Equal(cfg.ImageBackends, want) {
		t.Fatalf("ImageBackends = %v, want %v", cfg.ImageBackends, want)
	}
}

func TestLoadCustomImageBackendsPreservesOrder(t *testing.T) {
	setLoadTestEnv(t)
	t.Setenv("IMAGE_BACKENDS", "ima2,cliproxy,gemini_vertex")
	t.Setenv("IMA2_SERVER_URL", "http://ima2.example")
	t.Setenv("IMA2_IMAGE_SIZE", "1024x1536")

	cfg, err := Load()
	if err != nil {
		t.Fatalf("Load() error = %v", err)
	}

	want := []string{
		ImageBackendIMA2,
		ImageBackendCLIProxy,
		ImageBackendGeminiVertex,
	}
	if !slices.Equal(cfg.ImageBackends, want) {
		t.Fatalf("ImageBackends = %v, want %v", cfg.ImageBackends, want)
	}

	if cfg.IMA2ImageSize != "1024x1536" {
		t.Fatalf("IMA2ImageSize = %q, want 1024x1536", cfg.IMA2ImageSize)
	}
}

func TestLoadDefaultsIMA2ImageSizeToPortrait(t *testing.T) {
	setLoadTestEnv(t)
	t.Setenv("IMA2_IMAGE_SIZE", "")

	cfg, err := Load()
	if err != nil {
		t.Fatalf("Load() error = %v", err)
	}

	if cfg.IMA2ImageSize != DefaultIMA2ImageSize {
		t.Fatalf("IMA2ImageSize = %q, want %q", cfg.IMA2ImageSize, DefaultIMA2ImageSize)
	}
}

func TestLoadDefaultsSessionAllowedModels(t *testing.T) {
	t.Setenv("SESSION_ALLOWED_MODELS", "")
	t.Setenv("SESSION_ALLOWED_MODELS_FILE", "")

	cfg := &Config{}
	applyBotSessionAndMessageEnvConfig(cfg)

	want := []string{
		"gpt-5.5",
		"gpt-5.4",
		"gpt-5.4-mini",
		"gemini-3.1-pro-preview",
	}
	if !slices.Equal(cfg.Session.AllowedModels, want) {
		t.Fatalf("Session.AllowedModels = %v, want %v", cfg.Session.AllowedModels, want)
	}
}

func TestLoadDefaultsSessionAllowedModelsIncludesKimiDefaultModel(t *testing.T) {
	t.Setenv("SESSION_ALLOWED_MODELS", "")
	t.Setenv("SESSION_ALLOWED_MODELS_FILE", "")

	cfg := &Config{CLIProxyModel: " kimi-k2.6 "}
	applyBotSessionAndMessageEnvConfig(cfg)

	want := []string{
		"gpt-5.5",
		"gpt-5.4",
		"gpt-5.4-mini",
		"gemini-3.1-pro-preview",
		"kimi-k2.6",
	}
	if !slices.Equal(cfg.Session.AllowedModels, want) {
		t.Fatalf("Session.AllowedModels = %v, want %v", cfg.Session.AllowedModels, want)
	}
}

func TestValidateRejectsAmbiguousSessionModelAliases(t *testing.T) {
	t.Parallel()

	cfg := newValidConfig()

	cfg.Session.AllowedModels = []string{
		"gpt-5.4-mini",
		"gpt 5.4 mini",
	}

	assertErrorContainsAll(t, cfg.ValidateBot(),
		`SESSION_ALLOWED_MODELS has ambiguous user-facing model alias "gpt-5-4-mini"`,
	)
}

func TestValidateRejectsAmbiguousGPT55ConvenienceAliases(t *testing.T) {
	t.Parallel()

	cfg := newValidConfig()

	cfg.Session.AllowedModels = []string{
		"gpt-5.5",
		"gpt55",
	}

	assertErrorContainsAll(t, cfg.ValidateBot(),
		`SESSION_ALLOWED_MODELS has ambiguous user-facing model alias "gpt-5-5"`,
	)
}

func TestValidateRejectsAmbiguousKimiSessionModelAliases(t *testing.T) {
	t.Parallel()

	cfg := newValidConfig()

	cfg.Session.AllowedModels = []string{
		"kimi-k2.6",
		"kimi-2.6",
	}

	assertErrorContainsAll(t, cfg.ValidateBot(),
		`SESSION_ALLOWED_MODELS has ambiguous user-facing model alias "kimi-2-6"`,
	)
}

func TestValidateRejectsAmbiguousKimiConvenienceAliases(t *testing.T) {
	t.Parallel()

	cfg := newValidConfig()

	cfg.Session.AllowedModels = []string{
		"kimi-k2.6",
		"kimi26",
	}

	assertErrorContainsAll(t, cfg.ValidateBot(),
		`SESSION_ALLOWED_MODELS has ambiguous user-facing model alias "kimi-2-6"`,
	)
}

func TestEnvExampleOmitsRemovedSessionCompressVars(t *testing.T) {
	t.Parallel()

	keys := loadExampleEnvKeys(t)

	for _, key := range []string{
		"SESSION_COMPRESS_THRESHOLD",
		"SESSION_COMPRESS_RECENT_TURNS",
		"SESSION_COMPRESS_TIMEOUT",
	} {
		if _, ok := keys[key]; ok {
			t.Fatalf(".env.example contains removed key %q", key)
		}
	}
}

func TestEnvExampleIncludesRequiredMemoryServiceFields(t *testing.T) {
	t.Parallel()

	keys := loadExampleEnvKeys(t)

	for _, key := range []string{
		"MEMORY_SERVICE_TOKEN",
		"GCP_PROJECT",
		"MEMORY_INDEX_MODEL",
		"MEMORY_EMBED_MODEL",
		"DATABASE_URL",
	} {
		if _, ok := keys[key]; !ok {
			t.Fatalf(".env.example missing required memory-service key %q", key)
		}
	}
}

func TestEnvExampleIncludesStructuredOutputFields(t *testing.T) {
	t.Parallel()

	keys := loadExampleEnvKeys(t)

	for _, key := range []string{
		"PROMPTS_STRUCTURED_OUTPUTS",
		"RESPONSE_SCHEMA_DIR",
		"UI_LABELS_PATH",
		"RESPONSE_RENDERER_PATH",
		"USER_TEMPLATES_DIR",
	} {
		if _, ok := keys[key]; !ok {
			t.Fatalf(".env.example missing structured-output key %q", key)
		}
	}
}

func TestValidate(t *testing.T) {
	t.Parallel()

	valid := newValidConfig()
	if err := valid.Validate(); err != nil {
		t.Fatalf("Validate() error = %v", err)
	}

	invalid := invalidConfigForValidation(valid)

	assertErrorContainsAll(t, invalid.Validate(),
		"LOG_FORMAT must be json or text",
		"LOG_DIR must not be empty",
		"LOG_FILE must not be empty",
		"RESPONSE_SCHEMA_DIR is required",
		"UI_LABELS_PATH is required",
		"RESPONSE_RENDERER_PATH is required",
		"MEMORY_EMBED_MODEL must start with gemini-embedding-2",
		"MEMORY_CONTEXT_LIMIT must be <= MEMORY_TOP_K",
		"MEMORY_MIN_SCORE must be between -1 and 1",
		"OTEL_TRACE_SAMPLE_RATIO must be between 0 and 1",
		"READY_CACHE_TTL must be >= 0",
		"ADMIN_TOKEN is required when ADMIN_ENABLED is true",
		"ADMIN_USER_IDS is required when ADMIN_ENABLED is true",
		"ADMIN_USER_ROLES[admin-2] must be one of viewer, operator, admin",
		"ADMIN_RATE_LIMIT must be >= 1",
		"ADMIN_RATE_WINDOW must be > 0",
		"ADMIN_AUDIT_MAX_ENTRIES must be >= 1",
		"ADMIN_AUDIT_RETENTION must be > 0",
		"IRIS_MAX_IDLE_CONNS_PER_HOST must be <= IRIS_MAX_IDLE_CONNS",
		"CLIPROXY_BREAKER_HALF_OPEN_MAX_REQUESTS must be >= 1 when breaker is enabled",
		"MEMORY_SCORE_FRESHNESS_WEIGHT must be >= 0",
		"MEMORY_FRESHNESS_HALF_LIFE must be > 0",
		"MEMORY_SEARCH_CANDIDATE_MULTIPLIER must be >= 1",
		"MEMORY_HNSW_EF_SEARCH must be >= 1",
		"MEMORY_HNSW_ITERATIVE_SCAN must be empty, off, strict_order, or relaxed_order",
		"MEMORY_INDEX_WORKERS must be >= 1",
		"MEMORY_INDEX_QUEUE_SIZE must be >= 0",
		"MEMORY_INDEX_RATE_BURST must be >= 1",
		"WEBHOOK_MAX_BODY_BYTES must be >= 1",
		"LAW_KEYWORD_EXTRACTION_TIMEOUT must be > 0",
		"CLIPROXY_IDLE_CONN_TIMEOUT must be > 0",
		"MEMORY_SERVICE_DIAL_TIMEOUT must be > 0",
		"MEMORY_SERVICE_RESPONSE_HEADER_TIMEOUT must be > 0",
		"MEMORY_SERVICE_IDLE_CONN_TIMEOUT must be > 0",
		"MEMORY_SERVICE_MAX_IDLE_CONNS must be >= 1",
		"MEMORY_SERVICE_MAX_IDLE_CONNS_PER_HOST must be <= MEMORY_SERVICE_MAX_IDLE_CONNS",
	)
}

func TestValidateAcceptsHNSWIterativeScanOff(t *testing.T) {
	t.Parallel()

	cfg := newValidConfig()

	cfg.MemoryHNSWIterativeScan = "off"

	if err := cfg.Validate(); err != nil {
		t.Fatalf("Validate() error = %v; want nil for HNSW iterative_scan=off", err)
	}
}

func TestValidateAllowsMissingStructuredOutputAssetsWhenFeatureFlagDisabled(t *testing.T) {
	t.Parallel()

	cfg := newValidConfig()

	cfg.PromptsStructuredOutputs = false
	cfg.ResponseSchemaDir = ""
	cfg.UILabelsPath = ""
	cfg.ResponseRendererPath = ""
	cfg.UserTemplatesDir = ""

	if err := cfg.Validate(); err != nil {
		t.Fatalf("Validate() error = %v", err)
	}
}

func TestValidateRejectsMissingStructuredOutputAssetPaths(t *testing.T) {
	t.Parallel()

	cfg := newValidConfig()

	cfg.ResponseSchemaDir = filepath.Join(t.TempDir(), "missing-schemas")
	cfg.UILabelsPath = filepath.Join(t.TempDir(), "missing-ui-labels.yml")
	cfg.ResponseRendererPath = filepath.Join(t.TempDir(), "missing-response-renderer.yml")

	assertErrorContainsAll(t, cfg.Validate(),
		"RESPONSE_SCHEMA_DIR must point to an existing directory",
		"UI_LABELS_PATH must point to an existing file",
		"RESPONSE_RENDERER_PATH must point to an existing file",
	)
}

func TestValidateRejectsStructuredOutputSchemaDirWithoutParseableRequiredSchemas(t *testing.T) {
	t.Parallel()

	cfg := newValidConfig()

	cfg.ResponseSchemaDir = writeStructuredOutputSchemaFixtureDir(t, map[string]string{
		"bot": `{"type":`,
		"sim": `{"type":"object"}`,
	})

	assertErrorContainsAll(t, cfg.ValidateBot(),
		"RESPONSE_SCHEMA_DIR must load bot schema",
		"RESPONSE_SCHEMA_DIR must load law schema",
	)
}

func TestValidateRejectsStructuredOutputUILabelCatalogThatCannotLoad(t *testing.T) {
	t.Parallel()

	cfg := newValidConfig()

	cfg.UILabelsPath = writeStructuredOutputFixtureFile(t, "ui_labels.yml", "ko: [")

	assertErrorContainsAll(t, cfg.ValidateBot(),
		"UI_LABELS_PATH must load label catalog",
	)
}

func TestValidateRejectsStructuredOutputRendererConfigThatCannotLoad(t *testing.T) {
	t.Parallel()

	cfg := newValidConfig()

	cfg.ResponseRendererPath = writeStructuredOutputFixtureFile(t, "response_renderer.yml", "search_status: [")

	assertErrorContainsAll(t, cfg.ValidateBot(),
		"RESPONSE_RENDERER_PATH must load renderer config",
	)
}

func TestValidateRejectsWhitespaceOnlyStructuredOutputAssetPaths(t *testing.T) {
	t.Parallel()

	cfg := newValidSplitBotConfig()

	cfg.PromptsStructuredOutputs = true
	cfg.ResponseSchemaDir = "   "
	cfg.UILabelsPath = "   "
	cfg.ResponseRendererPath = "   "

	assertErrorContainsAll(t, cfg.ValidateBot(),
		"RESPONSE_SCHEMA_DIR is required",
		"UI_LABELS_PATH is required",
		"RESPONSE_RENDERER_PATH is required",
	)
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

func TestValidateMethodsWrapValidationProblems(t *testing.T) {
	t.Parallel()

	cfg := &Config{}

	if err := cfg.Validate(); err == nil || !strings.Contains(err.Error(), "validate config:") {
		t.Fatalf("Validate() error = %v, want wrapped validation context", err)
	}

	if err := cfg.ValidateBot(); err == nil || !strings.Contains(err.Error(), "validate bot config:") {
		t.Fatalf("ValidateBot() error = %v, want wrapped validation context", err)
	}

	if err := cfg.ValidateMemory(); err == nil || !strings.Contains(err.Error(), "validate memory config:") {
		t.Fatalf("ValidateMemory() error = %v, want wrapped validation context", err)
	}
}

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

	if cfg.GeminiVisionTimeout != 45*time.Second {
		t.Fatalf("GeminiVisionTimeout = %v, want %v", cfg.GeminiVisionTimeout, 45*time.Second)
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

func TestLoadFunctionsWrapErrors(t *testing.T) {
	testCases := []struct {
		name  string
		level string
		load  func() (*Config, error)
		wants []string
	}{
		{
			name:  "Load wraps log level parsing",
			level: "verbose",
			load:  Load,
			wants: []string{"load default bot config", "parse LOG_LEVEL"},
		},
		{
			name:  "LoadBot wraps validation",
			level: "info",
			load:  LoadBot,
			wants: []string{"validate loaded bot config", "CLIPROXY_API_KEY is required"},
		},
		{
			name:  "LoadMemory wraps validation",
			level: "info",
			load:  LoadMemory,
			wants: []string{"validate loaded memory config", "DATABASE_URL is required"},
		},
	}

	for _, tc := range testCases {
		t.Run(tc.name, func(t *testing.T) {
			t.Chdir(t.TempDir())
			t.Setenv("LOG_LEVEL", tc.level)
			t.Setenv("LONG_TERM_MEMORY_ENABLED", "true")

			_, err := tc.load()
			assertErrorContainsAll(t, err, tc.wants...)
		})
	}
}

func TestLoadMemoryMigrateSkipsFullRuntimeValidation(t *testing.T) {
	t.Chdir(t.TempDir())
	t.Setenv("LOG_LEVEL", "info")
	t.Setenv("DATABASE_URL", "postgres://localhost/chatbot")
	t.Setenv("MEMORY_EMBED_DIM", "1536")

	cfg, err := LoadMemoryMigrate()
	if err != nil {
		t.Fatalf("LoadMemoryMigrate() error = %v", err)
	}

	if cfg.DatabaseURL != "postgres://localhost/chatbot" {
		t.Fatalf("DatabaseURL = %q, want %q", cfg.DatabaseURL, "postgres://localhost/chatbot")
	}
}

func TestValidateBotAllowsSplitRuntimeWithoutDatabaseOrGeminiWhenImageQuotaDisabled(t *testing.T) {
	t.Parallel()

	cfg := newValidSplitBotConfig()
	if err := cfg.ValidateBot(); err != nil {
		t.Fatalf("ValidateBot() error = %v", err)
	}
}

func TestValidateBotRequiresDatabaseWhenImageQuotaEnabled(t *testing.T) {
	t.Parallel()

	cfg := newValidSplitBotConfig()

	cfg.ImageQuotaDaily = 5

	assertErrorContainsAll(t, cfg.ValidateBot(),
		"DATABASE_URL is required when IMAGE_QUOTA_DAILY > 0",
	)
}

func TestValidateBotAllowsEmptyIrisBaseURL(t *testing.T) {
	t.Parallel()

	cfg := newValidSplitBotConfig()

	cfg.IrisBaseURL = ""

	if err := cfg.ValidateBot(); err != nil {
		t.Fatalf("ValidateBot() error = %v", err)
	}
}

func TestValidateBotRejectsInvalidIrisBaseURL(t *testing.T) {
	t.Parallel()

	cfg := newValidSplitBotConfig()

	cfg.IrisBaseURL = "://bad"

	assertErrorContainsAll(t, cfg.ValidateBot(),
		"IRIS_BASE_URL must be a valid URL when set",
	)
}

func TestValidateBotRejectsInvalidStreamNotifyOrder(t *testing.T) {
	t.Parallel()

	cfg := newValidSplitBotConfig()

	cfg.StreamNotifySecondDelay = 5 * time.Second
	cfg.StreamNotifyFirstDelay = 10 * time.Second

	assertErrorContainsAll(t, cfg.ValidateBot(),
		"STREAM_NOTIFY_SECOND_DELAY must be greater than STREAM_NOTIFY_FIRST_DELAY",
	)
}

func TestValidateBotRejectsInvalidCLIProxyProvider(t *testing.T) {
	t.Parallel()

	cfg := newValidSplitBotConfig()

	cfg.CLIProxyProvider = "unsupported"

	assertErrorContainsAll(t, cfg.ValidateBot(),
		"CLIPROXY_PROVIDER must be empty, auto, openai_responses, google_chat_completions, or moonshot_chat_completions",
	)
}

func TestValidateBotRejectsUnknownImageBackend(t *testing.T) {
	t.Parallel()

	cfg := newValidSplitBotConfig()

	cfg.ImageBackends = []string{ImageBackendCLIProxy, "unknown_backend"}

	assertErrorContainsAll(t, cfg.ValidateBot(),
		`IMAGE_BACKENDS contains unknown backend "unknown_backend"`,
	)
}

func TestValidateBotRequiresIMA2ServerURLWhenIMA2BackendConfigured(t *testing.T) {
	t.Parallel()

	cfg := newValidSplitBotConfig()

	cfg.ImageBackends = []string{ImageBackendIMA2, ImageBackendCLIProxy}
	cfg.IMA2ServerURL = ""

	assertErrorContainsAll(t, cfg.ValidateBot(),
		"IMA2_SERVER_URL is required when IMAGE_BACKENDS includes ima2",
	)
}

func TestValidateBotRejectsInvalidIMA2ServerURLWhenIMA2BackendConfigured(t *testing.T) {
	t.Parallel()

	cfg := newValidSplitBotConfig()

	cfg.ImageBackends = []string{ImageBackendIMA2, ImageBackendCLIProxy}
	cfg.IMA2ServerURL = "host.docker.internal:33331"

	assertErrorContainsAll(t, cfg.ValidateBot(),
		"IMA2_SERVER_URL must be an absolute http(s) URL when IMAGE_BACKENDS includes ima2",
	)
}

func TestValidateBotRejectsInvalidIMA2ImageSizeWhenIMA2BackendConfigured(t *testing.T) {
	t.Parallel()

	cfg := newValidSplitBotConfig()

	cfg.ImageBackends = []string{ImageBackendIMA2, ImageBackendCLIProxy}
	cfg.IMA2ServerURL = "http://ima2.example"
	cfg.IMA2ImageSize = "1025x1536"

	assertErrorContainsAll(t, cfg.ValidateBot(),
		"IMA2_IMAGE_SIZE must be auto or WxH with 16px-aligned sides, max side <= 3840, ratio <= 3:1, and 655360-8294400 total pixels when IMAGE_BACKENDS includes ima2",
	)
}

func TestValidateBotAllowsIMA2ImageSizeAutoWhenIMA2BackendConfigured(t *testing.T) {
	t.Parallel()

	cfg := newValidSplitBotConfig()

	cfg.ImageBackends = []string{ImageBackendIMA2, ImageBackendCLIProxy}
	cfg.IMA2ServerURL = "http://ima2.example"
	cfg.IMA2ImageSize = "auto"

	if err := cfg.ValidateBot(); err != nil {
		t.Fatalf("ValidateBot() error = %v", err)
	}
}

func TestValidateBotDoesNotRequireIMA2ServerURLWhenIMA2BackendAbsent(t *testing.T) {
	t.Parallel()

	cfg := newValidSplitBotConfig()

	cfg.ImageBackends = []string{ImageBackendCLIProxy, ImageBackendGeminiAPI}
	cfg.IMA2ServerURL = ""

	if err := cfg.ValidateBot(); err != nil {
		t.Fatalf("ValidateBot() error = %v", err)
	}
}

func TestValidateBotAllowsCaptureProducerWithoutDLQConsumerSettings(t *testing.T) {
	t.Parallel()

	cfg := newValidSplitBotConfig()

	clearCaptureConsumerSettings(cfg)

	if err := cfg.ValidateBot(); err != nil {
		t.Fatalf("ValidateBot() error = %v", err)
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

func TestValidateBotRequiresCaptureProducerSettings(t *testing.T) {
	t.Parallel()

	cfg := newValidSplitBotConfig()

	invalidateCaptureProducerSettings(cfg)

	assertErrorContainsAll(t, cfg.ValidateBot(),
		"MEMORY_INDEX_TIMEOUT must be > 0",
		"MEMORY_INDEX_WORKERS must be >= 1",
		"MEMORY_INDEX_QUEUE_SIZE must be >= 0",
		"MEMORY_INDEX_RATE_LIMIT must be >= 0",
		"MEMORY_INDEX_RATE_BURST must be >= 1",
	)
}

func TestValidateBotRequiresDrawQueueSettings(t *testing.T) {
	t.Parallel()

	cfg := newValidSplitBotConfig()

	cfg.DrawWorkers = 0
	cfg.DrawQueueSize = 0

	assertErrorContainsAll(t, cfg.ValidateBot(),
		"DRAW_WORKERS must be >= 1",
		"DRAW_QUEUE_SIZE must be >= 1",
	)
}

func TestValidateBotRequiresMemoryServiceTransportSettings(t *testing.T) {
	t.Parallel()

	cfg := newValidSplitBotConfig()

	cfg.MemoryServiceDialTimeout = 0
	cfg.MemoryServiceResponseHeaderTimeout = 0
	cfg.MemoryServiceIdleConnTimeout = 0
	cfg.MemoryServiceMaxIdleConns = 0
	cfg.MemoryServiceMaxIdleConnsPerHost = 2

	assertErrorContainsAll(t, cfg.ValidateBot(),
		"MEMORY_SERVICE_DIAL_TIMEOUT must be > 0",
		"MEMORY_SERVICE_RESPONSE_HEADER_TIMEOUT must be > 0",
		"MEMORY_SERVICE_IDLE_CONN_TIMEOUT must be > 0",
		"MEMORY_SERVICE_MAX_IDLE_CONNS must be >= 1",
		"MEMORY_SERVICE_MAX_IDLE_CONNS_PER_HOST must be <= MEMORY_SERVICE_MAX_IDLE_CONNS",
	)
}

func TestValidateMemoryAllowsSplitRuntimeWithoutIrisOrCLIProxy(t *testing.T) {
	t.Parallel()

	cfg := newValidSplitMemoryConfig()
	if err := cfg.ValidateMemory(); err != nil {
		t.Fatalf("ValidateMemory() error = %v", err)
	}
}

func TestValidateMemoryIgnoresStructuredOutputAssetsWhenFeatureEnabled(t *testing.T) {
	t.Parallel()

	cfg := newValidSplitMemoryConfig()

	cfg.PromptsStructuredOutputs = true
	cfg.ResponseSchemaDir = ""
	cfg.UILabelsPath = ""
	cfg.ResponseRendererPath = ""
	cfg.UserTemplatesDir = ""

	if err := cfg.ValidateMemory(); err != nil {
		t.Fatalf("ValidateMemory() error = %v", err)
	}
}

func TestValidateMemoryRequiresMemoryServiceToken(t *testing.T) {
	t.Parallel()

	cfg := newValidSplitMemoryConfig()

	cfg.MemoryServiceToken = ""

	assertErrorContainsAll(t, cfg.ValidateMemory(),
		"MEMORY_SERVICE_TOKEN is required",
	)
}

func TestValidateMemoryRequiresCaptureConsumerSettings(t *testing.T) {
	t.Parallel()

	cfg := newValidSplitMemoryConfig()

	clearCaptureConsumerSettings(cfg)

	assertErrorContainsAll(t, cfg.ValidateMemory(),
		"MEMORY_CAPTURE_DLQ_STREAM_KEY is required",
		"MEMORY_CAPTURE_CONSUMER_GROUP is required",
		"MEMORY_CAPTURE_CONSUMER_COUNT must be >= 1",
		"MEMORY_CAPTURE_MAX_RETRIES must be >= 1",
		"MEMORY_CAPTURE_CLAIM_IDLE must be > 0",
	)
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

func newBotRuntimeBoundaryTestCase() runtimeBoundaryTestCase {
	return newRuntimeBoundaryTestCase(
		"bot keeps memory runtime fields untouched",
		&Config{DatabaseURL: "keep-db", GeminiAPIKey: "keep-gemini", GCPProject: "keep-project", GCPLocation: "keep-location"},
		applyBotRuntimeEnvConfig,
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
		&Config{CLIProxyAPIKey: "keep-proxy", MessagesPath: "keep-messages"},
		applyMemoryRuntimeEnvConfig,
		map[string]string{
			"GEMINI_APIKEY":         "gemini-key",
			"GCP_PROJECT":           "test-project",
			"GCP_LOCATION":          "us-central1",
			"DATABASE_URL":          "postgres://localhost/chatbot",
			"MEMORY_INDEX_LOCATION": "global",
			"MEMORY_INDEX_MODEL":    "gemini-3.1-flash-lite-preview",
		},
		runtimeFieldExpectations("memory-mutated"),
		runtimeFieldExpectations("memory-untouched"),
	)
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
			stringFieldSpec{label: "GCPLocation", want: "us-central1"},
			stringFieldSpec{label: "GCPIndexLocation", want: "global"},
			stringFieldSpec{label: "DatabaseURL", want: "postgres://localhost/chatbot"},
			stringFieldSpec{label: "GeminiIndexModel", want: "gemini-3.1-flash-lite-preview"},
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

func TestEnvStringHelpers(t *testing.T) {
	t.Setenv("STRING_KEY", "  value  ")

	if got := env("STRING_KEY", "fallback"); got != "value" {
		t.Fatalf("env() = %q, want %q", got, "value")
	}

	if got := env("MISSING_KEY", "fallback"); got != "fallback" {
		t.Fatalf("env() missing = %q, want %q", got, "fallback")
	}

	if got := envOrFile("MISSING_SECRET", "fallback"); got != "fallback" {
		t.Fatalf("envOrFile() missing = %q, want %q", got, "fallback")
	}
}

func TestEnvBoolAndNumberHelpers(t *testing.T) {
	t.Setenv("BOOL_TRUE", "on")
	t.Setenv("BOOL_INVALID", "maybe")
	t.Setenv("INT_KEY", "42")
	t.Setenv("INT_INVALID", "x")
	t.Setenv("FLOAT_KEY", "1.25")
	t.Setenv("FLOAT_INVALID", "x")

	if got := envBool("BOOL_TRUE", false); !got {
		t.Fatal("envBool() = false, want true")
	}

	if got := envBool("BOOL_INVALID", true); !got {
		t.Fatal("envBool() invalid = false, want fallback true")
	}

	if got := envInt("INT_KEY", 1); got != 42 {
		t.Fatalf("envInt() = %d, want %d", got, 42)
	}

	if got := envInt("INT_INVALID", 7); got != 7 {
		t.Fatalf("envInt() invalid = %d, want fallback %d", got, 7)
	}

	if got := envFloat("FLOAT_KEY", 0.1); got != 1.25 {
		t.Fatalf("envFloat() = %v, want %v", got, 1.25)
	}

	if got := envFloat("FLOAT_INVALID", 0.1); got != 0.1 {
		t.Fatalf("envFloat() invalid = %v, want fallback %v", got, 0.1)
	}
}

func TestEnvDurationAndMapHelpers(t *testing.T) {
	t.Setenv("DURATION_KEY", "15s")
	t.Setenv("DURATION_INVALID", "later")
	t.Setenv("MAP_KEY", "user-a=viewer,user-b:operator")

	if got := envDuration("DURATION_KEY", time.Second); got != 15*time.Second {
		t.Fatalf("envDuration() = %v, want %v", got, 15*time.Second)
	}

	if got := envDuration("DURATION_INVALID", time.Second); got != time.Second {
		t.Fatalf("envDuration() invalid = %v, want fallback %v", got, time.Second)
	}

	if got := envMap("MAP_KEY"); len(got) != 2 || got["user-a"] != "viewer" || got["user-b"] != "operator" {
		t.Fatalf("envMap() = %#v", got)
	}
}

func TestParseLogLevel(t *testing.T) {
	level, err := parseLogLevel("warning")
	if err != nil {
		t.Fatalf("parseLogLevel() error = %v", err)
	}

	if level != slog.LevelWarn {
		t.Fatalf("parseLogLevel() = %v, want %v", level, slog.LevelWarn)
	}

	if _, err := parseLogLevel("loud"); err == nil {
		t.Fatal("parseLogLevel() error = nil, want error")
	}
}

func TestEnvOrFile(t *testing.T) {
	dir := t.TempDir()

	secretPath := filepath.Join(dir, "secret.txt")
	if err := os.WriteFile(secretPath, []byte("  secret-from-file  \n"), 0o600); err != nil {
		t.Fatalf("WriteFile(secret) error = %v", err)
	}

	t.Setenv("SECRET_FILE", secretPath)

	if got := envOrFile("SECRET", "fallback"); got != "secret-from-file" {
		t.Fatalf("envOrFile(file) = %q, want %q", got, "secret-from-file")
	}

	t.Setenv("SECRET", "inline-secret")

	if got := envOrFile("SECRET", "fallback"); got != "inline-secret" {
		t.Fatalf("envOrFile(env wins) = %q, want %q", got, "inline-secret")
	}

	t.Setenv("BROKEN_FILE", filepath.Join(dir, "missing.txt"))

	if got := envOrFile("BROKEN", "fallback"); got != "fallback" {
		t.Fatalf("envOrFile(broken file) = %q, want %q", got, "fallback")
	}
}

func TestLoadDotEnvFile(t *testing.T) {
	t.Setenv("EXISTING_KEY", "keep")

	dir := t.TempDir()

	path := filepath.Join(dir, ".env")
	if err := os.WriteFile(path, []byte(strings.Join([]string{
		"",
		"# comment",
		"FROM_DOT_ENV=value",
		"QUOTED_DOUBLE=\"quoted\"",
		"QUOTED_SINGLE='single-quoted'",
		"export EXPORTED_KEY=exported",
		"EXISTING_KEY=override-attempt",
		"INVALID_LINE",
	}, "\n")), 0o600); err != nil {
		t.Fatalf("WriteFile(.env) error = %v", err)
	}

	if err := loadDotEnvFile(path); err != nil {
		t.Fatalf("loadDotEnvFile() error = %v", err)
	}

	if got := os.Getenv("FROM_DOT_ENV"); got != "value" {
		t.Fatalf("FROM_DOT_ENV = %q, want %q", got, "value")
	}

	if got := os.Getenv("QUOTED_DOUBLE"); got != "quoted" {
		t.Fatalf("QUOTED_DOUBLE = %q, want %q", got, "quoted")
	}

	if got := os.Getenv("QUOTED_SINGLE"); got != "single-quoted" {
		t.Fatalf("QUOTED_SINGLE = %q, want %q", got, "single-quoted")
	}

	if got := os.Getenv("EXPORTED_KEY"); got != "exported" {
		t.Fatalf("EXPORTED_KEY = %q, want %q", got, "exported")
	}

	if got := os.Getenv("EXISTING_KEY"); got != "keep" {
		t.Fatalf("EXISTING_KEY = %q, want %q", got, "keep")
	}
}
