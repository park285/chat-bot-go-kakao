package config

import (
	"errors"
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

	value, err := envutil.StringOrSecretFile(key)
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

	if err := applySharedPromptAndGuardEnvConfig(cfg); err != nil {
		return fmt.Errorf("apply shared prompt and guard env config: %w", err)
	}

	if err := applySharedServerTimeoutEnvConfig(cfg); err != nil {
		return fmt.Errorf("apply shared server timeout env config: %w", err)
	}

	return nil
}

func applySharedBaseEnvConfig(cfg *Config) error {
	cfg.LogFormat = envutil.String("LOG_FORMAT", "json")
	cfg.LogDir = envutil.String("LOG_DIR", "logs")
	cfg.LogFile = envutil.String("LOG_FILE", "bot.log")
	cfg.OTelServiceName = envutil.String("OTEL_SERVICE_NAME", "chat-bot-go-kakao")
	cfg.OTelServiceVersion = envutil.String("OTEL_SERVICE_VERSION", "")
	cfg.OTelEnvironment = envutil.String("OTEL_ENVIRONMENT", "")
	cfg.OTelExporterEndpoint = envutil.String("OTEL_EXPORTER_OTLP_ENDPOINT", "")
	cfg.MetricsListenAddr = envutil.String("CHATBOTGO_METRICS_ADDR", "")
	cfg.PprofListenAddr = envutil.String("CHATBOTGO_PPROF_ADDR", "")

	if err := errors.Join(
		loadEnvInto(envutil.IntE, "SERVER_PORT", 30001, &cfg.ServerPort),
		loadEnvInto(envutil.IntE, "LOG_MAX_SIZE_MB", 5, &cfg.LogMaxSizeMB),
		loadEnvInto(envutil.IntE, "LOG_MAX_BACKUPS", 5, &cfg.LogMaxBackups),
		loadEnvInto(envutil.IntE, "LOG_MAX_AGE_DAYS", 30, &cfg.LogMaxAgeDays),
		loadEnvInto(envutil.BoolE, "LOG_COMPRESS", true, &cfg.LogCompress),
		loadEnvInto(envutil.BoolE, "OTEL_EXPORTER_OTLP_INSECURE", false, &cfg.OTelExporterInsecure),
		loadEnvInto(envutil.FloatE, "OTEL_TRACE_SAMPLE_RATIO", 0.1, &cfg.OTelTraceSampleRatio),
		loadEnvInto(envutil.BoolE, "METRICS_ENABLED", false, &cfg.MetricsEnabled),
		loadEnvInto(envutil.BoolE, "METRICS_PUBLIC_ENABLED", false, &cfg.MetricsPublicEnabled),
		loadEnvInto(envutil.BoolE, "CHATBOTGO_METRICS_ALLOW_NON_LOOPBACK", false, &cfg.MetricsAllowNonLoopback),
		loadEnvInto(envutil.BoolE, "CHATBOTGO_PPROF_ALLOW_NON_LOOPBACK", false, &cfg.PprofAllowNonLoopback),
		loadEnvInto(envutil.BoolE, "READY_RUNTIME_PUBLIC", false, &cfg.ReadyRuntimePublic),
		// warmer는 TTL/2마다 Valkey·Iris /ready·DB 두 풀을 확인한다. 1초 기본값은 유휴 상태에서도 초당 약 4회의
		// DB ping과 2회의 Iris 호출을 만들었고, 실패 평가가 READY_TIMEOUT(4초)까지 걸리면 TTL보다 길어 캐시가
		// 다음 저장 전에 만료된다. 10초는 평가 시간 예산을 담고도 readiness 지연을 수 초로 유지한다.
		loadEnvInto(envutil.DurationE, "READY_CACHE_TTL", 10*time.Second, &cfg.ReadyCacheTTL),
		loadEnvInto(envutil.DurationE, "READY_TIMEOUT", 4*time.Second, &cfg.ReadyTimeout),
	); err != nil {
		return err
	}

	metricsAuthToken, err := secretFileOnly("CHATBOTGO_METRICS_AUTH_TOKEN")
	if err != nil {
		return fmt.Errorf("load CHATBOTGO_METRICS_AUTH_TOKEN: %w", err)
	}

	cfg.MetricsAuthToken = metricsAuthToken

	return nil
}

