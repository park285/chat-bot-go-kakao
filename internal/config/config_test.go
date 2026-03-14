package config

import (
	"log/slog"
	"os"
	"path/filepath"
	"strings"
	"testing"
	"time"
)

func TestLoad(t *testing.T) {
	t.Setenv("SERVER_PORT", "31000")
	t.Setenv("LOG_LEVEL", "warn")
	t.Setenv("LOG_FORMAT", "text")
	t.Setenv("LOG_DIR", "test-logs")
	t.Setenv("LOG_FILE", "test.log")
	t.Setenv("OTEL_SERVICE_NAME", "chat-bot")
	t.Setenv("OTEL_SERVICE_VERSION", "1.2.3")
	t.Setenv("OTEL_ENVIRONMENT", "staging")
	t.Setenv("OTEL_EXPORTER_OTLP_ENDPOINT", "localhost:4317")
	t.Setenv("OTEL_EXPORTER_OTLP_INSECURE", "true")
	t.Setenv("OTEL_TRACE_SAMPLE_RATIO", "0.25")
	t.Setenv("METRICS_ENABLED", "true")
	t.Setenv("METRICS_PUBLIC_ENABLED", "true")
	t.Setenv("READY_CACHE_TTL", "1500ms")
	t.Setenv("ADMIN_ENABLED", "true")
	t.Setenv("ADMIN_TOKEN", "admin-secret")
	t.Setenv("ADMIN_USER_IDS", "admin-1,admin-2")
	t.Setenv("ADMIN_USER_ROLES", "admin-1:viewer,admin-2:operator")
	t.Setenv("ADMIN_ROOM_IDS", "room-admin-1,room-admin-2")
	t.Setenv("ADMIN_RATE_LIMIT", "15")
	t.Setenv("ADMIN_RATE_WINDOW", "2m")
	t.Setenv("ADMIN_AUDIT_MAX_ENTRIES", "250")
	t.Setenv("ADMIN_AUDIT_RETENTION", "168h")
	t.Setenv("IRIS_BASE_URL", "http://localhost:3000")
	t.Setenv("IRIS_WEBHOOK_TOKEN", "webhook-token")
	t.Setenv("IRIS_BOT_TOKEN", "bot-token")
	t.Setenv("IRIS_REQUIRE_HTTP2", "yes")
	t.Setenv("IRIS_MAX_IDLE_CONNS", "30")
	t.Setenv("IRIS_MAX_IDLE_CONNS_PER_HOST", "12")
	t.Setenv("IRIS_IDLE_CONN_TIMEOUT", "75s")
	t.Setenv("CLIPROXY_BASE_URL", "http://proxy.example/v1")
	t.Setenv("CLIPROXY_API_KEY", "proxy-key")
	t.Setenv("CHAT_MODEL", "gpt-test")
	t.Setenv("CLIPROXY_TEMPERATURE", "0.75")
	t.Setenv("CLIPROXY_MAX_IDLE_CONNS", "40")
	t.Setenv("CLIPROXY_MAX_IDLE_CONNS_PER_HOST", "18")
	t.Setenv("CLIPROXY_DIAL_TIMEOUT", "4s")
	t.Setenv("CLIPROXY_RESPONSE_HEADER_TIMEOUT", "6s")
	t.Setenv("CLIPROXY_IDLE_CONN_TIMEOUT", "95s")
	t.Setenv("CLIPROXY_BREAKER_ENABLED", "true")
	t.Setenv("CLIPROXY_BREAKER_INTERVAL", "45s")
	t.Setenv("CLIPROXY_BREAKER_OPEN_TIMEOUT", "25s")
	t.Setenv("CLIPROXY_BREAKER_FAILURE_COUNT", "7")
	t.Setenv("CLIPROXY_BREAKER_HALF_OPEN_MAX_REQUESTS", "2")
	t.Setenv("GEMINI_API_KEY", "gemini-key")
	t.Setenv("MEMORY_INDEX_MODEL", "gemini-3.1-flash-lite-preview")
	t.Setenv("MEMORY_EMBED_MODEL", "gemini-embedding-2-preview")
	t.Setenv("MEMORY_EMBED_DIM", "1536")
	t.Setenv("VALKEY_URL", "redis://127.0.0.1:6379/1")
	t.Setenv("VALKEY_DISABLE_CACHE", "false")
	t.Setenv("SESSION_TTL", "2h")
	t.Setenv("SESSION_MAX_TURNS", "20")
	t.Setenv("DATABASE_URL", "postgres://localhost/chatbot")
	t.Setenv("MEMORY_SERVICE_BASE_URL", "http://memory-service:8080")
	t.Setenv("MEMORY_SERVICE_TOKEN", "memory-service-token")
	t.Setenv("MEMORY_SERVICE_TIMEOUT", "5s")
	t.Setenv("MEMORY_SERVICE_TIMEOUT", "7s")
	t.Setenv("MEMORY_CAPTURE_STREAM_KEY", "chatbot:memory:capture")
	t.Setenv("MEMORY_CAPTURE_DLQ_STREAM_KEY", "chatbot:memory:capture:dlq")
	t.Setenv("MEMORY_CAPTURE_CONSUMER_GROUP", "memory-service")
	t.Setenv("MEMORY_CAPTURE_MAX_RETRIES", "5")
	t.Setenv("MEMORY_CAPTURE_CLAIM_IDLE", "1m")
	t.Setenv("WEBHOOK_WORKER_COUNT", "16")
	t.Setenv("WEBHOOK_QUEUE_SIZE", "1000")
	t.Setenv("WEBHOOK_ENQUEUE_TIMEOUT", "50ms")
	t.Setenv("WEBHOOK_HANDLER_TIMEOUT", "30s")
	t.Setenv("WEBHOOK_DEDUP_TTL", "60s")
	t.Setenv("WEBHOOK_DEDUP_TIMEOUT", "200ms")
	t.Setenv("DATABASE_BOOTSTRAP_ENABLED", "false")
	t.Setenv("DATABASE_MAX_OPEN_CONNS", "30")
	t.Setenv("DATABASE_MAX_IDLE_CONNS", "12")
	t.Setenv("DATABASE_CONN_MAX_LIFETIME", "2h")
	t.Setenv("DATABASE_CONN_MAX_IDLE_TIME", "20m")
	t.Setenv("MEMORY_TOP_K", "7")
	t.Setenv("MEMORY_MIN_SCORE", "0.5")
	t.Setenv("MEMORY_CONTEXT_LIMIT", "4")
	t.Setenv("MEMORY_SCORE_SEMANTIC_WEIGHT", "0.7")
	t.Setenv("MEMORY_SCORE_IMPORTANCE_WEIGHT", "0.2")
	t.Setenv("MEMORY_SCORE_FRESHNESS_WEIGHT", "0.1")
	t.Setenv("MEMORY_FRESHNESS_HALF_LIFE", "240h")
	t.Setenv("MEMORY_SEARCH_CANDIDATE_MULTIPLIER", "12")
	t.Setenv("MEMORY_HNSW_EF_SEARCH", "120")
	t.Setenv("MEMORY_HNSW_ITERATIVE_SCAN", "strict_order")
	t.Setenv("MEMORY_INDEX_TIMEOUT", "25s")
	t.Setenv("MEMORY_INDEX_WORKERS", "6")
	t.Setenv("MEMORY_INDEX_QUEUE_SIZE", "512")
	t.Setenv("MEMORY_INDEX_RATE_LIMIT", "3.5")
	t.Setenv("MEMORY_INDEX_RATE_BURST", "2")
	t.Setenv("HOLOLIVE_CORPUS_ENABLED", "true")
	t.Setenv("HOLOLIVE_CORPUS_SCOPE", "corpus::hololive:official_profiles_ko")
	t.Setenv("HOLOLIVE_CORPUS_TOP_K", "6")
	t.Setenv("HOLOLIVE_CORPUS_MIN_SCORE", "0.35")
	t.Setenv("HOLOLIVE_CORPUS_CONTEXT_LIMIT", "2")
	t.Setenv("WEBHOOK_MAX_BODY_BYTES", "131072")
	t.Setenv("MESSAGES_PATH", "messages.yml")
	t.Setenv("PROMPTS_PATH", "prompts.yml")
	t.Setenv("GUARD_ENABLED", "true")
	t.Setenv("GUARD_THRESHOLD", "0.8")
	t.Setenv("GUARD_RULEPACKS_DIR", "rulepacks")
	t.Setenv("GUARD_CACHE_SIZE", "123")
	t.Setenv("GUARD_CACHE_TTL", "30m")

	cfg, err := Load()
	if err != nil {
		t.Fatalf("Load() error = %v", err)
	}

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
	if cfg.OTelServiceName != "chat-bot" || cfg.OTelServiceVersion != "1.2.3" || cfg.OTelEnvironment != "staging" {
		t.Fatalf("otel identity = (%q,%q,%q)", cfg.OTelServiceName, cfg.OTelServiceVersion, cfg.OTelEnvironment)
	}
	if cfg.OTelExporterEndpoint != "localhost:4317" || !cfg.OTelExporterInsecure || cfg.OTelTraceSampleRatio != 0.25 {
		t.Fatalf("otel exporter = (%q,%t,%v)", cfg.OTelExporterEndpoint, cfg.OTelExporterInsecure, cfg.OTelTraceSampleRatio)
	}
	if !cfg.MetricsPublicEnabled {
		t.Fatal("MetricsPublicEnabled = false, want true")
	}
	if !cfg.MetricsEnabled {
		t.Fatal("MetricsEnabled = false, want true")
	}
	if cfg.ReadyCacheTTL != 1500*time.Millisecond {
		t.Fatalf("ReadyCacheTTL = %v, want %v", cfg.ReadyCacheTTL, 1500*time.Millisecond)
	}
	if !cfg.AdminEnabled || cfg.AdminToken != "admin-secret" || len(cfg.AdminUserIDs) != 2 || cfg.AdminUserIDs[0] != "admin-1" || cfg.AdminUserIDs[1] != "admin-2" {
		t.Fatalf("admin config = (%t,%q,%#v)", cfg.AdminEnabled, cfg.AdminToken, cfg.AdminUserIDs)
	}
	if len(cfg.AdminRoomIDs) != 2 || cfg.AdminRoomIDs[0] != "room-admin-1" || cfg.AdminRoomIDs[1] != "room-admin-2" {
		t.Fatalf("admin room config = %#v", cfg.AdminRoomIDs)
	}
	if cfg.AdminRateLimit != 15 || cfg.AdminRateWindow != 2*time.Minute {
		t.Fatalf("admin rate config = (%d,%v)", cfg.AdminRateLimit, cfg.AdminRateWindow)
	}
	if got := cfg.AdminUserRoles["admin-1"]; got != "viewer" {
		t.Fatalf("AdminUserRoles[admin-1] = %q, want %q", got, "viewer")
	}
	if got := cfg.AdminUserRoles["admin-2"]; got != "operator" {
		t.Fatalf("AdminUserRoles[admin-2] = %q, want %q", got, "operator")
	}
	if cfg.AdminAuditMaxEntries != 250 || cfg.AdminAuditRetention != 168*time.Hour {
		t.Fatalf("admin audit config = (%d,%v)", cfg.AdminAuditMaxEntries, cfg.AdminAuditRetention)
	}
	if !cfg.IrisRequireHTTP2 {
		t.Fatal("IrisRequireHTTP2 = false, want true")
	}
	if cfg.IrisMaxIdleConns != 30 || cfg.IrisMaxIdleConnsPerHost != 12 || cfg.IrisIdleConnTimeout != 75*time.Second {
		t.Fatalf("iris pool = (%d,%d,%v), want (30,12,75s)", cfg.IrisMaxIdleConns, cfg.IrisMaxIdleConnsPerHost, cfg.IrisIdleConnTimeout)
	}
	if cfg.CLIProxyTemperature != 0.75 {
		t.Fatalf("CLIProxyTemperature = %v, want %v", cfg.CLIProxyTemperature, 0.75)
	}
	if cfg.CLIProxyMaxIdleConns != 40 || cfg.CLIProxyMaxIdleConnsPerHost != 18 {
		t.Fatalf("cliproxy pool = (%d,%d), want (40,18)", cfg.CLIProxyMaxIdleConns, cfg.CLIProxyMaxIdleConnsPerHost)
	}
	if cfg.CLIProxyDialTimeout != 4*time.Second || cfg.CLIProxyResponseHeaderTimeout != 6*time.Second || cfg.CLIProxyIdleConnTimeout != 95*time.Second {
		t.Fatalf("cliproxy timeout trio = (%v,%v,%v)", cfg.CLIProxyDialTimeout, cfg.CLIProxyResponseHeaderTimeout, cfg.CLIProxyIdleConnTimeout)
	}
	if !cfg.CLIProxyBreakerEnabled || cfg.CLIProxyBreakerInterval != 45*time.Second || cfg.CLIProxyBreakerOpenTimeout != 25*time.Second || cfg.CLIProxyBreakerFailureCount != 7 || cfg.CLIProxyBreakerHalfOpenMax != 2 {
		t.Fatalf("cliproxy breaker = enabled:%t interval:%v timeout:%v failures:%d half-open:%d", cfg.CLIProxyBreakerEnabled, cfg.CLIProxyBreakerInterval, cfg.CLIProxyBreakerOpenTimeout, cfg.CLIProxyBreakerFailureCount, cfg.CLIProxyBreakerHalfOpenMax)
	}
	if cfg.SessionTTL != 2*time.Hour {
		t.Fatalf("SessionTTL = %v, want %v", cfg.SessionTTL, 2*time.Hour)
	}
	if cfg.SessionMaxTurns != 20 {
		t.Fatalf("SessionMaxTurns = %d, want %d", cfg.SessionMaxTurns, 20)
	}
	if cfg.DatabaseBootstrapEnabled {
		t.Fatal("DatabaseBootstrapEnabled = true, want false")
	}
	if cfg.DatabaseMaxOpenConns != 30 || cfg.DatabaseMaxIdleConns != 12 {
		t.Fatalf("database pool size = (%d,%d), want (30,12)", cfg.DatabaseMaxOpenConns, cfg.DatabaseMaxIdleConns)
	}
	if cfg.DatabaseConnMaxLifetime != 2*time.Hour || cfg.DatabaseConnMaxIdleTime != 20*time.Minute {
		t.Fatalf("database pool duration = (%v,%v), want (%v,%v)", cfg.DatabaseConnMaxLifetime, cfg.DatabaseConnMaxIdleTime, 2*time.Hour, 20*time.Minute)
	}
	if cfg.MemoryTopK != 7 || cfg.MemoryContextLimit != 4 {
		t.Fatalf("memory window = (%d,%d), want (7,4)", cfg.MemoryTopK, cfg.MemoryContextLimit)
	}
	if cfg.MemoryScoreSemanticWeight != 0.7 || cfg.MemoryScoreImportanceWeight != 0.2 || cfg.MemoryScoreFreshnessWeight != 0.1 {
		t.Fatalf("memory score weights = (%v,%v,%v), want (0.7,0.2,0.1)", cfg.MemoryScoreSemanticWeight, cfg.MemoryScoreImportanceWeight, cfg.MemoryScoreFreshnessWeight)
	}
	if cfg.MemoryFreshnessHalfLife != 240*time.Hour {
		t.Fatalf("MemoryFreshnessHalfLife = %v, want %v", cfg.MemoryFreshnessHalfLife, 240*time.Hour)
	}
	if cfg.MemorySearchCandidateMultiplier != 12 || cfg.MemoryHNSWEFSearch != 120 || cfg.MemoryHNSWIterativeScan != "strict_order" {
		t.Fatalf("memory recall tuning = (%d,%d,%q)", cfg.MemorySearchCandidateMultiplier, cfg.MemoryHNSWEFSearch, cfg.MemoryHNSWIterativeScan)
	}
	if cfg.MemoryIndexWorkers != 6 || cfg.MemoryIndexQueueSize != 512 {
		t.Fatalf("memory indexing = (%d,%d), want (6,512)", cfg.MemoryIndexWorkers, cfg.MemoryIndexQueueSize)
	}
	if cfg.MemoryIndexRateLimit != 3.5 || cfg.MemoryIndexRateBurst != 2 {
		t.Fatalf("memory index rate = (%v,%d), want (3.5,2)", cfg.MemoryIndexRateLimit, cfg.MemoryIndexRateBurst)
	}
	if !cfg.HololiveCorpusEnabled || cfg.HololiveCorpusScope != "corpus::hololive:official_profiles_ko" || cfg.HololiveCorpusTopK != 6 || cfg.HololiveCorpusMinScore != 0.35 || cfg.HololiveCorpusContextLimit != 2 {
		t.Fatalf("hololive corpus config = enabled:%t scope:%q topk:%d min:%v limit:%d", cfg.HololiveCorpusEnabled, cfg.HololiveCorpusScope, cfg.HololiveCorpusTopK, cfg.HololiveCorpusMinScore, cfg.HololiveCorpusContextLimit)
	}
	if cfg.WebhookMaxBodyBytes != 131072 {
		t.Fatalf("WebhookMaxBodyBytes = %d, want %d", cfg.WebhookMaxBodyBytes, int64(131072))
	}
	if cfg.GuardCacheSize != 123 || cfg.GuardCacheTTL != 30*time.Minute {
		t.Fatalf("guard cache = (%d,%v), want (%d,%v)", cfg.GuardCacheSize, cfg.GuardCacheTTL, 123, 30*time.Minute)
	}
}

