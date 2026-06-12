package memoryv2

import (
	"context"
	"fmt"
)

func (r *ValkeyRepository) DeleteSession(ctx context.Context, sid string) error {
	client, err := r.clientOrError()
	if err != nil {
		return fmt.Errorf("delete repository client: %w", err)
	}

	r.sessionLocks.Lock(sid)
	defer r.sessionLocks.Unlock(sid)

	keys := append(SessionBundleKeys(sid), PinnedKey(sid))

	resp := client.Do(ctx, client.B().Del().Key(keys...).Build())
	if err := resp.Error(); err != nil {
		return fmt.Errorf("delete session bundle: %w", err)
	}

	return nil
}
