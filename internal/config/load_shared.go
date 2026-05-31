package config

import (
	"os"
	"path/filepath"
	"strings"
	"time"
)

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
	cfg.ReadyTimeout = envDuration("READY_TIMEOUT", 4*time.Second)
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
