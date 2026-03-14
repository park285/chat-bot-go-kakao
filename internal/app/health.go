package app

import (
	"context"
	"net/http"
	"sync"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/admin"
)

type ReadyStatusCache struct {
	mu        sync.Mutex
	deps      admin.DependencyStatus
	problems  []string
	expiresAt time.Time
	ttl       time.Duration
}

func NewReadyStatusCache(ttl time.Duration) *ReadyStatusCache {
	if ttl <= 0 {
		return nil
	}
	return &ReadyStatusCache{ttl: ttl}
}

func newReadyStatusCache(ttl time.Duration) *ReadyStatusCache {
	return NewReadyStatusCache(ttl)
}

func (c *ReadyStatusCache) Load(now time.Time) (admin.DependencyStatus, []string, bool) {
	if c == nil {
		return admin.DependencyStatus{}, nil, false
	}
	c.mu.Lock()
	defer c.mu.Unlock()
	if now.After(c.expiresAt) || c.expiresAt.IsZero() {
		return admin.DependencyStatus{}, nil, false
	}
	return c.deps, append([]string(nil), c.problems...), true
}

func (c *ReadyStatusCache) Store(now time.Time, deps admin.DependencyStatus, problems []string) {
	if c == nil {
		return
	}
	c.mu.Lock()
	defer c.mu.Unlock()
	c.deps = deps
	c.problems = append([]string(nil), problems...)
	c.expiresAt = now.Add(c.ttl)
}

type DependencyCheck struct {
	name string
	ok   func(context.Context) bool
	mark func(*admin.DependencyStatus)
}

type HealthRoutesOptions struct {
	DependencyStatus       func(context.Context) (admin.DependencyStatus, []string)
	ReadyTimeout           time.Duration
	ReadyIncludeDependency bool
}

func NewDependencyCheck(name string, ok func(context.Context) bool, mark func(*admin.DependencyStatus)) DependencyCheck {
	return DependencyCheck{name: name, ok: ok, mark: mark}
}

func EvaluateDependencyStatus(ctx context.Context, checks ...DependencyCheck) (admin.DependencyStatus, []string) {
	report := admin.DependencyStatus{}
	problems := make([]string, 0, len(checks))
	for _, check := range checks {
		if check.ok != nil && check.ok(ctx) {
			if check.mark != nil {
				check.mark(&report)
			}
			continue
		}
		problems = append(problems, check.name)
	}
	return report, problems
}

func CachedDependencyStatus(ctx context.Context, cache *ReadyStatusCache, load func(context.Context) (admin.DependencyStatus, []string)) (admin.DependencyStatus, []string) {
	now := time.Now().UTC()
	if deps, problems, ok := cache.Load(now); ok {
		return deps, problems
	}
	deps, problems := load(ctx)
	cache.Store(now, deps, problems)
	return deps, problems
}

func RegisterHealthRoutes(mux *http.ServeMux, opts HealthRoutesOptions) {
	if mux == nil {
		return
	}
	mux.HandleFunc("/health", func(w http.ResponseWriter, _ *http.Request) {
		WriteJSON(w, http.StatusOK, map[string]any{"status": "ok"})
	})
	mux.HandleFunc("/ready", func(w http.ResponseWriter, r *http.Request) {
		checkCtx := r.Context()
		if opts.ReadyTimeout > 0 {
			var cancel context.CancelFunc
			checkCtx, cancel = context.WithTimeout(checkCtx, opts.ReadyTimeout)
			defer cancel()
		}
		deps, problems := opts.DependencyStatus(checkCtx)
		statusCode := http.StatusOK
		statusText := "ready"
		if len(problems) > 0 {
			statusCode = http.StatusServiceUnavailable
			statusText = "degraded"
		}
		payload := map[string]any{"status": statusText}
		if opts.ReadyIncludeDependency {
			payload["dependencies"] = deps
		}
		WriteJSON(w, statusCode, payload)
	})
}
