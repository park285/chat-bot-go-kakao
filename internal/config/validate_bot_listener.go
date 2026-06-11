package config

import (
	"log/slog"
	"net"
	"strings"
)

func (c *Config) warnSharedListenerHardening(logger *slog.Logger) {
	if logger == nil {
		logger = slog.Default()
	}

	if !shouldWarnSharedListenerNoClientCert(c.AdminEnabled, c.H3Addr, c.H3RequireClientCert) {
		return
	}

	logger.Warn("admin API exposed on shared non-loopback H3 listener without client-certificate verification",
		slog.String("h3_addr", strings.TrimSpace(c.H3Addr)),
		slog.Bool("require_client_cert", c.H3RequireClientCert),
		slog.String("remediation", "set CHATBOTGO_H3_REQUIRE_CLIENT_CERT=true or bind H3 to loopback"),
	)
}

func shouldWarnSharedListenerNoClientCert(adminEnabled bool, h3Addr string, requireClientCert bool) bool {
	if !adminEnabled || requireClientCert {
		return false
	}

	return !isLoopbackBindAddr(h3Addr)
}

func isLoopbackBindAddr(addr string) bool {
	trimmed := strings.TrimSpace(addr)
	if trimmed == "" {
		return false
	}

	host, _, err := net.SplitHostPort(trimmed)
	if err != nil {
		host = trimmed
	}

	host = strings.TrimSpace(host)
	if host == "" {
		return false
	}

	if strings.EqualFold(host, "localhost") {
		return true
	}

	if ip := net.ParseIP(host); ip != nil {
		return ip.IsLoopback()
	}

	return false
}
