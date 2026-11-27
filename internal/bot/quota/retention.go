package quota

import (
	"context"
	"fmt"
	"time"

	bottypes "github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/storage/statedb"
)

func ExpireDueDrawClaims(ctx context.Context, db *statedb.DB, _ time.Time, limit int) (int64, error) {
	var expired int64

	err := statedb.Write(ctx, db, func(tx *statedb.Tx) error {
		n, err := expireDueDraws(ctx, tx, limit)

		expired = n

		return err
	})
	if err != nil {
		return 0, fmt.Errorf("prune expired draw claims: %w", err)
	}

	return expired, nil
}

func PruneTerminalDrawOperations(ctx context.Context, db *statedb.DB, before time.Time, limit int) (int64, error) {
	pruned, err := pruneRows(ctx, db, pruneDrawsSQL, before.UnixMilli(), limit)
	if err != nil {
		return 0, fmt.Errorf("prune terminal draw operations: %w", err)
	}

	return pruned, nil
}

func PruneUsageBefore(ctx context.Context, db *statedb.DB, before time.Time, limit int) (int64, error) {
	pruned, err := pruneRows(ctx, db, pruneUsageSQL, quotaDate(bottypes.KSTDate(before)), limit)
	if err != nil {
		return 0, fmt.Errorf("prune image quota usage: %w", err)
	}

	return pruned, nil
}

func pruneRows(ctx context.Context, db *statedb.DB, statement string, args ...any) (int64, error) {
	var pruned int64

	err := statedb.Write(ctx, db, func(tx *statedb.Tx) error {
		result, err := tx.ExecContext(ctx, statement, args...)
		if err != nil {
			return fmt.Errorf("delete: %w", err)
		}

		pruned, err = result.RowsAffected()
		if err != nil {
			return fmt.Errorf("count deleted rows: %w", err)
		}

		return nil
	})
	if err != nil {
		return 0, fmt.Errorf("prune: %w", err)
	}

	return pruned, nil
}
