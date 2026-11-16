package usage

import (
	"context"
	"fmt"
	"time"

	"github.com/jackc/pgx/v5/pgxpool"

	bottypes "github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

// PruneRepliesBefore는 보존 기간이 지났고 활성 inbox 행이 없는 exact-reply outbox 행을 최대 limit개 지운다.
func PruneRepliesBefore(ctx context.Context, pool *pgxpool.Pool, before time.Time, limit int) (int64, error) {
	return pruneBefore(ctx, pool, "staged question replies", pruneRepliesBeforeSQL, before.UTC(), limit)
}

// PruneSessionDeletionsBefore는 metadata가 사라진 지 보존 기간이 지난 session 삭제 tombstone을 최대 limit개 지운다.
func PruneSessionDeletionsBefore(ctx context.Context, pool *pgxpool.Pool, before time.Time, limit int) (int64, error) {
	return pruneBefore(ctx, pool, "session deletion tombstones", pruneSessionDeletionsBeforeSQL, before.UTC(), limit)
}

// PruneLedgerBefore는 before의 KST 날짜보다 앞서고 활성 inbox 행이 없는 AI 사용량 ledger 행을 최대 limit개 지운다.
func PruneLedgerBefore(ctx context.Context, pool *pgxpool.Pool, before time.Time, limit int) (int64, error) {
	return pruneBefore(ctx, pool, "AI usage", pruneBeforeSQL, bottypes.KSTDate(before), limit)
}

func pruneBefore(ctx context.Context, pool *pgxpool.Pool, name, query string, boundary time.Time, limit int) (int64, error) {
	result, err := pool.Exec(ctx, query, boundary, limit)
	if err != nil {
		return 0, fmt.Errorf("prune %s: %w", name, err)
	}

	return result.RowsAffected(), nil
}
