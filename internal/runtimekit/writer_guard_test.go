package runtimekit

import (
	"context"
	"errors"
	"fmt"
	"slices"
	"strings"
	"sync/atomic"
	"testing"
	"testing/synctest"
	"time"

	"github.com/jackc/pgx/v5/pgconn"
	"github.com/park285/shared-go/postgres/pgxdb"

	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/migrateddb"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/testutil"
)

func TestWriterGuardAcquisitionRenewalAndFencedRelease(t *testing.T) {
	t.Parallel()

	pool := migrateddb.New(t)
	ctx := t.Context()

	guard, acquireErr := AcquireWriterGuard(ctx, pool, time.Minute)
	if acquireErr != nil {
		t.Fatal(acquireErr)
	}

	defer testutil.CloseNow(t, "guard.Close", func() error { return guard.CloseContext(ctx) })

	if _, err := AcquireWriterGuard(ctx, pool, time.Minute); !errors.Is(err, ErrWriterGuardHeld) {
		t.Fatalf("acquire with live owner = %v", err)
	}

	if _, err := pool.Exec(ctx, `UPDATE public.chatbot_writer_lease SET expires_at = clock_timestamp() + interval '5 seconds'`); err != nil {
		t.Fatal(err)
	}

	if err := guard.renewNow(ctx); err != nil {
		t.Fatal(err)
	}

	var renewed bool

	if err := pool.QueryRow(ctx, `SELECT expires_at > clock_timestamp() + interval '30 seconds' FROM public.chatbot_writer_lease`).Scan(&renewed); err != nil || !renewed {
		t.Fatalf("renewed = %v, %v", renewed, err)
	}

	if _, err := pool.Exec(ctx, `UPDATE public.chatbot_writer_lease SET expires_at = clock_timestamp()`); err != nil {
		t.Fatal(err)
	}

	if err := guard.renewNow(ctx); !errors.Is(err, ErrWriterGuardLost) {
		t.Fatalf("renew expired lease = %v", err)
	}

	next, err := AcquireWriterGuard(ctx, pool, time.Minute)
	if err != nil {
		t.Fatal(err)
	}

	defer testutil.CloseNow(t, "next.Close", func() error { return next.CloseContext(ctx) })

	if err := guard.CloseContext(ctx); err != nil {
		t.Fatal(err)
	}

	if err := next.renewNow(ctx); err != nil {
		t.Fatalf("renew after stale release: %v", err)
	}

	if err := next.CloseContext(ctx); err != nil {
		t.Fatal(err)
	}

	var held bool

	if err := pool.QueryRow(ctx, `SELECT EXISTS (SELECT FROM public.chatbot_writer_lease)`).Scan(&held); err != nil || held {
		t.Fatalf("lease held after close = %v, %v", held, err)
	}
}

type renewResult struct {
	tag pgconn.CommandTag
	err error
}

type renewScript struct {
	ok, ownerLost, transient, timedOut renewResult
}

func newRenewScript() renewScript {
	return renewScript{
		ok:        renewResult{tag: pgconn.NewCommandTag("UPDATE 1")},
		ownerLost: renewResult{tag: pgconn.NewCommandTag("UPDATE 0")},
		transient: renewResult{err: errors.New("temporary database failure")},
		timedOut:  renewResult{err: context.DeadlineExceeded},
	}
}

type scriptedRenewClient struct {
	pgxdb.Querier

	steps []func(context.Context) renewResult
	calls atomic.Int32
}

func (c *scriptedRenewClient) Exec(ctx context.Context, _ string, _ ...any) (pgconn.CommandTag, error) {
	call := int(c.calls.Add(1)) - 1
	if call >= len(c.steps) {
		panic(fmt.Sprintf("unexpected renew call %d", call+1))
	}

	result := c.steps[call](ctx)

	return result.tag, result.err
}

func respond(result renewResult) func(context.Context) renewResult {
	return func(context.Context) renewResult { return result }
}

func newScriptedWriterGuard(ttl time.Duration, steps ...func(context.Context) renewResult) (*WriterGuard, *scriptedRenewClient) {
	client := &scriptedRenewClient{steps: steps}

	return &WriterGuard{
		client:        client,
		token:         "owner-1",
		ttl:           ttl,
		stop:          make(chan struct{}),
		done:          make(chan struct{}),
		lost:          make(chan struct{}),
		leaseDeadline: time.Now().Add(ttl),
	}, client
}

func TestWriterGuardRenewRetriesTransientFailure(t *testing.T) {
	t.Parallel()

	script := newRenewScript()

	synctest.Test(t, func(t *testing.T) {
		guard, client := newScriptedWriterGuard(time.Minute, respond(script.transient), respond(script.ok))

		if err := guard.renewNow(t.Context()); err != nil {
			t.Fatalf("Renew() error = %v", err)
		}

		if got := client.calls.Load(); got != 2 {
			t.Fatalf("renew attempts = %d, want 2", got)
		}

		if err := guard.Err(); err != nil {
			t.Fatalf("Err() = %v, want nil", err)
		}

		select {
		case <-guard.Lost():
			t.Fatal("Lost channel closed after a recovered transient failure")
		default:
		}
	})
}

func TestWriterGuardRenewPersistentFailureLosesWithinLeaseTTL(t *testing.T) {
	t.Parallel()

	const ttl = 30 * time.Second

	script := newRenewScript()

	synctest.Test(t, func(t *testing.T) {
		startedAt := time.Now()
		guard, client := newScriptedWriterGuard(ttl,
			slices.Repeat([]func(context.Context) renewResult{respond(script.transient)}, 3)...)

		if err := guard.renewNow(t.Context()); !errors.Is(err, errWriterGuardDatabase) || strings.Contains(err.Error(), "temporary database failure") {
			t.Fatalf("Renew() error = %v, want the persistent database error", err)
		}

		if got := client.calls.Load(); got != 3 {
			t.Fatalf("renew attempts = %d, want 3", got)
		}

		if lostAt := time.Now(); lostAt.After(startedAt.Add(ttl)) {
			t.Fatalf("loss recorded at %s, after lease deadline %s", lostAt, startedAt.Add(ttl))
		}

		select {
		case <-guard.Lost():
		default:
			t.Fatal("Lost channel remained open after persistent renew failures")
		}
	})
}