func TestValidate(t *testing.T) {
	t.Parallel()

	valid := &Config{
		ServerPort:                      30001,
		LogLevel:                        slog.LevelInfo,
		LogFormat:                       "json",
		LogDir:                          "logs",
		LogFile:                         "bot.log",
		OTelServiceName:                 "chat-bot-go-kakao",
		OTelTraceSampleRatio:            0.1,
		MetricsEnabled:                  true,
		ReadyCacheTTL:                   time.Second,
		AdminEnabled:                    true,
		AdminToken:                      "secret",
		AdminUserIDs:                    []string{"admin-1"},
		AdminUserRoles:                  map[string]string{"admin-1": "viewer"},
		AdminRoomIDs:                    []string{"room-admin-1"},
		AdminRateLimit:                  10,
		AdminRateWindow:                 time.Minute,
		AdminAuditMaxEntries:            100,
		AdminAuditRetention:             24 * time.Hour,
		IrisBaseURL:                     "http://localhost:3000",
		IrisWebhookToken:                "webhook-token",
		IrisBotToken:                    "bot-token",
		IrisMaxIdleConns:                10,
		IrisMaxIdleConnsPerHost:         10,
		IrisIdleConnTimeout:             90 * time.Second,
		CLIProxyBaseURL:                 "http://proxy.example/v1",
		CLIProxyAPIKey:                  "proxy-key",
		CLIProxyModel:                   "gpt-test",
		CLIProxyMaxIdleConns:            20,
		CLIProxyMaxIdleConnsPerHost:     20,
		CLIProxyDialTimeout:             3 * time.Second,
		CLIProxyResponseHeaderTimeout:   5 * time.Second,
		CLIProxyIdleConnTimeout:         90 * time.Second,
		CLIProxyBreakerEnabled:          true,
		CLIProxyBreakerInterval:         time.Minute,
		CLIProxyBreakerOpenTimeout:      30 * time.Second,
		CLIProxyBreakerFailureCount:     5,
		CLIProxyBreakerHalfOpenMax:      1,
		GeminiAPIKey:                    "gemini-key",
		GeminiIndexModel:                "gemini-3.1-flash-lite-preview",
		GeminiEmbeddingModel:            "gemini-embedding-2-preview",
		GeminiEmbeddingDim:              1536,
		ValkeyURL:                       "redis://127.0.0.1:6379/0",
		MemoryServiceBaseURL:            "http://memory-service:8080",
		MemoryServiceToken:              "memory-service-token",
		MemoryServiceTimeout:            5 * time.Second,
		DatabaseURL:                     "postgres://localhost/chatbot",
		DatabaseMaxOpenConns:            20,
		DatabaseMaxIdleConns:            10,
		DatabaseConnMaxLifetime:         time.Hour,
		DatabaseConnMaxIdleTime:         15 * time.Minute,
		MessagesPath:                    "messages.yml",
		PromptsPath:                     "prompts.yml",
		GuardEnabled:                    true,
		GuardRulepacksDir:               "rulepacks",
		SessionMaxTurns:                 12,
		DatabaseBootstrapEnabled:        true,
		MemoryTopK:                      5,
		MemoryContextLimit:              3,
		MemoryMinScore:                  0.25,
		MemoryScoreSemanticWeight:       0.8,
		MemoryScoreImportanceWeight:     0.15,
		MemoryScoreFreshnessWeight:      0.05,
		MemoryFreshnessHalfLife:         30 * 24 * time.Hour,
		MemorySearchCandidateMultiplier: 8,
		MemoryHNSWEFSearch:              100,
		MemoryHNSWIterativeScan:         "relaxed_order",
		MemoryIndexWorkers:              4,
		MemoryIndexQueueSize:            256,
		MemoryIndexRateLimit:            2,
		MemoryIndexRateBurst:            1,
		MemoryCaptureStreamKey:          "chatbot:memory:capture",
		MemoryCaptureDLQStreamKey:       "chatbot:memory:capture:dlq",
		MemoryCaptureConsumerGroup:      "memory-service",
		MemoryCaptureMaxRetries:         5,
		MemoryCaptureClaimIdle:          time.Minute,
		HololiveCorpusScope:             "corpus::hololive:official_profiles_ko",
		HololiveCorpusTopK:              4,
		HololiveCorpusMinScore:          0.2,
		HololiveCorpusContextLimit:      3,
		WebhookWorkerCount:              16,
		WebhookQueueSize:                1000,
		WebhookEnqueueTimeout:           50 * time.Millisecond,
		WebhookHandlerTimeout:           30 * time.Second,
		WebhookDedupTTL:                 60 * time.Second,
		WebhookDedupTimeout:             200 * time.Millisecond,
		WebhookMaxBodyBytes:             64 << 10,
	}
	if err := valid.Validate(); err != nil {
		t.Fatalf("Validate() error = %v", err)
	}

	invalid := *valid
	invalid.MemoryContextLimit = 6
	invalid.MemoryTopK = 5
	invalid.MemoryMinScore = 2
	invalid.LogFormat = "yaml"
	invalid.LogDir = ""
	invalid.LogFile = ""
	invalid.GeminiEmbeddingModel = "text-embedding"
	invalid.OTelTraceSampleRatio = 2
	invalid.ReadyCacheTTL = -time.Second
	invalid.AdminToken = ""
	invalid.AdminUserIDs = nil
	invalid.AdminUserRoles = map[string]string{"admin-2": "super"}
	invalid.AdminRateLimit = 0
	invalid.AdminRateWindow = 0
	invalid.AdminAuditMaxEntries = 0
	invalid.AdminAuditRetention = 0
	invalid.IrisMaxIdleConnsPerHost = 11
	invalid.CLIProxyBreakerHalfOpenMax = 0
	invalid.MemoryScoreFreshnessWeight = -0.1
	invalid.MemoryFreshnessHalfLife = 0
	invalid.MemorySearchCandidateMultiplier = 0
	invalid.MemoryHNSWEFSearch = 0
	invalid.MemoryHNSWIterativeScan = "random"
	invalid.MemoryIndexWorkers = 0
	invalid.MemoryIndexQueueSize = -1
	invalid.MemoryIndexRateBurst = 0
	invalid.HololiveCorpusTopK = 0
	invalid.HololiveCorpusContextLimit = 0
	invalid.WebhookMaxBodyBytes = 0
	invalid.CLIProxyIdleConnTimeout = 0

	err := invalid.Validate()
	if err == nil {
		t.Fatal("Validate() error = nil, want aggregated validation error")
	}

	for _, want := range []string{
		"LOG_FORMAT must be json or text",
		"LOG_DIR must not be empty",
		"LOG_FILE must not be empty",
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
		"MEMORY_HNSW_ITERATIVE_SCAN must be empty, strict_order, or relaxed_order",
		"MEMORY_INDEX_WORKERS must be >= 1",
		"MEMORY_INDEX_QUEUE_SIZE must be >= 0",
		"MEMORY_INDEX_RATE_BURST must be >= 1",
		"HOLOLIVE_CORPUS_TOP_K must be >= 1",
		"HOLOLIVE_CORPUS_CONTEXT_LIMIT must be >= 1",
		"WEBHOOK_MAX_BODY_BYTES must be >= 1",
		"CLIPROXY_IDLE_CONN_TIMEOUT must be > 0",
	} {
		if !strings.Contains(err.Error(), want) {
			t.Fatalf("Validate() error = %q, want substring %q", err.Error(), want)
		}
	}
}

