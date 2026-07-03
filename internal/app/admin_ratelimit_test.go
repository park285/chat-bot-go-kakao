package app

import (
	"testing"
	"time"
)

func TestAdminRateLimiterOptionsPreserveLongWindows(t *testing.T) {
	t.Parallel()

	if got := adminRateLimiterOptions(2 * time.Minute).EntryTTL; got != 0 {
		t.Fatalf("EntryTTL for default-size window = %v, want zero shared default", got)
	}

	if got := adminRateLimiterOptions(3 * time.Minute).EntryTTL; got != 3*time.Minute {
		t.Fatalf("EntryTTL for long window = %v, want 3m", got)
	}
}
