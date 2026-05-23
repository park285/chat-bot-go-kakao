package userlock

import (
	"context"
	"fmt"
	"strings"
	"time"

	"github.com/google/uuid"
	"github.com/valkey-io/valkey-go"
)

var releaseScript = valkey.NewLuaScriptNoSha(`
if redis.call("GET", KEYS[1]) == ARGV[1] then
  return redis.call("DEL", KEYS[1])
end
return 0
`)

type ValkeyLocker struct {
	client valkey.Client
}

type valkeyHandle struct {
	client valkey.Client
	key    string
	token  string
}

func NewValkeyLocker(client valkey.Client) *ValkeyLocker {
	return &ValkeyLocker{client: client}
}

//nolint:nilnil // bool=false로 이미 점유됨을 표현하는 락 계약이다.
func (l *ValkeyLocker) Acquire(ctx context.Context, key string, ttl time.Duration) (Handle, bool, error) {
	if strings.TrimSpace(key) == "" {
		return nil, false, ErrKeyUnavailable
	}

	if l == nil || l.client == nil {
		return nil, false, ErrBackendUnavailable
	}

	token := uuid.NewString()
	resp := l.client.Do(ctx, l.client.B().Set().Key(key).Value(token).Nx().Px(ttl).Build())

	if err := resp.Error(); err != nil {
		if valkey.IsValkeyNil(err) {
			return nil, false, nil
		}

		return nil, false, fmt.Errorf("acquire user lock: %w", err)
	}

	return &valkeyHandle{client: l.client, key: key, token: token}, true, nil
}

func (h *valkeyHandle) Release(ctx context.Context) error {
	if h == nil || h.client == nil || h.key == "" {
		return nil
	}

	resp := releaseScript.Exec(ctx, h.client, []string{h.key}, []string{h.token})
	if err := resp.Error(); err != nil && !valkey.IsValkeyNil(err) {
		return fmt.Errorf("release user lock: %w", err)
	}

	return nil
}
