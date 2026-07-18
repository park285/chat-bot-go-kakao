package config

import "strings"

func (c *Config) validateBotDiagnostics() []string {
	const minMetricsAuthTokenBytes = 32

	var problems []string

	if c.MetricsEnabled && strings.TrimSpace(c.MetricsListenAddr) != "" && !isLoopbackBindAddr(c.MetricsListenAddr) {
		if !c.MetricsAllowNonLoopback {
			problems = append(problems, "CHATBOTGO_METRICS_ADDR must bind to loopback (set CHATBOTGO_METRICS_ALLOW_NON_LOOPBACK=true to override)")
		}

		if len(strings.TrimSpace(c.MetricsAuthToken)) < minMetricsAuthTokenBytes {
			problems = append(problems, "CHATBOTGO_METRICS_AUTH_TOKEN must contain at least 32 bytes when metrics bind outside loopback")
		}
	}

	if strings.TrimSpace(c.PprofListenAddr) != "" {
		if strings.TrimSpace(c.AdminToken) == "" {
			problems = append(problems, "ADMIN_TOKEN is required when CHATBOTGO_PPROF_ADDR is set (pprof must be admin-authenticated)")
		}

		if !isLoopbackBindAddr(c.PprofListenAddr) && !c.PprofAllowNonLoopback {
			problems = append(problems, "CHATBOTGO_PPROF_ADDR must bind to loopback (set CHATBOTGO_PPROF_ALLOW_NON_LOOPBACK=true to override)")
		}
	}

	if strings.TrimSpace(c.H3ClientCAFile) != "" && !c.H3RequireClientCert {
		problems = append(problems, "CHATBOTGO_H3_REQUIRE_CLIENT_CERT must be true when CHATBOTGO_H3_CLIENT_CA_FILE is set (otherwise mTLS is silently disabled)")
	}

	return problems
}

func (c *Config) validateBotImageQuota() []string {
	var problems []string

	if c.ImageGenerationEnabled && c.ImageQuotaDaily <= 0 && !c.ImageQuotaDisabled {
		problems = append(problems, "IMAGE_QUOTA_DAILY must be > 0 when image generation is enabled (set IMAGE_QUOTA_DISABLED=true to opt out for dev)")
	}

	if c.ImageQuotaDaily > 0 && strings.TrimSpace(c.DatabaseURL) == "" {
		problems = append(problems, "DATABASE_URL is required when IMAGE_QUOTA_DAILY > 0")
	}

	if c.LongTermMemoryEnabled || strings.TrimSpace(c.DatabaseURL) != "" {
		problems = appendMinInt(problems, c.DatabaseQuotaMaxOpenConns, 1, "DATABASE_QUOTA_MAX_OPEN_CONNS must be >= 1")
	}

	return problems
}
