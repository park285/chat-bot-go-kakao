package session

import (
	"context"
	"errors"
	"fmt"

	"github.com/jackc/pgx/v5"
	"github.com/park285/shared-go/postgres/pgxdb"
)

func PruneExpired(ctx context.Context, tx pgx.Tx, limit int) (int64, error) {
	if tx == nil || limit <= 0 {
		return 0, errors.New("catalog expiry requires a transaction and positive limit")
	}

	var count int64

	for _, query := range [...]pgxdb.Statement{
		pruneCatalogActiveSQL,
		pruneCatalogIndexSQL,
		expirePinsSQL,
	} {
		tag, err := pgxdb.Exec(ctx, tx, query, int64(limit)-count)
		if err != nil {
			return 0, fmt.Errorf("prune session catalog: %w", err)
		}

		count += tag.RowsAffected()
		if count == int64(limit) {
			break
		}
	}

	return count, nil
}
