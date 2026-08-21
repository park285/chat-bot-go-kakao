package webhookinbox

import (
	"errors"
	"strings"
)

type TransitionKind string

const (
	TransitionSucceeded TransitionKind = "succeeded"
	TransitionRetry     TransitionKind = "retry"
	TransitionDead      TransitionKind = "dead"
	TransitionStale     TransitionKind = "stale"
	TransitionReleased  TransitionKind = "released"
	TransitionClaimLost TransitionKind = "claim_lost"
	TransitionFailed    TransitionKind = "failed"
)

// DeadReason은 dead-letter 확정 원인이다. Prometheus label로 노출되므로 상수 집합만 사용한다.
type DeadReason string

const (
	DeadReasonPermanent     DeadReason = "permanent"
	DeadReasonMaxAttempts   DeadReason = "max_attempts"
	DeadReasonDecodeFailure DeadReason = "decode_failure"
)

type Transition struct {
	Kind       TransitionKind
	DeadReason DeadReason
}

type ClaimResult struct {
	Items              []Item
	DecodeFailedRowIDs []int64
}

type RecoveryResult struct {
	Retried int64
	Dead    int64
}

func failedTransition(err error) Transition {
	if errors.Is(err, ErrClaimLost) {
		return Transition{Kind: TransitionClaimLost}
	}

	return Transition{Kind: TransitionFailed}
}

func deadReasonForRetry(detail string, attempts, maxAttempts int) (DeadReason, bool) {
	if strings.TrimSpace(detail) == string(JobOutcomePermanentFailure) {
		return DeadReasonPermanent, true
	}

	if maxAttempts > 0 && attempts >= maxAttempts {
		return DeadReasonMaxAttempts, true
	}

	return "", false
}
