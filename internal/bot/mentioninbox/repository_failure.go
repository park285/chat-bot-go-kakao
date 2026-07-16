package mentioninbox

import (
	"context"
	"errors"
	"fmt"
	"time"

	"github.com/jackc/pgx/v5"
)

// FailClaim atomically releases an active claim after a permanent validation or
// delivery failure. Claimed items become terminal ignored rows and lose their
// claim reference, so a later user activity can create a new active claim.
func (repository *PostgresRepository) FailClaim(ctx context.Context, claimID string, failedAt time.Time) error {
	tx, canonicalClaimID, err := repository.beginClaimTransition(ctx, claimID, "failure")
	if err != nil {
		return fmt.Errorf("initialize mention digest failure: %w", err)
	}

	defer func() { _ = tx.Rollback(context.WithoutCancel(ctx)) }()

	itemCount, changed, err := failClaimTransaction(ctx, tx, canonicalClaimID, failedAt.UTC())
	if err != nil {
		return fmt.Errorf("apply mention digest failure: %w", err)
	}

	if commitErr := tx.Commit(ctx); commitErr != nil {
		return fmt.Errorf("commit mention digest failure resolution: %w", commitErr)
	}

	if changed && itemCount > 0 {
		repository.metrics.ObserveMentionInboxResolve(ResolutionPermanentFailure, itemCount)
	}

	return nil
}

func failClaimTransaction(
	ctx context.Context,
	tx pgx.Tx,
	claimID string,
	failedAt time.Time,
) (int, bool, error) {
	state, err := lockClaimState(ctx, tx, claimID)
	if err != nil {
		return 0, false, fmt.Errorf("lock claim for failure: %w", err)
	}

	switch state {
	case ClaimStateDelivered, ClaimStateFailed:
		return 0, false, nil
	case ClaimStatePreparing, ClaimStateReady:
	default:
		return 0, false, ErrClaimNotReady
	}

	itemCount, err := lockClaimedItemCount(ctx, tx, claimID)
	if err != nil {
		return 0, false, fmt.Errorf("lock items for failure: %w", err)
	}

	if err := failClaimRows(ctx, tx, claimID, failedAt, itemCount); err != nil {
		return 0, false, fmt.Errorf("update mention digest failure rows: %w", err)
	}

	return itemCount, true, nil
}

func failClaimRows(ctx context.Context, tx pgx.Tx, claimID string, failedAt time.Time, itemCount int) error {
	itemTag, err := tx.Exec(ctx, queryFailItems, claimID, failedAt)
	if err != nil {
		return fmt.Errorf("resolve mention digest claim items after permanent failure: %w", err)
	}

	if itemTag.RowsAffected() != int64(itemCount) {
		return fmt.Errorf(
			"resolve mention digest claim items after permanent failure: updated %d of %d rows",
			itemTag.RowsAffected(),
			itemCount,
		)
	}

	claimTag, err := tx.Exec(ctx, queryFailClaim, claimID, failedAt)
	if err != nil {
		return fmt.Errorf("mark mention digest claim failed: %w", err)
	}

	if claimTag.RowsAffected() != 1 {
		return errors.New("mark mention digest claim failed: state changed during failure resolution")
	}

	return nil
}
