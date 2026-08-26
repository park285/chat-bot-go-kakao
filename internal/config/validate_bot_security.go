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

	if strings.TrimSpace(c.H3ClientCAFile) != "" && !c.H3RequireClientCert {
		problems = append(problems, "CHATBOTGO_H3_REQUIRE_CLIENT_CERT must be true when CHATBOTGO_H3_CLIENT_CA_FILE is set (otherwise mTLS is silently disabled)")
	}

	return problems
}

// 두 조건은 /metrics 라우트가 등록되는 경우 전부이므로, 토큰 요구도 같은 조건을 따라야 한다.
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

func (c *Config) validateBotImageQuota() []string {
	var problems []string

	if c.ImageGenerationEnabled && c.ImageQuotaDaily <= 0 && !c.ImageQuotaDisabled {
		problems = append(problems, "IMAGE_QUOTA_DAILY must be > 0 when image generation is enabled (set IMAGE_QUOTA_DISABLED=true to opt out for dev)")
	}

	if c.ImageQuotaDaily > 0 && strings.TrimSpace(c.DatabaseURL) == "" {
		problems = append(problems, "DATABASE_URL is required when IMAGE_QUOTA_DAILY > 0")
	}

	if strings.TrimSpace(c.DatabaseURL) != "" {
		problems = appendMinInt(problems, c.DatabaseQuotaMaxOpenConns, 1, "DATABASE_QUOTA_MAX_OPEN_CONNS must be >= 1")
	}

	return problems
}
