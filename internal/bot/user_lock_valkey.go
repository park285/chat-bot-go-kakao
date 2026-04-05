//nolint:wsl_v5 // Valkey 락은 명령과 반환 경로를 인접하게 둔다.
package bot

import (
	"context"
	"fmt"
	"strings"
	"time"

	"github.com/google/uuid"
	"github.com/valkey-io/valkey-go"
)

var userLockReleaseScript = valkey.NewLuaScriptNoSha(`
if redis.call("GET", KEYS[1]) == ARGV[1] then
  return redis.call("DEL", KEYS[1])
end
return 0
`)

type ValkeyUserLocker struct {
	client valkey.Client
}

type valkeyUserLockHandle struct {
	client valkey.Client
	key    string
	token  string
}

func NewValkeyUserLocker(client valkey.Client) *ValkeyUserLocker {
	return &ValkeyUserLocker{client: client}
}

//nolint:nilnil // bool=false로 이미 점유됨을 표현하는 락 계약이다.
func (l *ValkeyUserLocker) Acquire(ctx context.Context, key string, ttl time.Duration) (userLockHandle, bool, error) {
	if strings.TrimSpace(key) == "" {
		return nil, false, ErrUserLockKeyUnavailable
	}

	if l == nil || l.client == nil {
		return nil, false, ErrUserLockBackendUnavailable
	}

	token := uuid.NewString()
	resp := l.client.Do(ctx, l.client.B().Set().Key(key).Value(token).Nx().Px(ttl).Build())
	if err := resp.Error(); err != nil {
		if valkey.IsValkeyNil(err) {
			return nil, false, nil
		}

		return nil, false, fmt.Errorf("acquire user lock: %w", err)
	}

	return &valkeyUserLockHandle{client: l.client, key: key, token: token}, true, nil
}

func (h *valkeyUserLockHandle) Release(ctx context.Context) error {
	if h == nil || h.client == nil || h.key == "" {
		return nil
	}

	resp := userLockReleaseScript.Exec(ctx, h.client, []string{h.key}, []string{h.token})
	if err := resp.Error(); err != nil && !valkey.IsValkeyNil(err) {
		return fmt.Errorf("release user lock: %w", err)
	}

	return nil
}
