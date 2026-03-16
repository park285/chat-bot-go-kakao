package admin

import (
	"strings"
	"sync"
	"time"
)

type RateLimiter struct {
	mu     sync.Mutex
	limit  int
	window time.Duration
	now    func() time.Time
	users  map[string]rateWindow
}

type rateWindow struct {
	windowStart time.Time
	count       int
}

func NewRateLimiter(limit int, window time.Duration) *RateLimiter {
	if limit <= 0 || window <= 0 {
		return nil
	}

	return &RateLimiter{
		limit:  limit,
		window: window,
		now:    func() time.Time { return time.Now().UTC() },
		users:  make(map[string]rateWindow),
	}
}

func (l *RateLimiter) Allow(userID string) bool {
	if l == nil {
		return true
	}

	userID = strings.TrimSpace(userID)
	if userID == "" {
		return false
	}

	l.mu.Lock()
	defer l.mu.Unlock()

	now := l.now()

	state := l.users[userID]
	if state.windowStart.IsZero() || now.Sub(state.windowStart) >= l.window {
		state.windowStart = now
		state.count = 0
	}

	if state.count >= l.limit {
		l.users[userID] = state
		return false
	}

	state.count++

	l.users[userID] = state

	return true
}
