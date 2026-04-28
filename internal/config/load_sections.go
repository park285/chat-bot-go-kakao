package config

import (
	"log/slog"
	"os"
	"path/filepath"
	"strings"
	"time"
)

func loadConfigFromEnv(level slog.Level) *Config {
	cfg := &Config{
		LogLevel: level,
	}
	applySharedRuntimeEnvConfig(cfg)
	applyBotRuntimeEnvConfig(cfg)
	applyLawBotEnvConfig(cfg)
	applyMemoryRuntimeEnvConfig(cfg)

	return cfg
}

func applySharedRuntimeEnvConfig(cfg *Config) {
	applySharedBaseEnvConfig(cfg)
	applySharedAdminEnvConfig(cfg)
	applySharedStorageEnvConfig(cfg)
	applySharedPromptAndGuardEnvConfig(cfg)
	applySharedCaptureEnvConfig(cfg)
	applySharedServerTimeoutEnvConfig(cfg)
}

func applySharedBaseEnvConfig(cfg *Config) {
	cfg.ServerPort = envInt("SERVER_PORT", 30001)
	cfg.LogFormat = env("LOG_FORMAT", "json")
	cfg.LogDir = env("LOG_DIR", "logs")
	cfg.LogFile = env("LOG_FILE", "bot.log")
	cfg.OTelServiceName = env("OTEL_SERVICE_NAME", "chat-bot-go-kakao")
	cfg.OTelServiceVersion = strings.TrimSpace(os.Getenv("OTEL_SERVICE_VERSION"))
	cfg.OTelEnvironment = strings.TrimSpace(os.Getenv("OTEL_ENVIRONMENT"))
	cfg.OTelExporterEndpoint = strings.TrimSpace(os.Getenv("OTEL_EXPORTER_OTLP_ENDPOINT"))
	cfg.OTelExporterInsecure = envBool("OTEL_EXPORTER_OTLP_INSECURE", false)
	cfg.OTelTraceSampleRatio = envFloat("OTEL_TRACE_SAMPLE_RATIO", 0.1)
	cfg.MetricsEnabled = envBool("METRICS_ENABLED", false)
	cfg.MetricsPublicEnabled = envBool("METRICS_PUBLIC_ENABLED", false)
	cfg.ReadyCacheTTL = envDuration("READY_CACHE_TTL", time.Second)
}

func applySharedAdminEnvConfig(cfg *Config) {
	cfg.AdminEnabled = envBool("ADMIN_ENABLED", false)
	cfg.AdminToken = envOrFile("ADMIN_TOKEN", "")
	cfg.AdminUserIDs = envList("ADMIN_USER_IDS")
	cfg.AdminUserRoles = envMap("ADMIN_USER_ROLES")
	cfg.AdminRoomIDs = envList("ADMIN_ROOM_IDS")
	cfg.BannedUserIDs = envList("BANNED_USER_IDS")
	cfg.ImageThreadGraftReady = envBool("IMAGE_THREAD_GRAFT_READY", false)
	cfg.PlaintextRenderEnabled = envBool("PLAINTEXT_RENDER_ENABLED", false)
	cfg.LongTermMemoryEnabled = envBool("LONG_TERM_MEMORY_ENABLED", false)
	cfg.AdminRateLimit = envInt("ADMIN_RATE_LIMIT", 60)
	cfg.AdminRateWindow = envDuration("ADMIN_RATE_WINDOW", time.Minute)
	cfg.AdminAuditMaxEntries = envInt("ADMIN_AUDIT_MAX_ENTRIES", 500)
	cfg.AdminAuditRetention = envDuration("ADMIN_AUDIT_RETENTION", 30*24*time.Hour)
}

func applySharedStorageEnvConfig(cfg *Config) {
	cfg.ValkeyURL = envOrFile("VALKEY_URL", "redis://127.0.0.1:6379/0")
	cfg.ValkeyDisableCache = envBool("VALKEY_DISABLE_CACHE", true)
}

