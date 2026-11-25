package quota

import (
	"context"
	"fmt"
	"time"

	"github.com/jackc/pgx/v5/pgxpool"
	"github.com/park285/shared-go/postgres/pgxdb"

	bottypes "github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

func ExpireDueDrawClaims(ctx context.Context, pool *pgxpool.Pool, _ time.Time, limit int) (_ int64, err error) {
	tx, err := pool.Begin(ctx)
	if err != nil {
		return 0, fmt.Errorf("prune expired draw claims: begin draw expiry: %w", err)
	}

	defer pgxdb.RollbackDeferred(ctx, tx, &err)

	expired, err := expireDueDraws(ctx, tx, limit)
	if err != nil {
		return 0, fmt.Errorf("prune expired draw claims: expire due draws: %w", err)
	}

	if err = tx.Commit(ctx); err != nil {
		return 0, fmt.Errorf("prune expired draw claims: commit draw expiry: %w", err)
	}

	return expired, nil
}

func PruneTerminalDrawOperations(ctx context.Context, pool *pgxpool.Pool, before time.Time, limit int) (int64, error) {
	result, err := pgxdb.Exec(ctx, pool, pruneDrawsSQL, before.UTC(), limit)
	if err != nil {
		return 0, fmt.Errorf("prune terminal draw operations: %w", err)
	}

	return result.RowsAffected(), nil
}

func PruneUsageBefore(ctx context.Context, pool *pgxpool.Pool, before time.Time, limit int) (int64, error) {
	result, err := pgxdb.Exec(ctx, pool, pruneUsageSQL, bottypes.KSTDate(before), limit)
	if err != nil {
		return 0, fmt.Errorf("prune image quota usage: %w", err)
	}

	return result.RowsAffected(), nil
}