func TestWriterGuardRenewOwnerMismatchLosesWithoutRetry(t *testing.T) {
	t.Parallel()

	script := newRenewScript()

	synctest.Test(t, func(t *testing.T) {
		guard, client := newScriptedWriterGuard(time.Minute, respond(script.ownerLost))

		if err := guard.renewNow(t.Context()); !errors.Is(err, ErrWriterGuardLost) {
			t.Fatalf("Renew() error = %v, want %v", err, ErrWriterGuardLost)
		}

		if got := client.calls.Load(); got != 1 {
			t.Fatalf("renew attempts = %d, want 1", got)
		}

		select {
		case <-guard.Lost():
		default:
			t.Fatal("Lost channel remained open after owner mismatch")
		}
	})
}

func TestWriterGuardRenewExpiredLeaseDoesNotAttemptCAS(t *testing.T) {
	t.Parallel()

	synctest.Test(t, func(t *testing.T) {
		guard, client := newScriptedWriterGuard(time.Minute)

		guard.leaseDeadline = time.Now()

		if err := guard.Err(); !errors.Is(err, ErrWriterGuardLost) {
			t.Fatalf("expired lease reported ready before renewal: %v", err)
		}

		select {
		case <-guard.Lost():
		default:
			t.Fatal("readiness did not publish expired ownership")
		}

		if err := guard.renewNow(t.Context()); !errors.Is(err, ErrWriterGuardLost) {
			t.Fatalf("Renew() error = %v, want %v", err, ErrWriterGuardLost)
		}

		if got := client.calls.Load(); got != 0 {
			t.Fatalf("renew attempts = %d, want 0 after lease expiry", got)
		}
	})
}

func TestWriterGuardRenewSuccessAfterLeaseExpiryIsLost(t *testing.T) {
	t.Parallel()

	const ttl = 30 * time.Second

	script := newRenewScript()

	synctest.Test(t, func(t *testing.T) {
		guard, _ := newScriptedWriterGuard(ttl, func(context.Context) renewResult {
			time.Sleep(ttl)

			return script.ok
		})

		if err := guard.renewNow(t.Context()); !errors.Is(err, ErrWriterGuardLost) {
			t.Fatalf("Renew() error = %v, want %v", err, ErrWriterGuardLost)
		}

		select {
		case <-guard.Lost():
		default:
			t.Fatal("Lost channel remained open after renew completed beyond the lease deadline")
		}
	})
}

func TestWriterGuardRenewLoopKeepsGuardThroughStallWithinLease(t *testing.T) {
	t.Parallel()

	const (
		ttl   = 30 * time.Second
		stall = 15 * time.Second
	)

	script := newRenewScript()

	synctest.Test(t, func(t *testing.T) {
		stalled := func(ctx context.Context) renewResult {
			select {
			case <-time.After(stall):
				return script.ok
			case <-ctx.Done():
				return script.timedOut
			}
		}
		guard, client := newScriptedWriterGuard(ttl, stalled, respond(script.ok))

		go guard.renewLoop(t.Context(), time.Now().Add(ttl/3))

		time.Sleep(ttl/3 + stall)
		synctest.Wait()

		if err := guard.Err(); err != nil {
			t.Fatalf("Err() = %v, want nil while the lease outlived a %s database stall", err, stall)
		}

		close(guard.stop)
		<-guard.Done()

		if got := client.calls.Load(); got != 2 {
			t.Fatalf("renew attempts = %d, want the stalled renewal and the queued tick", got)
		}
	})
}

func TestWriterGuardRenewDoesNotRetryWithoutDelayBudget(t *testing.T) {
	t.Parallel()

	const ttl = 30 * time.Second

	script := newRenewScript()

	synctest.Test(t, func(t *testing.T) {
		guard, client := newScriptedWriterGuard(ttl, func(context.Context) renewResult {
			time.Sleep(ttl - ttl/writerGuardRenewRetryDivisor)

			return script.transient
		})

		if err := guard.renewNow(t.Context()); !errors.Is(err, errWriterGuardDatabase) {
			t.Fatalf("Renew() error = %v, want the database error without retry", err)
		}

		if got := client.calls.Load(); got != 1 {
			t.Fatalf("renew attempts = %d, want 1 without retry delay budget", got)
		}
	})
}

func TestWriterGuardCloseContextHonorsContextWhileRenewLoopIsBlocked(t *testing.T) {
	t.Parallel()

	guard, _ := newScriptedWriterGuard(time.Minute)

	ctx, cancel := context.WithTimeout(t.Context(), 20*time.Millisecond)
	defer cancel()

	done := make(chan error, 1)

	go func() {
		done <- guard.CloseContext(ctx)
	}()

	select {
	case err := <-done:
		if !errors.Is(err, context.DeadlineExceeded) {
			t.Fatalf("CloseContext() error = %v, want %v", err, context.DeadlineExceeded)
		}
	case <-time.After(200 * time.Millisecond):
		t.Fatal("CloseContext did not return after context deadline")
	}
}

func (g *WriterGuard) renewNow(ctx context.Context) error {
	if err := g.renew(ctx); err != nil {
		g.recordLoss(err)

		return fmt.Errorf("renew writer guard: %w", err)
	}

	return nil
}
