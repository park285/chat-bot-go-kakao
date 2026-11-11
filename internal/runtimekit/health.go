package runtimekit

import (
	"context"
	"net/http"
	"sync"
	"time"

	"github.com/valkey-io/valkey-go"
)

// DependencyStatus는 /ready/runtime·/admin/status 응답의 dependencies JSON 필드다.
type DependencyStatus struct {
	Valkey   bool `json:"valkey"`
	Postgres bool `json:"postgres"`
	Iris     bool `json:"iris"`
	QuotaDB  bool `json:"quotaDB"`
}

func ReadyStatusText(problems []string) string {
	if len(problems) > 0 {
		return "degraded"
	}

	return "ready"
}

type ReadyStatusCache struct {
	mu        sync.Mutex
	deps      DependencyStatus
	problems  []string
	expiresAt time.Time
	ttl       time.Duration
}

func NewReadyStatusCache(ttl time.Duration) *ReadyStatusCache {
	return &ReadyStatusCache{ttl: ttl}
}

func (c *ReadyStatusCache) Load(now time.Time) (DependencyStatus, []string, bool) {
	c.mu.Lock()
	defer c.mu.Unlock()

	if now.After(c.expiresAt) || c.expiresAt.IsZero() {
		return DependencyStatus{}, nil, false
	}

	return c.deps, append([]string(nil), c.problems...), true
}

func (c *ReadyStatusCache) Store(now time.Time, deps DependencyStatus, problems []string) {
	c.mu.Lock()
	defer c.mu.Unlock()

	c.deps = deps

	c.problems = append([]string(nil), problems...)
	c.expiresAt = now.Add(c.ttl)
}

type DependencyCheck struct {
	name string
	ok   func(context.Context) bool
	mark func(*DependencyStatus)
}

type errorDependencyPinger interface {
	Ping(context.Context) error
}

type HealthRoutesOptions struct {
	DependencyStatus func(context.Context) (DependencyStatus, []string)
	ReadyTimeout     time.Duration
}

type DependencyStatusSnapshot struct {
	Deps     DependencyStatus
	Problems []string
}

func NewDependencyCheck(name string, ok func(context.Context) bool, mark func(*DependencyStatus)) DependencyCheck {
	return DependencyCheck{name: name, ok: ok, mark: mark}
}

func NewErrorPingDependencyCheck(name string, pinger errorDependencyPinger, mark func(*DependencyStatus)) DependencyCheck {
	return NewDependencyCheck(name, func(ctx context.Context) bool {
		return pinger != nil && pinger.Ping(ctx) == nil
	}, mark)
}

func NewValkeyDependencyCheck(client valkey.Client) DependencyCheck {
	return NewDependencyCheck("valkey", func(ctx context.Context) bool {
		return client != nil && client.Do(ctx, client.B().Ping().Build()).Error() == nil
	}, func(report *DependencyStatus) {
		report.Valkey = true
	})
}

func EvaluateDependencyStatus(ctx context.Context, checks ...DependencyCheck) DependencyStatusSnapshot {
	report := DependencyStatus{}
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

	return DependencyStatusSnapshot{Deps: report, Problems: problems}
}

func CachedDependencyStatus(ctx context.Context, cache *ReadyStatusCache, load func(context.Context) DependencyStatusSnapshot) DependencyStatusSnapshot {
	now := time.Now().UTC()
	if cachedDeps, cachedProblems, ok := cache.Load(now); ok {
		return DependencyStatusSnapshot{Deps: cachedDeps, Problems: cachedProblems}
	}

	result := load(ctx)
	cache.Store(now, result.Deps, result.Problems)

	return result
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

		_, problems := opts.DependencyStatus(checkCtx)
		statusText := ReadyStatusText(problems)
		statusCode := http.StatusOK

		if statusText != "ready" {
			statusCode = http.StatusServiceUnavailable
		}

		WriteJSON(w, statusCode, map[string]any{"status": statusText})
	})
}
