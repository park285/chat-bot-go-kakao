package analytics

import (
	"context"
	"fmt"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/storage/statedb"
)

const (
	PruneInterval        = 5 * time.Minute
	observationRetention = 30 * 24 * time.Hour
)

func (r *Repository) Prune(ctx context.Context) error {
	if r == nil || r.db == nil {
		return nil
	}

	err := statedb.Write(ctx, r.db, func(tx *statedb.Tx) error {
		if _, execErr := tx.ExecContext(ctx, pruneSQL, tx.Now.Add(-observationRetention).UnixMilli()); execErr != nil {
			return fmt.Errorf("delete expired observations: %w", execErr)
		}

		return nil
	})
	if err != nil {
		return fmt.Errorf("prune analytics: %w", err)
	}

	return nil
}
