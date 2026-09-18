package webhookinbox

import (
	"context"
	"errors"
	"testing"
	"time"

	"github.com/jackc/pgx/v5"
)

func TestRepositoryClaimSkipsLockedHeadWithoutOvertaking(t *testing.T) {
	repo, db := newTestRepository(t, WithOrderingPartitionKeyResolver(testExecutionOrderingPartition))
	admitPartitionMessage(t, repo, "locked-head", partitionTestUserA, partitionTestStandardLane)
	admitPartitionMessage(t, repo, "blocked-tail", partitionTestUserA, partitionTestStandardLane)
	admitPartitionMessage(t, repo, "independent", partitionTestUserB, partitionTestStandardLane)

	tx, err := db.Begin(t.Context())
	if err != nil {
		t.Fatalf("begin head lock: %v", err)
	}

	t.Cleanup(func() { rollbackClaimSQLTest(t, tx) })

	var lockedID int64

	if queryErr := tx.QueryRow(t.Context(), `SELECT id FROM iris_webhook_inbox
	        WHERE message_id = 'message:locked-head' FOR UPDATE`).Scan(&lockedID); queryErr != nil {
		t.Fatalf("lock head: %v", queryErr)
	}

	snapshot, err := repo.ReadReadySnapshot(t.Context())
	if err != nil || snapshot.Depth != 2 {
		t.Fatalf("ready snapshot depth=%d error=%v, want 2 logical heads", snapshot.Depth, err)
	}

	ctx, cancel := context.WithTimeout(t.Context(), 5*time.Second)
	defer cancel()

	claimed, err := repo.Claim(ctx, 3)
	if err != nil || len(claimed.Items) != 1 || claimed.Items[0].MessageID != "message:independent" {
		t.Fatalf("claim while locked: %#v, %v; want only independent partition", claimed, err)
	}

	if err := tx.Rollback(t.Context()); err != nil {
		t.Fatalf("release head lock: %v", err)
	}

	assertPredecessorTestEligibility(t, repo, "message:locked-head")
}

func TestRepositoryCanceledClaimDoesNotSpendAttempt(t *testing.T) {
	repo, db := newTestRepository(t, WithOrderingPartitionKeyResolver(testExecutionOrderingPartition))
	admitPartitionMessage(t, repo, "canceled", partitionTestUserA, partitionTestStandardLane)

	ctx, cancel := context.WithCancel(t.Context())
	cancel()

	_, err := repo.Claim(ctx, 1)
	if !errors.Is(err, context.Canceled) {
		t.Fatalf("canceled claim error=%v, want context.Canceled", err)
	}

	var (
		status   string
		attempts int
	)

	if queryErr := db.QueryRow(t.Context(), `SELECT status, attempts FROM iris_webhook_inbox
	        WHERE message_id = 'message:canceled'`).Scan(&status, &attempts); queryErr != nil {
		t.Fatalf("read canceled admission: %v", queryErr)
	}

	if status != "pending" || attempts != 0 {
		t.Fatalf("canceled admission status=%s attempts=%d, want pending/0", status, attempts)
	}

	assertPredecessorTestEligibility(t, repo, "message:canceled")
}

func rollbackClaimSQLTest(t *testing.T, tx pgx.Tx) {
	t.Helper()

	ctx, cancel := context.WithTimeout(context.WithoutCancel(t.Context()), 5*time.Second)
	defer cancel()

	if err := tx.Rollback(ctx); err != nil && !errors.Is(err, pgx.ErrTxClosed) {
		t.Errorf("rollback claim SQL test: %v", err)
	}
}
