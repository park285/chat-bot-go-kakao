package mentioninbox

import (
	"context"
	"errors"
	"fmt"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/storage/statedb"
)

func (repository *StateRepository) CompleteClaim(ctx context.Context, claimID string, completedAt time.Time) error {
	var (
		itemCount int
		changed   bool
	)

	err := repository.claimTransition(ctx, claimID, func(tx *statedb.Tx, canonicalClaimID string) error {
		var applyErr error

		itemCount, changed, applyErr = completeClaimTransaction(ctx, tx, canonicalClaimID, completedAt.UTC())
		if applyErr != nil {
			return fmt.Errorf("apply mention digest completion: %w", applyErr)
		}

		return nil
	})
	if err != nil {
		return fmt.Errorf("complete mention digest claim: %w", err)
	}

	if changed {
		repository.metrics.ObserveMentionInboxResolve(ResolutionDelivered, itemCount)
	}

	return nil
}

func completeClaimTransaction(
	ctx context.Context,
	tx *statedb.Tx,
	claimID string,
	completedAt time.Time,
) (int, bool, error) {
	state, err := readClaimState(ctx, tx, claimID)
	if err != nil {
		return 0, false, fmt.Errorf("read claim for completion: %w", err)
	}

	if state == ClaimStateDelivered {
		return 0, false, nil
	}

	if state != ClaimStateReady {
		return 0, false, ErrClaimNotReady
	}

	itemCount, err := readClaimedItemCount(ctx, tx, claimID)
	if err != nil {
		return 0, false, fmt.Errorf("read items for completion: %w", err)
	}

	if itemCount == 0 {
		return 0, false, errors.Join(ErrPermanentValidation, errors.New("mention digest claim has no claimed items"))
	}

	if err := completeClaimRows(ctx, tx, claimID, completedAt, itemCount); err != nil {
		return 0, false, fmt.Errorf("update mention digest completion rows: %w", err)
	}

	return itemCount, true, nil
}

func completeClaimRows(ctx context.Context, tx *statedb.Tx, claimID string, completedAt time.Time, itemCount int) error {
	completedItems, err := execCount(ctx, tx, completeItemsSQL, claimID, completedAt.UnixMilli())
	if err != nil {
		return fmt.Errorf("complete mention digest claim items: %w", err)
	}

	if completedItems != int64(itemCount) {
		return errors.Join(
			ErrPermanentValidation,
			fmt.Errorf("complete mention digest claim items: updated %d of %d rows", completedItems, itemCount),
		)
	}

	completedClaims, err := execCount(ctx, tx, completeClaimSQL, claimID, completedAt.UnixMilli())
	if err != nil {
		return fmt.Errorf("complete mention digest claim: %w", err)
	}

	if completedClaims != 1 {
		return errors.Join(ErrPermanentValidation, errors.New("mention digest claim state changed during completion"))
	}

	return nil
}
