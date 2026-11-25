package memoryv2

import (
	"context"
	"strings"

	"github.com/jackc/pgx/v5"
	"github.com/park285/shared-go/postgres/pgxdb"
)

func (r *Repository) RemoveAppliedExchange(ctx context.Context, sid, key string) error {
	key = strings.TrimSpace(key)

	return r.mutate(ctx, sid, func(tx pgx.Tx) error {
		if key == "" {
			return nil
		}

		_, err := pgxdb.Exec(ctx, tx, deleteAppliedExchangeItemSQL, sid, key)
		if err != nil {
			return err
		}

		_, err = pgxdb.Exec(ctx, tx, deleteAppliedExchangePartSQL, sid)

		return err
	})
}
