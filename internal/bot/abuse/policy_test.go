package abuse

import (
	"testing"
	"time"
)

func TestNextMuteDuration_ExponentialBackoffWithCap(t *testing.T) {
	t.Parallel()

	base := 5 * time.Minute
	maxMute := time.Hour

	cases := []struct {
		muteCount int
		want      time.Duration
	}{
		{muteCount: 0, want: base},
		{muteCount: 1, want: base},
		{muteCount: 2, want: 10 * time.Minute},
		{muteCount: 3, want: 20 * time.Minute},
		{muteCount: 4, want: 40 * time.Minute},
		{muteCount: 5, want: time.Hour},
		{muteCount: 100, want: time.Hour},
	}

	for _, tc := range cases {
		if got := nextMuteDuration(base, maxMute, tc.muteCount); got != tc.want {
			t.Fatalf("nextMuteDuration(count=%d) = %v, want %v", tc.muteCount, got, tc.want)
		}
	}
}

func TestNextMuteDuration_BaseAboveMaxClampsToMax(t *testing.T) {
	t.Parallel()

	if got := nextMuteDuration(2*time.Hour, time.Hour, 1); got != time.Hour {
		t.Fatalf("nextMuteDuration = %v, want %v", got, time.Hour)
	}
}

func TestNextMuteDurationClampsBeforeDurationOverflow(t *testing.T) {
	t.Parallel()

	const maximum = time.Duration(1<<63 - 1)

	if got := nextMuteDuration(maximum/2+1, maximum, 2); got != maximum {
		t.Fatalf("large escalation = %v, want cap", got)
	}
}
