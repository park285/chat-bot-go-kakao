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

func (recorder *AdmissionRecorder) resolveReturn(
	ctx context.Context,
	tx pgx.Tx,
	input normalizedAdmission,
	returnedAt time.Time,
	observation *admissionObservation,
) error {
	cutoff, err := recorder.resolveReturnWindow(ctx, tx, input, returnedAt, observation)
	if err != nil {
		return fmt.Errorf("resolve mention inbox return window: %w", err)
	}

	active, err := hasActiveClaim(ctx, tx, input.roomID, input.senderUserID)
	if err != nil {
		return fmt.Errorf("check active mention digest claim: %w", err)
	}

	if active {
		observation.claimResult = ClaimResultActiveExists

		return nil
	}

	itemIDs, err := recorder.selectDueItemIDs(ctx, tx, input, cutoff)
	if err != nil {
		return fmt.Errorf("select due mention inbox items: %w", err)
	}

	if len(itemIDs) == 0 {
		observation.claimResult = ClaimResultEmpty

		return nil
	}

	if err := createClaim(ctx, tx, input, cutoff, returnedAt, itemIDs); err != nil {
		if errors.Is(err, errClaimAlreadyRecorded) {
			observation.claimResult = ClaimResultActiveExists

			return nil
		}

		return fmt.Errorf("create mention digest claim: %w", err)
	}

	observation.claimResult = ClaimResultCreated

	return nil
}

func (recorder *AdmissionRecorder) resolveReturnWindow(
	ctx context.Context,
	tx pgx.Tx,
	input normalizedAdmission,
	returnedAt time.Time,
	observation *admissionObservation,
) (time.Time, error) {
	expiredBefore := returnedAt.Add(-recorder.policy.retention)

	expiredTag, expiredErr := tx.Exec(
		ctx,
		queryIgnoreExpired,
		input.roomID,
		input.senderUserID,
		expiredBefore,
		returnedAt,
	)
	if expiredErr != nil {
		return time.Time{}, fmt.Errorf("expire pending items: %w", expiredErr)
	}

	observation.expired += int(expiredTag.RowsAffected())

	cutoff := returnedAt.Add(-recorder.policy.recentWindow)

	recentTag, recentErr := tx.Exec(
		ctx,
		queryIgnoreRecent,
		input.roomID,
		input.senderUserID,
		cutoff,
		returnedAt,
	)
	if recentErr != nil {
		return time.Time{}, fmt.Errorf("ignore recent items: %w", recentErr)
	}

	observation.recent += int(recentTag.RowsAffected())

	return cutoff, nil
}

func hasActiveClaim(ctx context.Context, tx pgx.Tx, roomID, targetUserID string) (bool, error) {
	var claimID string

	err := tx.QueryRow(ctx, queryLoadActiveClaimID, roomID, targetUserID).Scan(&claimID)
	if err == nil {
		return true, nil
	}

	if errors.Is(err, pgx.ErrNoRows) {
		return false, nil
	}

	return false, fmt.Errorf("load active claim: %w", err)
}

func (recorder *AdmissionRecorder) selectDueItemIDs(
	ctx context.Context,
	tx pgx.Tx,
	input normalizedAdmission,
	cutoff time.Time,
) ([]int64, error) {
	rows, err := tx.Query(ctx, querySelectDueItemIDs, input.roomID, input.senderUserID, cutoff, recorder.policy.claimLimit)
	if err != nil {
		return nil, fmt.Errorf("query due item IDs: %w", err)
	}
	defer rows.Close()

	itemIDs := make([]int64, 0, recorder.policy.claimLimit)

	for rows.Next() {
		var itemID int64

		if err := rows.Scan(&itemID); err != nil {
			return nil, fmt.Errorf("scan due item ID: %w", err)
		}

		itemIDs = append(itemIDs, itemID)
	}

	if err := rows.Err(); err != nil {
		return nil, fmt.Errorf("iterate due item IDs: %w", err)
	}

	return itemIDs, nil
}

func createClaim(
	ctx context.Context,
	tx pgx.Tx,
	input normalizedAdmission,
	cutoff,
	returnedAt time.Time,
	itemIDs []int64,
) error {
	// Count after the selected rows are locked. A concurrent bounded pruner can no
	// longer remove those rows, so remaining_count reflects the same claim snapshot.
	var dueCount int

	countErr := tx.QueryRow(ctx, queryCountDue, input.roomID, input.senderUserID, cutoff).Scan(&dueCount)
	if countErr != nil {
		return fmt.Errorf("count due items: %w", countErr)
	}

	claimID := ClaimID(input.roomID, input.senderUserID, input.sourceMessage)

	insertTag, insertErr := tx.Exec(
		ctx,
		queryInsertClaim,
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

	claimedTag, claimErr := tx.Exec(ctx, queryClaimItems, claimID, itemIDs, returnedAt)
	if claimErr != nil {
		return fmt.Errorf("claim items: %w", claimErr)
	}

	if claimedTag.RowsAffected() != int64(len(itemIDs)) {
		return fmt.Errorf("claim items: updated %d of %d rows", claimedTag.RowsAffected(), len(itemIDs))
	}

	return nil
}
