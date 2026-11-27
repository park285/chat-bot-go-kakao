package quota

import (
	"context"
	"fmt"
	"maps"
	"slices"

	"github.com/kapu/chat-bot-go-kakao/internal/storage/statedb"
)

type usageKey struct {
	userID string
	date   string
}

func ExpireDraws(ctx context.Context, tx *statedb.Tx, messageIDs []string) (int64, error) {
	if len(messageIDs) == 0 {
		return 0, nil
	}

	ids, err := statedb.JSONList(messageIDs)
	if err != nil {
		return 0, fmt.Errorf("expire draws: %w", err)
	}

	expired, refunds, err := expireDrawRows(ctx, tx, ids)
	if err != nil {
		return 0, err
	}

	for key, amount := range refunds {
		if err := refundUsage(ctx, tx, key.userID, key.date, amount); err != nil {
			return 0, fmt.Errorf("expire draws: %w", err)
		}
	}

	return expired, nil
}

func expireDrawRows(ctx context.Context, tx *statedb.Tx, ids string) (int64, map[usageKey]int, error) {
	rows, err := tx.QueryContext(ctx, expireDrawsSQL, ids, tx.NowMS())
	if err != nil {
		return 0, nil, fmt.Errorf("expire draws: %w", err)
	}
	defer rows.Close()

	var expired int64

	refunds := make(map[usageKey]int)

	for rows.Next() {
		var (
			key     usageKey
			charged bool
			state   DrawState
		)

		if err := rows.Scan(&key.userID, &key.date, &charged, &state); err != nil {
			return 0, nil, fmt.Errorf("read expired draw: %w", err)
		}

		expired++

		if charged && state == DrawReleased {
			refunds[key]++
		}
	}

	if err := rows.Err(); err != nil {
		return 0, nil, fmt.Errorf("read expired draws: %w", err)
	}

	return expired, refunds, nil
}

func expireDueDraws(ctx context.Context, tx *statedb.Tx, limit int) (int64, error) {
	messageIDs, err := queryStrings(ctx, tx, selectDueDrawsSQL, limit, tx.NowMS())
	if err != nil {
		return 0, fmt.Errorf("select expired draws: %w", err)
	}

	return ExpireDraws(ctx, tx, messageIDs)
}

func queryStrings(ctx context.Context, tx *statedb.Tx, statement string, args ...any) ([]string, error) {
	rows, err := tx.QueryContext(ctx, statement, args...)
	if err != nil {
		return nil, fmt.Errorf("query: %w", err)
	}
	defer rows.Close()

	var values []string

	for rows.Next() {
		var value string

		if err := rows.Scan(&value); err != nil {
			return nil, fmt.Errorf("scan: %w", err)
		}

		values = append(values, value)
	}

	if err := rows.Err(); err != nil {
		return nil, fmt.Errorf("iterate: %w", err)
	}

	return values, nil
}

type InboxDrawReconciler struct{}

func (InboxDrawReconciler) ReconcileInboxDraws(ctx context.Context, tx *statedb.Tx, messageIDs []string) (map[string]string, []string, error) {
	ids, err := statedb.JSONList(messageIDs)
	if err != nil {
		return nil, nil, fmt.Errorf("read inbox draws: %w", err)
	}

	states, blocked, err := readInboxDraws(ctx, tx, ids)
	if err != nil {
		return nil, nil, err
	}

	if _, err := ExpireDraws(ctx, tx, slices.Collect(maps.Keys(states))); err != nil {
		return nil, nil, err
	}

	return states, blocked, nil
}

func readInboxDraws(ctx context.Context, tx *statedb.Tx, ids string) (map[string]string, []string, error) {
	rows, err := tx.QueryContext(ctx, readInboxDrawsSQL, ids, tx.NowMS())
	if err != nil {
		return nil, nil, fmt.Errorf("read inbox draws: %w", err)
	}
	defer rows.Close()

	states := make(map[string]string)
	blocked := make([]string, 0)

	for rows.Next() {
		var (
			messageID, state string
			isBlocked        bool
		)

		if err := rows.Scan(&messageID, &state, &isBlocked); err != nil {
			return nil, nil, fmt.Errorf("scan inbox draw: %w", err)
		}

		if isBlocked {
			blocked = append(blocked, messageID)
		} else {
			states[messageID] = state
		}
	}

	if err := rows.Err(); err != nil {
		return nil, nil, fmt.Errorf("iterate inbox draws: %w", err)
	}

	return states, blocked, nil
}
