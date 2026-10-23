package openaicompat

import "time"

func (b *responseBreaker) retainOutstandingProbes() {
	if b.retainedPermits == nil {
		b.retainedPermits = make(map[uint64]struct{}, len(b.halfOpenPermits))
	}

	for permitID := range b.halfOpenPermits {
		b.retainedPermits[permitID] = struct{}{}
	}

	for uint64(len(b.retainedPermits)) > b.retainedPermitCapacity() {
		oldest := uint64(0)

		for permitID := range b.retainedPermits {
			if oldest == 0 || permitID < oldest {
				oldest = permitID
			}
		}

		delete(b.retainedPermits, oldest)
	}
}

func (b *responseBreaker) retainedPermitCapacity() uint64 {
	return max(uint64(b.halfOpenMaxRequests), 1) * maxRetainedProbeCycles
}

func (b *responseBreaker) markProbeFailed(permitID uint64) {
	if permitID > b.failedProbeWatermark {
		b.failedProbeWatermark = permitID
	}
}

func (b *responseBreaker) releaseRetainedProbe(
	executionToken breakerExecutionToken,
	resultClass breakerResultClass,
) bool {
	if executionToken.permitID == 0 {
		return false
	}

	if _, retained := b.retainedPermits[executionToken.permitID]; !retained {
		return false
	}

	delete(b.retainedPermits, executionToken.permitID)

	switch resultClass {
	case breakerResultExcluded:
		return true
	case breakerResultFailure:
		b.markProbeFailed(executionToken.permitID)

		return true
	case breakerResultSuccess:
	}

	if executionToken.permitID < b.failedProbeWatermark {
		return true
	}

	if len(b.halfOpenPermits) > 0 {
		return true
	}

	b.consecutiveFailures = 0
	b.lastResetAt = time.Now().UTC()

	b.transitionState(responseBreakerStateClosed)

	return true
}

func (b *responseBreaker) clearHalfOpenPermits() {
	clear(b.halfOpenPermits)

	b.halfOpenRequests = 0
}
