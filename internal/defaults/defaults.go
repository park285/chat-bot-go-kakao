package defaults

import "time"

func PositiveDuration(value, fallback time.Duration) time.Duration {
	if value > 0 {
		return value
	}

	return fallback
}

func PositiveInt(value, fallback int) int {
	if value > 0 {
		return value
	}

	return fallback
}
