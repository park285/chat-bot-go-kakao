package analytics

import (
	"context"
	"fmt"
	"time"
)

const PruneInterval = 5 * time.Minute

func (r *Repository) Prune(ctx context.Context) error {
	if r == nil || r.pool == nil {
		return nil
	}

	if _, err := r.pool.Exec(ctx, pruneSQL); err != nil {
		return fmt.Errorf("prune analytics: %w", err)
	}

	return nil
}
