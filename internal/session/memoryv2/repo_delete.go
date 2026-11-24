package memoryv2

import (
	"context"

	"github.com/jackc/pgx/v5"
)

func (r *Repository) DeleteSessionBundle(ctx context.Context, sid string) error {
	return r.mutate(ctx, sid, func(tx pgx.Tx) error {
		_, err := tx.Exec(ctx, deleteSessionBundleSQL, sid)
		return err
	})
}
