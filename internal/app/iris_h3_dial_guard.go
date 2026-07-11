package app

import (
	"context"
	"fmt"
	"log/slog"
	"net"
	"net/url"
	"strings"
	"time"
)

const irisH3DialGuardResolveTimeout = 5 * time.Second

func buildIrisH3DialGuard(ctx context.Context, rawBaseURL string, logger *slog.Logger) func(net.IP) error {
	raw := strings.TrimSpace(rawBaseURL)
	if raw == "" {
		return nil
	}

	parsed, err := url.Parse(raw)
	if err != nil {
		irisH3DialGuardWarn(logger, "iris_h3_dial_guard_blocked_invalid_base_url", raw, err)

		return irisH3IPAllowGuard(nil)
	}

	host := parsed.Hostname()
	if host == "" {
		irisH3DialGuardWarn(logger, "iris_h3_dial_guard_blocked_no_host", raw, nil)

		return irisH3IPAllowGuard(nil)
	}

	if ip := net.ParseIP(host); ip != nil {
		return irisH3IPAllowGuard([]net.IP{ip})
	}

	resolveCtx, cancel := context.WithTimeout(ctx, irisH3DialGuardResolveTimeout)
	defer cancel()

	ipAddrs, err := net.DefaultResolver.LookupIPAddr(resolveCtx, host)
	if err != nil || len(ipAddrs) == 0 {
		irisH3DialGuardWarn(logger, "iris_h3_dial_guard_blocked_resolve_failed", host, err)

		return irisH3IPAllowGuard(nil)
	}

	allowed := make([]net.IP, 0, len(ipAddrs))
	for _, ipAddr := range ipAddrs {
		allowed = append(allowed, ipAddr.IP)
	}

	return irisH3IPAllowGuard(allowed)
}

func irisH3IPAllowGuard(allowed []net.IP) func(net.IP) error {
	return func(ip net.IP) error {
		for _, candidate := range allowed {
			if candidate.Equal(ip) {
				return nil
			}
		}

		return fmt.Errorf("iris h3 egress to %s denied: not in allowed set %s", ip, formatIPSet(allowed))
	}
}

func formatIPSet(ips []net.IP) string {
	parts := make([]string, 0, len(ips))
	for _, ip := range ips {
		parts = append(parts, ip.String())
	}

	return "[" + strings.Join(parts, " ") + "]"
}

func irisH3DialGuardWarn(logger *slog.Logger, msg, target string, err error) {
	if logger == nil {
		return
	}

	attrs := []any{slog.String("target", target)}

	if err != nil {
		attrs = append(attrs, slog.Any("error", err))
	}

	logger.Warn(msg, attrs...)
}
