package quota

import (
	"context"
	"fmt"
	"maps"
	"slices"

	"github.com/jackc/pgx/v5"
)

// ExpireDraws는 draw 만료 전이와 환불의 유일한 정본이다. Inbox 회수·주기 정리·재처리 예약이 모두 이 함수로
// 같은 transaction 안에서 lease가 지난 draw를 종결한다. 바꾼 draw 수를 돌려준다.
func ExpireDraws(ctx context.Context, tx pgx.Tx, messageIDs []string) (int64, error) {
	if len(messageIDs) == 0 {
		return 0, nil
	}

	var expired int64

	if err := tx.QueryRow(ctx, queryExpireDraws, messageIDs).Scan(&expired); err != nil {
		return 0, fmt.Errorf("expire draws: %w", err)
	}

	return expired, nil
}

// ExpireDueDraws는 lease가 지난 미종결 draw를 최대 limit개 잠가 정본 전이로 종결한다.
func ExpireDueDraws(ctx context.Context, tx pgx.Tx, limit int) (int64, error) {
	rows, err := tx.Query(ctx, queryLockDueDraws, limit)
	if err != nil {
		return 0, fmt.Errorf("lock expired draws: %w", err)
	}

	messageIDs, err := pgx.CollectRows(rows, pgx.RowTo[string])
	if err != nil {
		return 0, fmt.Errorf("read expired draws: %w", err)
	}

	return ExpireDraws(ctx, tx, messageIDs)
}

// InboxDrawReconciler는 webhookinbox.RecoveryReconciler 구현이다. Inbox 회수가 draw 상태 기계를 직접 다루지 않고
// 이 구현이 돌려준 전이 전 상태로만 분류하게 한다.
type InboxDrawReconciler struct{}

// ReconcileInboxDraws는 잠근 inbox 행의 draw를 잠그고 lease가 지난 draw를 종결한다. 반환값 states는 회수에 쓸
// draw의 전이 전 상태, blocked는 다른 transaction이 잡았거나 lease가 살아 있어 이번 회수에서 뺄 message_id다.
func (InboxDrawReconciler) ReconcileInboxDraws(ctx context.Context, tx pgx.Tx, messageIDs []string) (map[string]string, []string, error) {
	rows, err := tx.Query(ctx, queryLockInboxDraws, messageIDs)
	if err != nil {
		return nil, nil, fmt.Errorf("lock inbox draws: %w", err)
	}

	states := make(map[string]string)
	blocked := make([]string, 0)

	var (
		messageID, state string
		isBlocked        bool
	)

	if _, err = pgx.ForEachRow(rows, []any{&messageID, &state, &isBlocked}, func() error {
		if isBlocked {
			blocked = append(blocked, messageID)
		} else {
			states[messageID] = state
		}

		return nil
	}); err != nil {
		return nil, nil, fmt.Errorf("read inbox draws: %w", err)
	}

	if _, err := ExpireDraws(ctx, tx, slices.Collect(maps.Keys(states))); err != nil {
		return nil, nil, err
	}

	return states, blocked, nil
}
