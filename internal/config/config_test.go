package config

import (
	"log/slog"
	"maps"
	"os"
	"path/filepath"
	"strings"
	"testing"
	"time"
)

const (
	testPostgresURL                            = "postgres://localhost/chatbot"
	testCLIProxyAPIKey                         = "proxy-key"
	testAdminTokenFixture                      = "0123456789abcdef0123456789abcdef"
	testIrisWebhookFixture, testIrisBotFixture = "test-webhook-token", "test-bot-token"
	testBoolTrue                               = "true"
)

func loadTestEnvValues() map[string]string {
	values := map[string]string{}

	for _, group := range []map[string]string{
		loadCoreEnvValues(),
		loadAdminEnvValues(),
		loadRuntimeEnvValues(),
		loadPromptAssetEnvValues(),
		loadDatabaseEnvValues(),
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
		"LOG_FORMAT":                  "json",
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
		"ADMIN_ENABLED":                   testBoolTrue,
		"ADMIN_USER_IDS":                  "admin-1,admin-2",
		"ADMIN_USER_ROLES":                "admin-1:viewer,admin-2:operator",
		"ADMIN_ROOM_IDS":                  "room-admin-1,room-admin-2",
		"BANNED_USER_IDS":                 "banned-1,banned-2",
		"DESIGNATED_USER_NAMES":           "5011091868391606111=고슴도치",
		"NICKNAME_HISTORY_DISPLAY_LIMITS": "18219201472247343/5011091868391606111:5",
		"IMAGE_THREAD_GRAFT_READY":        testBoolTrue,
		"ADMIN_RATE_LIMIT":                "15",
		"ADMIN_RATE_WINDOW":               "2m",
		"ADMIN_AUDIT_MAX_ENTRIES":         "250",
		"ADMIN_AUDIT_RETENTION":           "168h",
	}
}

