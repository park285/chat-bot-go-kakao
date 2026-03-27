package app

import (
	"context"
	"net/http"
	"sync"
	"time"

	"github.com/valkey-io/valkey-go"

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

type boolDependencyPinger interface {
	Ping(context.Context) bool
}

type errorDependencyPinger interface {
	Ping(context.Context) error
}

type HealthRoutesOptions struct {
	DependencyStatus       func(context.Context) (admin.DependencyStatus, []string)
	ReadyTimeout           time.Duration
	ReadyIncludeDependency bool
	DependencyPayload      func(admin.DependencyStatus) any
}

type DependencyStatusSnapshot struct {
	Deps     admin.DependencyStatus
	Problems []string
}

func NewDependencyCheck(name string, ok func(context.Context) bool, mark func(*admin.DependencyStatus)) DependencyCheck {
	return DependencyCheck{name: name, ok: ok, mark: mark}
}

func NewBoolPingDependencyCheck(name string, pinger boolDependencyPinger, mark func(*admin.DependencyStatus)) DependencyCheck {
	return NewDependencyCheck(name, func(ctx context.Context) bool {
		return pinger != nil && pinger.Ping(ctx)
	}, mark)
}

func NewErrorPingDependencyCheck(name string, pinger errorDependencyPinger, mark func(*admin.DependencyStatus)) DependencyCheck {
	return NewDependencyCheck(name, func(ctx context.Context) bool {
		return pinger != nil && pinger.Ping(ctx) == nil
	}, mark)
}

func NewValkeyDependencyCheck(client valkey.Client) DependencyCheck {
	return NewDependencyCheck("valkey", func(ctx context.Context) bool {
		return client != nil && client.Do(ctx, client.B().Ping().Build()).Error() == nil
	}, func(report *admin.DependencyStatus) {
		report.Valkey = true
	})
}

func EvaluateDependencyStatus(ctx context.Context, checks ...DependencyCheck) DependencyStatusSnapshot {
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

		deps, problems := opts.DependencyStatus(checkCtx)
		statusText := admin.ReadyStatusText(problems)
		statusCode := http.StatusOK

		if statusText != "ready" {
			statusCode = http.StatusServiceUnavailable
		}

		payload := map[string]any{"status": statusText}

		if opts.ReadyIncludeDependency {
			if opts.DependencyPayload != nil {
				payload["dependencies"] = opts.DependencyPayload(deps)
			} else {
				payload["dependencies"] = deps
			}
		}

		WriteJSON(w, statusCode, payload)
	})
}
