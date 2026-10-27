package usage

import (
	"context"
	"errors"
	"fmt"
	"time"

	"github.com/park285/shared-go/v2/pkg/db/pgxdb"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/quota"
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

		var matched int64

		if target.expireDraws {
			expired, err := r.expireDueDraws(ctx, limit)
			if err != nil {
				return deleted, fmt.Errorf("prune %s: %w", target.name, err)
			}

			matched = expired
		} else {
			result, err := r.db.Exec(ctx, target.query, target.boundary, limit)
			if err != nil {
				return deleted, fmt.Errorf("prune %s: %w", target.name, err)
			}

			matched = result.RowsAffected()
		}

		deleted = max(deleted, matched)
	}

	return deleted, nil
}

type pruneTarget struct {
	name     string
	query    string
	boundary any
	// expireDraws면 query 대신 quota.ExpireDueDraws 정본을 transaction으로 실행한다.
	expireDraws bool
}

func pruneTargets(before time.Time) []pruneTarget {
	return []pruneTarget{
		// 만료 draw 전이와 환불은 quota.ExpireDueDraws 정본이 소유한다.
		{name: "expired draw claims", expireDraws: true},
		{name: "terminal draw operations", query: queryPruneDrawOperations, boundary: before.UTC()},
		{name: "staged question replies", query: queryPruneRepliesBefore, boundary: before.UTC()},
		{name: "session turn applications", query: queryPruneSessionTurnsBefore, boundary: before.UTC()},
		{name: "session deletion tombstones", query: queryPruneSessionDeletionsBefore, boundary: before.UTC()},
		{name: "AI usage", query: queryPruneBefore, boundary: kstDate(before)},
		// 미확정 draw 예약이 참조하는 날짜의 집계는 수동 정산까지 보존한다.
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

func (r *Repository) expireDueDraws(ctx context.Context, limit int) (_ int64, err error) {
	tx, err := r.db.Begin(ctx)
	if err != nil {
		return 0, fmt.Errorf("begin draw expiry: %w", err)
	}

	defer pgxdb.RollbackDeferred(ctx, tx, &err)

	expired, err := quota.ExpireDueDraws(ctx, tx, limit)
	if err != nil {
		return 0, fmt.Errorf("expire due draws: %w", err)
	}

	if err = tx.Commit(ctx); err != nil {
		return 0, fmt.Errorf("commit draw expiry: %w", err)
	}

	return expired, nil
}
