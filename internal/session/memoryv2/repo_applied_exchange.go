package memoryv2

import (
	"context"
	"strings"

	"github.com/jackc/pgx/v5"
)

func (r *Repository) RemoveAppliedExchange(ctx context.Context, sid, key string) error {
	key = strings.TrimSpace(key)

	return r.mutate(ctx, sid, func(tx pgx.Tx) error {
		if key == "" {
			return nil
		}

		_, err := tx.Exec(ctx, deleteAppliedExchangeItemSQL, sid, key)
		if err != nil {
			return err
		}

		_, err = tx.Exec(ctx, deleteAppliedExchangePartSQL, sid)

		return err
	})
}