func applySharedPromptAndGuardEnvConfig(cfg *Config) {
	cfg.PromptsPath = env("PROMPTS_PATH", "configs/prompts.ko.yml")
	cfg.PromptsStructuredOutputs = envBool("PROMPTS_STRUCTURED_OUTPUTS", true)
	cfg.ResponseSchemaDir = env("RESPONSE_SCHEMA_DIR", "configs/schemas")
	cfg.UILabelsPath = env("UI_LABELS_PATH", "configs/ui_labels.yml")
	cfg.ResponseRendererPath = env("RESPONSE_RENDERER_PATH", "configs/response_renderer.yml")
	cfg.UserTemplatesDir = env("USER_TEMPLATES_DIR", "configs/user_templates")
	cfg.GuardEnabled = envBool("GUARD_ENABLED", true)
	cfg.GuardThreshold = envFloat("GUARD_THRESHOLD", 1.0)
	cfg.GuardRulepacksDir = env("GUARD_RULEPACKS_DIR", "configs/rulepacks")
	cfg.GuardCacheSize = envInt("GUARD_CACHE_SIZE", 10000)
	cfg.GuardCacheTTL = envDuration("GUARD_CACHE_TTL", time.Hour)
}

func applySharedCaptureEnvConfig(cfg *Config) {
	cfg.MemoryCaptureStreamKey = env("MEMORY_CAPTURE_STREAM_KEY", "chatbot:memory:capture")
	cfg.MemoryCaptureDLQStreamKey = env("MEMORY_CAPTURE_DLQ_STREAM_KEY", "chatbot:memory:capture:dlq")
	cfg.MemoryCaptureConsumerGroup = env("MEMORY_CAPTURE_CONSUMER_GROUP", "memory-service")
	cfg.MemoryCaptureConsumerCount = envInt("MEMORY_CAPTURE_CONSUMER_COUNT", 1)
	cfg.MemoryCaptureMaxRetries = envInt("MEMORY_CAPTURE_MAX_RETRIES", 5)
	cfg.MemoryCaptureClaimIdle = envDuration("MEMORY_CAPTURE_CLAIM_IDLE", time.Minute)

	cfg.PromptImprovementLogPath = strings.TrimSpace(os.Getenv("PROMPT_IMPROVEMENT_LOG_PATH"))
	if cfg.PromptImprovementLogPath == "" {
		cfg.PromptImprovementLogPath = filepath.Join(cfg.LogDir, "prompt-improvement.ndjson")
	}
}

func applySharedServerTimeoutEnvConfig(cfg *Config) {
	cfg.HTTPReadHeaderTimeout = envDuration("HTTP_READ_HEADER_TIMEOUT", 5*time.Second)
	cfg.HTTPReadTimeout = envDuration("HTTP_READ_TIMEOUT", 30*time.Second)
	cfg.HTTPWriteTimeout = envDuration("HTTP_WRITE_TIMEOUT", 130*time.Second)
	cfg.HTTPIdleTimeout = envDuration("HTTP_IDLE_TIMEOUT", 120*time.Second)
	cfg.HTTPShutdownTimeout = envDuration("HTTP_SHUTDOWN_TIMEOUT", 10*time.Second)
}

func applyBotRuntimeEnvConfig(cfg *Config) {
	applyBotIrisEnvConfig(cfg)
	applyBotImageEnvConfig(cfg)
	applyBotCLIProxyEnvConfig(cfg)
	applyBotSessionAndMessageEnvConfig(cfg)
	applyBotMemoryServiceEnvConfig(cfg)
	applyBotWebhookEnvConfig(cfg)
	applyBotClientTimeoutEnvConfig(cfg)
}

func applyBotIrisEnvConfig(cfg *Config) {
	cfg.IrisBaseURL = env("IRIS_BASE_URL", "")
	cfg.IrisTransport = env("IRIS_TRANSPORT", "h2c")
	cfg.IrisRequireHTTP2 = envBool("IRIS_REQUIRE_HTTP2", false)
	cfg.IrisMaxIdleConns = envInt("IRIS_MAX_IDLE_CONNS", 10)
	cfg.IrisMaxIdleConnsPerHost = envInt("IRIS_MAX_IDLE_CONNS_PER_HOST", 10)
	cfg.IrisWebhookToken = envOrFile("IRIS_WEBHOOK_TOKEN", "")
	cfg.IrisBotToken = envOrFile("IRIS_BOT_TOKEN", "")
}

