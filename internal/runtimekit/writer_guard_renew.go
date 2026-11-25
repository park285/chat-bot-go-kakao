package runtimekit

import (
	"context"
	"errors"
	"fmt"
	"time"

	"github.com/park285/shared-go/postgres/pgxdb"
	"github.com/park285/shared-go/v2/pkg/retry"
)

func (g *WriterGuard) renewLoop(loopCtx context.Context, firstRenewal time.Time) {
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

	next := time.NewTimer(time.Until(firstRenewal))
	defer next.Stop()

	for {
		select {
		case <-next.C:
			next.Reset(interval)

			if err := g.renew(loopCtx); err != nil {
				if errors.Is(err, context.Canceled) && loopCtx.Err() != nil {
					return
				}

				g.recordLoss(errors.Join(ErrWriterGuardLost, err))

				return
			}
		case <-g.stop:
			return
		}
	}
}

func (g *WriterGuard) renew(ctx context.Context) error {
	g.renewMu.Lock()
	defer g.renewMu.Unlock()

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

type writerGuardRenewRetry struct {
	guard   *WriterGuard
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

	remaining := time.Until(s.guard.leaseDeadline)
	delay := s.guard.ttl / writerGuardRenewRetryDivisor

	return delay > 0 && delay < remaining
}

func (s *writerGuardRenewRetry) delay(error, time.Duration) (time.Duration, bool) {
	return s.guard.ttl / writerGuardRenewRetryDivisor, true
}

func (s *writerGuardRenewRetry) sleep(ctx context.Context, delay time.Duration) bool {
	s.waitErr = waitWriterGuardRenewRetry(ctx, delay)

	return s.waitErr == nil
}

func (s *writerGuardRenewRetry) attempt(ctx context.Context) error {
	attemptStartedAt := time.Now()
	remaining := s.guard.leaseDeadline.Sub(attemptStartedAt)

	if remaining <= 0 {
		return ErrWriterGuardLost
	}

	attemptCtx, cancel := context.WithTimeout(ctx, remaining)
	renewErr := s.guard.renewOwned(attemptCtx)

	cancel()

	if renewErr != nil {
		return fmt.Errorf("renew writer lease attempt: %w", renewErr)
	}

	s.guard.errMu.Lock()
	defer s.guard.errMu.Unlock()

	if s.guard.err != nil {
		return s.guard.err
	}

	if !time.Now().Before(s.guard.leaseDeadline) {
		return ErrWriterGuardLost
	}

	s.guard.leaseDeadline = attemptStartedAt.Add(s.guard.ttl)

	return nil
}

func (g *WriterGuard) renewOwned(ctx context.Context) error {
	tag, err := pgxdb.Exec(pgxdb.WithControlAcquire(ctx), g.client, renewWriterLeaseSQL, g.token, g.ttl.Milliseconds())
	if err != nil {
		return errors.Join(errWriterGuardDatabase, ctx.Err())
	}

	if tag.RowsAffected() != 1 {
		return ErrWriterGuardLost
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
