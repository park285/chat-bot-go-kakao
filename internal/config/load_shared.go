package config

import (
	"fmt"
	"os"
	"path/filepath"
	"strconv"
	"strings"
	"time"

	"github.com/park285/shared-go/v2/pkg/envutil"
)

func secretFileOnly(key string) (string, error) {
	// envutil은 file 전용 reader를 export하지 않는다. inline 값을 먼저 거부해야
	// StringOrSecretFile의 inline 분기가 죽고 hardening된 *_FILE 경로만 남는다.
	if strings.TrimSpace(os.Getenv(key)) != "" {
		return "", fmt.Errorf("%s must be provided through %s_FILE; inline values are not accepted", key, key)
	}

	value, err := envutil.StringOrSecretFile(key, "")
	if err != nil {
		return "", fmt.Errorf("resolve %s_FILE: %w", key, err)
	}

	return value, nil
}

func applySharedRuntimeEnvConfig(cfg *Config) error {
	if err := applySharedBaseEnvConfig(cfg); err != nil {
		return fmt.Errorf("apply shared base env config: %w", err)
	}

	if err := applySharedAdminEnvConfig(cfg); err != nil {
		return fmt.Errorf("apply shared admin env config: %w", err)
	}

	if err := applySharedStorageEnvConfig(cfg); err != nil {
		return fmt.Errorf("apply shared storage env config: %w", err)
	}

	applySharedPromptAndGuardEnvConfig(cfg)
	applySharedServerTimeoutEnvConfig(cfg)

	return nil
}

func applySharedBaseEnvConfig(cfg *Config) error {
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

	metricsAuthToken, err := secretFileOnly("CHATBOTGO_METRICS_AUTH_TOKEN")
	if err != nil {
		return fmt.Errorf("load CHATBOTGO_METRICS_AUTH_TOKEN: %w", err)
	}

	cfg.MetricsAuthToken = metricsAuthToken
	cfg.PprofListenAddr = envutil.String("CHATBOTGO_PPROF_ADDR", "")
	cfg.PprofAllowNonLoopback = envutil.Bool("CHATBOTGO_PPROF_ALLOW_NON_LOOPBACK", false)
	cfg.ReadyRuntimePublic = envutil.Bool("READY_RUNTIME_PUBLIC", false)
	cfg.ReadyCacheTTL = envutil.Duration("READY_CACHE_TTL", time.Second)
	cfg.ReadyTimeout = envutil.Duration("READY_TIMEOUT", 4*time.Second)

	return nil
}

func applySharedAdminEnvConfig(cfg *Config) error {
	cfg.AdminEnabled = envutil.Bool("ADMIN_ENABLED", false)

	adminToken, err := secretFileOnly("ADMIN_TOKEN")
	if err != nil {
		return fmt.Errorf("load ADMIN_TOKEN: %w", err)
	}

	cfg.AdminToken = adminToken

	acl, err := loadSharedAccessControlEnvConfig()
	if err != nil {
		return fmt.Errorf("load access control config: %w", err)
	}

	applySharedAccessControlConfig(cfg, acl)

	cfg.ImageThreadGraftReady = envutil.Bool("IMAGE_THREAD_GRAFT_READY", false)
	cfg.PlaintextRenderEnabled = envutil.Bool("PLAINTEXT_RENDER_ENABLED", false)
	cfg.AdminRateLimit = envutil.Int("ADMIN_RATE_LIMIT", 60)
	cfg.AdminRateWindow = envutil.Duration("ADMIN_RATE_WINDOW", time.Minute)
	cfg.AdminAuditMaxEntries = envutil.Int("ADMIN_AUDIT_MAX_ENTRIES", 500)
	cfg.AdminAuditRetention = envutil.Duration("ADMIN_AUDIT_RETENTION", 30*24*time.Hour)

	return nil
}

type sharedAccessControlConfig struct {
	adminUserIDs                 []string
	adminUserRoles               map[string]string
	adminRoomIDs                 []string
	bannedUserIDs                []string
	bannedRoomIDs                []string
	designatedUserNames          map[string]string
	nicknameHistoryDisplayLimits map[string]int
}

// 한 항목이라도 실패하면 cfg를 건드리지 않아야 ACL이 반쯤 비어 뜨는 상태가 생기지 않는다.
func applySharedAccessControlConfig(cfg *Config, acl sharedAccessControlConfig) {
	cfg.AdminUserIDs = acl.adminUserIDs
	cfg.AdminUserRoles = acl.adminUserRoles
	cfg.AdminRoomIDs = acl.adminRoomIDs
	cfg.BannedUserIDs = acl.bannedUserIDs
	cfg.BannedRoomIDs = acl.bannedRoomIDs
	cfg.DesignatedUserNames = acl.designatedUserNames
	cfg.NicknameHistoryDisplayLimits = acl.nicknameHistoryDisplayLimits
}

