// Package defaults는 설정 필드의 제로 값을 기본값으로 해소하는 공유 헬퍼를 제공한다.
package defaults

import "time"

// PositiveDuration은 value가 양수이면 그대로, 아니면 fallback을 반환한다.
func PositiveDuration(value, fallback time.Duration) time.Duration {
	if value > 0 {
		return value
	}

	return fallback
}

// PositiveInt는 value가 양수이면 그대로, 아니면 fallback을 반환한다.
func PositiveInt(value, fallback int) int {
	if value > 0 {
		return value
	}

	return fallback
}
