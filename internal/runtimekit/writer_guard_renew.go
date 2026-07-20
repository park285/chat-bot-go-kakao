package runtimekit

import (
	"context"
	"errors"
	"fmt"
	"time"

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

	if loopCtx == nil {
		loopCtx = context.Background()
	}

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
	if ctx == nil {
		ctx = context.Background()
	}

	g.renewMu.Lock()
	defer g.renewMu.Unlock()

	if g.now == nil {
		g.now = time.Now
	}

	if g.renewRetryWait == nil {
		g.renewRetryWait = waitWriterGuardRenewRetry
	}

	if g.leaseDeadline.IsZero() {
		g.leaseDeadline = g.now().Add(g.ttl)
	}

	var err error

	for attempt := range writerGuardRenewMaxAttempts {
		attemptStartedAt := g.now()
		remaining := g.leaseDeadline.Sub(attemptStartedAt)

		if remaining <= 0 {
			err = ErrWriterGuardLost

			break
		}

		attemptCtx, cancel := context.WithTimeout(ctx, remaining)

		err = g.renewOwned(attemptCtx)

		cancel()

		if err == nil {
			if !g.now().Before(g.leaseDeadline) {
				err = ErrWriterGuardLost

				break
			}

			g.leaseDeadline = attemptStartedAt.Add(g.ttl)

			return nil
		}

		if errors.Is(err, ErrWriterGuardLost) || attempt == writerGuardRenewMaxAttempts-1 {
			break
		}

		remaining = g.leaseDeadline.Sub(g.now())

		delay := g.ttl / writerGuardRenewRetryDivisor

		if remaining <= 0 {
			err = ErrWriterGuardLost

			break
		}

		if delay <= 0 || delay >= remaining {
			break
		}

		if waitErr := g.renewRetryWait(ctx, delay); waitErr != nil {
			return fmt.Errorf("wait to retry writer guard ttl renewal: %w", waitErr)
		}
	}

	return fmt.Errorf("renew writer guard ttl: %w", err)
}

func (g *ValkeyWriterGuard) renewOwned(ctx context.Context) error {
	if g.renewOwnedKey != nil {
		if err := g.renewOwnedKey(ctx); err != nil {
			return fmt.Errorf("renew owned writer guard key: %w", err)
		}

		return nil
	}

	if err := g.casOwnedKey(ctx, func(builder valkey.Builder) valkey.Completed {
		return builder.Pexpire().Key(g.key).Milliseconds(g.ttl.Milliseconds()).Build()
	}); err != nil {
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
