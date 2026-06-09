package abuse

import "time"

// Policy는 가드 위반 누적 시 임시 mute 에스컬레이션의 정책 파라미터를 담는다.
type Policy struct {
	Window    time.Duration
	Threshold int
	BaseMute  time.Duration
	MaxMute   time.Duration
}

// nextMuteDuration은 mute 발동 횟수(이번 발동 포함 누적, 1부터)에 따라 base를 2배씩
// 늘리고 max로 상한한다. 오버플로를 피하려 max 도달 시 즉시 멈춘다.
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
