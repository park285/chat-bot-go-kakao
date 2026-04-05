//nolint:wsl_v5 // 메모리 락은 잠금과 해제를 인접하게 둔다.
package bot

import (
	"context"
	"fmt"
	"strings"
	"sync"
	"time"

	"github.com/google/uuid"
)

type inMemoryUserLocker struct {
	mu    sync.Mutex
	locks map[string]string
}

type inMemoryUserLockHandle struct {
	locker *inMemoryUserLocker
	key    string
	token  string
}

func newInMemoryUserLocker() *inMemoryUserLocker {
	return &inMemoryUserLocker{locks: make(map[string]string)}
}

//nolint:nilnil // bool=false로 이미 점유됨을 표현하는 락 계약이다.
func (l *inMemoryUserLocker) Acquire(_ context.Context, key string, _ time.Duration) (userLockHandle, bool, error) {
	if l == nil {
		return nil, false, ErrUserLockBackendUnavailable
	}

	if strings.TrimSpace(key) == "" {
		return nil, false, ErrUserLockKeyUnavailable
	}

	l.mu.Lock()
	defer l.mu.Unlock()

	if _, exists := l.locks[key]; exists {
		return nil, false, nil
	}

	token := uuid.NewString()
	l.locks[key] = token

	return &inMemoryUserLockHandle{locker: l, key: key, token: token}, true, nil
}

func (h *inMemoryUserLockHandle) Release(_ context.Context) error {
	if h == nil || h.locker == nil || h.key == "" {
		return nil
	}

	h.locker.mu.Lock()
	defer h.locker.mu.Unlock()

	token, ok := h.locker.locks[h.key]
	if !ok || token != h.token {
		return nil
	}

	delete(h.locker.locks, h.key)

	return nil
}

func (l *inMemoryUserLocker) mustAcquireForTest(ctx context.Context, key string, ttl time.Duration) userLockHandle {
	handle, ok, err := l.Acquire(ctx, key, ttl)
	if err != nil {
		panic(fmt.Sprintf("acquire test user lock: %v", err))
	}

	if !ok {
		panic("acquire test user lock: already held")
	}

	return handle
}