func applyBotImageEnvConfig(cfg *Config) {
	cfg.ImageBackends = envListWithFallback("IMAGE_BACKENDS", DefaultImageBackends)
	cfg.IMA2ServerURL = env("IMA2_SERVER_URL", "")
	cfg.IMA2ImageSize = env("IMA2_IMAGE_SIZE", DefaultIMA2ImageSize)
	cfg.ImageQuotaDaily = envInt("IMAGE_QUOTA_DAILY", 0)
	cfg.ImageQuotaFailOpen = envBool("IMAGE_QUOTA_FAIL_OPEN", false)
	cfg.ImageQuotaExemptRoomIDs = envList("IMAGE_QUOTA_EXEMPT_ROOM_IDS")
	cfg.ImageQuotaExemptUserIDs = envList("IMAGE_QUOTA_EXEMPT_USER_IDS")
	cfg.DrawWorkers = envInt("DRAW_WORKERS", 2)
	cfg.DrawQueueSize = envInt("DRAW_QUEUE_SIZE", 32)
}

func applyBotCLIProxyEnvConfig(cfg *Config) {
	cfg.CLIProxyBaseURL = env("CLIPROXY_BASE_URL", "")
	cfg.CLIProxyAPIKey = envOrFile("CLIPROXY_API_KEY", "")
	cfg.CLIProxyModel = env("CHAT_MODEL", "gpt-5.5")
	cfg.CLIProxyProvider = strings.TrimSpace(os.Getenv("CLIPROXY_PROVIDER"))
	cfg.CLIProxyReasoningEffort = strings.TrimSpace(os.Getenv("CLIPROXY_REASONING_EFFORT"))
	cfg.CLIProxyTemperature = 1.0
	cfg.CLIProxyMaxIdleConns = envInt("CLIPROXY_MAX_IDLE_CONNS", 20)
	cfg.CLIProxyMaxIdleConnsPerHost = envInt("CLIPROXY_MAX_IDLE_CONNS_PER_HOST", 20)
	cfg.CLIProxyBreakerEnabled = envBool("CLIPROXY_BREAKER_ENABLED", true)
	cfg.CLIProxyBreakerInterval = envDuration("CLIPROXY_BREAKER_INTERVAL", time.Minute)
	cfg.CLIProxyBreakerOpenTimeout = envDuration("CLIPROXY_BREAKER_OPEN_TIMEOUT", 30*time.Second)
	cfg.CLIProxyBreakerFailureCount = safeUint32FromEnv("CLIPROXY_BREAKER_FAILURE_COUNT", 5)
	cfg.CLIProxyBreakerHalfOpenMax = safeUint32FromEnv("CLIPROXY_BREAKER_HALF_OPEN_MAX_REQUESTS", 1)

	applyKimiCLIProxyFallback(cfg)
}

func applyBotSessionAndMessageEnvConfig(cfg *Config) {
	cfg.Session.TTL = envDuration("SESSION_TTL", 24*time.Hour)
	cfg.Session.MaxTurns = envInt("SESSION_MAX_TURNS", 30)
	cfg.Session.MaxCount = envInt("SESSION_MAX_COUNT", 50)
	cfg.Session.MaxPinned = envInt("SESSION_MAX_PINNED", 10)
	cfg.Session.MaxListSize = envInt("SESSION_MAX_LIST_SIZE", 20)
	cfg.Session.IndexPruneInterval = envDuration("SESSION_INDEX_PRUNE_INTERVAL", time.Hour)
	cfg.Session.AllowedModels = envListWithFallback("SESSION_ALLOWED_MODELS", defaultSessionAllowedModels(cfg.CLIProxyModel))
	cfg.Session.TemperatureMin = 1.0
	cfg.Session.TemperatureMax = 1.0

	cfg.MessagesPath = env("MESSAGES_PATH", "configs/messages.ko.yml")
	cfg.HangangCommentsPath = env("HANGANG_COMMENTS_PATH", "configs/hangang_comments.ko.yml")
	cfg.HangangAPITimeout = envDuration("HANGANG_API_TIMEOUT", 5*time.Second)
}

