package config

import (
	"path/filepath"
	"strconv"
	"strings"
	"time"

	"github.com/park285/shared-go/pkg/envutil"
)

func applySharedRuntimeEnvConfig(cfg *Config) {
	applySharedBaseEnvConfig(cfg)
	applySharedAdminEnvConfig(cfg)
	applySharedStorageEnvConfig(cfg)
	applySharedPromptAndGuardEnvConfig(cfg)
	applySharedWebSearchEnvConfig(cfg)
	applySharedServerTimeoutEnvConfig(cfg)
}

func applySharedBaseEnvConfig(cfg *Config) {
	cfg.ServerPort = envutil.Int("SERVER_PORT", 30001)
	cfg.LogFormat = envutil.String("LOG_FORMAT", "json")
	cfg.LogDir = envutil.String("LOG_DIR", "logs")
	cfg.LogFile = envutil.String("LOG_FILE", "bot.log")
	cfg.LogMaxSizeMB = envutil.Int("LOG_MAX_SIZE_MB", 5)
	cfg.LogMaxBackups = envutil.Int("LOG_MAX_BACKUPS", 5)
	cfg.LogMaxAgeDays = envutil.Int("LOG_MAX_AGE_DAYS", 30)
	cfg.LogCompress = envutil.Bool("LOG_COMPRESS", true)
	cfg.OTelServiceName = envutil.String("OTEL_SERVICE_NAME", "chat-bot-go-kakao")
	cfg.OTelServiceVersion = envutil.String("OTEL_SERVICE_VERSION", "")
	cfg.OTelEnvironment = envutil.String("OTEL_ENVIRONMENT", "")
	cfg.OTelExporterEndpoint = envutil.String("OTEL_EXPORTER_OTLP_ENDPOINT", "")
	cfg.OTelExporterInsecure = envutil.Bool("OTEL_EXPORTER_OTLP_INSECURE", false)
	cfg.OTelTraceSampleRatio = envutil.Float("OTEL_TRACE_SAMPLE_RATIO", 0.1)
	cfg.MetricsEnabled = envutil.Bool("METRICS_ENABLED", false)
	cfg.MetricsPublicEnabled = envutil.Bool("METRICS_PUBLIC_ENABLED", false)
	cfg.MetricsListenAddr = envutil.String("CHATBOTGO_METRICS_ADDR", "")
	cfg.MetricsAllowNonLoopback = envutil.Bool("CHATBOTGO_METRICS_ALLOW_NON_LOOPBACK", false)
	cfg.MetricsAuthToken = envutil.StringOrFile("CHATBOTGO_METRICS_AUTH_TOKEN", "")
	cfg.PprofListenAddr = envutil.String("CHATBOTGO_PPROF_ADDR", "")
	cfg.PprofAllowNonLoopback = envutil.Bool("CHATBOTGO_PPROF_ALLOW_NON_LOOPBACK", false)
	cfg.ReadyRuntimePublic = envutil.Bool("READY_RUNTIME_PUBLIC", false)
	cfg.ReadyCacheTTL = envutil.Duration("READY_CACHE_TTL", time.Second)
	cfg.ReadyTimeout = envutil.Duration("READY_TIMEOUT", 4*time.Second)
}

func applySharedAdminEnvConfig(cfg *Config) {
	cfg.AdminEnabled = envutil.Bool("ADMIN_ENABLED", false)
	cfg.AdminToken = envutil.StringOrFile("ADMIN_TOKEN", "")
	cfg.AdminUserIDs = envutil.List("ADMIN_USER_IDS")
	cfg.AdminUserRoles = envutil.Map("ADMIN_USER_ROLES")
	cfg.AdminRoomIDs = envutil.List("ADMIN_ROOM_IDS")
	cfg.BannedUserIDs = envutil.List("BANNED_USER_IDS")
	cfg.BannedRoomIDs = envutil.List("BANNED_ROOM_IDS")
	cfg.DesignatedUserNames = envutil.Map("DESIGNATED_USER_NAMES")
	cfg.NicknameHistoryDisplayLimits = positiveIntMap(envutil.Map("NICKNAME_HISTORY_DISPLAY_LIMITS"))
	cfg.ImageThreadGraftReady = envutil.Bool("IMAGE_THREAD_GRAFT_READY", false)
	cfg.PlaintextRenderEnabled = envutil.Bool("PLAINTEXT_RENDER_ENABLED", false)
	cfg.LongTermMemoryEnabled = envutil.Bool("LONG_TERM_MEMORY_ENABLED", false)
	cfg.AdminRateLimit = envutil.Int("ADMIN_RATE_LIMIT", 60)
	cfg.AdminRateWindow = envutil.Duration("ADMIN_RATE_WINDOW", time.Minute)
	cfg.AdminAuditMaxEntries = envutil.Int("ADMIN_AUDIT_MAX_ENTRIES", 500)
	cfg.AdminAuditRetention = envutil.Duration("ADMIN_AUDIT_RETENTION", 30*24*time.Hour)
}

