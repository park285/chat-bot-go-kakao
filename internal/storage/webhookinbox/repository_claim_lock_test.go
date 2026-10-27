package webhookinbox

import (
	"context"
	"errors"
	"testing"
	"time"

	"github.com/jackc/pgx/v5"
	"github.com/park285/shared-go/v2/pkg/db/pgxdb"
	"github.com/park285/shared-go/v2/pkg/irisdurable/pgstore"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/quota"
)

func TestRepositoryClaimSkipsLockedHeadWithoutOvertaking(t *testing.T) {
	t.Parallel()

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

	if err := pgxdb.Rollback(t.Context(), tx); err != nil {
		t.Fatalf("release head lock: %v", err)
	}

	assertPredecessorTestEligibility(t, repo, "message:locked-head")
}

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

	if queryErr := db.QueryRow(t.Context(), `SELECT status, attempts FROM iris_webhook_inbox
	        WHERE message_id = 'message:canceled'`).Scan(&status, &attempts); queryErr != nil {
		t.Fatalf("read canceled admission: %v", queryErr)
	}

	if status != testInboxStatusPending || attempts != 0 {
		t.Fatalf("canceled admission status=%s attempts=%d, want pending/0", status, attempts)
	}

	assertPredecessorTestEligibility(t, repo, "message:canceled")
}

func rollbackClaimSQLTest(t *testing.T, tx pgx.Tx) {
	t.Helper()

	if err := pgxdb.Rollback(t.Context(), tx); err != nil {
		t.Errorf("rollback claim SQL test: %v", err)
	}
}

func TestRepositoryCanceledTransitionRollsBackAndReusesConnection(t *testing.T) {
	t.Parallel()

	_, db := newTestRepository(t)

	pool, err := pgxdb.OpenPoolDSN(t.Context(), db.Config().ConnString(), pgxdb.Options{
		Pool: pgxdb.PoolConfig{MaxConns: 1},
		Ping: pgxdb.PingConfig{PingTimeout: 5 * time.Second},
	})
	if err != nil {
		t.Fatal(err)
	}

	t.Cleanup(pool.Close)

	repo, err := NewRepository(pool, testInboxPolicy, quota.InboxDrawReconciler{})
	if err != nil {
		t.Fatal(err)
	}

	ctx, cancel := context.WithCancel(t.Context())
	defer cancel()

	var originalPID uint32

	wantErr := errors.New("transition failed after cancellation")

	err = repo.inTransaction(ctx, func(tx pgx.Tx, _ *pgstore.Store) error {
		originalPID = tx.Conn().PgConn().PID()
		if _, execErr := tx.Exec(ctx, `CREATE TEMP TABLE rollback_probe (id integer) ON COMMIT PRESERVE ROWS`); execErr != nil {
			return execErr
		}

		cancel()

		return wantErr
	})

	if !errors.Is(err, wantErr) {
		t.Fatalf("transition error=%v, want original failure", err)
	}

	conn, err := pool.Acquire(t.Context())
	if err != nil {
		t.Fatal(err)
	}
	defer conn.Release()

	if got := conn.Conn().PgConn().PID(); got != originalPID {
		t.Fatalf("backend=%d, want original backend %d", got, originalPID)
	}

	if got := conn.Conn().PgConn().TxStatus(); got != 'I' {
		t.Fatalf("transaction status=%q, want idle", got)
	}

	var rolledBack bool

	if err := conn.QueryRow(t.Context(), `SELECT to_regclass('pg_temp.rollback_probe') IS NULL`).Scan(&rolledBack); err != nil {
		t.Fatal(err)
	}

	if !rolledBack {
		t.Fatal("canceled transition left its table behind")
	}
}
