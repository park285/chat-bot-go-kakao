package config

import (
	"testing"
	"time"
)

func TestMinimumCommandAskJobTimeout(t *testing.T) {
	t.Parallel()

	if got := minimumCommandAskJobTimeout(10*time.Minute, 15*time.Second); got != 10*time.Minute+15*time.Second {
		t.Fatalf("minimumCommandAskJobTimeout() = %v, want 10m15s", got)
	}

	if got := minimumCommandAskJobTimeout(0, 15*time.Second); got != 0 {
		t.Fatalf("minimumCommandAskJobTimeout() with missing stream timeout = %v, want 0", got)
	}

	if got := minimumCommandAskJobTimeout(10*time.Minute, 0); got != 0 {
		t.Fatalf("minimumCommandAskJobTimeout() with missing cleanup timeout = %v, want 0", got)
	}
}

func TestDurationMillisecondsCeilPreservesTimeoutFloor(t *testing.T) {
	t.Parallel()

	if got := durationMillisecondsCeil(time.Second + time.Nanosecond); got != 1001 {
		t.Fatalf("durationMillisecondsCeil() = %d, want 1001", got)
	}
}