func TestValidateBotAllowsSplitRuntimeWithoutDatabaseOrGemini(t *testing.T) {
	t.Parallel()
	cfg := &Config{
		ServerPort:                    30001,
		LogLevel:                      slog.LevelInfo,
		LogFormat:                     "json",
		LogDir:                        "logs",
		LogFile:                       "bot.log",
		OTelServiceName:               "chat-bot-go-kakao",
		ReadyCacheTTL:                 time.Second,
		AdminRateLimit:                1,
		AdminRateWindow:               time.Minute,
		AdminAuditMaxEntries:          1,
		AdminAuditRetention:           time.Hour,
		ValkeyURL:                     "redis://127.0.0.1:6379/0",
		PromptsPath:                   "prompts.yml",
		MessagesPath:                  "messages.yml",
		MemoryCaptureStreamKey:        "chatbot:memory:capture",
		MemoryCaptureDLQStreamKey:     "chatbot:memory:capture:dlq",
		MemoryCaptureConsumerGroup:    "memory-service",
		MemoryCaptureMaxRetries:       5,
		MemoryCaptureClaimIdle:        time.Minute,
		IrisBaseURL:                   "http://localhost:3000",
		IrisWebhookToken:              "webhook-token",
		IrisBotToken:                  "bot-token",
		IrisMaxIdleConns:              10,
		IrisMaxIdleConnsPerHost:       10,
		IrisIdleConnTimeout:           90 * time.Second,
		CLIProxyBaseURL:               "http://proxy.example/v1",
		CLIProxyAPIKey:                "proxy-key",
		CLIProxyModel:                 "gpt-test",
		CLIProxyMaxIdleConns:          20,
		CLIProxyMaxIdleConnsPerHost:   20,
		CLIProxyDialTimeout:           3 * time.Second,
		CLIProxyResponseHeaderTimeout: 5 * time.Second,
		CLIProxyIdleConnTimeout:       90 * time.Second,
		CLIProxyBreakerEnabled:        true,
		CLIProxyBreakerInterval:       time.Minute,
		CLIProxyBreakerOpenTimeout:    30 * time.Second,
		CLIProxyBreakerFailureCount:   5,
		CLIProxyBreakerHalfOpenMax:    1,
		SessionMaxTurns:               12,
		MemoryServiceBaseURL:          "http://memory-service:30002",
		MemoryServiceToken:            "memory-service-token",
		MemoryServiceTimeout:          5 * time.Second,
		WebhookWorkerCount:            16,
		WebhookQueueSize:              1000,
		WebhookEnqueueTimeout:         50 * time.Millisecond,
		WebhookHandlerTimeout:         30 * time.Second,
		WebhookDedupTTL:               60 * time.Second,
		WebhookDedupTimeout:           200 * time.Millisecond,
		WebhookMaxBodyBytes:           64 << 10,
	}
	if err := cfg.ValidateBot(); err != nil {
		t.Fatalf("ValidateBot() error = %v", err)
	}
}

