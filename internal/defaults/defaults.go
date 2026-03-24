// Package defaults provides shared helpers for resolving zero-value configuration fields.
package defaults

import "time"

// PositiveDuration returns value if positive, otherwise fallback.
func PositiveDuration(value, fallback time.Duration) time.Duration {
	if value > 0 {
		return value
	}

	return fallback
}

// PositiveInt returns value if positive, otherwise fallback.
func PositiveInt(value, fallback int) int {
	if value > 0 {
		return value
	}

	return fallback
}
