package mentioninbox

import (
	"context"
	"errors"
	"fmt"
	"time"

	"github.com/jackc/pgx/v5"
	"github.com/park285/shared-go/v2/pkg/db/pgxdb"
)

func (repository *PostgresRepository) CompleteClaim(ctx context.Context, claimID string, completedAt time.Time) (err error) {
	tx, canonicalClaimID, err := repository.beginClaimTransition(ctx, claimID, "completion")
	if err != nil {
		return fmt.Errorf("initialize mention digest completion: %w", err)
	}

	defer pgxdb.RollbackDeferred(context.WithoutCancel(ctx), tx, &err)

	itemCount, changed, err := completeClaimTransaction(ctx, tx, canonicalClaimID, completedAt.UTC())
	if err != nil {
		return fmt.Errorf("apply mention digest completion: %w", err)
	}

	if commitErr := tx.Commit(ctx); commitErr != nil {
		return fmt.Errorf("commit mention digest completion: %w", commitErr)
	}

	if changed {
		repository.metrics.ObserveMentionInboxResolve(ResolutionDelivered, itemCount)
	}

	return nil
}

func completeClaimTransaction(
	ctx context.Context,
	tx pgx.Tx,
	claimID string,
	completedAt time.Time,
) (int, bool, error) {
	state, err := lockClaimState(ctx, tx, claimID)
	if err != nil {
		return 0, false, fmt.Errorf("lock claim for completion: %w", err)
	}

	if state == ClaimStateDelivered {
		return 0, false, nil
	}

	if state != ClaimStateReady {
		return 0, false, ErrClaimNotReady
	}

	itemCount, err := lockClaimedItemCount(ctx, tx, claimID)
	if err != nil {
		return 0, false, fmt.Errorf("lock items for completion: %w", err)
	}

	if itemCount == 0 {
		return 0, false, errors.Join(ErrPermanentValidation, errors.New("mention digest claim has no claimed items"))
	}

	if err := completeClaimRows(ctx, tx, claimID, completedAt, itemCount); err != nil {
		return 0, false, fmt.Errorf("update mention digest completion rows: %w", err)
	}

	return itemCount, true, nil
}

func completeClaimRows(ctx context.Context, tx pgx.Tx, claimID string, completedAt time.Time, itemCount int) error {
	itemTag, err := tx.Exec(ctx, queryCompleteItems, claimID, completedAt)
	if err != nil {
		return fmt.Errorf("complete mention digest claim items: %w", err)
	}

	if itemTag.RowsAffected() != int64(itemCount) {
		return errors.Join(
			ErrPermanentValidation,
			fmt.Errorf("complete mention digest claim items: updated %d of %d rows", itemTag.RowsAffected(), itemCount),
		)
	}

	claimTag, err := tx.Exec(ctx, queryCompleteClaim, claimID, completedAt)
	if err != nil {
		return fmt.Errorf("complete mention digest claim: %w", err)
	}

	if claimTag.RowsAffected() != 1 {
		return errors.Join(ErrPermanentValidation, errors.New("mention digest claim state changed during completion"))
	}

	return nil
}
