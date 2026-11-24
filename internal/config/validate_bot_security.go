package config

import "strings"

func (c *Config) validateBotDiagnostics() []string {
	problems := c.validateBotMetricsExposure()

	if strings.TrimSpace(c.PprofListenAddr) != "" {
		trimmedToken := strings.TrimSpace(c.AdminToken)
		if trimmedToken == "" {
			problems = append(problems, "ADMIN_TOKEN is required when CHATBOTGO_PPROF_ADDR is set (pprof must be admin-authenticated)")
		} else if len(trimmedToken) < minAdminTokenBytes {
			problems = append(problems, "ADMIN_TOKEN must contain at least 32 bytes when CHATBOTGO_PPROF_ADDR is set")
		}

		if !isLoopbackBindAddr(c.PprofListenAddr) && !c.PprofAllowNonLoopback {
			problems = append(problems, "CHATBOTGO_PPROF_ADDR must bind to loopback (set CHATBOTGO_PPROF_ALLOW_NON_LOOPBACK=true to override)")
		}
	}

	return problems
}

func (c *Config) validateBotMetricsExposure() []string {
	const minMetricsAuthTokenBytes = 32

	if !c.MetricsEnabled {
		return nil
	}

	var problems []string

	tokenBytes := len(strings.TrimSpace(c.MetricsAuthToken))
	listenerEnabled := strings.TrimSpace(c.MetricsListenAddr) != ""

	if listenerEnabled && !isLoopbackBindAddr(c.MetricsListenAddr) && !c.MetricsAllowNonLoopback {
		problems = append(problems, "CHATBOTGO_METRICS_ADDR must bind to loopback (set CHATBOTGO_METRICS_ALLOW_NON_LOOPBACK=true to override)")
	}

	if listenerEnabled && tokenBytes < minMetricsAuthTokenBytes {
		problems = append(problems, "CHATBOTGO_METRICS_AUTH_TOKEN must contain at least 32 bytes when CHATBOTGO_METRICS_ADDR is set (/metrics is served on the dedicated metrics listener, loopback included)")
	}

	if c.MetricsPublicEnabled && tokenBytes < minMetricsAuthTokenBytes {
		problems = append(problems, "CHATBOTGO_METRICS_AUTH_TOKEN must contain at least 32 bytes when METRICS_PUBLIC_ENABLED=true (/metrics is served on the public webhook listener)")
	}

	return problems
}

const runtimeDatabaseConnBudget = 29

func (c *Config) validateBotImageQuota() []string {
	var problems []string

	if c.DrawEnabled && c.ImageQuotaDaily <= 0 && !c.ImageQuotaDisabled {
		problems = append(problems, "IMAGE_QUOTA_DAILY must be > 0 when image generation is enabled (set IMAGE_QUOTA_DISABLED=true to opt out for dev)")
	}

	if c.DrawEnabled && c.ImageQuotaDaily > 0 && strings.TrimSpace(c.DatabaseURL) == "" {
		problems = append(problems, "DATABASE_URL is required when IMAGE_QUOTA_DAILY > 0")
	}

	if strings.TrimSpace(c.DatabaseURL) != "" {
		problems = appendMinInt(problems, c.DatabaseQuotaMaxOpenConns, 2, "DATABASE_QUOTA_MAX_OPEN_CONNS must be >= 2 for one reserved control connection")

		if c.DatabaseMaxOpenConns+c.DatabaseQuotaMaxOpenConns > runtimeDatabaseConnBudget {
			problems = append(problems, "DATABASE_MAX_OPEN_CONNS + DATABASE_QUOTA_MAX_OPEN_CONNS must be <= 29 to keep the PostgreSQL non-app reserve")
		}
	}

	return problems
}
