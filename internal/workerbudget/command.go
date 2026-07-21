// Package workerbudget은 worker, provider, cleanup 계층이 공유하는 timeout 계약을 계산한다.
package workerbudget

import (
	"fmt"
	"time"
)

const maxDuration = time.Duration(1<<63 - 1)

// AskTimeoutBudget은 provider stream과 terminal cleanup을 모두 포함하는 command ask 예산이다.
type AskTimeoutBudget struct {
	StreamTimeout  time.Duration
	CleanupTimeout time.Duration
	Minimum        time.Duration
}

// CalculateAskTimeoutBudget은 command ask worker가 가져야 할 최소 timeout을 계산한다.
// 덧셈이 time.Duration으로 표현되지 않으면 포화시키지 않고 오류를 반환한다.
func CalculateAskTimeoutBudget(streamTimeout, cleanupTimeout time.Duration) (AskTimeoutBudget, error) {
	if streamTimeout <= 0 {
		return AskTimeoutBudget{}, fmt.Errorf("CLIPROXY_STREAM_TIMEOUT must be positive: %s", streamTimeout)
	}

	if cleanupTimeout <= 0 {
		return AskTimeoutBudget{}, fmt.Errorf("command.cleanup_timeout_ms must be positive: %s", cleanupTimeout)
	}

	if streamTimeout > maxDuration-cleanupTimeout {
		return AskTimeoutBudget{}, fmt.Errorf(
			"command ask timeout budget overflows time.Duration: CLIPROXY_STREAM_TIMEOUT=%s command.cleanup_timeout_ms=%s",
			streamTimeout,
			cleanupTimeout,
		)
	}

	return AskTimeoutBudget{
		StreamTimeout:  streamTimeout,
		CleanupTimeout: cleanupTimeout,
		Minimum:        streamTimeout + cleanupTimeout,
	}, nil
}

// ValidateAskTimeout은 명시적 ask timeout이 provider와 cleanup 예산을 모두 포함하는지 검증한다.
func ValidateAskTimeout(askTimeout, streamTimeout, cleanupTimeout time.Duration) error {
	budget, err := CalculateAskTimeoutBudget(streamTimeout, cleanupTimeout)
	if err != nil {
		return fmt.Errorf("calculate command ask timeout budget: %w", err)
	}

	if askTimeout <= 0 {
		return fmt.Errorf(
			"command.ask_timeout_ms must be positive; actual=%d",
			millisecondsCeil64(askTimeout),
		)
	}

	if askTimeout >= budget.Minimum {
		return nil
	}

	return fmt.Errorf(
		"command.ask_timeout_ms must be >= CLIPROXY_STREAM_TIMEOUT + command.cleanup_timeout_ms; actual=%d required=%d (CLIPROXY_STREAM_TIMEOUT=%d + command.cleanup_timeout_ms=%d)",
		millisecondsCeil64(askTimeout),
		millisecondsCeil64(budget.Minimum),
		millisecondsCeil64(budget.StreamTimeout),
		millisecondsCeil64(budget.CleanupTimeout),
	)
}

// DurationFromMilliseconds는 profile 정수값을 overflow 없이 time.Duration으로 변환한다.
func DurationFromMilliseconds(name string, value int) (time.Duration, error) {
	if value <= 0 {
		return 0, fmt.Errorf("%s must be positive; actual=%d", name, value)
	}

	maximum := int64(maxDuration / time.Millisecond)
	if int64(value) > maximum {
		return 0, fmt.Errorf("%s overflows time.Duration; actual=%d maximum=%d", name, value, maximum)
	}

	return time.Duration(value) * time.Millisecond, nil
}

// MillisecondsCeil은 duration을 하한 손실 없이 profile millisecond 정수로 변환한다.
func MillisecondsCeil(name string, value time.Duration) (int, error) {
	if value <= 0 {
		return 0, fmt.Errorf("%s must be positive: %s", name, value)
	}

	milliseconds := millisecondsCeil64(value)
	maximum := int64(^uint(0) >> 1)

	if milliseconds > maximum {
		return 0, fmt.Errorf("%s overflows int milliseconds; actual=%d maximum=%d", name, milliseconds, maximum)
	}

	return int(milliseconds), nil
}

func millisecondsCeil64(value time.Duration) int64 {
	if value <= 0 {
		return 0
	}

	milliseconds := int64(value / time.Millisecond)
	if value%time.Millisecond != 0 {
		milliseconds++
	}

	return milliseconds
}
