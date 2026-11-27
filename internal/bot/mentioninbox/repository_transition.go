package mentioninbox

import (
	"context"
	"database/sql"
	"errors"
	"fmt"
	"strings"

	"github.com/kapu/chat-bot-go-kakao/internal/storage/statedb"
)

func (repository *StateRepository) claimTransition(
	ctx context.Context,
	claimID string,
	apply func(*statedb.Tx, string) error,
) error {
	if repository == nil || repository.db == nil {
		return errors.New("mention inbox repository is unavailable")
	}

	claimID = strings.TrimSpace(claimID)
	if claimID == "" {
		return ErrClaimNotFound
	}

	if err := statedb.Write(ctx, repository.db, func(tx *statedb.Tx) error { return apply(tx, claimID) }); err != nil {
		return fmt.Errorf("mention digest claim transition: %w", err)
	}

	return nil
}

func readClaimState(ctx context.Context, tx *statedb.Tx, claimID string) (string, error) {
	var state string

	err := tx.QueryRowContext(ctx, readClaimStateSQL, claimID).Scan(&state)
	if errors.Is(err, sql.ErrNoRows) {
		return "", ErrClaimNotFound
	}

	if err != nil {
		return "", fmt.Errorf("read claim state: %w", err)
	}

	return state, nil
}

func readClaimedItemCount(ctx context.Context, tx *statedb.Tx, claimID string) (int, error) {
	rows, err := tx.QueryContext(ctx, readClaimItemsSQL, claimID)
	if err != nil {
		return 0, fmt.Errorf("read claimed items: %w", err)
	}
	defer rows.Close()

	itemCount := 0

	for rows.Next() {
		var (
			itemID    int64
			itemState string
		)

		if err := rows.Scan(&itemID, &itemState); err != nil {
			return 0, fmt.Errorf("scan claimed item: %w", err)
		}

		if itemID <= 0 || itemState != ItemStateClaimed {
			return 0, errors.Join(
				ErrPermanentValidation,
				errors.New("mention digest claim item state changed during transition"),
			)
		}

		itemCount++
	}

	if err := rows.Err(); err != nil {
		return 0, fmt.Errorf("iterate claimed items: %w", err)
	}

	return itemCount, nil
}