func applyKimiCLIProxyFallback(cfg *Config) {
	kimiAPIKey := envOrFile("KIMI_API_KEY", "")
	if strings.TrimSpace(kimiAPIKey) == "" {
		kimiAPIKey = envOrFile("MOONSHOT_API_KEY", "")
	}

	if strings.TrimSpace(kimiAPIKey) == "" {
		return
	}

	if strings.TrimSpace(cfg.CLIProxyBaseURL) == "" && strings.TrimSpace(cfg.CLIProxyAPIKey) == "" {
		cfg.CLIProxyBaseURL = env("KIMI_BASE_URL", env("MOONSHOT_BASE_URL", "https://api.moonshot.ai"))
	}

	if !isMoonshotBaseURL(cfg.CLIProxyBaseURL) {
		return
	}

	if strings.TrimSpace(cfg.CLIProxyAPIKey) == "" {
		cfg.CLIProxyAPIKey = kimiAPIKey
	}

	if strings.TrimSpace(os.Getenv("CLIPROXY_PROVIDER")) == "" {
		cfg.CLIProxyProvider = "moonshot_chat_completions"
	}

	if strings.TrimSpace(os.Getenv("CHAT_MODEL")) == "" {
		cfg.CLIProxyModel = "kimi-k2.6"
	}
}

func defaultSessionAllowedModels(defaultModel string) string {
	models := []string{"gpt-5.5", "gpt-5.4", "gpt-5.4-mini", "gemini-3.1-pro-preview"}

	trimmedDefault := strings.TrimSpace(defaultModel)
	if trimmedDefault == "" {
		return strings.Join(models, ",")
	}

	for _, model := range models {
		if strings.EqualFold(model, trimmedDefault) {
			return strings.Join(models, ",")
		}
	}

	models = append(models, trimmedDefault)

	return strings.Join(models, ",")
}

func isMoonshotBaseURL(raw string) bool {
	return strings.Contains(strings.ToLower(strings.TrimSpace(raw)), "api.moonshot.ai")
}

func safeUint32FromEnv(key string, fallback int) uint32 {
	value := envInt(key, fallback)
	if value < 0 {
		return 0
	}

	if value > int(^uint32(0)) {
		return ^uint32(0)
	}

	return uint32(value)
}

func applyBotMemoryServiceEnvConfig(cfg *Config) {
	cfg.MemoryServiceBaseURL = strings.TrimSpace(os.Getenv("MEMORY_SERVICE_BASE_URL"))

	cfg.MemoryServiceToken = envOrFile("MEMORY_SERVICE_TOKEN", "")
	if strings.TrimSpace(cfg.DatabaseURL) == "" {
		cfg.DatabaseURL = envOrFile("DATABASE_URL", "")
	}

	cfg.MemoryServiceTimeout = envDuration("MEMORY_SERVICE_TIMEOUT", 5*time.Second)
	cfg.MemoryServiceDialTimeout = envDuration("MEMORY_SERVICE_DIAL_TIMEOUT", 3*time.Second)
	cfg.MemoryServiceResponseHeaderTimeout = envDuration("MEMORY_SERVICE_RESPONSE_HEADER_TIMEOUT", 5*time.Second)
	cfg.MemoryServiceIdleConnTimeout = envDuration("MEMORY_SERVICE_IDLE_CONN_TIMEOUT", 90*time.Second)
	cfg.MemoryServiceMaxIdleConns = envInt("MEMORY_SERVICE_MAX_IDLE_CONNS", 64)
	cfg.MemoryServiceMaxIdleConnsPerHost = envInt("MEMORY_SERVICE_MAX_IDLE_CONNS_PER_HOST", 64)
}

