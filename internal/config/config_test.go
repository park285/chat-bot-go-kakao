package config

import (
	"log/slog"
	"maps"
	"path/filepath"
	"testing"
	"time"
)

const (
	testModelGPT55           = "gpt-5.5"
	testModelGPT54Mini       = "gpt-5.4-mini"
	testModelKimiK26         = "kimi-k2.6"
	testPostgresURL          = "postgres://localhost/chatbot"
	testLocationGlobal       = "global"
	testLocationUSCentral1   = "us-central1"
	testModelGeminiFlashLite = "gemini-3.1-flash-lite-preview"
	testProtocolH2C          = "h2c"
	testProtocolHTTP2        = "http2"
	testBoolTrue             = "true"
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
		"OTEL_EXPORTER_OTLP_INSECURE": testBoolTrue,
		"OTEL_TRACE_SAMPLE_RATIO":     "0.25",
		"METRICS_ENABLED":             testBoolTrue,
		"METRICS_PUBLIC_ENABLED":      testBoolTrue,
		"READY_CACHE_TTL":             "1500ms",
	}
}

func loadAdminEnvValues() map[string]string {
	return map[string]string{
		"ADMIN_ENABLED":            testBoolTrue,
		"ADMIN_TOKEN":              "admin-secret",
		"ADMIN_USER_IDS":           "admin-1,admin-2",
		"ADMIN_USER_ROLES":         "admin-1:viewer,admin-2:operator",
		"ADMIN_ROOM_IDS":           "room-admin-1,room-admin-2",
		"BANNED_USER_IDS":          "banned-1,banned-2",
		"IMAGE_THREAD_GRAFT_READY": testBoolTrue,
		"ADMIN_RATE_LIMIT":         "15",
		"ADMIN_RATE_WINDOW":        "2m",
		"ADMIN_AUDIT_MAX_ENTRIES":  "250",
		"ADMIN_AUDIT_RETENTION":    "168h",
		"LONG_TERM_MEMORY_ENABLED": testBoolTrue,
	}
}

func loadRuntimeEnvValues() map[string]string {
	//nolint:gosec // 테스트용 webhook/API 토큰 fixture다.
	return map[string]string{
		"IRIS_BASE_URL":                           "https://iris.example",
		"IRIS_TRANSPORT":                          "h3",
		"CHATBOTGO_H3_CERT_FILE":                  "/run/chatbotgo/h3.crt",
		"CHATBOTGO_H3_KEY_FILE":                   "/run/chatbotgo/h3.key",
		"IRIS_REQUIRE_HTTP2":                      "yes",
		"IRIS_WEBHOOK_TOKEN":                      "test-webhook-token",
		"IRIS_BOT_TOKEN":                          "test-bot-token",
		"IRIS_MAX_IDLE_CONNS":                     "30",
		"IRIS_MAX_IDLE_CONNS_PER_HOST":            "12",
		"IRIS_IDLE_CONN_TIMEOUT":                  "75s",
		"IMAGE_QUOTA_DAILY":                       "9",
		"IMAGE_QUOTA_FAIL_OPEN":                   testBoolTrue,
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
		"IMAGE_VISION_TIMEOUT":                    "35s",
		"IMAGE_VISION_MIN_BUDGET":                 "25s",
		"CLIPROXY_DIAL_TIMEOUT":                   "4s",
		"CLIPROXY_RESPONSE_HEADER_TIMEOUT":        "6s",
		"CLIPROXY_IDLE_CONN_TIMEOUT":              "95s",
		"STREAM_NOTIFY_FIRST_DELAY":               "12s",
		"STREAM_NOTIFY_SECOND_DELAY":              "45s",
		"CLIPROXY_BREAKER_ENABLED":                testBoolTrue,
		"CLIPROXY_BREAKER_INTERVAL":               "45s",
		"CLIPROXY_BREAKER_OPEN_TIMEOUT":           "25s",
		"CLIPROXY_BREAKER_FAILURE_COUNT":          "7",
		"CLIPROXY_BREAKER_HALF_OPEN_MAX_REQUESTS": "2",
		"GEMINI_APIKEY":                           "gemini-key",
		"GCP_PROJECT":                             "test-project",
		"GCP_LOCATION":                            testLocationUSCentral1,
		"MEMORY_INDEX_LOCATION":                   testLocationGlobal,
		"MEMORY_INDEX_MODEL":                      testModelGeminiFlashLite,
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
		"DATABASE_URL":                            testPostgresURL,
	}
}

func loadPromptAssetEnvValues() map[string]string {
	return map[string]string{
		"PROMPTS_STRUCTURED_OUTPUTS": testBoolTrue,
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
		"MESSAGES_PATH":                          "messages.yml",
		"PROMPTS_PATH":                           "prompts.yml",
	}
}

func loadGuardEnvValues() map[string]string {
	return map[string]string{
		"GUARD_ENABLED":       testBoolTrue,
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

	server := newIrisRuntimeDiagnosticsServer(t, loadTestWorkerProfileDiagnosticsJSON())
	t.Setenv("IRIS_BASE_URL", server.URL)
	t.Setenv("IRIS_TRANSPORT", "http1")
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

	if cfg.CommandWorkers != 12 {
		t.Fatalf("CommandWorkers = %d, want 12", cfg.CommandWorkers)
	}

	if cfg.CommandQueueSize != 150 {
		t.Fatalf("CommandQueueSize = %d, want 150", cfg.CommandQueueSize)
	}
}
