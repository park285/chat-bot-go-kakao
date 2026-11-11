package mentioninbox

import (
	"context"
	"errors"
	"fmt"
	"time"

	"github.com/jackc/pgx/v5"
)

// claim ID는 (room, target, return_message)의 결정적 해시여서, 같은 복귀 웹훅이 재전달되면
// 이미 terminal(delivered/failed)이 된 claim과 PK가 충돌한다. 그 claim은 되살릴 수 없고 항목을
// 거기에 붙이면 이후 어느 전환도 회수하지 못하므로, 삽입이 밀리면 due 항목을 pending으로
// 남긴 채 빠져나와 다음 복귀 메시지가 새 claim으로 가져가게 한다.
var errClaimAlreadyRecorded = errors.New("mention digest claim already recorded")

// returnWindow는 복귀 발신자에 대해 수락 batch가 읽어 온 결과다.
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
	// 행을 잠근 뒤 집계해 동시 정리 작업과 같은 claim 스냅샷을 유지한다.
	var dueCount int

	countErr := tx.QueryRow(ctx, countDueSQL, input.roomID, input.senderUserID, cutoff).Scan(&dueCount)
	if countErr != nil {
		return fmt.Errorf("count due items: %w", countErr)
	}

	claimID := ClaimID(input.roomID, input.senderUserID, input.sourceMessage)

	insertTag, insertErr := tx.Exec(
		ctx,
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

	claimedTag, claimErr := tx.Exec(ctx, claimItemsSQL, claimID, itemIDs, returnedAt)
	if claimErr != nil {
		return fmt.Errorf("claim items: %w", claimErr)
	}

	if claimedTag.RowsAffected() != int64(len(itemIDs)) {
		return fmt.Errorf("claim items: updated %d of %d rows", claimedTag.RowsAffected(), len(itemIDs))
	}

	return nil
}
