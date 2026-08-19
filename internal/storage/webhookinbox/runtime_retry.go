package webhookinbox

import "time"

func (r *Runtime) retryDelay(attempt int) time.Duration {
	if attempt <= 1 {
		return r.config.RetryBaseDelay
	}

	shift := min(attempt-1, 8)

	return r.config.RetryBaseDelay * time.Duration(1<<shift)
}
