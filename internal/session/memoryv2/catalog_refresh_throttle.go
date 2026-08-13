package memoryv2

import (
	"sync"
	"time"
)

const maxCatalogRefreshEntries = 4096

// throttle 키에 SID가 들어가고 managed 세션은 매번 새 ULID를 받으므로, 항목을 지우지 않으면
// 프로세스 수명 동안 생성된 세션 수만큼 쌓인다.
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

	// 전부 interval 안에 있으면 축출할 것이 없다. 동시 활성 세션이 상한을 넘었다는 뜻이므로
	// 메모리 한계를 지키고 그 라운드만 throttle 없이 동작한다.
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
