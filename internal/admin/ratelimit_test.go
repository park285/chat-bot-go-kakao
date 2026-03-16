package admin

import (
	"testing"
	"time"
)

func TestRateLimiterAllow(t *testing.T) {
	t.Parallel()

	limiter := NewRateLimiter(2, time.Minute)
	now := time.Date(2026, time.March, 13, 2, 0, 0, 0, time.UTC)

	limiter.now = func() time.Time { return now }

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

	limiter := NewRateLimiter(1, time.Minute)
	now := time.Date(2026, time.March, 13, 2, 0, 0, 0, time.UTC)

	limiter.now = func() time.Time { return now }

	if !limiter.Allow("admin-1") {
		t.Fatal("first allow = false")
	}

	now = now.Add(2 * time.Minute)

	if !limiter.Allow("admin-1") {
		t.Fatal("allow after window reset = false")
	}
}
