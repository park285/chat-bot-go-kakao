package usage

import (
	"context"
	"fmt"
	"time"

	bottypes "github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/storage/statedb"
)

func PruneRepliesBefore(ctx context.Context, db *statedb.DB, before time.Time, limit int) (int64, error) {
	return pruneBefore(ctx, db, "staged question replies", pruneRepliesBeforeSQL, before.UnixMilli(), limit)
}

func PruneSessionDeletionsBefore(ctx context.Context, db *statedb.DB, before time.Time, limit int) (int64, error) {
	return pruneBefore(ctx, db, "session deletion tombstones", pruneSessionDeletionsBeforeSQL, before.UnixMilli(), limit)
}

func PruneLedgerBefore(ctx context.Context, db *statedb.DB, before time.Time, limit int) (int64, error) {
	return pruneBefore(ctx, db, "AI usage", pruneBeforeSQL, bottypes.KSTDate(before).Format(time.DateOnly), limit)
}

func pruneBefore(ctx context.Context, db *statedb.DB, name, query string, boundary any, limit int) (int64, error) {
	var deleted int64

	err := statedb.Write(ctx, db, func(tx *statedb.Tx) error {
		count, err := execCount(ctx, tx, query, boundary, limit)

		deleted = count

		return err
	})
	if err != nil {
		return 0, fmt.Errorf("prune %s: %w", name, err)
	}

	return deleted, nil
}
