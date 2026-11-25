package usage

import (
	"context"
	"fmt"
	"time"

	"github.com/jackc/pgx/v5/pgxpool"
	"github.com/park285/shared-go/postgres/pgxdb"

	bottypes "github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

func PruneRepliesBefore(ctx context.Context, pool *pgxpool.Pool, before time.Time, limit int) (int64, error) {
	return pruneBefore(ctx, pool, "staged question replies", pruneRepliesBeforeSQL, before.UTC(), limit)
}

func PruneSessionDeletionsBefore(ctx context.Context, pool *pgxpool.Pool, before time.Time, limit int) (int64, error) {
	return pruneBefore(ctx, pool, "session deletion tombstones", pruneSessionDeletionsBeforeSQL, before.UTC(), limit)
}

func PruneLedgerBefore(ctx context.Context, pool *pgxpool.Pool, before time.Time, limit int) (int64, error) {
	return pruneBefore(ctx, pool, "AI usage", pruneBeforeSQL, bottypes.KSTDate(before), limit)
}

func pruneBefore(ctx context.Context, pool *pgxpool.Pool, name string, query pgxdb.Statement, boundary time.Time, limit int) (int64, error) {
	result, err := pgxdb.Exec(ctx, pool, query, boundary, limit)
	if err != nil {
		return 0, fmt.Errorf("prune %s: %w", name, err)
	}

	return result.RowsAffected(), nil
}
