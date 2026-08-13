package memoryv2

import (
	"context"
	"fmt"
)

func (r *ValkeyRepository) DeleteSessionBundle(ctx context.Context, sid string) error {
	client, err := r.clientOrError()
	if err != nil {
		return fmt.Errorf("delete repository client: %w", err)
	}

	r.sessionLocks.Lock(sid)
	defer r.sessionLocks.Unlock(sid)

	// pin 마커는 catalog가 소유하고 이 경로는 !초기화가 부르므로 여기서 지우지 않는다.
	resp := client.Do(ctx, client.B().Del().Key(SessionBundleKeys(sid)...).Build())
	if err := resp.Error(); err != nil {
		return fmt.Errorf("delete session bundle: %w", err)
	}

	return nil
}
