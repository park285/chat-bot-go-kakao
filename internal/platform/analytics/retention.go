package analytics

import (
	"context"
	"fmt"
	"time"

	"github.com/park285/shared-go/postgres/pgxdb"
)

const PruneInterval = 5 * time.Minute

func (r *Repository) Prune(ctx context.Context) error {
	if r == nil || r.pool == nil {
		return nil
	}

	if _, err := pgxdb.Exec(ctx, r.pool, pruneSQL); err != nil {
		return fmt.Errorf("prune analytics: %w", err)
	}

	return nil
}
