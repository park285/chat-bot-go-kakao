package questionhelp

import (
	"strings"
	"sync"
	"time"
)

const DefaultWindow = time.Minute

type Limiter struct {
	mu          sync.Mutex
	window      time.Duration
	windowID    int64
	initialized bool
	seen        map[string]struct{}
	now         func() time.Time
}

func NewLimiter(window time.Duration) *Limiter {
	return &Limiter{window: window, seen: make(map[string]struct{})}
}

func (l *Limiter) Allow(roomID, userID string) bool {
	if l == nil {
		return false
	}

	window := l.window
	if window <= 0 {
		window = DefaultWindow
	}

	now := time.Now()
	if l.now != nil {
		now = l.now()
	}

	windowID := now.UnixNano() / window.Nanoseconds()
	key := strings.TrimSpace(roomID) + "\x1f" + strings.TrimSpace(userID)

	l.mu.Lock()
	defer l.mu.Unlock()

	if !l.initialized || l.windowID != windowID {
		l.windowID = windowID
		l.initialized = true
		clear(l.seen)
	}

	if _, exists := l.seen[key]; exists {
		return false
	}

	l.seen[key] = struct{}{}

	return true
}

func (l *Limiter) SetClock(now func() time.Time) {
	if l != nil {
		l.now = now
	}
}
