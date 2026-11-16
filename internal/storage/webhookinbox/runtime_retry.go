package webhookinbox

import (
	"time"

	"github.com/park285/shared-go/v2/pkg/backoff"
	"github.com/park285/shared-go/v2/pkg/irisdurable"
)

func (r *Runtime) retryDelay(attempt int) time.Duration {
	base := r.config.RetryBaseDelay

	return backoff.ComputeExponentialBackoff(max(attempt-1, 0), base, base<<irisdurable.RetryBackoffMaxShift, 0)
}
