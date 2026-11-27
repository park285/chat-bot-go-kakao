package memoryv2

import (
	"context"
	"fmt"

	"github.com/kapu/chat-bot-go-kakao/internal/storage/statedb"
)

func (r *Repository) DeleteSessionBundle(ctx context.Context, sid string) error {
	return r.mutate(ctx, sid, func(tx *statedb.Tx) error {
		if _, err := tx.ExecContext(ctx, deleteSessionBundleSQL, sid); err != nil {
			return fmt.Errorf("delete session bundle: %w", err)
		}

		return nil
	})
}