func loadRuntimeEnvValues() map[string]string {
	return map[string]string{
		"IRIS_BASE_URL":                           "https://iris.example",
		"IRIS_TRANSPORT":                          "h3",
		"CHATBOTGO_H3_CERT_FILE":                  "/run/chatbotgo/certs/chatbotgo-h3.crt",
		"CHATBOTGO_H3_KEY_FILE":                   "/run/chatbotgo/certs/chatbotgo-h3.key",
		"IRIS_WEBHOOK_TOKEN":                      testIrisWebhookFixture,
		"IRIS_WEBHOOK_REQUIRE_HMAC":               testBoolTrue,
		"IRIS_BOT_TOKEN":                          testIrisBotFixture,
		"IRIS_MAX_IDLE_CONNS":                     "30",
		"IRIS_MAX_IDLE_CONNS_PER_HOST":            "12",
		"IRIS_HTTP_TIMEOUT_SECONDS":               "11",
		"IRIS_HTTP_DIAL_TIMEOUT_SECONDS":          "4",
		"IRIS_HTTP_RESP_HEADER_TIMEOUT_SECONDS":   "6",
		"IRIS_IDLE_CONN_TIMEOUT":                  "75s",
		"IMAGE_QUOTA_DAILY":                       "9",
		"IMAGE_QUOTA_EXEMPT_ROOM_IDS":             "room-1,room-2",
		"IMAGE_QUOTA_EXEMPT_USER_IDS":             "user-1,user-2",
		"STACK_WORKER_PROFILE_FILE":               filepath.Join("testdata", "stack-worker-profile.json"),
		"CLIPROXY_BASE_URL":                       "http://proxy.example/v1",
		"CLIPROXY_API_KEY":                        testCLIProxyAPIKey,
		"CHAT_MODEL":                              DefaultChatModel,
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
		"VALKEY_URL":                              "redis://127.0.0.1:6379/1",
		"VALKEY_DISABLE_CACHE":                    "false",
		"SESSION_TTL":                             "2h",
		"SESSION_MAX_TURNS":                       "20",
		"SESSION_MAX_COUNT":                       "40",
		"SESSION_MAX_PINNED":                      "8",
		"SESSION_MAX_LIST_SIZE":                   "15",
		"SESSION_INDEX_PRUNE_INTERVAL":            "30m",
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

func loadDatabaseEnvValues() map[string]string {
	return map[string]string{
		"DATABASE_MAX_OPEN_CONNS":     "30",
		"DATABASE_CONN_MAX_LIFETIME":  "2h",
		"DATABASE_CONN_MAX_IDLE_TIME": "20m",
		"MESSAGES_PATH":               "messages.yml",
		"PROMPTS_PATH":                "prompts.yml",
	}
}

func loadGuardEnvValues() map[string]string {
	return map[string]string{
		"GUARD_ENABLED":       testBoolTrue,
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

	t.Setenv("ADMIN_TOKEN", "")
	t.Setenv("ADMIN_TOKEN_FILE", writeSecretFile(t, t.TempDir(), "admin-token", testAdminTokenFixture, 0o600))

	t.Setenv("CHATBOTGO_METRICS_AUTH_TOKEN", "")
	t.Setenv("CHATBOTGO_METRICS_AUTH_TOKEN_FILE",
		writeSecretFile(t, t.TempDir(), "metrics-auth-token", strings.Repeat("m", 32), 0o600))
}

func assertConfigLoad(t *testing.T, cfg *Config) {
	t.Helper()

	assertLoadedCoreConfig(t, cfg)
	assertLoadedPromptAssetConfig(t, cfg)
	assertLoadedAdminConfig(t, cfg)
	assertLoadedRuntimeConfig(t, cfg)
	assertLoadedWebhookConfig(t, cfg)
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

	if cfg.LogFormat != "json" {
		t.Fatalf("LogFormat = %q, want %q", cfg.LogFormat, "json")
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

	if !cfg.AdminEnabled || cfg.AdminToken != testAdminTokenFixture || len(cfg.AdminUserIDs) != 2 || cfg.AdminUserIDs[0] != "admin-1" || cfg.AdminUserIDs[1] != "admin-2" {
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

	if got := cfg.DesignatedUserNames["5011091868391606111"]; got != "고슴도치" {
		t.Fatalf("DesignatedUserNames[5011091868391606111] = %q, want %q", got, "고슴도치")
	}

	if got := cfg.NicknameHistoryDisplayLimits["18219201472247343/5011091868391606111"]; got != 5 || len(cfg.NicknameHistoryDisplayLimits) != 1 {
		t.Fatalf("NicknameHistoryDisplayLimits = %#v, want single target 5", cfg.NicknameHistoryDisplayLimits)
	}

	if !cfg.ImageThreadGraftReady {
		t.Fatal("ImageThreadGraftReady = false, want true")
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

	if cfg.CommandWorkers != 10 {
		t.Fatalf("CommandWorkers = %d, want 10", cfg.CommandWorkers)
	}

	if cfg.CommandQueueSize != 100 {
		t.Fatalf("CommandQueueSize = %d, want 100", cfg.CommandQueueSize)
	}
}

func assertLoadedIrisConfig(t *testing.T, cfg *Config) {
	t.Helper()

	if cfg.IrisWebhookToken != testIrisWebhookFixture {
		t.Fatalf("IrisWebhookToken = %q, want %q", cfg.IrisWebhookToken, testIrisWebhookFixture)
	}

	if !cfg.IrisWebhookRequireHMAC {
		t.Fatal("IrisWebhookRequireHMAC = false, want true")
	}

	if cfg.IrisBotToken != testIrisBotFixture {
		t.Fatalf("IrisBotToken = %q, want %q", cfg.IrisBotToken, testIrisBotFixture)
	}

	if cfg.IrisBaseURL != "https://iris.example" {
		t.Fatalf("IrisBaseURL = %q", cfg.IrisBaseURL)
	}

	if cfg.IrisMaxIdleConns != 30 || cfg.IrisMaxIdleConnsPerHost != 12 || cfg.IrisIdleConnTimeout != 75*time.Second {
		t.Fatalf("iris pool = (%d,%d,%v), want (30,12,75s)", cfg.IrisMaxIdleConns, cfg.IrisMaxIdleConnsPerHost, cfg.IrisIdleConnTimeout)
	}

	if cfg.IrisClientTimeout != 11*time.Second || cfg.IrisDialTimeout != 4*time.Second || cfg.IrisResponseHeaderTimeout != 6*time.Second {
		t.Fatalf("iris timeouts = (%v,%v,%v), want (11s,4s,6s)", cfg.IrisClientTimeout, cfg.IrisDialTimeout, cfg.IrisResponseHeaderTimeout)
	}

	if cfg.ImageQuotaDaily != 9 {
		t.Fatalf("ImageQuotaDaily = %d, want %d", cfg.ImageQuotaDaily, 9)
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

	if cfg.DrawWorkers != 2 || cfg.DrawQueueSize != 32 {
		t.Fatalf("draw queue = (%d,%d), want (2,32)", cfg.DrawWorkers, cfg.DrawQueueSize)
	}

	if cfg.WorkerProfile == nil || cfg.WorkerProfile.Loaded.Profile.ProfileID != "chatbotgo-test" {
		t.Fatalf("worker profile = %#v", cfg.WorkerProfile)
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
}

func assertLoadedSessionAndDatabaseConfig(t *testing.T, cfg *Config) {
	t.Helper()

	assertLoadedSessionConfig(t, cfg)

	if cfg.DatabaseMaxOpenConns != 30 {
		t.Fatalf("database pool size = %d, want 30", cfg.DatabaseMaxOpenConns)
	}

	if cfg.DatabaseConnMaxLifetime != 2*time.Hour || cfg.DatabaseConnMaxIdleTime != 20*time.Minute {
		t.Fatalf("database pool duration = (%v,%v), want (%v,%v)", cfg.DatabaseConnMaxLifetime, cfg.DatabaseConnMaxIdleTime, 2*time.Hour, 20*time.Minute)
	}
}

func assertLoadedWebhookConfig(t *testing.T, cfg *Config) {
	t.Helper()

	if cfg.WebhookMaxBodyBytes != 1048576 {
		t.Fatalf("WebhookMaxBodyBytes = %d", cfg.WebhookMaxBodyBytes)
	}

	if cfg.WebhookWorkerCount != 16 {
		t.Fatalf("WebhookWorkerCount = %d, want 16", cfg.WebhookWorkerCount)
	}

	if cfg.WebhookQueueSize != 128 {
		t.Fatalf("WebhookQueueSize = %d, want 128", cfg.WebhookQueueSize)
	}

	if cfg.WebhookEnqueueTimeout != 30*time.Second {
		t.Fatalf("WebhookEnqueueTimeout = %v, want 30s", cfg.WebhookEnqueueTimeout)
	}

	if cfg.WebhookHandlerTimeout != 2*time.Minute {
		t.Fatalf("WebhookHandlerTimeout = %v, want 2m", cfg.WebhookHandlerTimeout)
	}

	if cfg.WorkerProfile == nil || cfg.WorkerProfile.Loaded.Hash == "" {
		t.Fatal("WorkerProfile is missing")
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

	return cfg
}

func newValidSharedConfig() *Config {
	return &Config{
		ServerPort:    30001,
		LogLevel:      slog.LevelInfo,
		LogFormat:     "json",
		LogDir:        "logs",
		LogFile:       "bot.log",
		LogMaxSizeMB:  5,
		LogMaxBackups: 5,
		LogMaxAgeDays: 30,
		LogCompress:   true,

		ValkeyURL: "redis://127.0.0.1:6379/0",

		PromptsStructuredOutputs: true,

		Session: SessionConfig{
			TTL:                24 * time.Hour,
			MaxTurns:           12,
			MaxCount:           50,
			MaxPinned:          10,
			MaxListSize:        20,
			IndexPruneInterval: time.Hour,
		},
		OTelServiceName:      "chat-bot-go-kakao",
		OTelTraceSampleRatio: 0.1,
		MetricsEnabled:       true,
		ReadyCacheTTL:        time.Second,
		AdminEnabled:         true,
		AdminToken:           testAdminTokenFixture,
		AdminUserIDs:         []string{"admin-1"},
		AdminUserRoles:       map[string]string{"admin-1": "viewer"},
		AdminRoomIDs:         []string{"room-admin-1"},
		AdminRateLimit:       10,
		AdminRateWindow:      time.Minute,
		AdminAuditMaxEntries: 100,
		AdminAuditRetention:  24 * time.Hour, DatabaseConfig: DatabaseConfig{},
		WebhookWorkerCount:    16,
		WebhookQueueSize:      1000,
		WebhookEnqueueTimeout: 50 * time.Millisecond,
		WebhookHandlerTimeout: 120 * time.Second,
		WebhookDedupTTL:       60 * time.Second,
		WebhookDedupTimeout:   200 * time.Millisecond,
		WebhookMaxBodyBytes:   64 << 10,
		HTTPReadHeaderTimeout: 5 * time.Second,
		HTTPReadTimeout:       30 * time.Second,
		HTTPWriteTimeout:      130 * time.Second,
		HTTPIdleTimeout:       120 * time.Second,
		HTTPShutdownTimeout:   10 * time.Second,
		MessagesPath:          "messages.yml",
		PromptsPath:           "prompts.yml",
		PersonasPath:          "personas.yml",

		ResponseSchemaDir:    testResponseSchemaDir(),
		UILabelsPath:         testUILabelsPath(),
		ResponseRendererPath: testResponseRendererPath(),
		UserTemplatesDir:     testUserTemplatesDir(),
		GuardEnabled:         true,
		GuardRulepacksDir:    "rulepacks",
	}
}

func applyValidCLIProxyRuntimeConfig(cfg *Config) {
	cfg.CLIProxyBaseURL = "http://proxy.example/v1"
	cfg.CLIProxyAPIKey = testCLIProxyAPIKey
	cfg.CLIProxyModel = DefaultChatModel
	cfg.CLIProxyTimeout = DefaultCLIProxyTimeout
	cfg.CLIProxyMaxIdleConns = 20
	cfg.CLIProxyMaxIdleConnsPerHost = 20
	cfg.CLIProxyStreamTimeout = 3 * time.Minute
	cfg.StreamNotifyFirstDelay = 10 * time.Second
	cfg.StreamNotifySecondDelay = 40 * time.Second
	cfg.LawKeywordExtractionTimeout = 45 * time.Second
	cfg.ImageVisionTimeout = 90 * time.Second
	cfg.ImageVisionMinBudget = 30 * time.Second
	cfg.ImageGroundingTimeout = DefaultImageGroundingTimeout
	cfg.ImageGroundingHeaderTimeout = DefaultImageGroundingHeaderTimeout
	cfg.CLIProxyDialTimeout = 3 * time.Second
	cfg.CLIProxyResponseHeaderTimeout = 5 * time.Second
	cfg.CLIProxyIdleConnTimeout = 90 * time.Second
	cfg.CLIProxyBreakerEnabled = true
	cfg.CLIProxyBreakerInterval = time.Minute
	cfg.CLIProxyBreakerOpenTimeout = 30 * time.Second
	cfg.CLIProxyBreakerFailureCount = 5
	cfg.CLIProxyBreakerHalfOpenMax = 1
}

func applyValidDatabaseRuntimeConfig(cfg *Config) {
	cfg.DatabaseURL = testPostgresURL
	cfg.DatabaseMaxOpenConns = 20
	cfg.DatabaseQuotaMaxOpenConns = 4
	cfg.DatabaseConnMaxLifetime = time.Hour
	cfg.DatabaseConnMaxIdleTime = 15 * time.Minute
}

func newValidSplitBotConfig() *Config {
	return newValidConfig()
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

func invalidConfigForValidation(valid *Config) *Config {
	invalid := *valid

	applyInvalidValidationFields(&invalid)

	return &invalid
}

func applyInvalidValidationFields(cfg *Config) {
	applyInvalidSharedValidationFields(cfg)
	applyInvalidBotValidationFields(cfg)
}

func applyInvalidSharedValidationFields(cfg *Config) {
	cfg.LogFormat = "yaml"
	cfg.LogDir = ""
	cfg.LogFile = ""
	cfg.LogMaxSizeMB = 0
	cfg.LogMaxBackups = -1
	cfg.LogMaxAgeDays = 0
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
}

func applyValidRuntimeConfig(cfg *Config) {
	applyValidObservabilityRuntimeConfig(cfg)
	applyValidIrisRuntimeConfig(cfg)
	applyValidCLIProxyRuntimeConfig(cfg)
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
	cfg.H3CertFile = "/run/chatbotgo/certs/chatbotgo-h3.crt"
	cfg.H3KeyFile = "/run/chatbotgo/certs/chatbotgo-h3.key"
	cfg.IrisWebhookToken = testIrisWebhookFixture
	cfg.IrisWebhookRequireHMAC = true
	cfg.IrisBotToken = testIrisBotFixture
	cfg.IrisMaxIdleConns = 10
	cfg.IrisMaxIdleConnsPerHost = 10
	cfg.IrisIdleConnTimeout = 90 * time.Second
	cfg.WorkerProfile = &BotWorkerProfile{}
	cfg.ImageQuotaDaily = 0
	cfg.ImageQuotaExemptRoomIDs = []string{"room-1"}
	cfg.ImageQuotaExemptUserIDs = []string{"user-1"}
	cfg.DrawWorkers = 2
	cfg.DrawQueueSize = 32
}
