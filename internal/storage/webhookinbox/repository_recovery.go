package webhookinbox

import (
	"context"
	"fmt"

	"github.com/jackc/pgx/v5"
	"github.com/jackc/pgx/v5/pgtype"
	"github.com/park285/shared-go/v2/pkg/irisdurable/pgstore"
)

// Inbox 잠금 뒤 draw 잠금을 얻은 후보만 같은 transaction에서 환불·종결한다.
// Draw가 잠겨 있거나 lease가 살아 있으면 다음 유지보수까지 원래 상태를 보존한다.
func (r *Repository) reconcileInbox(ctx context.Context, stale bool, maxAttempts int, query string, args ...any) (RecoveryResult, error) {
	var result RecoveryResult

	err := r.inTransaction(ctx, func(tx pgx.Tx, core *pgstore.Store) error {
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

		rows, err = tx.Query(ctx, queryReconcileLockedInbox, r.coreOptions.Scope, ids, stale, maxAttempts)
		if err != nil {
			return fmt.Errorf("reconcile inbox draw evidence: %w", err)
		}

		decisions, err := pgx.CollectRows(rows, func(row pgx.CollectableRow) (pgstore.InboxRecoveryDecision, error) {
			var (
				decision pgstore.InboxRecoveryDecision
				lease    pgtype.Timestamptz
			)

			scanErr := row.Scan(&decision.ID, &decision.MessageID, &decision.ClaimToken, &decision.Attempts,
				&lease, &decision.Status, &decision.Reason)

			decision.LeaseUntil = lease.Time

			return decision, scanErr
		})
		if err != nil {
			return fmt.Errorf("read inbox recovery decisions: %w", err)
		}

		if applyErr := core.ApplyInboxRecovery(ctx, decisions); applyErr != nil {
			return fmt.Errorf("apply inbox recovery decisions: %w", applyErr)
		}

		result, err = updateRecoveryMetadata(ctx, tx, decisions)
		if err != nil {
			return err
		}

		return nil
	})
	if err != nil {
		return RecoveryResult{}, err
	}

	return result, nil
}

func updateRecoveryMetadata(ctx context.Context, tx pgx.Tx, decisions []pgstore.InboxRecoveryDecision) (RecoveryResult, error) {
	// SQL의 다섯 결과별로 묶어 batch 크기와 무관하게 metadata 쓰기를 제한한다.
	groups := [...]struct {
		ids    []int64
		detail string
		retry  bool
	}{
		{detail: "processing lease expired", retry: true},
		{detail: "processing lease expired; max attempts exhausted"},
		{detail: "outcome_unknown"},
		{detail: ""},
		{detail: "inbox age exceeded"},
	}

	for i := range decisions {
		decision := &decisions[i]

		var index int

		switch {
		case decision.Status == "pending":
			index = 0
		case decision.Reason == "outcome_unknown":
			index = 2
		case decision.Status == "manual_review":
			index = 1
		case decision.Reason == "inbox age exceeded":
			index = 4
		default:
			index = 3
		}

		groups[index].ids = append(groups[index].ids, decision.ID)
	}

	for _, group := range groups {
		if err := updateInboxMetadata(ctx, tx, group.ids, &group.detail, group.retry); err != nil {
			return RecoveryResult{}, fmt.Errorf("reconcile inbox metadata: %w", err)
		}
	}

	return RecoveryResult{
		Retried:   int64(len(groups[0].ids)),
		Dead:      int64(len(groups[1].ids) + len(groups[2].ids)),
		Unknown:   int64(len(groups[2].ids)),
		Completed: int64(len(groups[3].ids)),
		Stale:     int64(len(groups[4].ids)),
	}, nil
}
