package app

import (
	"time"

	"github.com/park285/shared-go/v2/pkg/httputil"

	"github.com/kapu/chat-bot-go-kakao/internal/admin"
	"github.com/kapu/chat-bot-go-kakao/internal/config"
)

const adminRateLimiterDefaultEntryTTL = 2 * time.Minute

func newAdminAuthorizer(cfg *config.Config) *admin.Authorizer {
	return admin.NewAuthorizer(cfg.AdminToken, cfg.AdminUserIDs, cfg.AdminUserRoles, newAdminRateLimiter(cfg.AdminRateLimit, cfg.AdminRateWindow))
}

func newAdminRateLimiter(limit int, window time.Duration) *admin.RateLimiter {
	return admin.NewRateLimiter(limit, window, adminRateLimiterOptions(window))
}

func adminRateLimiterOptions(window time.Duration) httputil.FixedWindowOptions {
	opts := httputil.FixedWindowOptions{}

	if window > adminRateLimiterDefaultEntryTTL {
		opts.EntryTTL = window
	}

	return opts
}
