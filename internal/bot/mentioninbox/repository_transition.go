package mentioninbox

import (
	"context"
	"errors"
	"fmt"
	"strings"

	"github.com/jackc/pgx/v5"
	"github.com/park285/shared-go/postgres/pgxdb"
)

func (repository *PostgresRepository) beginClaimTransition(
	ctx context.Context,
	claimID string,
	transition string,
) (pgx.Tx, string, error) {
	if repository == nil || repository.pool == nil {
		return nil, "", errors.New("mention inbox repository is unavailable")
	}

	claimID = strings.TrimSpace(claimID)
	if claimID == "" {
		return nil, "", ErrClaimNotFound
	}

	tx, err := repository.pool.Begin(ctx)
	if err != nil {
		return nil, "", fmt.Errorf("begin mention digest %s transaction: %w", transition, err)
	}

	return tx, claimID, nil
}

func lockClaimState(ctx context.Context, tx pgx.Tx, claimID string) (string, error) {
	var state string

	err := pgxdb.QueryRow(ctx, tx, lockClaimForCompletionSQL, claimID).Scan(&state)
	if errors.Is(err, pgx.ErrNoRows) {
		return "", ErrClaimNotFound
	}

	if err != nil {
		return "", fmt.Errorf("lock claim state: %w", err)
	}

	return state, nil
}

func lockClaimedItemCount(ctx context.Context, tx pgx.Tx, claimID string) (int, error) {
	rows, err := pgxdb.Query(ctx, tx, lockClaimItemsForCompletionSQL, claimID)
	if err != nil {
		return 0, fmt.Errorf("lock claimed items: %w", err)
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
