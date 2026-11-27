package pgimport

import (
	"context"
	"errors"
	"fmt"
	"slices"

	"github.com/kapu/chat-bot-go-kakao/internal/storage/statedb"
)

var errTriggersChanged = errors.New("SQLite triggers differ from the migrated set after the copy")

type sqliteTrigger struct {
	name string
	sql  string
}

func suspendTriggers(ctx context.Context, tx *statedb.Tx) ([]sqliteTrigger, error) {
	triggers, err := listTriggers(ctx, tx)
	if err != nil {
		return nil, err
	}

	for _, trigger := range triggers {
		if _, err := tx.ExecContext(ctx, "DROP TRIGGER "+quoteSQLite(trigger.name)); err != nil {
			return nil, fmt.Errorf("suspend trigger %s: %w", trigger.name, err)
		}
	}

	return triggers, nil
}

func restoreTriggers(ctx context.Context, tx *statedb.Tx, suspended []sqliteTrigger) error {
	for _, trigger := range suspended {
		if _, err := tx.ExecContext(ctx, trigger.sql); err != nil {
			return fmt.Errorf("restore trigger %s: %w", trigger.name, err)
		}
	}

	restored, err := listTriggers(ctx, tx)
	if err != nil {
		return err
	}

	if !slices.Equal(restored, suspended) {
		return errTriggersChanged
	}

	return nil
}

func listTriggers(ctx context.Context, tx *statedb.Tx) ([]sqliteTrigger, error) {
	rows, err := tx.QueryContext(ctx, listTriggersSQL)
	if err != nil {
		return nil, fmt.Errorf("list SQLite triggers: %w", err)
	}
	defer rows.Close()

	var triggers []sqliteTrigger

	for rows.Next() {
		var trigger sqliteTrigger

		if err := rows.Scan(&trigger.name, &trigger.sql); err != nil {
			return nil, fmt.Errorf("scan SQLite trigger: %w", err)
		}

		triggers = append(triggers, trigger)
	}

	if err := rows.Err(); err != nil {
		return nil, fmt.Errorf("read SQLite triggers: %w", err)
	}

	return triggers, nil
}