func TestValidateMemoryAllowsSplitRuntimeWithoutIrisOrCLIProxy(t *testing.T) {
	t.Parallel()
	cfg := &Config{
		ServerPort:                      30002,
		LogLevel:                        slog.LevelInfo,
		LogFormat:                       "json",
		LogDir:                          "logs",
		LogFile:                         "memory-service.log",
		OTelServiceName:                 "chat-bot-go-kakao-memory",
		ReadyCacheTTL:                   time.Second,
		AdminRateLimit:                  1,
		AdminRateWindow:                 time.Minute,
		AdminAuditMaxEntries:            1,
		AdminAuditRetention:             time.Hour,
		ValkeyURL:                       "redis://127.0.0.1:6379/0",
		PromptsPath:                     "prompts.yml",
		MemoryCaptureStreamKey:          "chatbot:memory:capture",
		MemoryCaptureDLQStreamKey:       "chatbot:memory:capture:dlq",
		MemoryCaptureConsumerGroup:      "memory-service",
		MemoryCaptureMaxRetries:         5,
		MemoryCaptureClaimIdle:          time.Minute,
		GeminiAPIKey:                    "gemini-key",
		GeminiIndexModel:                "gemini-3.1-flash-lite-preview",
		GeminiEmbeddingModel:            "gemini-embedding-2-preview",
		GeminiEmbeddingDim:              1536,
		DatabaseURL:                     "postgres://localhost/chatbot",
		DatabaseMaxOpenConns:            20,
		DatabaseMaxIdleConns:            10,
		DatabaseConnMaxLifetime:         time.Hour,
		DatabaseConnMaxIdleTime:         15 * time.Minute,
		MemoryTopK:                      5,
		MemoryContextLimit:              3,
		MemoryMinScore:                  0.25,
		MemoryScoreSemanticWeight:       0.8,
		MemoryScoreImportanceWeight:     0.15,
		MemoryScoreFreshnessWeight:      0.05,
		MemoryFreshnessHalfLife:         30 * 24 * time.Hour,
		MemorySearchCandidateMultiplier: 8,
		MemoryHNSWEFSearch:              100,
		MemoryIndexWorkers:              4,
		MemoryIndexQueueSize:            256,
		MemoryIndexRateBurst:            1,
		HololiveCorpusScope:             "corpus::hololive:official_profiles_ko",
		HololiveCorpusTopK:              4,
		HololiveCorpusMinScore:          0.2,
		HololiveCorpusContextLimit:      3,
	}
	if err := cfg.ValidateMemory(); err != nil {
		t.Fatalf("ValidateMemory() error = %v", err)
	}
}

