package app

import (
	"context"
	"fmt"
	"log/slog"
	"net"
	"net/url"
	"strings"
	"sync"
	"time"
)

const (
	irisH3DialGuardResolveTimeout = 5 * time.Second
	irisH3DialGuardCacheTTL       = time.Minute
)

type irisH3DialResolver interface {
	LookupIPAddr(context.Context, string) ([]net.IPAddr, error)
}

type irisH3DialGuardCache struct {
	mu         sync.Mutex
	host       string
	allowed    []net.IP
	expiresAt  time.Time
	resolver   irisH3DialResolver
	now        func() time.Time
	cacheTTL   time.Duration
	logger     *slog.Logger
	refreshing bool
}

func buildIrisH3DialGuard(ctx context.Context, rawBaseURL string, logger *slog.Logger) func(context.Context, net.IP) error {
	return buildIrisH3DialGuardWithResolver(ctx, rawBaseURL, logger, net.DefaultResolver, time.Now, irisH3DialGuardCacheTTL)
}

func buildIrisH3DialGuardWithResolver(
	ctx context.Context,
	rawBaseURL string,
	logger *slog.Logger,
	resolver irisH3DialResolver,
	now func() time.Time,
	cacheTTL time.Duration,
) func(context.Context, net.IP) error {
	raw := strings.TrimSpace(rawBaseURL)
	if raw == "" {
		return nil
	}

	parsed, err := url.Parse(raw)
	if err != nil {
		irisH3DialGuardWarn(logger, "iris_h3_dial_guard_blocked_invalid_base_url", raw, err)

		return irisH3ContextIPAllowGuard(nil)
	}

	host := parsed.Hostname()
	if host == "" {
		irisH3DialGuardWarn(logger, "iris_h3_dial_guard_blocked_no_host", raw, nil)

		return irisH3ContextIPAllowGuard(nil)
	}

	if ip := net.ParseIP(host); ip != nil {
		return func(_ context.Context, dialIP net.IP) error {
			return irisH3IPAllowGuard([]net.IP{ip})(dialIP)
		}
	}

	if resolver == nil {
		resolver = net.DefaultResolver
	}

	if now == nil {
		now = time.Now
	}

	if cacheTTL <= 0 {
		cacheTTL = irisH3DialGuardCacheTTL
	}

	allowed, err := resolveIrisH3DialGuardIPs(ctx, resolver, host)
	if err != nil {
		irisH3DialGuardWarn(logger, "iris_h3_dial_guard_blocked_resolve_failed", host, err)
	}

	cache := &irisH3DialGuardCache{
		host:      host,
		allowed:   allowed,
		expiresAt: now().Add(cacheTTL),
		resolver:  resolver,
		now:       now,
		cacheTTL:  cacheTTL,
		logger:    logger,
	}

	return cache.allow
}

func (c *irisH3DialGuardCache) allow(ctx context.Context, ip net.IP) error {
	if ctx == nil {
		ctx = context.Background()
	}

	c.mu.Lock()

	allowed := c.allowed
	refresh := !c.now().Before(c.expiresAt) && !c.refreshing

	if refresh {
		c.refreshing = true
	}

	c.mu.Unlock()

	if !refresh {
		return irisH3IPAllowGuard(allowed)(ip)
	}

	refreshCtx := context.WithoutCancel(ctx)
	if ctx.Err() != nil {
		go c.refresh(refreshCtx)

		return irisH3IPAllowGuard(allowed)(ip)
	}

	return irisH3IPAllowGuard(c.refresh(refreshCtx))(ip)
}

func (c *irisH3DialGuardCache) refresh(ctx context.Context) []net.IP {
	refreshed, refreshErr := resolveIrisH3DialGuardIPs(ctx, c.resolver, c.host)
	c.mu.Lock()

	c.expiresAt = c.now().Add(c.cacheTTL)
	c.refreshing = false

	if refreshErr == nil {
		c.allowed = refreshed
	}

	allowed := c.allowed
	c.mu.Unlock()

	if refreshErr != nil {
		irisH3DialGuardWarn(c.logger, "iris_h3_dial_guard_refresh_failed", c.host, refreshErr)
	}

	return allowed
}

func irisH3ContextIPAllowGuard(allowed []net.IP) func(context.Context, net.IP) error {
	return func(_ context.Context, ip net.IP) error {
		return irisH3IPAllowGuard(allowed)(ip)
	}
}

func resolveIrisH3DialGuardIPs(ctx context.Context, resolver irisH3DialResolver, host string) ([]net.IP, error) {
	if ctx == nil {
		ctx = context.Background()
	}

	resolveCtx, cancel := context.WithTimeout(ctx, irisH3DialGuardResolveTimeout)

	defer cancel()

	ipAddrs, err := resolver.LookupIPAddr(resolveCtx, host)
	if err != nil {
		return nil, fmt.Errorf("resolve iris h3 host %q: %w", host, err)
	}

	if len(ipAddrs) == 0 {
		return nil, fmt.Errorf("resolve iris h3 host %q: no addresses", host)
	}

	allowed := make([]net.IP, 0, len(ipAddrs))
	for _, ipAddr := range ipAddrs {
		allowed = append(allowed, ipAddr.IP)
	}

	return allowed, nil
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
