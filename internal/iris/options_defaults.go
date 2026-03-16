package iris

import "time"

func defaultPositiveDuration(value, fallback time.Duration) time.Duration {
	if value > 0 {
		return value
	}

	return fallback
}

func defaultPositiveInt(value, fallback int) int {
	if value > 0 {
		return value
	}

	return fallback
}

func defaultPositiveInt64(value, fallback int64) int64 {
	if value > 0 {
		return value
	}

	return fallback
}
