package analytics

import (
	"context"
	"fmt"
	"time"
)

// PruneInterval은 Prune 반복 주기입니다. 한 번에 1000행이라 5분이면 시간당 12,000행까지 지우며,
// 2026-11-02 기준 7일 중 가장 많은 시간의 요청 기록은 약 950건입니다.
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
