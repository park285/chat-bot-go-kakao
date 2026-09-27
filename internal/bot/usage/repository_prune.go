package usage

import (
	"context"
	"errors"
	"fmt"
	"time"
)

func (r *Repository) PruneBefore(ctx context.Context, before time.Time, limit int) (int64, error) {
	if before.IsZero() {
		return 0, errors.New("prune boundary is required")
	}

	if limit < 1 || limit > MaxPruneBatch {
		return 0, fmt.Errorf("prune limit must be between 1 and %d", MaxPruneBatch)
	}

	if r == nil || r.db == nil {
		return 0, errors.New("usage repository unavailable")
	}

	targets := pruneTargets(before)
	start := r.nextPruneStart(len(targets))

	var deleted int64

	for offset := range targets {
		target := targets[(start+offset)%len(targets)]

		result, err := r.db.Exec(ctx, target.query, target.boundary, limit)
		if err != nil {
			return deleted, fmt.Errorf("prune %s: %w", target.name, err)
		}

		deleted = max(deleted, result.RowsAffected())
	}

	return deleted, nil
}

type pruneTarget struct {
	name     string
	query    string
	boundary any
}

func pruneTargets(before time.Time) []pruneTarget {
	return []pruneTarget{
		{name: "staged question replies", query: queryPruneRepliesBefore, boundary: before.UTC()},
		{name: "session turn applications", query: queryPruneSessionTurnsBefore, boundary: before.UTC()},
		{name: "session deletion tombstones", query: queryPruneSessionDeletionsBefore, boundary: before.UTC()},
		{name: "AI usage", query: queryPruneBefore, boundary: kstDate(before)},
		// image_quota_usage는 quota 패키지가 소유하지만 같은 QuotaPool을 쓰고, 당일·예약일 행만
		// 읽으므로 과거 날짜 행은 다시 쓰이지 않는다. used_date가 KST 날짜라 같은 KST 경계를 쓴다.
		{name: "image quota usage", query: queryPruneImageQuotaBefore, boundary: kstDate(before)},
	}
}

// 각 DELETE는 하나의 pass 예산을 나눠 쓰고 autocommit이라, 앞쪽이 예산을 소진하면 뒤쪽은
// 그 pass에서 아예 실행되지 않는다. 순서가 고정이면 마지막 target이 영구히 굶는다.
func (r *Repository) nextPruneStart(count int) int {
	if count <= 0 {
		return 0
	}

	r.pruneMu.Lock()
	defer r.pruneMu.Unlock()

	start := r.pruneCursor % count

	r.pruneCursor = (start + 1) % count

	return start
}
