package webhookinbox

import (
	"context"
	"errors"
	"testing"
	"time"

	"github.com/jackc/pgx/v5/pgxpool"
	"github.com/park285/iris-client-go/v5/webhook"
	"github.com/park285/shared-go/v2/pkg/db/pgxdb"
	"github.com/park285/shared-go/v2/pkg/workerpool"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/quota"
	"github.com/kapu/chat-bot-go-kakao/internal/storage/dbmigrate"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/dbtest"
)

func TestRuntimeFinalizerUsesReserveWithoutReplayingUnknownOutcome(t *testing.T) {
	t.Parallel()

	db, pool := newReservedInboxPool(t)

	cfg := testRuntimeConfig()

	cfg.CleanupTimeout = time.Second
	cfg.ProcessingLease = time.Minute
	cfg.TerminalRetention = 8 * 24 * time.Hour
	cfg.MaxQueueAge = 5 * time.Second

	repo, err := NewRepository(pool, InboxPolicy{Lease: cfg.ProcessingLease, TerminalRetention: cfg.TerminalRetention}, quota.InboxDrawReconciler{})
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

	queuedCtx, cancel := context.WithTimeout(t.Context(), 100*time.Millisecond)
	defer cancel()

	var value int

	if queryErr := pool.QueryRow(queuedCtx, "SELECT 1").Scan(&value); !errors.Is(queryErr, context.DeadlineExceeded) {
		t.Fatalf("ordinary query while reserve is free = %v", queryErr)
	}

	finish(JobOutcomeUnknown)

	waitForUnknownInboxReview(t, db, "message:control-reserve")

	held.Release()

	if queryErr := pool.QueryRow(t.Context(), "SELECT 1").Scan(&value); queryErr != nil || value != 1 {
		t.Fatalf("ordinary connection reuse = %d, %v", value, queryErr)
	}
}

func newReservedInboxPool(t *testing.T) (*pgxpool.Pool, *pgxpool.Pool) {
	t.Helper()

	db, dsn := dbtest.NewTempDBWithDSN(t, dbtest.RequireDSN(t), t.Name())
	if err := dbmigrate.Apply(t.Context(), db); err != nil {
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

	return db, pool
}

func waitForUnknownInboxReview(t *testing.T, db *pgxpool.Pool, messageID string) {
	t.Helper()

	deadline := time.Now().Add(2 * time.Second)

	for {
		var status, reason string

		if err := db.QueryRow(t.Context(), "SELECT status, COALESCE(terminal_reason, '') FROM iris_webhook_inbox WHERE message_id=$1", messageID).Scan(&status, &reason); err != nil {
			t.Fatal(err)
		}

		if status == "manual_review" {
			if reason != string(JobOutcomeUnknown) {
				t.Fatalf("manual review reason = %q", reason)
			}

			return
		}

		if time.Now().After(deadline) {
			t.Fatalf("finalizer did not settle through reserve: status=%q", status)
		}

		time.Sleep(5 * time.Millisecond)
	}
}
