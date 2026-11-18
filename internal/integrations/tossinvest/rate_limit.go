package tossinvest

import (
	"context"
	"fmt"
	"math"
	"net/http"
	"strconv"
	"strings"
	"sync"
	"time"
)

type apiGroup uint8

const (
	apiGroupOAuth apiGroup = iota
	apiGroupStock
	apiGroupStockAll
	apiGroupMarketInfo
	apiGroupMarketData
	apiGroupMarketDataChart
)

type requestLimiter struct {
	mu       sync.Mutex
	interval time.Duration
	next     time.Time
	now      func() time.Time
	wait     func(context.Context, time.Duration) error
}

func newRequestLimiters() map[apiGroup]*requestLimiter {
	return map[apiGroup]*requestLimiter{
		apiGroupOAuth:           newRequestLimiter(5),
		apiGroupStock:           newRequestLimiter(5),
		apiGroupStockAll:        newRequestLimiter(1),
		apiGroupMarketInfo:      newRequestLimiter(3),
		apiGroupMarketData:      newRequestLimiter(15),
		apiGroupMarketDataChart: newRequestLimiter(20),
	}
}

func newRequestLimiter(requestsPerSecond int) *requestLimiter {
	interval := (time.Second + time.Duration(requestsPerSecond) - 1) / time.Duration(requestsPerSecond)

	return &requestLimiter{interval: interval, now: time.Now, wait: waitContext}
}

func (l *requestLimiter) Wait(ctx context.Context) error {
	for {
		l.mu.Lock()

		now := l.now()
		delay := l.next.Sub(now)

		if delay <= 0 {
			l.next = now.Add(l.interval)
			l.mu.Unlock()

			return nil
		}

		l.mu.Unlock()

		if err := l.wait(ctx, delay); err != nil {
			return fmt.Errorf("wait for request interval: %w", err)
		}
	}
}

func (l *requestLimiter) Observe(status int, header http.Header) {
	cooldown := parseRetryAfter(header)

	if strings.TrimSpace(header.Get("X-RateLimit-Remaining")) == "0" {
		cooldown = max(cooldown, parsePositiveSeconds(header.Get("X-RateLimit-Reset")))
	}

	if status == http.StatusTooManyRequests && cooldown <= 0 {
		cooldown = time.Second
	}

	if cooldown <= 0 {
		return
	}

	l.mu.Lock()
	defer l.mu.Unlock()

	if until := l.now().Add(cooldown); until.After(l.next) {
		l.next = until
	}
}

func parsePositiveSeconds(value string) time.Duration {
	seconds, err := strconv.ParseInt(strings.TrimSpace(value), 10, 64)
	if err != nil || seconds <= 0 {
		return 0
	}

	if seconds > math.MaxInt64/int64(time.Second) {
		return time.Duration(math.MaxInt64)
	}

	return time.Duration(seconds) * time.Second
}

func waitContext(ctx context.Context, duration time.Duration) error {
	timer := time.NewTimer(duration)
	defer timer.Stop()

	select {
	case <-ctx.Done():
		return fmt.Errorf("wait for rate limit: %w", context.Cause(ctx))
	case <-timer.C:
		return nil
	}
}
