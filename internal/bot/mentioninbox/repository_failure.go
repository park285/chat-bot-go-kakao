package mentioninbox

import (
	"context"
	"errors"
	"fmt"
	"strings"
	"time"

	"github.com/jackc/pgx/v5"
)

// FailClaim atomically releases an active claim after a permanent validation or
// delivery failure. Claimed items become terminal ignored rows and lose their
// claim reference, so a later user activity can create a new active claim.
func (repository *PostgresRepository) FailClaim(ctx context.Context, claimID string, failedAt time.Time) error {
	if repository == nil || repository.pool == nil {
		return errors.New("mention inbox repository is unavailable")
	}

	claimID = strings.TrimSpace(claimID)
	if claimID == "" {
		return ErrClaimNotFound
	}
	failedAt = failedAt.UTC()

	tx, err := repository.pool.Begin(ctx)
	if err != nil {
		return fmt.Errorf("begin mention digest failure transaction: %w", err)
	}
	defer func() { _ = tx.Rollback(context.Background()) }()

	var state string
	if err := tx.QueryRow(ctx, queryLockClaimForCompletion, claimID).Scan(&state); err != nil {
		if errors.Is(err, pgx.ErrNoRows) {
			return ErrClaimNotFound
		}

		return fmt.Errorf("lock mention digest claim for failure: %w", err)
	}

	switch state {
	case ClaimStateDelivered, ClaimStateFailed:
		if err := tx.Commit(ctx); err != nil {
			return fmt.Errorf("commit idempotent mention digest failure: %w", err)
		}

		return nil
	case ClaimStatePreparing, ClaimStateReady:
	default:
		return ErrClaimNotReady
	}

	rows, err := tx.Query(ctx, queryLockClaimItemsForCompletion, claimID)
	if err != nil {
		return fmt.Errorf("lock mention digest claim items for failure: %w", err)
	}

	itemCount := 0
	for rows.Next() {
		var (
			itemID    int64
			itemState string
		)
		if err := rows.Scan(&itemID, &itemState); err != nil {
			rows.Close()

			return fmt.Errorf("scan mention digest claim item for failure: %w", err)
		}
		if itemID <= 0 || itemState != ItemStateClaimed {
			rows.Close()

			return errors.Join(
				ErrPermanentValidation,
				errors.New("mention digest claim item state changed before failure resolution"),
			)
		}
		itemCount++
	}
	if err := rows.Err(); err != nil {
		rows.Close()

		return fmt.Errorf("iterate mention digest claim items for failure: %w", err)
	}
	rows.Close()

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

	if err := tx.Commit(ctx); err != nil {
		return fmt.Errorf("commit mention digest failure resolution: %w", err)
	}

	if itemCount > 0 {
		repository.metrics.ObserveMentionInboxResolve(ResolutionPermanentFailure, itemCount)
	}

	return nil
}
