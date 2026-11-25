package mentioninbox

import (
	"context"
	"errors"
	"fmt"
	"time"

	"github.com/jackc/pgx/v5"
	"github.com/park285/shared-go/postgres/pgxdb"
)

var errClaimAlreadyRecorded = errors.New("mention digest claim already recorded")

type returnWindow struct {
	cutoff      time.Time
	expired     int
	recent      int
	activeClaim bool
	dueItemIDs  []int64
}

func resolveReturn(
	ctx context.Context,
	tx pgx.Tx,
	input normalizedAdmission,
	returnedAt time.Time,
	returned returnWindow,
	observation *admissionObservation,
) error {
	observation.expired += returned.expired
	observation.recent += returned.recent

	if returned.activeClaim {
		observation.claimResult = ClaimResultActiveExists

		return nil
	}

	if len(returned.dueItemIDs) == 0 {
		observation.claimResult = ClaimResultEmpty

		return nil
	}

	if err := createClaim(ctx, tx, input, returned.cutoff, returnedAt, returned.dueItemIDs); err != nil {
		if errors.Is(err, errClaimAlreadyRecorded) {
			observation.claimResult = ClaimResultActiveExists

			return nil
		}

		return fmt.Errorf("create mention digest claim: %w", err)
	}

	observation.claimResult = ClaimResultCreated

	return nil
}

func createClaim(
	ctx context.Context,
	tx pgx.Tx,
	input normalizedAdmission,
	cutoff,
	returnedAt time.Time,
	itemIDs []int64,
) error {
	var dueCount int

	countErr := pgxdb.QueryRow(ctx, tx, countDueSQL, input.roomID, input.senderUserID, cutoff).Scan(&dueCount)
	if countErr != nil {
		return fmt.Errorf("count due items: %w", countErr)
	}

	claimID := ClaimID(input.roomID, input.senderUserID, input.sourceMessage)

	insertTag, insertErr := pgxdb.Exec(
		ctx, tx,
		insertClaimSQL,
		claimID,
		input.roomID,
		input.senderUserID,
		input.sourceMessage,
		input.replyThreadID,
		2,
		returnedAt,
		max(dueCount-len(itemIDs), 0),
	)
	if insertErr != nil {
		return fmt.Errorf("insert claim: %w", insertErr)
	}

	if insertTag.RowsAffected() == 0 {
		return errClaimAlreadyRecorded
	}

	claimedTag, claimErr := pgxdb.Exec(ctx, tx, claimItemsSQL, claimID, itemIDs, returnedAt)
	if claimErr != nil {
		return fmt.Errorf("claim items: %w", claimErr)
	}

	if claimedTag.RowsAffected() != int64(len(itemIDs)) {
		return fmt.Errorf("claim items: updated %d of %d rows", claimedTag.RowsAffected(), len(itemIDs))
	}

	return nil
}
