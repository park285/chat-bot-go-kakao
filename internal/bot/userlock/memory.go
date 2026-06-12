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
	locks map[string]inMemoryLock
}

type inMemoryLock struct {
	token     string
	expiresAt time.Time
}

type inMemoryHandle struct {
	locker *InMemoryLocker
	key    string
	token  string
}

func NewInMemoryLocker() *InMemoryLocker {
	return &InMemoryLocker{locks: make(map[string]inMemoryLock)}
}

//nolint:nilnil // bool=false로 이미 점유됨을 표현하는 락 계약이다.
func (l *InMemoryLocker) Acquire(_ context.Context, key string, ttl time.Duration) (Handle, bool, error) {
	if l == nil {
		return nil, false, ErrBackendUnavailable
	}

	if strings.TrimSpace(key) == "" {
		return nil, false, ErrKeyUnavailable
	}

	l.mu.Lock()
	defer l.mu.Unlock()

	now := time.Now()
	if lock, exists := l.locks[key]; exists && !lock.expired(now) {
		return nil, false, nil
	}

	token := uuid.NewString()

	var expiresAt time.Time

	if ttl > 0 {
		expiresAt = now.Add(ttl)
	}

	l.locks[key] = inMemoryLock{token: token, expiresAt: expiresAt}

	return &inMemoryHandle{locker: l, key: key, token: token}, true, nil
}

func (h *inMemoryHandle) Release(_ context.Context) error {
	if h == nil || h.locker == nil || h.key == "" {
		return nil
	}

	h.locker.mu.Lock()
	defer h.locker.mu.Unlock()

	lock, ok := h.locker.locks[h.key]
	if !ok || lock.token != h.token {
		return nil
	}

	delete(h.locker.locks, h.key)

	return nil
}

func (l inMemoryLock) expired(now time.Time) bool {
	return !l.expiresAt.IsZero() && !now.Before(l.expiresAt)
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