func applySharedWebSearchEnvConfig(cfg *Config) {
	cfg.WebSearchMode = strings.ToLower(strings.TrimSpace(envutil.String("WEB_SEARCH_MODE", WebSearchModeDisabled)))
	cfg.WebSearchDecisionTimeout = envutil.Duration("WEB_SEARCH_DECISION_TIMEOUT", 3*time.Second)
	cfg.WebSearchResearchTimeout = envutil.Duration("WEB_SEARCH_RESEARCH_TIMEOUT", 15*time.Second)
}

func positiveIntMap(values map[string]string) map[string]int {
	if len(values) == 0 {
		return nil
	}

	out := make(map[string]int, len(values))
	for key, raw := range values {
		key = strings.TrimSpace(key)

		value, err := strconv.Atoi(strings.TrimSpace(raw))

		if key == "" || err != nil || value <= 0 {
			continue
		}

		out[key] = value
	}

	if len(out) == 0 {
		return nil
	}

	return out
}

func applySharedStorageEnvConfig(cfg *Config) {
	cfg.ValkeyURL = envutil.StringOrFile("VALKEY_URL", "redis://127.0.0.1:6379/0")
	cfg.ValkeyDisableCache = envutil.Bool("VALKEY_DISABLE_CACHE", true)
}

func applySharedPromptAndGuardEnvConfig(cfg *Config) {
	cfg.PromptsPath = envutil.String("PROMPTS_PATH", "configs/prompts.ko.yml")
	cfg.PromptsStructuredOutputs = envutil.Bool("PROMPTS_STRUCTURED_OUTPUTS", true)
	cfg.ResponseSchemaDir = envutil.String("RESPONSE_SCHEMA_DIR", "configs/schemas")
	cfg.UILabelsPath = envutil.String("UI_LABELS_PATH", "configs/ui_labels.yml")
	cfg.ResponseRendererPath = envutil.String("RESPONSE_RENDERER_PATH", "configs/response_renderer.yml")
	cfg.UserTemplatesDir = envutil.String("USER_TEMPLATES_DIR", "configs/user_templates")
	cfg.GuardEnabled = envutil.Bool("GUARD_ENABLED", true)
	cfg.GuardRulepacksDir = cleanOptionalPath(envutil.String("GUARD_RULEPACKS_DIR", ""))
	cfg.GuardCacheSize = envutil.Int("GUARD_CACHE_SIZE", 10000)
	cfg.GuardCacheTTL = envutil.Duration("GUARD_CACHE_TTL", time.Hour)
	cfg.GuardEscalationEnabled = envutil.Bool("GUARD_ESCALATION_ENABLED", false)
	cfg.GuardEscalationWindow = envutil.Duration("GUARD_ESCALATION_WINDOW", time.Minute)
	cfg.GuardEscalationThreshold = envutil.Int("GUARD_ESCALATION_THRESHOLD", 5)
	cfg.GuardEscalationBaseMute = envutil.Duration("GUARD_ESCALATION_BASE_MUTE", 5*time.Minute)
	cfg.GuardEscalationMaxMute = envutil.Duration("GUARD_ESCALATION_MAX_MUTE", time.Hour)
}

func cleanOptionalPath(value string) string {
	value = strings.TrimSpace(value)
	if value == "" {
		return ""
	}

	return filepath.Clean(value)
}

func applySharedServerTimeoutEnvConfig(cfg *Config) {
	cfg.HTTPReadHeaderTimeout = envutil.Duration("HTTP_READ_HEADER_TIMEOUT", 5*time.Second)
	cfg.HTTPReadTimeout = envutil.Duration("HTTP_READ_TIMEOUT", 30*time.Second)
	cfg.HTTPWriteTimeout = envutil.Duration("HTTP_WRITE_TIMEOUT", 130*time.Second)
	cfg.HTTPIdleTimeout = envutil.Duration("HTTP_IDLE_TIMEOUT", 120*time.Second)
	cfg.HTTPShutdownTimeout = envutil.Duration("HTTP_SHUTDOWN_TIMEOUT", 10*time.Second)
	cfg.WorkerShutdownTimeout = envutil.Duration("WORKER_SHUTDOWN_TIMEOUT", 30*time.Second)
}
