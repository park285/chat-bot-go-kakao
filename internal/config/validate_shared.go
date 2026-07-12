package config

import (
	"fmt"
	"strings"
)

func (c *Config) validateShared() []string {
	problems := make([]string, 0, 24)

	problems = append(problems, c.validateSharedBase()...)
	problems = append(problems, c.validateSharedAdmin()...)

	return problems
}

func (c *Config) validateSharedBase() []string {
	var problems []string

	problems = appendMinInt(problems, c.ServerPort, 1, "SERVER_PORT must be positive")
	if c.LogFormat != "" && c.LogFormat != "json" && c.LogFormat != "text" {
		problems = append(problems, "LOG_FORMAT must be json or text")
	}

	problems = appendRequiredString(problems, strings.TrimSpace(c.LogDir), "LOG_DIR must not be empty")

	problems = appendRequiredString(problems, strings.TrimSpace(c.LogFile), "LOG_FILE must not be empty")

	problems = appendMinInt(problems, c.LogMaxSizeMB, 1, "LOG_MAX_SIZE_MB must be >= 1")
	problems = appendMinInt(problems, c.LogMaxBackups, 1, "LOG_MAX_BACKUPS must be >= 1")
	problems = appendMinInt(problems, c.LogMaxAgeDays, 1, "LOG_MAX_AGE_DAYS must be >= 1")

	if c.OTelExporterEndpoint != "" && c.OTelServiceName == "" {
		problems = append(problems, "OTEL_SERVICE_NAME is required when OTEL_EXPORTER_OTLP_ENDPOINT is set")
	}

	problems = appendFloatRange(problems, c.OTelTraceSampleRatio, 0, 1, "OTEL_TRACE_SAMPLE_RATIO must be between 0 and 1")
	if c.ReadyCacheTTL < 0 {
		problems = append(problems, "READY_CACHE_TTL must be >= 0")
	}

	if c.ReadyTimeout < 0 {
		problems = append(problems, "READY_TIMEOUT must be >= 0")
	}

	problems = appendPositiveDuration(problems, int64(c.HTTPReadHeaderTimeout), "HTTP_READ_HEADER_TIMEOUT must be > 0")
	problems = appendPositiveDuration(problems, int64(c.HTTPReadTimeout), "HTTP_READ_TIMEOUT must be > 0")
	problems = appendPositiveDuration(problems, int64(c.HTTPWriteTimeout), "HTTP_WRITE_TIMEOUT must be > 0")
	problems = appendPositiveDuration(problems, int64(c.HTTPIdleTimeout), "HTTP_IDLE_TIMEOUT must be > 0")
	problems = appendPositiveDuration(problems, int64(c.HTTPShutdownTimeout), "HTTP_SHUTDOWN_TIMEOUT must be > 0")

	problems = appendRequiredString(problems, c.ValkeyURL, "VALKEY_URL is required")

	problems = appendRequiredString(problems, c.PromptsPath, "PROMPTS_PATH is required")

	problems = c.validateWebSearch(problems)

	problems = c.validateGuardEscalation(problems)

	return problems
}

func (c *Config) validateWebSearch(problems []string) []string {
	mode := strings.TrimSpace(c.WebSearchMode)
	if mode == "" {
		mode = WebSearchModeDisabled
	}

	if mode != WebSearchModeDisabled && mode != WebSearchModeIsolated {
		problems = append(problems, "WEB_SEARCH_MODE must be disabled or isolated")
	}

	if mode == WebSearchModeIsolated && !c.GuardEnabled {
		problems = append(problems, "GUARD_ENABLED must be true when WEB_SEARCH_MODE=isolated")
	}

	if c.WebSearchResearchTimeout < 0 {
		problems = append(problems, "WEB_SEARCH_RESEARCH_TIMEOUT must be >= 0")
	}

	return problems
}

func (c *Config) validateGuardEscalation(problems []string) []string {
	if !c.GuardEscalationEnabled {
		return problems
	}

	problems = appendMinInt(problems, c.GuardEscalationThreshold, 1, "GUARD_ESCALATION_THRESHOLD must be >= 1")
	problems = appendPositiveDuration(problems, int64(c.GuardEscalationWindow), "GUARD_ESCALATION_WINDOW must be > 0")
	problems = appendPositiveDuration(problems, int64(c.GuardEscalationBaseMute), "GUARD_ESCALATION_BASE_MUTE must be > 0")
	problems = appendPositiveDuration(problems, int64(c.GuardEscalationMaxMute), "GUARD_ESCALATION_MAX_MUTE must be > 0")

	if c.GuardEscalationMaxMute < c.GuardEscalationBaseMute {
		problems = append(problems, "GUARD_ESCALATION_MAX_MUTE must be >= GUARD_ESCALATION_BASE_MUTE")
	}

	return problems
}

func (c *Config) validateSharedAdmin() []string {
	var problems []string

	problems = appendAdminRequirementProblems(problems, c.AdminEnabled, c.AdminToken, len(c.AdminUserIDs))
	problems = appendAdminRoleProblems(problems, c.AdminUserIDs, c.AdminUserRoles)

	problems = appendMinInt(problems, c.AdminRateLimit, 1, "ADMIN_RATE_LIMIT must be >= 1")
	problems = appendPositiveDuration(problems, int64(c.AdminRateWindow), "ADMIN_RATE_WINDOW must be > 0")
	problems = appendMinInt(problems, c.AdminAuditMaxEntries, 1, "ADMIN_AUDIT_MAX_ENTRIES must be >= 1")
	problems = appendPositiveDuration(problems, int64(c.AdminAuditRetention), "ADMIN_AUDIT_RETENTION must be > 0")

	return problems
}

func appendAdminRequirementProblems(problems []string, enabled bool, token string, userIDCount int) []string {
	if !enabled {
		return problems
	}

	if token == "" {
		problems = append(problems, "ADMIN_TOKEN is required when ADMIN_ENABLED is true")
	}

	if userIDCount == 0 {
		problems = append(problems, "ADMIN_USER_IDS is required when ADMIN_ENABLED is true")
	}

	return problems
}

func appendAdminRoleProblems(problems, userIDs []string, roles map[string]string) []string {
	if len(roles) == 0 {
		return problems
	}

	allowed := make(map[string]struct{}, len(userIDs))
	for _, id := range userIDs {
		allowed[strings.TrimSpace(id)] = struct{}{}
	}

	for userID, role := range roles {
		problems = appendSingleAdminRoleProblem(problems, allowed, userID, role)
	}

	return problems
}

func appendSingleAdminRoleProblem(problems []string, allowed map[string]struct{}, userID, role string) []string {
	if userID == "" {
		return append(problems, "ADMIN_USER_ROLES contains an empty userId")
	}

	if !validAdminRole(role) {
		return append(problems, fmt.Sprintf("ADMIN_USER_ROLES[%s] must be one of viewer, operator, admin", userID))
	}

	if _, ok := allowed[userID]; !ok {
		return append(problems, fmt.Sprintf("ADMIN_USER_ROLES[%s] requires userId to be present in ADMIN_USER_IDS", userID))
	}

	return problems
}
