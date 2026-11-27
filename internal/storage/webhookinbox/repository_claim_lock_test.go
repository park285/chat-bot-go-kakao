package webhookinbox

import (
	"context"
	"errors"
	"fmt"
	"testing"

	"github.com/park285/shared-go/sqlite/sqlitestore"

	"github.com/kapu/chat-bot-go-kakao/internal/storage/statedb"
)

func TestRepositoryCanceledClaimDoesNotSpendAttempt(t *testing.T) {
	t.Parallel()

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

	if queryErr := db.Reader().QueryRowContext(t.Context(), `SELECT status, attempts FROM iris_webhook_inbox
	        WHERE message_id = 'message:canceled'`).Scan(&status, &attempts); queryErr != nil {
		t.Fatalf("read canceled admission: %v", queryErr)
	}

	if status != testInboxStatusPending || attempts != 0 {
		t.Fatalf("canceled admission status=%s attempts=%d, want pending/0", status, attempts)
	}

	assertPredecessorTestEligibility(t, repo, "message:canceled")
}

func TestRepositoryCanceledTransitionRollsBackAndReusesWriter(t *testing.T) {
	t.Parallel()

	repo, db := newTestRepository(t)

	ctx, cancel := context.WithCancel(t.Context())
	defer cancel()

	wantErr := errors.New("transition failed after cancellation")

	err := repo.inTransaction(ctx, func(tx *statedb.Tx, _ *sqlitestore.Store) error {
		if _, execErr := tx.ExecContext(ctx, `CREATE TABLE rollback_probe (id INTEGER)`); execErr != nil {
			return fmt.Errorf("create rollback probe: %w", execErr)
		}

		cancel()

		return wantErr
	})
	if !errors.Is(err, wantErr) {
		t.Fatalf("transition error=%v, want original failure", err)
	}

	var probes int

	if err := db.Reader().QueryRowContext(t.Context(), `SELECT count(*) FROM sqlite_schema WHERE name = 'rollback_probe'`).Scan(&probes); err != nil {
		t.Fatal(err)
	}

	if probes != 0 {
		t.Fatal("canceled transition left its table behind")
	}

	admitTransitionRows(t, repo, "after-cancel")
	assertInboxStatusCount(t, db, testInboxStatusPending, 1)
}
