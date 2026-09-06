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
	if err := tx.QueryRow(t.Context(), `SELECT id FROM webhook_inbox
        WHERE message_id = 'message:locked-head' FOR UPDATE`).Scan(&lockedID); err != nil {
		t.Fatalf("lock head: %v", err)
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

func TestRepositoryCancelledClaimDoesNotSpendAttempt(t *testing.T) {
	repo, db := newTestRepository(t, WithOrderingPartitionKeyResolver(testExecutionOrderingPartition))
	admitPartitionMessage(t, repo, "cancelled", partitionTestUserA, partitionTestStandardLane)

	ctx, cancel := context.WithCancel(t.Context())
	cancel()
	_, err := repo.Claim(ctx, 1)
	if !errors.Is(err, context.Canceled) {
		t.Fatalf("cancelled claim error=%v, want context.Canceled", err)
	}

	var status string
	var attempts int
	if err := db.QueryRow(t.Context(), `SELECT status, attempts FROM webhook_inbox
        WHERE message_id = 'message:cancelled'`).Scan(&status, &attempts); err != nil {
		t.Fatalf("read cancelled admission: %v", err)
	}
	if status != "pending" || attempts != 0 {
		t.Fatalf("cancelled admission status=%s attempts=%d, want pending/0", status, attempts)
	}
	assertPredecessorTestEligibility(t, repo, "message:cancelled")
}

func rollbackClaimSQLTest(t *testing.T, tx pgx.Tx) {
	t.Helper()

	ctx, cancel := context.WithTimeout(context.WithoutCancel(t.Context()), 5*time.Second)
	defer cancel()
	if err := tx.Rollback(ctx); err != nil && !errors.Is(err, pgx.ErrTxClosed) {
		t.Errorf("rollback claim SQL test: %v", err)
	}
}
