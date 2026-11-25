package quota

import (
	"context"
	"fmt"
	"maps"
	"slices"

	"github.com/jackc/pgx/v5"
	"github.com/park285/shared-go/postgres/pgxdb"
)

func ExpireDraws(ctx context.Context, tx pgx.Tx, messageIDs []string) (int64, error) {
	if len(messageIDs) == 0 {
		return 0, nil
	}

	var expired int64

	if err := pgxdb.QueryRow(ctx, tx, expireDrawsSQL, messageIDs).Scan(&expired); err != nil {
		return 0, fmt.Errorf("expire draws: %w", err)
	}

	return expired, nil
}

func expireDueDraws(ctx context.Context, tx pgx.Tx, limit int) (int64, error) {
	rows, err := pgxdb.Query(ctx, tx, lockDueDrawsSQL, limit)
	if err != nil {
		return 0, fmt.Errorf("lock expired draws: %w", err)
	}

	messageIDs, err := pgx.CollectRows(rows, pgx.RowTo[string])
	if err != nil {
		return 0, fmt.Errorf("read expired draws: %w", err)
	}

	return ExpireDraws(ctx, tx, messageIDs)
}

type InboxDrawReconciler struct{}

func (InboxDrawReconciler) ReconcileInboxDraws(ctx context.Context, tx pgx.Tx, messageIDs []string) (map[string]string, []string, error) {
	rows, err := pgxdb.Query(ctx, tx, lockInboxDrawsSQL, messageIDs)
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
