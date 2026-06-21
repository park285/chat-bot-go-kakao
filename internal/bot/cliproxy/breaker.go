package cliproxy

import (
	"context"
	"errors"
	"fmt"
	"log/slog"
	"sync"
	"time"
)

var errResponseBreakerOpen = errors.New("cliproxy response breaker open")

type responseBreakerState string

const (
	responseBreakerStateClosed   responseBreakerState = "closed"
	responseBreakerStateOpen     responseBreakerState = "open"
	responseBreakerStateHalfOpen responseBreakerState = "half_open"
)

type responseBreaker struct {
	mu                  sync.Mutex
	name                string
	logger              *slog.Logger
	interval            time.Duration
	openTimeout         time.Duration
	failureThreshold    uint32
	halfOpenMaxRequests uint32
	state               responseBreakerState
	consecutiveFailures uint32
	halfOpenRequests    uint32
	openedAt            time.Time
	halfOpenedAt        time.Time
	lastResetAt         time.Time
}

func newResponseBreaker(name string, opt *ClientOptions) *responseBreaker {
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
		lastResetAt:         time.Now().UTC(),
	}
}

func executeWithBreaker[T any](b *responseBreaker, fn func() (T, error)) (T, error) {
	var zero T

	if b == nil {
		output, err := fn()
		if err != nil {
			return zero, fmt.Errorf("response breaker execute: %w", err)
		}

		return output, nil
	}

	probeToken, err := b.beforeExecute()
	if err != nil {
		return zero, fmt.Errorf("response breaker before execute: %w", err)
	}

	output, err := fn()
	b.afterExecute(probeToken, err)

	if err != nil {
		return zero, fmt.Errorf("response breaker execute: %w", err)
	}

	return output, nil
}

func (b *responseBreaker) beforeExecute() (bool, error) {
	b.mu.Lock()
	defer b.mu.Unlock()

	now := time.Now().UTC()
	b.maybeResetCounts(now)

	if b.state == responseBreakerStateOpen {
		if now.Sub(b.openedAt) < b.openTimeout {
			return false, errResponseBreakerOpen
		}

		b.enterHalfOpen(now)
	}

	if b.state == responseBreakerStateHalfOpen {
		if b.halfOpenRequests >= b.halfOpenMaxRequests {
			if b.openTimeout > 0 && now.Sub(b.halfOpenedAt) >= b.openTimeout {
				b.openedAt = now
				b.transitionState(responseBreakerStateOpen)
			}

			return false, errResponseBreakerOpen
		}

		b.halfOpenRequests++

		return true, nil
	}

	return false, nil
}

func (b *responseBreaker) enterHalfOpen(now time.Time) {
	b.transitionState(responseBreakerStateHalfOpen)

	b.halfOpenRequests = 0
	b.halfOpenedAt = now
}

func (b *responseBreaker) releaseHalfOpenProbe() {
	b.mu.Lock()
	defer b.mu.Unlock()

	if b.state == responseBreakerStateHalfOpen && b.halfOpenRequests > 0 {
		b.halfOpenRequests--
	}
}

func (b *responseBreaker) afterExecute(probeToken bool, err error) {
	if b == nil {
		return
	}

	if breakerExcludesError(err) {
		if probeToken {
			b.releaseHalfOpenProbe()
		}

		return
	}

	b.mu.Lock()
	defer b.mu.Unlock()

	if err == nil {
		b.consecutiveFailures = 0
		b.halfOpenRequests = 0

		b.lastResetAt = time.Now().UTC()
		if b.state != responseBreakerStateClosed {
			b.transitionState(responseBreakerStateClosed)
		}

		return
	}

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

	if b.logger != nil {
		b.logger.Warn("cliproxy_breaker_state_changed",
			slog.String("breaker", b.name),
			slog.String("from", string(previous)),
			slog.String("to", string(next)),
		)
	}
}

func breakerExcludesError(err error) bool {
	return errors.Is(err, context.Canceled) || errors.Is(err, context.DeadlineExceeded)
}
