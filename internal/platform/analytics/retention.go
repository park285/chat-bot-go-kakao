package analytics

import (
	"context"
	"fmt"
	"time"
)

// 한 번에 1000행씩 5분마다 지우면 시간당 12,000행까지 정리해, 관측된 시간당 최대 요청 기록(약 950건)을 넉넉히 넘습니다.
const PruneInterval = 5 * time.Minute

// Prune은 가장 긴 화면 기간인 30일이 지난 수치 이력을 한 번에 1000행까지 지웁니다.
func (r *Repository) Prune(ctx context.Context) error {
	if r == nil || r.pool == nil {
		return nil
	}

	if _, err := r.pool.Exec(ctx, pruneSQL); err != nil {
		return fmt.Errorf("prune analytics: %w", err)
	}

	return nil
}
