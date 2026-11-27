package session

import (
	"context"
	"errors"
	"fmt"

	"github.com/kapu/chat-bot-go-kakao/internal/storage/statedb"
)

func PruneExpired(ctx context.Context, tx *statedb.Tx, limit int) (int64, error) {
	if tx == nil || limit <= 0 {
		return 0, errors.New("catalog expiry requires a transaction and positive limit")
	}

	var count int64

	for _, query := range [...]string{
		pruneCatalogActiveSQL,
		pruneCatalogIndexSQL,
		expirePinsSQL,
	} {
		affected, err := execRows(ctx, tx, query, int64(limit)-count, tx.NowMS())
		if err != nil {
			return 0, fmt.Errorf("prune session catalog: %w", err)
		}

		count += affected
		if count == int64(limit) {
			break
		}
	}

	return count, nil
}
