package quota

import (
	"context"
	"fmt"
	"time"

	"github.com/jackc/pgx/v5/pgxpool"
	"github.com/park285/shared-go/v2/pkg/db/pgxdb"
)

// ExpireDueDrawClaims는 lease가 지난 미종결 draw를 최대 limit개 잠가 ExpireDraws 정본 전이로 종결한다.
// 만료는 보존 경계가 아니라 lease 기준이라 before를 쓰지 않으며, 보존 정리 대상과 같은 시그니처를 맞추려고 받는다.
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

// PruneTerminalDrawOperations는 before 이전에 종결됐고 같은 canonical inbox 행이 없는 draw operation을 최대 limit개 지운다.
func PruneTerminalDrawOperations(ctx context.Context, pool *pgxpool.Pool, before time.Time, limit int) (int64, error) {
	result, err := pool.Exec(ctx, pruneDrawsSQL, before.UTC(), limit)
	if err != nil {
		return 0, fmt.Errorf("prune terminal draw operations: %w", err)
	}

	return result.RowsAffected(), nil
}

// PruneUsageBefore는 before의 KST 날짜보다 앞선 image_quota_usage 행을 최대 limit개 지운다. 미확정 draw 예약이
// 참조하는 날짜의 집계는 수동 정산까지 보존한다.
func PruneUsageBefore(ctx context.Context, pool *pgxpool.Pool, before time.Time, limit int) (int64, error) {
	result, err := pool.Exec(ctx, pruneUsageSQL, kstToday(before), limit)
	if err != nil {
		return 0, fmt.Errorf("prune image quota usage: %w", err)
	}

	return result.RowsAffected(), nil
}
