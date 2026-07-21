package config

import (
	"fmt"
	"time"
)

const maxCommandTimeoutDuration = time.Duration(1<<63 - 1)

type commandAskTimeoutBudget struct {
	StreamTimeout  time.Duration
	CleanupTimeout time.Duration
	Minimum        time.Duration
	Saturated      bool
}

func calculateCommandAskTimeoutBudget(streamTimeout, cleanupTimeout time.Duration) (commandAskTimeoutBudget, error) {
	if streamTimeout <= 0 {
		return commandAskTimeoutBudget{}, fmt.Errorf("CLIPROXY_STREAM_TIMEOUT must be positive: %s", streamTimeout)
	}

	if cleanupTimeout <= 0 {
		return commandAskTimeoutBudget{}, fmt.Errorf("command.cleanup_timeout_ms must be positive: %s", cleanupTimeout)
	}

	budget := commandAskTimeoutBudget{
		StreamTimeout:  streamTimeout,
		CleanupTimeout: cleanupTimeout,
	}

	if streamTimeout > maxCommandTimeoutDuration-cleanupTimeout {
		budget.Minimum = maxCommandTimeoutDuration
		budget.Saturated = true

		return budget, nil
	}

	budget.Minimum = streamTimeout + cleanupTimeout

	return budget, nil
}

func minimumCommandAskJobTimeout(streamTimeout, cleanupTimeout time.Duration) time.Duration {
	budget, err := calculateCommandAskTimeoutBudget(streamTimeout, cleanupTimeout)
	if err != nil {
		return 0
	}

	return budget.Minimum
}

func validateCommandAskTimeout(askTimeout, streamTimeout, cleanupTimeout time.Duration) error {
	budget, err := calculateCommandAskTimeoutBudget(streamTimeout, cleanupTimeout)
	if err != nil {
		return fmt.Errorf("calculate command ask timeout budget: %w", err)
	}

	if askTimeout <= 0 {
		return fmt.Errorf("command.ask_timeout_ms must be positive; actual=%d", durationMillisecondsCeil(askTimeout))
	}

	if askTimeout >= budget.Minimum {
		return nil
	}

	return fmt.Errorf(
		"command.ask_timeout_ms must be >= CLIPROXY_STREAM_TIMEOUT + command.cleanup_timeout_ms; actual=%d required=%d (CLIPROXY_STREAM_TIMEOUT=%d + command.cleanup_timeout_ms=%d)",
		durationMillisecondsCeil(askTimeout),
		durationMillisecondsCeil(budget.Minimum),
		durationMillisecondsCeil(budget.StreamTimeout),
		durationMillisecondsCeil(budget.CleanupTimeout),
	)
}

func durationFromMillisecondsChecked(name string, value int) (time.Duration, error) {
	if value <= 0 {
		return 0, fmt.Errorf("%s must be positive; actual=%d", name, value)
	}

	maxMilliseconds := int64(maxCommandTimeoutDuration / time.Millisecond)
	if int64(value) > maxMilliseconds {
		return 0, fmt.Errorf("%s overflows time.Duration; actual=%d maximum=%d", name, value, maxMilliseconds)
	}

	return time.Duration(value) * time.Millisecond, nil
}

func durationMillisecondsCeil(value time.Duration) int {
	if value <= 0 {
		return 0
	}

	milliseconds := value / time.Millisecond
	if value%time.Millisecond != 0 {
		milliseconds++
	}

	maxInt := int(^uint(0) >> 1)
	if milliseconds > time.Duration(maxInt) {
		return maxInt
	}

	return int(milliseconds)
}
