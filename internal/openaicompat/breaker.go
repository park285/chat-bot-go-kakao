package openaicompat

import (
	"context"
	"errors"
	"fmt"
	"log/slog"
	"slices"
	"sync"
	"time"
)

var errResponseBreakerOpen = errors.New("openaicompat response breaker open")

type responseBreakerState string

const (
	responseBreakerStateClosed   responseBreakerState = "closed"
	responseBreakerStateOpen     responseBreakerState = "open"
	responseBreakerStateHalfOpen responseBreakerState = "half_open"
)

const maxRetainedProbeCycles = 16

type breakerExecutionToken struct {
	generation uint64
	permitID   uint64
}

type breakerResultClass uint8

const (
	breakerResultSuccess breakerResultClass = iota
	breakerResultExcluded
	breakerResultFailure
)

type breakerExcludedError struct {
	cause error
}

func (e *breakerExcludedError) Error() string {
	return e.cause.Error()
}

func (e *breakerExcludedError) Unwrap() error {
	return e.cause
}

func excludeFromBreakerAccounting(err error) error {
	if err == nil {
		return nil
	}

	return &breakerExcludedError{cause: err}
}

type responseBreaker struct {
	mu                   sync.Mutex
	name                 string
	logger               *slog.Logger
	interval             time.Duration
	openTimeout          time.Duration
	failureThreshold     uint32
	halfOpenMaxRequests  uint32
	state                responseBreakerState
	consecutiveFailures  uint32
	halfOpenRequests     uint32
	failedProbeWatermark uint64
	generation           uint64
	nextPermitID         uint64
	halfOpenPermits      map[uint64]struct{}
	retainedPermits      map[uint64]struct{}
	openedAt             time.Time
	halfOpenedAt         time.Time
	lastResetAt          time.Time
	excludedErrors       []error
}

func newResponseBreaker(name string, opt *ClientOptions, excluded ...error) *responseBreaker {
	normalizedOpt := withDefaultClientOptions(opt)

	if !normalizedOpt.BreakerEnabled {
		return nil
	}

	return &responseBreaker{
		name:                name,
		logger:              normalizedOpt.Logger,
		interval:            normalizedOpt.BreakerInterval,
		openTimeout:         normalizedOpt.BreakerOpenTimeout,
		failureThreshold:    normalizedOpt.BreakerFailureCount,
		halfOpenMaxRequests: normalizedOpt.BreakerHalfOpenMax,
		state:               responseBreakerStateClosed,
		generation:          1,
		halfOpenPermits:     make(map[uint64]struct{}),
		retainedPermits:     make(map[uint64]struct{}),
		lastResetAt:         time.Now().UTC(),
		excludedErrors:      excluded,
	}
}

func (b *responseBreaker) execute[T any](ctx context.Context, fn func() (T, error)) (T, error) {
	var zero T

	if b == nil {
		output, err := fn()
		if err != nil {
			return output, fmt.Errorf("response breaker execute: %w", err)
		}

		return output, nil
	}

	executionToken, err := b.beforeExecute()
	if err != nil {
		return zero, fmt.Errorf("response breaker before execute: %w", err)
	}

	output, err := fn()
	b.afterExecute(ctx, executionToken, err)

	if err != nil {
		return output, fmt.Errorf("response breaker execute: %w", err)
	}

	return output, nil
}

func (b *responseBreaker) beforeExecute() (breakerExecutionToken, error) {
	b.mu.Lock()
	defer b.mu.Unlock()

	now := time.Now().UTC()
	b.maybeResetCounts(now)

	if b.state == responseBreakerStateOpen {
		if now.Sub(b.openedAt) < b.openTimeout {
			return breakerExecutionToken{}, errResponseBreakerOpen
		}

		b.enterHalfOpen(now)
	}

	if b.state == responseBreakerStateHalfOpen {
		executionToken, err := b.beforeHalfOpenExecute(now)
		if err != nil {
			return breakerExecutionToken{}, fmt.Errorf("admit half-open breaker execution: %w", err)
		}

		return executionToken, nil
	}

	return breakerExecutionToken{generation: b.generation}, nil
}

func (b *responseBreaker) beforeHalfOpenExecute(now time.Time) (breakerExecutionToken, error) {
	if b.halfOpenRequests >= b.halfOpenMaxRequests {
		if b.openTimeout > 0 && now.Sub(b.halfOpenedAt) >= b.openTimeout {
			b.openedAt = now

			b.retainOutstandingProbes()
			b.transitionState(responseBreakerStateOpen)
		}

		return breakerExecutionToken{}, errResponseBreakerOpen
	}

	b.nextPermitID++
	if b.nextPermitID == 0 {
		b.nextPermitID++
	}

	b.halfOpenPermits[b.nextPermitID] = struct{}{}
	b.syncHalfOpenRequests()

	return breakerExecutionToken{
		generation: b.generation,
		permitID:   b.nextPermitID,
	}, nil
}

