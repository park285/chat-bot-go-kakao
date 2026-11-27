package memoryv2

import (
	"context"
	"fmt"
	"strings"

	"github.com/kapu/chat-bot-go-kakao/internal/storage/statedb"
)

func (r *Repository) RemoveAppliedExchange(ctx context.Context, sid, key string) error {
	key = strings.TrimSpace(key)

	return r.mutate(ctx, sid, func(tx *statedb.Tx) error {
		if key == "" {
			return nil
		}

		if _, err := tx.ExecContext(ctx, deleteAppliedExchangeItemSQL, sid, key); err != nil {
			return fmt.Errorf("delete applied exchange item: %w", err)
		}

		if _, err := tx.ExecContext(ctx, deleteAppliedExchangePartSQL, sid); err != nil {
			return fmt.Errorf("delete empty applied exchange part: %w", err)
		}

		return nil
	})
}
