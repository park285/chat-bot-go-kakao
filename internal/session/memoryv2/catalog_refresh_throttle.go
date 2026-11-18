package memoryv2

import (
	"sync"
	"time"
)

const maxCatalogRefreshEntries = 4096

type catalogRefreshThrottle struct {
	mu     sync.Mutex
	lastAt map[string]time.Time
}

func (t *catalogRefreshThrottle) suppressed(key string, now time.Time, interval time.Duration) bool {
	t.mu.Lock()
	defer t.mu.Unlock()

	last, ok := t.lastAt[key]

	return ok && now.Sub(last) < interval
}

func (t *catalogRefreshThrottle) mark(key string, now time.Time, interval time.Duration) {
	t.mu.Lock()
	defer t.mu.Unlock()

	if t.lastAt == nil {
		t.lastAt = make(map[string]time.Time, maxCatalogRefreshEntries)
	}

	if len(t.lastAt) >= maxCatalogRefreshEntries {
		t.evictExpiredLocked(now, interval)
	}

	if len(t.lastAt) >= maxCatalogRefreshEntries {
		t.lastAt = make(map[string]time.Time, maxCatalogRefreshEntries)
	}

	t.lastAt[key] = now
}

func (t *catalogRefreshThrottle) evictExpiredLocked(now time.Time, interval time.Duration) {
	for key, last := range t.lastAt {
		if now.Sub(last) >= interval {
			delete(t.lastAt, key)
		}
	}
}

func (t *catalogRefreshThrottle) size() int {
	t.mu.Lock()
	defer t.mu.Unlock()

	return len(t.lastAt)
}
