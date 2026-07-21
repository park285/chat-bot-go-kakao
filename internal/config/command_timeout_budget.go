package config

import "time"

func minimumCommandAskJobTimeout(streamTimeout, cleanupTimeout time.Duration) time.Duration {
	if streamTimeout <= 0 || cleanupTimeout <= 0 {
		return 0
	}

	const maxDuration = time.Duration(1<<63 - 1)

	if streamTimeout > maxDuration-cleanupTimeout {
		return maxDuration
	}

	return streamTimeout + cleanupTimeout
}

func durationMillisecondsCeil(value time.Duration) int {
	if value <= 0 {
		return 0
	}

	milliseconds := value / time.Millisecond
	if value%time.Millisecond != 0 {
		milliseconds++
	}

	return int(milliseconds)
}