func applyBotWebhookEnvConfig(cfg *Config) {
	cfg.WebhookWorkerCount = envInt("WEBHOOK_WORKER_COUNT", 16)
	cfg.WebhookQueueSize = envInt("WEBHOOK_QUEUE_SIZE", 1000)
	cfg.WebhookEnqueueTimeout = envDuration("WEBHOOK_ENQUEUE_TIMEOUT", 50*time.Millisecond)
	cfg.WebhookHandlerTimeout = envDuration("WEBHOOK_HANDLER_TIMEOUT", 120*time.Second)
	cfg.WebhookDedupTTL = envDuration("WEBHOOK_DEDUP_TTL", 60*time.Second)
	cfg.WebhookDedupTimeout = envDuration("WEBHOOK_DEDUP_TIMEOUT", 200*time.Millisecond)
	cfg.WebhookMaxBodyBytes = envInt64("WEBHOOK_MAX_BODY_BYTES", 64<<10)
}

func applyBotClientTimeoutEnvConfig(cfg *Config) {
	cfg.IrisClientTimeout = envDuration("IRIS_CLIENT_TIMEOUT", 10*time.Second)
	cfg.IrisDialTimeout = envDuration("IRIS_DIAL_TIMEOUT", 3*time.Second)
	cfg.IrisResponseHeaderTimeout = envDuration("IRIS_RESPONSE_HEADER_TIMEOUT", 10*time.Second)
	cfg.IrisIdleConnTimeout = envDuration("IRIS_IDLE_CONN_TIMEOUT", 90*time.Second)
	cfg.CLIProxyTimeout = envDuration("CLIPROXY_TIMEOUT", time.Minute)
	cfg.GeminiVisionTimeout = envDuration("GEMINI_VISION_TIMEOUT", 45*time.Second)
	cfg.LawKeywordExtractionTimeout = envDuration("LAW_KEYWORD_EXTRACTION_TIMEOUT", cfg.CLIProxyTimeout)
	cfg.CLIProxyDialTimeout = envDuration("CLIPROXY_DIAL_TIMEOUT", 3*time.Second)
	cfg.CLIProxyResponseHeaderTimeout = envDuration("CLIPROXY_RESPONSE_HEADER_TIMEOUT", 5*time.Second)
	cfg.CLIProxyIdleConnTimeout = envDuration("CLIPROXY_IDLE_CONN_TIMEOUT", 90*time.Second)
	cfg.CLIProxyStreamTimeout = envDuration("CLIPROXY_STREAM_TIMEOUT", 3*time.Minute)
	cfg.StreamNotifyFirstDelay = envDuration("STREAM_NOTIFY_FIRST_DELAY", 10*time.Second)
	cfg.StreamNotifySecondDelay = envDuration("STREAM_NOTIFY_SECOND_DELAY", 40*time.Second)
}

func applyMemoryRuntimeEnvConfig(cfg *Config) {
	applyMemoryGeminiEnvConfig(cfg)
	applyMemoryDatabaseEnvConfig(cfg)
	applyMemorySearchEnvConfig(cfg)
	applyMemoryIndexingEnvConfig(cfg)
	applyMemoryClientTimeoutEnvConfig(cfg)
}

func applyMemoryGeminiEnvConfig(cfg *Config) {
	cfg.GeminiAPIKey = envOrFile("GEMINI_APIKEY", "")
	if strings.TrimSpace(cfg.GeminiAPIKey) == "" {
		cfg.GeminiAPIKey = envOrFile("GEMINI_API_KEY", "")
	}

	cfg.GCPProject = env("GCP_PROJECT", "")
	cfg.GCPLocation = env("GCP_LOCATION", "us-central1")
	cfg.GCPIndexLocation = env("MEMORY_INDEX_LOCATION", "global")
	cfg.GCPImageLocation = env("GCP_IMAGE_LOCATION", "global")
	cfg.GeminiIndexModel = env("MEMORY_INDEX_MODEL", "gemini-3.1-flash-lite-preview")
	cfg.GeminiEmbeddingModel = env("MEMORY_EMBED_MODEL", "gemini-embedding-2-preview")
	cfg.GeminiEmbeddingDim = envInt("MEMORY_EMBED_DIM", 1536)
	cfg.GeminiVisionModel = env("GEMINI_VISION_MODEL", "gemini-3.1-pro-preview")
	cfg.GeminiImageGenModel = env("GEMINI_IMAGE_GEN_MODEL", "gemini-3.1-flash-image-preview")
	cfg.GeminiImageAPIKey = cfg.GeminiAPIKey

	cfg.GeminiImageFallbackModel = env("GEMINI_IMAGE_FALLBACK_MODEL", "gemini-3-pro-image-preview")
}