func TestEnvHelpersAndParseLogLevel(t *testing.T) {
	t.Setenv("STRING_KEY", "  value  ")
	t.Setenv("BOOL_TRUE", "on")
	t.Setenv("BOOL_INVALID", "maybe")
	t.Setenv("INT_KEY", "42")
	t.Setenv("INT_INVALID", "x")
	t.Setenv("FLOAT_KEY", "1.25")
	t.Setenv("FLOAT_INVALID", "x")
	t.Setenv("DURATION_KEY", "15s")
	t.Setenv("DURATION_INVALID", "later")
	t.Setenv("MAP_KEY", "user-a=viewer,user-b:operator")

	if got := env("STRING_KEY", "fallback"); got != "value" {
		t.Fatalf("env() = %q, want %q", got, "value")
	}
	if got := env("MISSING_KEY", "fallback"); got != "fallback" {
		t.Fatalf("env() missing = %q, want %q", got, "fallback")
	}
	if got := envOrFile("MISSING_SECRET", "fallback"); got != "fallback" {
		t.Fatalf("envOrFile() missing = %q, want %q", got, "fallback")
	}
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
	if got := envDuration("DURATION_KEY", time.Second); got != 15*time.Second {
		t.Fatalf("envDuration() = %v, want %v", got, 15*time.Second)
	}
	if got := envDuration("DURATION_INVALID", time.Second); got != time.Second {
		t.Fatalf("envDuration() invalid = %v, want fallback %v", got, time.Second)
	}
	if got := envMap("MAP_KEY"); len(got) != 2 || got["user-a"] != "viewer" || got["user-b"] != "operator" {
		t.Fatalf("envMap() = %#v", got)
	}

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
