package mentioninbox

import (
	"context"
	"database/sql"
	"errors"
	"fmt"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/storage/statedb"
)

func (repository *StateRepository) FailClaim(ctx context.Context, claimID string, failedAt time.Time) error {
	var (
		itemCount int
		changed   bool
	)

	err := repository.claimTransition(ctx, claimID, func(tx *statedb.Tx, canonicalClaimID string) error {
		var applyErr error

		itemCount, changed, applyErr = failClaimTransaction(ctx, tx, canonicalClaimID, failedAt.UTC())
		if applyErr != nil {
			return fmt.Errorf("apply mention digest failure: %w", applyErr)
		}

		return nil
	})
	if err != nil {
		return fmt.Errorf("fail mention digest claim: %w", err)
	}

	if changed && itemCount > 0 {
		repository.metrics.ObserveMentionInboxResolve(ResolutionPermanentFailure, itemCount)
	}

	return nil
}

func failClaimTransaction(
	ctx context.Context,
	tx *statedb.Tx,
	claimID string,
	failedAt time.Time,
) (int, bool, error) {
	state, err := readClaimState(ctx, tx, claimID)
	if err != nil {
		return 0, false, fmt.Errorf("read claim for failure: %w", err)
	}

	switch state {
	case ClaimStateDelivered, ClaimStateFailed:
		return 0, false, nil
	case ClaimStatePreparing, ClaimStateReady:
	default:
		return 0, false, ErrClaimNotReady
	}

	itemCount, err := readClaimedItemCount(ctx, tx, claimID)
	if err != nil {
		return 0, false, fmt.Errorf("read items for failure: %w", err)
	}

	if err := failClaimRows(ctx, tx, claimID, failedAt, itemCount); err != nil {
		return 0, false, fmt.Errorf("update mention digest failure rows: %w", err)
	}

	return itemCount, true, nil
}

func failClaimRows(ctx context.Context, tx *statedb.Tx, claimID string, failedAt time.Time, itemCount int) error {
	if err := failClaimItems(ctx, tx, claimID, failedAt, itemCount); err != nil {
		return fmt.Errorf("resolve mention digest claim items after permanent failure: %w", err)
	}

	failedClaims, err := execCount(ctx, tx, failClaimSQL, claimID, failedAt.UnixMilli())
	if err != nil {
		return fmt.Errorf("mark mention digest claim failed: %w", err)
	}

	if failedClaims != 1 {
		return errors.New("mark mention digest claim failed: state changed during failure resolution")
	}

	return nil
}

func failClaimItems(ctx context.Context, tx *statedb.Tx, claimID string, failedAt time.Time, itemCount int) error {
	failedItems, err := execCount(ctx, tx, failItemsSQL, claimID, failedAt.UnixMilli())
	if err != nil {
		return fmt.Errorf("exec fail items: %w", err)
	}

	if failedItems != int64(itemCount) {
		return fmt.Errorf("updated %d of %d rows", failedItems, itemCount)
	}

	return nil
}

func (repository *StateRepository) RecordSendFailure(
	ctx context.Context,
	claimID string,
	failedAt time.Time,
) (SendFailureResult, error) {
	var (
		result    SendFailureResult
		itemCount int
	)

	err := repository.claimTransition(ctx, claimID, func(tx *statedb.Tx, canonicalClaimID string) error {
		var applyErr error

		result, itemCount, applyErr = recordSendFailureTransaction(ctx, tx, canonicalClaimID, failedAt.UTC())
		if applyErr != nil {
			return fmt.Errorf("apply mention digest send failure: %w", applyErr)
		}

		return nil
	})
	if err != nil {
		return SendFailureResult{}, fmt.Errorf("record mention digest send failure: %w", err)
	}

	if result.Applied && result.State == ClaimStateFailed && itemCount > 0 {
		repository.metrics.ObserveMentionInboxResolve(ResolutionPermanentFailure, itemCount)
	}

	return result, nil
}

func recordSendFailureTransaction(
	ctx context.Context,
	tx *statedb.Tx,
	claimID string,
	failedAt time.Time,
) (SendFailureResult, int, error) {
	var result SendFailureResult

	err := tx.QueryRowContext(ctx, recordSendFailureSQL, claimID, failedAt.UnixMilli(), MaxDeliveryAttempts).
		Scan(&result.Attempts, &result.State)
	if errors.Is(err, sql.ErrNoRows) {
		return SendFailureResult{}, 0, nil
	}

	if err != nil {
		return SendFailureResult{}, 0, fmt.Errorf("record mention digest send failure: %w", err)
	}

	result.Applied = true

	if result.State != ClaimStateFailed {
		return result, 0, nil
	}

	itemCount, err := readClaimedItemCount(ctx, tx, claimID)
	if err != nil {
		return SendFailureResult{}, 0, fmt.Errorf("read items for send failure: %w", err)
	}

	if err := failClaimItems(ctx, tx, claimID, failedAt, itemCount); err != nil {
		return SendFailureResult{}, 0, fmt.Errorf("resolve mention digest claim items after send failure: %w", err)
	}

	return result, itemCount, nil
}
