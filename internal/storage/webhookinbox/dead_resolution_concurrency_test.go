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

	var secondPID int

	if err := second.QueryRow(t.Context(), `SELECT pg_backend_pid()`).Scan(&secondPID); err != nil {
		t.Fatal(err)
	}

	ctx, cancel := context.WithTimeout(t.Context(), 5*time.Second)
	defer cancel()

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

	waitForDeadResolutionLock(t, db, secondPID)

	if err := first.Commit(t.Context()); err != nil {
		t.Fatal(err)
	}

	if err := <-finished; err != nil {
		t.Fatalf("concurrent same-operator resolution: %v", err)
	}

	if err := second.Commit(t.Context()); err != nil {
		t.Fatal(err)
	}

	if firstResult != readDeadResolutionRows(t, db) {
		t.Fatal("concurrent resolution rewrote the first operator's audit values or row versions")
	}
}

func waitForDeadResolutionLock(t *testing.T, db *pgxpool.Pool, pid int) {
	t.Helper()

	deadline := time.Now().Add(time.Second)
	for time.Now().Before(deadline) {
		var locked bool

		if err := db.QueryRow(t.Context(), `
			SELECT COALESCE(wait_event_type = 'Lock', false) FROM pg_stat_activity WHERE pid = $1`, pid,
		).Scan(&locked); err != nil {
			t.Fatal(err)
		}

		if locked {
			return
		}

		time.Sleep(time.Millisecond)
	}

	t.Fatal("concurrent resolution did not wait for the first transaction's row lock")
}