func (b *responseBreaker) syncHalfOpenRequests() {
	count := int64(len(b.halfOpenPermits))
	limit := int64(b.halfOpenMaxRequests)

	if count < 0 {
		count = 0
	}

	if count > limit {
		count = limit
	}

	b.halfOpenRequests = uint32(count)
}

func (b *responseBreaker) enterHalfOpen(now time.Time) {
	b.transitionState(responseBreakerStateHalfOpen)

	b.halfOpenedAt = now
}

func (b *responseBreaker) afterExecute(ctx context.Context, executionToken breakerExecutionToken, err error) {
	if b == nil {
		return
	}

	resultClass := b.classifyBreakerResult(ctx, err)

	b.mu.Lock()
	defer b.mu.Unlock()

	if b.releaseRetainedProbe(executionToken, resultClass) {
		return
	}

	if executionToken.generation == 0 || executionToken.generation != b.generation {
		return
	}

	if executionToken.permitID != 0 {
		if b.state != responseBreakerStateHalfOpen {
			return
		}

		if _, ok := b.halfOpenPermits[executionToken.permitID]; !ok {
			return
		}

		delete(b.halfOpenPermits, executionToken.permitID)

		b.syncHalfOpenRequests()
	} else if b.state != responseBreakerStateClosed {
		return
	}

	switch resultClass {
	case breakerResultExcluded:
		return
	case breakerResultSuccess:
		b.consecutiveFailures = 0
		b.lastResetAt = time.Now().UTC()

		if b.state != responseBreakerStateClosed {
			b.transitionState(responseBreakerStateClosed)
		}

		return
	case breakerResultFailure:
	}

	b.markProbeFailed(executionToken.permitID)

	if b.state == responseBreakerStateHalfOpen {
		b.openedAt = time.Now().UTC()
		b.transitionState(responseBreakerStateOpen)

		return
	}

	b.consecutiveFailures++
	if b.consecutiveFailures >= b.failureThreshold {
		b.openedAt = time.Now().UTC()
		b.transitionState(responseBreakerStateOpen)
	}
}

func (b *responseBreaker) maybeResetCounts(now time.Time) {
	if b.state != responseBreakerStateClosed || b.interval <= 0 {
		return
	}

	if now.Sub(b.lastResetAt) < b.interval {
		return
	}

	b.consecutiveFailures = 0
	b.lastResetAt = now
}

func (b *responseBreaker) transitionState(next responseBreakerState) {
	if b.state == next {
		return
	}

	previous := b.state

	b.state = next
	b.generation++

	if b.generation == 0 {
		b.generation++
	}

	b.clearHalfOpenPermits()

	if next == responseBreakerStateClosed {
		clear(b.retainedPermits)

		b.failedProbeWatermark = 0
	}

	if b.logger != nil {
		b.logger.Warn("openaicompat_breaker_state_changed",
			slog.String("breaker", b.name),
			slog.String("from", string(previous)),
			slog.String("to", string(next)),
		)
	}
}

func (b *responseBreaker) classifyBreakerResult(ctx context.Context, err error) breakerResultClass {
	if b == nil {
		if err == nil {
			return breakerResultSuccess
		}

		return breakerResultFailure
	}

	if err == nil {
		return breakerResultSuccess
	}

	if _, ok := errors.AsType[*breakerExcludedError](err); ok {
		return breakerResultExcluded
	}

	if slices.ContainsFunc(b.excludedErrors, func(target error) bool { return errors.Is(err, target) }) {
		return breakerResultExcluded
	}

	if ctx != nil && ctx.Err() != nil {
		return breakerResultExcluded
	}

	if errors.Is(err, context.Canceled) {
		return breakerResultExcluded
	}

	if errors.Is(err, context.DeadlineExceeded) && !containsNonContextTimeout(err) {
		return breakerResultExcluded
	}

	return breakerResultFailure
}

func containsNonContextTimeout(err error) bool {
	if err == nil {
		return false
	}

	if joined, ok := err.(interface{ Unwrap() []error }); ok {
		return slices.ContainsFunc(joined.Unwrap(), containsNonContextTimeout)
	}

	unwrapped := errors.Unwrap(err)
	if unwrapped == nil && errors.Is(err, context.DeadlineExceeded) {
		return false
	}

	if timeoutErr, ok := err.(interface{ Timeout() bool }); ok && timeoutErr.Timeout() {
		return true
	}

	return containsNonContextTimeout(unwrapped)
}
