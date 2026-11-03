package runtimekit

import (
	"context"
	"errors"
	"fmt"
	"time"

	"github.com/park285/shared-go/v2/pkg/retry"
	"github.com/valkey-io/valkey-go"
)

func (g *ValkeyWriterGuard) renewLoop(loopCtx context.Context) {
	defer close(g.done)

	defer func() {
		if r := recover(); r != nil {
			g.recordLoss(fmt.Errorf("%w: renew loop panic: %v", ErrWriterGuardLost, r))

			panic(r)
		}
	}()

	interval := g.ttl / 3
	if interval <= 0 {
		interval = time.Second
	}

	ticker := time.NewTicker(interval)
	defer ticker.Stop()

	for {
		select {
		case <-ticker.C:
			renewCtx, cancel := context.WithTimeout(loopCtx, interval)
			err := g.renew(renewCtx)

			cancel()

			if err != nil {
				if errors.Is(err, context.Canceled) && loopCtx.Err() != nil {
					return
				}

				g.recordLoss(err)

				return
			}
		case <-g.stop:
			return
		}
	}
}

func (g *ValkeyWriterGuard) renew(ctx context.Context) error {
	g.renewMu.Lock()
	defer g.renewMu.Unlock()

	g.prepareRenewState()

	retryState := writerGuardRenewRetry{guard: g}
	err := retry.WithRetry(ctx, retryState.options(), retryState.attempt)

	if retryState.waitErr != nil {
		return fmt.Errorf("wait to retry writer guard ttl renewal: %w", retryState.waitErr)
	}

	if err != nil {
		return fmt.Errorf("renew writer guard ttl: %w", err)
	}

	return nil
}

func (g *ValkeyWriterGuard) prepareRenewState() {
	if g.now == nil {
		g.now = time.Now
	}

	if g.renewRetryWait == nil {
		g.renewRetryWait = waitWriterGuardRenewRetry
	}

	if g.leaseDeadline.IsZero() {
		g.leaseDeadline = g.now().Add(g.ttl)
	}
}

type writerGuardRenewRetry struct {
	guard   *ValkeyWriterGuard
	waitErr error
}

func (s *writerGuardRenewRetry) options() retry.RetryOptions {
	return retry.RetryOptions{
		MaxAttempts:   writerGuardRenewMaxAttempts,
		ShouldRetry:   s.shouldRetry,
		DelayOverride: s.delay,
		Sleep:         s.sleep,
	}
}

func (s *writerGuardRenewRetry) shouldRetry(err error) bool {
	if errors.Is(err, ErrWriterGuardLost) {
		return false
	}

	remaining := s.guard.leaseDeadline.Sub(s.guard.now())
	delay := s.guard.ttl / writerGuardRenewRetryDivisor

	return delay > 0 && delay < remaining
}

func (s *writerGuardRenewRetry) delay(error, time.Duration) (time.Duration, bool) {
	return s.guard.ttl / writerGuardRenewRetryDivisor, true
}

func (s *writerGuardRenewRetry) sleep(ctx context.Context, delay time.Duration) bool {
	s.waitErr = s.guard.renewRetryWait(ctx, delay)

	return s.waitErr == nil
}

func (s *writerGuardRenewRetry) attempt(ctx context.Context) error {
	attemptStartedAt := s.guard.now()
	remaining := s.guard.leaseDeadline.Sub(attemptStartedAt)

	if remaining <= 0 {
		return ErrWriterGuardLost
	}

	attemptCtx, cancel := context.WithTimeout(ctx, remaining)
	renewErr := s.guard.renewOwned(attemptCtx)

	cancel()

	if renewErr != nil {
		return fmt.Errorf("renew writer guard key attempt: %w", renewErr)
	}

	if !s.guard.now().Before(s.guard.leaseDeadline) {
		return ErrWriterGuardLost
	}

	s.guard.leaseDeadline = attemptStartedAt.Add(s.guard.ttl)

	return nil
}

func (g *ValkeyWriterGuard) renewOwned(ctx context.Context) error {
	if g.renewOwnedKey != nil {
		if err := g.renewOwnedKey(ctx); err != nil {
			return fmt.Errorf("renew owned writer guard key: %w", err)
		}

		return nil
	}

	// SET IFEQ는 값이 token일 때만 같은 값을 다시 쓰고 PX로 TTL을 새로 정한다. Null은 key가 없거나 다른
	// owner로 바뀐 것이라 소유권 상실이다. 단일 명령이라 공유 연결에 WATCH 상태를 남기지 않는다.
	err := g.client.Do(ctx, g.client.B().Set().Key(g.key).Value(g.token).Ifeq(g.token).Px(g.ttl).Build()).Error()
	if valkey.IsValkeyNil(err) {
		return fmt.Errorf("extend writer guard ttl: %w", ErrWriterGuardLost)
	}

	if err != nil {
		return fmt.Errorf("extend writer guard ttl: %w", err)
	}

	return nil
}

func waitWriterGuardRenewRetry(ctx context.Context, delay time.Duration) error {
	timer := time.NewTimer(delay)
	defer timer.Stop()

	select {
	case <-timer.C:
		return nil
	case <-ctx.Done():
		return fmt.Errorf("writer guard renew retry wait canceled: %w", ctx.Err())
	}
}
