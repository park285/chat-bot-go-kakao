package webhookinbox

import (
	"context"
	"errors"
	"fmt"

	"github.com/jackc/pgx/v5"
	"github.com/park285/shared-go/v2/pkg/irisdurable/pgstore"
)

// Inbox 잠금 뒤 draw 잠금을 얻은 후보만 같은 transaction에서 환불·종결한다.
// Draw가 잠겨 있거나 lease가 살아 있으면 다음 유지보수까지 원래 상태를 보존한다.
func (r *Repository) reconcileInbox(ctx context.Context, stale bool, maxAttempts int, query string, args ...any) (RecoveryResult, error) {
	var result RecoveryResult

	err := r.inTransaction(ctx, func(tx pgx.Tx, _ *pgstore.Store) error {
		rows, err := tx.Query(ctx, query, args...)
		if err != nil {
			return fmt.Errorf("lock inbox reconciliation candidates: %w", err)
		}

		ids, err := pgx.CollectRows(rows, pgx.RowTo[int64])
		if err != nil {
			return fmt.Errorf("read inbox reconciliation candidates: %w", err)
		}

		if len(ids) == 0 {
			return nil
		}

		var metadataCount int64

		if err := tx.QueryRow(ctx, queryReconcileLockedInbox, r.coreOptions.Scope, ids, stale, maxAttempts).Scan(
			&result.Retried, &result.Dead, &result.Unknown, &result.Completed, &result.Stale, &metadataCount,
		); err != nil {
			return fmt.Errorf("reconcile inbox draw evidence: %w", err)
		}

		if metadataCount != result.count() {
			return errors.New("webhook inbox metadata missing for reconciliation")
		}

		return nil
	})
	if err != nil {
		return RecoveryResult{}, err
	}

	return result, nil
}