func applySharedAdminEnvConfig(cfg *Config) error {
	if err := errors.Join(
		loadEnvInto(envutil.BoolE, "ADMIN_ENABLED", false, &cfg.AdminEnabled),
		loadEnvInto(envutil.IntE, "ADMIN_RATE_LIMIT", 60, &cfg.AdminRateLimit),
		loadEnvInto(envutil.DurationE, "ADMIN_RATE_WINDOW", time.Minute, &cfg.AdminRateWindow),
		loadEnvInto(envutil.IntE, "ADMIN_AUDIT_MAX_ENTRIES", 500, &cfg.AdminAuditMaxEntries),
		loadEnvInto(envutil.DurationE, "ADMIN_AUDIT_RETENTION", 30*24*time.Hour, &cfg.AdminAuditRetention),
	); err != nil {
		return err
	}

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
	adminUserIDs, err := listOrSecretFile("ADMIN_USER_IDS")
	if err != nil {
		return sharedAccessControlConfig{}, fmt.Errorf("load ADMIN_USER_IDS: %w", err)
	}

	adminUserRoles, err := envutil.Map("ADMIN_USER_ROLES")
	if err != nil {
		return sharedAccessControlConfig{}, fmt.Errorf("load ADMIN_USER_ROLES: %w", err)
	}

	adminRoomIDs, err := listOrSecretFile("ADMIN_ROOM_IDS")
	if err != nil {
		return sharedAccessControlConfig{}, fmt.Errorf("load ADMIN_ROOM_IDS: %w", err)
	}

	bannedUserIDs, err := listOrSecretFile("BANNED_USER_IDS")
	if err != nil {
		return sharedAccessControlConfig{}, fmt.Errorf("load BANNED_USER_IDS: %w", err)
	}

	bannedRoomIDs, err := listOrSecretFile("BANNED_ROOM_IDS")
	if err != nil {
		return sharedAccessControlConfig{}, fmt.Errorf("load BANNED_ROOM_IDS: %w", err)
	}

	acl, err := loadSharedRoomDisplayEnvConfig()
	if err != nil {
		return sharedAccessControlConfig{}, fmt.Errorf("load room display config: %w", err)
	}

	acl.adminUserIDs = adminUserIDs
	acl.adminUserRoles = adminUserRoles
	acl.adminRoomIDs = adminRoomIDs
	acl.bannedUserIDs = bannedUserIDs
	acl.bannedRoomIDs = bannedRoomIDs

	return acl, nil
}

func loadSharedRoomDisplayEnvConfig() (sharedAccessControlConfig, error) {
	designatedUserNames, err := envutil.Map("DESIGNATED_USER_NAMES")
	if err != nil {
		return sharedAccessControlConfig{}, fmt.Errorf("load DESIGNATED_USER_NAMES: %w", err)
	}

	if invalid := countNonRoomScopedKeys(designatedUserNames); invalid > 0 {
		return sharedAccessControlConfig{}, fmt.Errorf("load DESIGNATED_USER_NAMES: %d of %d entries are not roomID/userID keys", invalid, len(designatedUserNames))
	}

	nicknameHistoryDisplayLimits, err := orderedMapEntriesOrSecretFile("NICKNAME_HISTORY_DISPLAY_LIMITS")
	if err != nil {
		return sharedAccessControlConfig{}, fmt.Errorf("load NICKNAME_HISTORY_DISPLAY_LIMITS: %w", err)
	}

	for index, entry := range nicknameHistoryDisplayLimits {
		if !roomScopedKey(entry.key) {
			return sharedAccessControlConfig{}, fmt.Errorf("load NICKNAME_HISTORY_DISPLAY_LIMITS: entry #%d of %d: key is not roomID/userID", index+1, len(nicknameHistoryDisplayLimits))
		}
	}

	limits, err := positiveIntMap(nicknameHistoryDisplayLimits)
	if err != nil {
		return sharedAccessControlConfig{}, fmt.Errorf("load NICKNAME_HISTORY_DISPLAY_LIMITS: %w", err)
	}

	return sharedAccessControlConfig{
		designatedUserNames:          designatedUserNames,
		nicknameHistoryDisplayLimits: limits,
	}, nil
}

