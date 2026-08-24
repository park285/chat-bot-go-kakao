package mentioninbox

import (
	"context"
	"errors"
	"fmt"
	"time"

	"github.com/jackc/pgx/v5"
	"github.com/park285/shared-go/v2/pkg/db/pgxdb"
)

// FailClaim atomically releases an active claim after a permanent validation or
// delivery failure. Claimed items become terminal ignored rows and lose their
// claim reference, so a later user activity can create a new active claim.
func (repository *PostgresRepository) FailClaim(ctx context.Context, claimID string, failedAt time.Time) (err error) {
	tx, canonicalClaimID, err := repository.beginClaimTransition(ctx, claimID, "failure")
	if err != nil {
		return fmt.Errorf("initialize mention digest failure: %w", err)
	}

	defer pgxdb.RollbackDeferred(context.WithoutCancel(ctx), tx, &err)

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
	if err := failClaimItems(ctx, tx, claimID, failedAt, itemCount); err != nil {
		return fmt.Errorf("resolve mention digest claim items after permanent failure: %w", err)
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

func failClaimItems(ctx context.Context, tx pgx.Tx, claimID string, failedAt time.Time, itemCount int) error {
	itemTag, err := tx.Exec(ctx, queryFailItems, claimID, failedAt)
	if err != nil {
		return fmt.Errorf("exec fail items: %w", err)
	}

	if itemTag.RowsAffected() != int64(itemCount) {
		return fmt.Errorf("updated %d of %d rows", itemTag.RowsAffected(), itemCount)
	}

	return nil
}

func (repository *PostgresRepository) RecordSendFailure(
	ctx context.Context,
	claimID string,
	failedAt time.Time,
) (result SendFailureResult, err error) {
	tx, canonicalClaimID, err := repository.beginClaimTransition(ctx, claimID, "send failure")
	if err != nil {
		return SendFailureResult{}, fmt.Errorf("initialize mention digest send failure: %w", err)
	}

	defer pgxdb.RollbackDeferred(context.WithoutCancel(ctx), tx, &err)

	var itemCount int

	result, itemCount, err = recordSendFailureTransaction(ctx, tx, canonicalClaimID, failedAt.UTC())
	if err != nil {
		return SendFailureResult{}, fmt.Errorf("apply mention digest send failure: %w", err)
	}

	if commitErr := tx.Commit(ctx); commitErr != nil {
		return SendFailureResult{}, fmt.Errorf("commit mention digest send failure: %w", commitErr)
	}

	if result.Applied && result.State == ClaimStateFailed && itemCount > 0 {
		repository.metrics.ObserveMentionInboxResolve(ResolutionPermanentFailure, itemCount)
	}

	return result, nil
}

func recordSendFailureTransaction(
	ctx context.Context,
	tx pgx.Tx,
	claimID string,
	failedAt time.Time,
) (SendFailureResult, int, error) {
	var result SendFailureResult

	err := tx.QueryRow(ctx, queryRecordSendFailure, claimID, failedAt, MaxDeliveryAttempts).
		Scan(&result.Attempts, &result.State)
	if errors.Is(err, pgx.ErrNoRows) {
		return SendFailureResult{}, 0, nil
	}

	if err != nil {
		return SendFailureResult{}, 0, fmt.Errorf("record mention digest send failure: %w", err)
	}

	result.Applied = true

	if result.State != ClaimStateFailed {
		return result, 0, nil
	}

	itemCount, err := lockClaimedItemCount(ctx, tx, claimID)
	if err != nil {
		return SendFailureResult{}, 0, fmt.Errorf("lock items for send failure: %w", err)
	}

	if err := failClaimItems(ctx, tx, claimID, failedAt, itemCount); err != nil {
		return SendFailureResult{}, 0, fmt.Errorf("resolve mention digest claim items after send failure: %w", err)
	}

	return result, itemCount, nil
}
