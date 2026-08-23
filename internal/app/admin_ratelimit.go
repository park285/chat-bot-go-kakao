package app

import (
	"time"

	"github.com/park285/shared-go/v2/pkg/httputil"
)

const adminRateLimiterDefaultEntryTTL = 2 * time.Minute

func newAdminRateLimiter(limit int, window time.Duration) *httputil.FixedWindowRateLimiter {
	return httputil.NewFixedWindowRateLimiter(limit, window, adminRateLimiterOptions(window))
}

func adminRateLimiterOptions(window time.Duration) httputil.FixedWindowOptions {
	opts := httputil.FixedWindowOptions{}

	if window > adminRateLimiterDefaultEntryTTL {
		opts.EntryTTL = window
	}

	return opts
}
