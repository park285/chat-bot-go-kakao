package mentioninbox

import (
	"context"
	"errors"
	"fmt"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/storage/statedb"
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
	tx *statedb.Tx,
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
	tx *statedb.Tx,
	input normalizedAdmission,
	cutoff,
	returnedAt time.Time,
	itemIDs []int64,
) error {
	var dueCount int

	countErr := tx.QueryRowContext(ctx, countDueSQL, input.roomID, input.senderUserID, cutoff.UnixMilli()).Scan(&dueCount)
	if countErr != nil {
		return fmt.Errorf("count due items: %w", countErr)
	}

	claimID := ClaimID(input.roomID, input.senderUserID, input.sourceMessage)

	inserted, insertErr := execCount(
		ctx, tx,
		insertClaimSQL,
		claimID,
		input.roomID,
		input.senderUserID,
		input.sourceMessage,
		input.replyThreadID,
		2,
		returnedAt.UnixMilli(),
		max(dueCount-len(itemIDs), 0),
		tx.NowMS(),
	)
	if insertErr != nil {
		return fmt.Errorf("insert claim: %w", insertErr)
	}

	if inserted == 0 {
		return errClaimAlreadyRecorded
	}

	encodedIDs, encodeErr := statedb.JSONList(itemIDs)
	if encodeErr != nil {
		return fmt.Errorf("claim items: %w", encodeErr)
	}

	claimed, claimErr := execCount(ctx, tx, claimItemsSQL, claimID, encodedIDs, returnedAt.UnixMilli())
	if claimErr != nil {
		return fmt.Errorf("claim items: %w", claimErr)
	}

	if claimed != int64(len(itemIDs)) {
		return fmt.Errorf("claim items: updated %d of %d rows", claimed, len(itemIDs))
	}

	return nil
}