func applyMemoryDatabaseEnvConfig(cfg *Config) {
	cfg.DatabaseURL = envOrFile("DATABASE_URL", "")
	cfg.DatabaseBootstrapEnabled = envBool("DATABASE_BOOTSTRAP_ENABLED", false)
	cfg.DatabaseMaxOpenConns = envInt("DATABASE_MAX_OPEN_CONNS", 20)
	cfg.DatabaseMaxIdleConns = envInt("DATABASE_MAX_IDLE_CONNS", 10)
	cfg.DatabaseConnMaxLifetime = envDuration("DATABASE_CONN_MAX_LIFETIME", time.Hour)
	cfg.DatabaseConnMaxIdleTime = envDuration("DATABASE_CONN_MAX_IDLE_TIME", 15*time.Minute)
}

func applyMemorySearchEnvConfig(cfg *Config) {
	cfg.MemoryTopK = envInt("MEMORY_TOP_K", 5)
	cfg.MemoryMinScore = envFloat("MEMORY_MIN_SCORE", 0.25)
	cfg.MemoryContextLimit = envInt("MEMORY_CONTEXT_LIMIT", 3)
	cfg.MemoryScoreSemanticWeight = envFloat("MEMORY_SCORE_SEMANTIC_WEIGHT", 0.8)
	cfg.MemoryScoreImportanceWeight = envFloat("MEMORY_SCORE_IMPORTANCE_WEIGHT", 0.15)
	cfg.MemoryScoreFreshnessWeight = envFloat("MEMORY_SCORE_FRESHNESS_WEIGHT", 0.05)
	cfg.MemoryFreshnessHalfLife = envDuration("MEMORY_FRESHNESS_HALF_LIFE", 30*24*time.Hour)
	cfg.MemorySearchCandidateMultiplier = envInt("MEMORY_SEARCH_CANDIDATE_MULTIPLIER", 8)
	cfg.MemoryHNSWEFSearch = envInt("MEMORY_HNSW_EF_SEARCH", 100)
	cfg.MemoryHNSWIterativeScan = strings.TrimSpace(os.Getenv("MEMORY_HNSW_ITERATIVE_SCAN"))
}

func applyMemoryIndexingEnvConfig(cfg *Config) {
	cfg.IndexingTimeout = envDuration("MEMORY_INDEX_TIMEOUT", 20*time.Second)
	cfg.MemoryIndexWorkers = envInt("MEMORY_INDEX_WORKERS", 4)
	cfg.MemoryIndexQueueSize = envInt("MEMORY_INDEX_QUEUE_SIZE", 256)
	cfg.MemoryIndexRateLimit = envFloat("MEMORY_INDEX_RATE_LIMIT", 0)
	cfg.MemoryIndexRateBurst = envInt("MEMORY_INDEX_RATE_BURST", 1)
}

func applyMemoryClientTimeoutEnvConfig(cfg *Config) {
	cfg.GeminiTimeout = envDuration("GEMINI_TIMEOUT", 20*time.Second)
}

func applyRoleDefaults(cfg *Config, role string) {
	if strings.TrimSpace(os.Getenv("OTEL_SERVICE_NAME")) == "" && role == "memory" {
		cfg.OTelServiceName = "chat-bot-go-kakao-memory"
	}

	if strings.TrimSpace(os.Getenv("LOG_FILE")) == "" && role == "memory" {
		cfg.LogFile = "memory-service.log"
	}
}
