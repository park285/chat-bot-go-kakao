package admin

import (
	"testing"
	"time"

	"github.com/park285/shared-go/v2/pkg/httputil"
)

func TestRateLimiterAllow(t *testing.T) {
	t.Parallel()

	now := time.Date(2026, time.March, 13, 2, 0, 0, 0, time.UTC)
	limiter := httputil.NewFixedWindowRateLimiter(2, time.Minute, httputil.FixedWindowOptions{
		Now: func() time.Time { return now },
	})

	if !limiter.Allow("admin-1") {
		t.Fatal("first allow = false")
	}

	if !limiter.Allow("admin-1") {
		t.Fatal("second allow = false")
	}

	if limiter.Allow("admin-1") {
		t.Fatal("third allow = true, want false")
	}
}

func TestRateLimiterResetsWindow(t *testing.T) {
	t.Parallel()

	now := time.Date(2026, time.March, 13, 2, 0, 0, 0, time.UTC)
	limiter := httputil.NewFixedWindowRateLimiter(1, time.Minute, httputil.FixedWindowOptions{
		Now: func() time.Time { return now },
	})

	if !limiter.Allow("admin-1") {
		t.Fatal("first allow = false")
	}

	now = now.Add(2 * time.Minute)

	if !limiter.Allow("admin-1") {
		t.Fatal("allow after window reset = false")
	}
}