func loadSharedAccessControlEnvConfig() (sharedAccessControlConfig, error) {
	adminUserIDs, err := listOrSecretFile("ADMIN_USER_IDS", "")
	if err != nil {
		return sharedAccessControlConfig{}, fmt.Errorf("load ADMIN_USER_IDS: %w", err)
	}

	adminUserRoleEntries, err := mapOrSecretFile("ADMIN_USER_ROLES")
	if err != nil {
		return sharedAccessControlConfig{}, fmt.Errorf("load ADMIN_USER_ROLES: %w", err)
	}

	adminRoomIDs, err := listOrSecretFile("ADMIN_ROOM_IDS", "")
	if err != nil {
		return sharedAccessControlConfig{}, fmt.Errorf("load ADMIN_ROOM_IDS: %w", err)
	}

	bannedUserIDs, err := listOrSecretFile("BANNED_USER_IDS", "")
	if err != nil {
		return sharedAccessControlConfig{}, fmt.Errorf("load BANNED_USER_IDS: %w", err)
	}

	bannedRoomIDs, err := listOrSecretFile("BANNED_ROOM_IDS", "")
	if err != nil {
		return sharedAccessControlConfig{}, fmt.Errorf("load BANNED_ROOM_IDS: %w", err)
	}

	acl, err := loadSharedRoomDisplayEnvConfig()
	if err != nil {
		return sharedAccessControlConfig{}, fmt.Errorf("load room display config: %w", err)
	}

	acl.adminUserIDs = adminUserIDs
	acl.adminUserRoles = envMapFromEntries(adminUserRoleEntries)
	acl.adminRoomIDs = adminRoomIDs
	acl.bannedUserIDs = bannedUserIDs
	acl.bannedRoomIDs = bannedRoomIDs

	return acl, nil
}

func loadSharedRoomDisplayEnvConfig() (sharedAccessControlConfig, error) {
	designatedUserNames, err := mapOrSecretFile("DESIGNATED_USER_NAMES")
	if err != nil {
		return sharedAccessControlConfig{}, fmt.Errorf("load DESIGNATED_USER_NAMES: %w", err)
	}

	nicknameHistoryDisplayLimits, err := mapOrSecretFile("NICKNAME_HISTORY_DISPLAY_LIMITS")
	if err != nil {
		return sharedAccessControlConfig{}, fmt.Errorf("load NICKNAME_HISTORY_DISPLAY_LIMITS: %w", err)
	}

	limits, err := positiveIntMap(nicknameHistoryDisplayLimits)
	if err != nil {
		return sharedAccessControlConfig{}, fmt.Errorf("load NICKNAME_HISTORY_DISPLAY_LIMITS: %w", err)
	}

	return sharedAccessControlConfig{
		designatedUserNames:          envMapFromEntries(designatedUserNames),
		nicknameHistoryDisplayLimits: limits,
	}, nil
}

func positiveIntMap(entries []envMapEntry) (map[string]int, error) {
	var out map[string]int

	for index, entry := range entries {
		value, err := strconv.Atoi(strings.TrimSpace(entry.value))
		if err != nil || value <= 0 {
			return nil, fmt.Errorf("entry #%d of %d: value is not a positive integer", index+1, len(entries))
		}

		if out == nil {
			out = make(map[string]int, len(entries))
		}

		out[entry.key] = value
	}

	return out, nil
}

// inline 수용은 deploy/compose/infra.yml의 valkey가 --requirepass 없이 뜨는 것에 의존한다.
// 그 옵션을 켜면 VALKEY_URL이 크리덴셜을 싣게 되므로 그 시점에 secretFileOnly로 옮겨야 한다.
func applySharedStorageEnvConfig(cfg *Config) error {
	valkeyURL, err := envutil.StringOrSecretFile("VALKEY_URL", "redis://127.0.0.1:6379/0")
	if err != nil {
		return fmt.Errorf("load VALKEY_URL: %w", err)
	}

	cfg.ValkeyURL = valkeyURL
	cfg.ValkeyDisableCache = envutil.Bool("VALKEY_DISABLE_CACHE", true)

	return nil
}

func applySharedPromptAndGuardEnvConfig(cfg *Config) {
	cfg.PromptsPath = envutil.String("PROMPTS_PATH", "configs/prompts.ko.yml")
	cfg.PersonasPath = envutil.String("PERSONAS_PATH", "configs/personas.yml")
	cfg.SkillsDir = envutil.String("SKILLS_DIR", "configs/skills")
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
}
