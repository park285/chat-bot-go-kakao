package userlock

import (
	"context"
	"fmt"
	"strings"
	"sync"
	"time"

	"github.com/google/uuid"
)

type InMemoryLocker struct {
	mu    sync.Mutex
	locks map[string]string
}

type inMemoryHandle struct {
	locker *InMemoryLocker
	key    string
	token  string
}

func NewInMemoryLocker() *InMemoryLocker {
	return &InMemoryLocker{locks: make(map[string]string)}
}

//nolint:nilnil // bool=false로 이미 점유됨을 표현하는 락 계약이다.
func (l *InMemoryLocker) Acquire(_ context.Context, key string, _ time.Duration) (Handle, bool, error) {
	if l == nil {
		return nil, false, ErrBackendUnavailable
	}

	if strings.TrimSpace(key) == "" {
		return nil, false, ErrKeyUnavailable
	}

	l.mu.Lock()
	defer l.mu.Unlock()

	if _, exists := l.locks[key]; exists {
		return nil, false, nil
	}

	token := uuid.NewString()

	l.locks[key] = token

	return &inMemoryHandle{locker: l, key: key, token: token}, true, nil
}

func (h *inMemoryHandle) Release(_ context.Context) error {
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

func (l *InMemoryLocker) MustAcquireForTest(ctx context.Context, key string, ttl time.Duration) Handle {
	handle, ok, err := l.Acquire(ctx, key, ttl)
	if err != nil {
		panic(fmt.Sprintf("acquire test user lock: %v", err))
	}

	if !ok {
		panic("acquire test user lock: already held")
	}

	return handle
}
