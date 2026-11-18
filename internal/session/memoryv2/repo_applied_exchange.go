package memoryv2

import (
	"context"
	"fmt"
	"strings"
)

func (r *ValkeyRepository) RemoveAppliedExchange(ctx context.Context, sid, idempotencyKey string) error {
	client, err := r.clientOrError()
	if err != nil {
		return fmt.Errorf("remove applied exchange repository client: %w", err)
	}

	idempotencyKey = strings.TrimSpace(idempotencyKey)
	if idempotencyKey == "" {
		return nil
	}

	r.sessionLocks.Lock(sid)
	defer r.sessionLocks.Unlock(sid)

	resp := client.Do(ctx, client.B().Srem().Key(AppliedExchangesKey(sid)).Member(idempotencyKey).Build())
	if err := resp.Error(); err != nil {
		return fmt.Errorf("remove applied exchange marker: %w", err)
	}

	return nil
}
