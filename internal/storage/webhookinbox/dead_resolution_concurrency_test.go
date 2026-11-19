package webhookinbox

import (
	"context"
	"sync"
	"testing"
	"time"

	"github.com/jackc/pgx/v5/pgxpool"
)

func TestResolveWebhookInboxDeadConcurrentSameOperatorIsNoOpAfterLock(t *testing.T) {
	t.Parallel()

	_, db := newTestRepository(t)
	seedDeadResolutionRows(t, db)

	query := readDeadResolutionSQL(t)
	first := beginDeadResolution(t, db)
	second := beginDeadResolution(t, db)
	setDeadResolutionInputs(t, first, new(resolutionBatchIDs), new("kapu"))
	setDeadResolutionInputs(t, second, new("{8,7,6,5,4,3,2,1}"), new("kapu"))
	execDeadResolutionSetup(t, first, query)

	firstResult := readDeadResolutionRows(t, first)

	firstPID := first.Conn().PgConn().PID()
	secondPID := second.Conn().PgConn().PID()

	ctx, cancel := context.WithCancel(t.Context())

	var group sync.WaitGroup

	finished := make(chan error, 1)

	group.Go(func() {
		_, err := second.Exec(ctx, query)
		finished <- err
	})

	defer func() {
		rollbackDeadResolution(t, first)
		cancel()
		group.Wait()
	}()

	waitForDeadResolutionLock(t, db, firstPID, secondPID)

	if err := first.Commit(t.Context()); err != nil {
		t.Fatal(err)
	}

	select {
	case err := <-finished:
		if err != nil {
			t.Fatalf("concurrent same-operator resolution: %v", err)
		}
	case <-time.After(5 * time.Second):
		t.Fatal("second resolution did not finish after the first committed")
	}

	if err := second.Commit(t.Context()); err != nil {
		t.Fatal(err)
	}

	if firstResult != readDeadResolutionRows(t, db) {
		t.Fatal("concurrent resolution rewrote the first operator's audit values or row versions")
	}
}

func waitForDeadResolutionLock(t *testing.T, db *pgxpool.Pool, holder, waiter uint32) {
	t.Helper()

	ctx, cancel := context.WithTimeout(t.Context(), time.Second)
	defer cancel()

	for {
		var locked bool

		if err := db.QueryRow(ctx, `SELECT $1::integer = ANY(pg_blocking_pids($2))`, holder, waiter).Scan(&locked); err != nil {
			t.Fatalf("waiting for backend %d to block on %d: %v", waiter, holder, err)
		}

		if locked {
			return
		}
	}
}
