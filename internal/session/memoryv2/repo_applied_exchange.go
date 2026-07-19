package memoryv2

import (
	"context"
	"fmt"
	"strings"
)

// RemoveAppliedExchange는 durable finalization이 끝난 exchange marker 하나만 제거한다.
// 호출부는 이 작업 전에 같은 canonical message가 다시 session append 경로로
// 진입하지 않음을 durable 상태로 확정해야 한다.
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