// roomScopedKey는 방별 표시 설정의 key가 roomID/userID이고 두 부분이 모두 비어 있지 않은지 본다.
// 방 격리 전 전역 key(userID)는 runtime이 조용히 버리던 형식이라 config 로드에서 거절한다.
// T18(2026-09-26)에서 운영 DESIGNATED_USER_NAMES·NICKNAME_HISTORY_DISPLAY_LIMITS 전 항목이 이 형식임을 확인했다.
// 오류에는 사용자 식별자를 싣지 않고 위치나 개수만 싣는다.
func roomScopedKey(key string) bool {
	roomID, userID, ok := strings.Cut(strings.TrimSpace(key), "/")

	return ok && strings.TrimSpace(roomID) != "" && strings.TrimSpace(userID) != ""
}

func countNonRoomScopedKeys(entries map[string]string) int {
	invalid := 0

	for key := range entries {
		if !roomScopedKey(key) {
			invalid++
		}
	}

	return invalid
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
	valkeyURL, err := envutil.StringOrSecretFile("VALKEY_URL")
	if err != nil {
		return fmt.Errorf("load VALKEY_URL: %w", err)
	}

	cfg.ValkeyURL = valkeyURL

	return loadEnvInto(envutil.BoolE, "VALKEY_DISABLE_CACHE", true, &cfg.ValkeyDisableCache)
}

func applySharedPromptAndGuardEnvConfig(cfg *Config) error {
	cfg.PromptsPath = envutil.String("PROMPTS_PATH", "configs/prompts.ko.yml")
	cfg.PersonasPath = envutil.String("PERSONAS_PATH", "configs/personas.yml")
	cfg.SkillsDir = envutil.String("SKILLS_DIR", "configs/skills")
	cfg.ResponseSchemaDir = envutil.String("RESPONSE_SCHEMA_DIR", "configs/schemas")
	cfg.UILabelsPath = envutil.String("UI_LABELS_PATH", "configs/ui_labels.yml")
	cfg.ResponseRendererPath = envutil.String("RESPONSE_RENDERER_PATH", "configs/response_renderer.yml")
	cfg.GuardRulepacksDir = cleanOptionalPath(envutil.String("GUARD_RULEPACKS_DIR", ""))

	return errors.Join(
		loadEnvInto(envutil.BoolE, "GUARD_ENABLED", true, &cfg.GuardEnabled),
		loadEnvInto(envutil.IntE, "GUARD_CACHE_SIZE", 10000, &cfg.GuardCacheSize),
		loadEnvInto(envutil.DurationE, "GUARD_CACHE_TTL", time.Hour, &cfg.GuardCacheTTL),
		loadEnvInto(envutil.BoolE, "GUARD_ESCALATION_ENABLED", false, &cfg.GuardEscalationEnabled),
		loadEnvInto(envutil.DurationE, "GUARD_ESCALATION_WINDOW", time.Minute, &cfg.GuardEscalationWindow),
		loadEnvInto(envutil.IntE, "GUARD_ESCALATION_THRESHOLD", 5, &cfg.GuardEscalationThreshold),
		loadEnvInto(envutil.DurationE, "GUARD_ESCALATION_BASE_MUTE", 5*time.Minute, &cfg.GuardEscalationBaseMute),
		loadEnvInto(envutil.DurationE, "GUARD_ESCALATION_MAX_MUTE", time.Hour, &cfg.GuardEscalationMaxMute),
	)
}

func cleanOptionalPath(value string) string {
	value = strings.TrimSpace(value)
	if value == "" {
		return ""
	}

	return filepath.Clean(value)
}

func applySharedServerTimeoutEnvConfig(cfg *Config) error {
	return errors.Join(
		loadEnvInto(envutil.DurationE, "HTTP_READ_HEADER_TIMEOUT", 5*time.Second, &cfg.HTTPReadHeaderTimeout),
		loadEnvInto(envutil.DurationE, "HTTP_READ_TIMEOUT", 30*time.Second, &cfg.HTTPReadTimeout),
		loadEnvInto(envutil.DurationE, "HTTP_WRITE_TIMEOUT", 130*time.Second, &cfg.HTTPWriteTimeout),
		loadEnvInto(envutil.DurationE, "HTTP_IDLE_TIMEOUT", 120*time.Second, &cfg.HTTPIdleTimeout),
		loadEnvInto(envutil.DurationE, "HTTP_SHUTDOWN_TIMEOUT", 10*time.Second, &cfg.HTTPShutdownTimeout),
	)
}
