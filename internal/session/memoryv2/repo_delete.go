package memoryv2

import (
	"context"

	"github.com/jackc/pgx/v5"
	"github.com/park285/shared-go/postgres/pgxdb"
)

func (r *Repository) DeleteSessionBundle(ctx context.Context, sid string) error {
	return r.mutate(ctx, sid, func(tx pgx.Tx) error {
		_, err := pgxdb.Exec(ctx, tx, deleteSessionBundleSQL, sid)
		return err
	})
}
