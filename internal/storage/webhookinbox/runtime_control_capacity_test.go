package webhookinbox

import (
	"context"
	"errors"
	"math"
	"testing"
	"testing/synctest"
	"time"

	"github.com/jackc/pgx/v5/multitracer"
	"github.com/jackc/pgx/v5/pgxpool"
	"github.com/park285/iris-client-go/v6/webhook"
	"github.com/park285/shared-go/postgres/pgxdb"
	"github.com/park285/shared-go/v2/pkg/workerpool"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/quota"
	"github.com/kapu/chat-bot-go-kakao/internal/storage/dbmigrate"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/dbtest"
)

func TestRuntimeFinalizerUsesReserveWithoutReplayingUnknownOutcome(t *testing.T) {
	t.Parallel()

	db, pool := newReservedInboxPool(t)
	assertOrdinaryReserveGate(t, pool)

	waitForSettlement := observeInboxSettlement(t, db)

	cfg := testRuntimeConfig()

	lifetime := time.Duration(math.MaxInt64 / 4)

	if deadline, ok := t.Deadline(); ok {
		lifetime = min(lifetime, time.Until(deadline))
	}

	cfg.JobTimeout = lifetime
	cfg.CleanupTimeout = lifetime
	cfg.MaxQueueAge = lifetime

	repo, err := NewRepository(pool, InboxPolicy{Lease: 4 * lifetime, TerminalRetention: 8 * 24 * time.Hour}, quota.InboxDrawReconciler{})
	if err != nil {
		t.Fatal(err)
	}

	handler := &trackedChildHandler{started: make(chan struct{}), done: make(chan func(workerpool.JobOutcome), 1)}

	runtime, err := NewRuntime(t.Context(), repo, handler, cfg)
	if err != nil {
		t.Fatal(err)
	}

	t.Cleanup(func() { closeRuntimeForTest(t, runtime) })

	message := &webhook.Message{Msg: "control", Room: testInboxRoom, JSON: &webhook.MessageJSON{MessageID: "control-reserve"}}
	if admitErr := runtime.AdmitMessage(t.Context(), message, testIrisBody(t, message)); admitErr != nil {
		t.Fatal(admitErr)
	}

	var finish func(workerpool.JobOutcome)

	select {
	case finish = <-handler.done:
	case <-time.After(3 * time.Second):
		t.Fatal("inbox handler did not start")
	}

	held, err := pool.Acquire(t.Context())
	if err != nil {
		t.Fatal(err)
	}
	defer held.Release()

	finish(JobOutcomeUnknown)
	waitForSettlement("message:control-reserve")

	assertUnknownInboxReview(t, db, "message:control-reserve")

	held.Release()

	var value int

	if queryErr := pool.QueryRow(t.Context(), "SELECT 1").Scan(&value); queryErr != nil || value != 1 {
		t.Fatalf("ordinary connection reuse = %d, %v", value, queryErr)
	}
}

func assertOrdinaryReserveGate(t *testing.T, pool *pgxpool.Pool) {
	t.Helper()

	held, err := pool.Acquire(t.Context())
	if err != nil {
		t.Fatal(err)
	}
	defer held.Release()

	synctest.Test(t, func(t *testing.T) {
		deadline := time.Now().Add(100 * time.Millisecond)

		queuedCtx, cancel := context.WithDeadline(t.Context(), deadline)
		defer cancel()

		var (
			leftGateAt         time.Time
			gateErr, callerErr error
		)

		probeCtx := context.WithValue(queuedCtx, reserveGateProbe{}, func(err error) {
			leftGateAt, gateErr, callerErr = time.Now(), err, queuedCtx.Err()
		})

		var value int

		queryErr := pool.QueryRow(probeCtx, "SELECT 1").Scan(&value)

		if gateErr == nil {
			t.Fatalf("ordinary acquire passed the reserve gate alive; query error = %v", queryErr)
		}

		if !errors.Is(gateErr, context.DeadlineExceeded) || !errors.Is(callerErr, context.DeadlineExceeded) || !leftGateAt.Equal(deadline) {
			t.Fatalf("ordinary acquire left gate at %v with gate error %v, caller error %v; want caller deadline %v", leftGateAt, gateErr, callerErr, deadline)
		}

		if !errors.Is(queryErr, context.DeadlineExceeded) {
			t.Fatalf("ordinary query while reserve is free = %v", queryErr)
		}
	})
}

type reserveGateProbe struct{}

func (reserveGateProbe) TraceAcquireStart(ctx context.Context, _ *pgxpool.Pool, _ pgxpool.TraceAcquireStartData) context.Context {
	if observe, ok := ctx.Value(reserveGateProbe{}).(func(error)); ok {
		observe(ctx.Err())

		if ctx.Err() == nil {
			stopped, cancel := context.WithCancel(ctx)
			cancel()

			return stopped
		}
	}

	return ctx
}

func (reserveGateProbe) TraceAcquireEnd(context.Context, *pgxpool.Pool, pgxpool.TraceAcquireEndData) {
}

func newReservedInboxPool(t *testing.T) (*pgxpool.Pool, *pgxpool.Pool) {
	t.Helper()

	db, dsn := dbtest.NewTempDBWithDSN(t, dbtest.RequireDSN(t), t.Name())
	if err := dbmigrate.Apply(t.Context(), db, db.Config().ConnConfig.User); err != nil {
		t.Fatal(err)
	}

	pool, err := pgxdb.OpenPoolDSN(t.Context(), dsn, pgxdb.Options{
		Pool:          pgxdb.PoolConfig{MaxConns: 2},
		Ping:          pgxdb.PingConfig{PingTimeout: 5 * time.Second},
		AcquirePolicy: &pgxdb.AcquirePolicy{ReservedConns: 1, Timeout: 5 * time.Second},
	})
	if err != nil {
		t.Fatal(err)
	}

	t.Cleanup(pool.Close)

	tracer, ok := pool.Config().ConnConfig.Tracer.(*multitracer.Tracer)
	if !ok {
		t.Fatal("missing acquire policy tracer")
	}

	tracer.PoolAcquireTracers = append(tracer.PoolAcquireTracers, reserveGateProbe{})

	return db, pool
}

func assertUnknownInboxReview(t *testing.T, db *pgxpool.Pool, messageID string) {
	t.Helper()

	var status, reason string

	if err := db.QueryRow(t.Context(), "SELECT status, COALESCE(terminal_reason, '') FROM iris_webhook_inbox WHERE message_id=$1", messageID).Scan(&status, &reason); err != nil {
		t.Fatal(err)
	}

	if status != "manual_review" || reason != string(JobOutcomeUnknown) {
		t.Fatalf("settled inbox = %q, %q; want manual review for unknown outcome", status, reason)
	}
}
