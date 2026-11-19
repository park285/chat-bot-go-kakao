package abuse

import "time"

type Policy struct {
	Window    time.Duration
	Threshold int
	BaseMute  time.Duration
	MaxMute   time.Duration
}

func nextMuteDuration(base, maxMute time.Duration, muteCount int) time.Duration {
	if base > maxMute {
		return maxMute
	}

	dur := base

	for i := 1; i < muteCount; i++ {
		dur *= 2
		if dur >= maxMute {
			return maxMute
		}
	}

	return dur
}
