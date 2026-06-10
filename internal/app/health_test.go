package app

import (
	"context"
	"net/http"
	"net/http/httptest"
	"sync/atomic"
	"testing"
	"time"

	json "github.com/park285/shared-go/pkg/json"

	"github.com/kapu/chat-bot-go-kakao/internal/admin"
	"github.com/kapu/chat-bot-go-kakao/internal/config"
)

type boolPingStub bool

func (s boolPingStub) Ping(context.Context) bool {
	return bool(s)
}

type boolCloserStub bool

func (s boolCloserStub) Ping(context.Context) bool {
	return bool(s)
}

func (s boolCloserStub) Close() error {
	return nil
}

type errorPingStub struct {
	err error
}

func (s errorPingStub) Ping(context.Context) error {
	return s.err
}

func TestCachedDependencyStatusUsesCache(t *testing.T) {
	t.Parallel()

	cache := NewReadyStatusCache(time.Minute)

	var calls int32

	load := func(context.Context) DependencyStatusSnapshot {
		atomic.AddInt32(&calls, 1)

		return DependencyStatusSnapshot{
			Deps:     admin.DependencyStatus{Valkey: true, Postgres: true},
			Problems: []string{"stale-problem"},
		}
	}

	result1 := CachedDependencyStatus(t.Context(), cache, load)
	result2 := CachedDependencyStatus(t.Context(), cache, load)

	if calls != 1 {
		t.Fatalf("load calls = %d, want 1", calls)
	}

	if !result1.Deps.Valkey || !result1.Deps.Postgres || !result2.Deps.Valkey || !result2.Deps.Postgres {
		t.Fatalf("deps = %#v / %#v, want cached ready deps", result1.Deps, result2.Deps)
	}

	if len(result1.Problems) != 1 || len(result2.Problems) != 1 || result1.Problems[0] != "stale-problem" || result2.Problems[0] != "stale-problem" {
		t.Fatalf("problems = %#v / %#v", result1.Problems, result2.Problems)
	}

	result1.Problems[0] = "mutated"

	result3 := CachedDependencyStatus(t.Context(), cache, load)
	if result3.Problems[0] != "stale-problem" {
		t.Fatalf("cached problems must be copied, got %#v", result3.Problems)
	}
}

func TestNewBoolPingDependencyCheck(t *testing.T) {
	t.Parallel()

	check := NewBoolPingDependencyCheck("valkey", boolPingStub(true), func(report *admin.DependencyStatus) {
		report.Valkey = true
	})

	result := EvaluateDependencyStatus(t.Context(), check)
	if !result.Deps.Valkey {
		t.Fatalf("deps.Valkey = %t, want true", result.Deps.Valkey)
	}

	if len(result.Problems) != 0 {
		t.Fatalf("problems = %#v, want nil", result.Problems)
	}
}

func TestNewErrorPingDependencyCheck(t *testing.T) {
	t.Parallel()

	check := NewErrorPingDependencyCheck("postgres", errorPingStub{}, func(report *admin.DependencyStatus) {
		report.Postgres = true
	})

	result := EvaluateDependencyStatus(t.Context(), check)
	if !result.Deps.Postgres {
		t.Fatalf("deps.Postgres = %t, want true", result.Deps.Postgres)
	}

	if len(result.Problems) != 0 {
		t.Fatalf("problems = %#v, want nil", result.Problems)
	}

	failed := EvaluateDependencyStatus(t.Context(),
		NewErrorPingDependencyCheck("postgres", errorPingStub{err: context.DeadlineExceeded}, func(report *admin.DependencyStatus) {
			report.Postgres = true
		}),
	)
	if failed.Deps.Postgres {
		t.Fatalf("failed deps.Postgres = %t, want false", failed.Deps.Postgres)
	}

	if len(failed.Problems) != 1 || failed.Problems[0] != "postgres" {
		t.Fatalf("failed problems = %#v, want [postgres]", failed.Problems)
	}
}

func TestNewValkeyDependencyCheck(t *testing.T) {
	t.Parallel()

	valkeyEnv := newTestValkeyClient(t)
	defer valkeyEnv.cleanup()

	result := EvaluateDependencyStatus(t.Context(), NewValkeyDependencyCheck(valkeyEnv.client))
	if !result.Deps.Valkey {
		t.Fatalf("deps.Valkey = %t, want true", result.Deps.Valkey)
	}

	if len(result.Problems) != 0 {
		t.Fatalf("problems = %#v, want nil", result.Problems)
	}
}

func TestRegisterHealthRoutesReadyPayloadShape(t *testing.T) {
	t.Parallel()

	tests := []struct {
		name             string
		includeDeps      bool
		problems         []string
		wantStatusCode   int
		wantStatus       string
		wantDependencies bool
	}{
		{
			name:             "bot ready stays status only",
			includeDeps:      false,
			problems:         []string{"iris"},
			wantStatusCode:   http.StatusServiceUnavailable,
			wantStatus:       "degraded",
			wantDependencies: false,
		},
		{
			name:             "memory ready includes dependencies",
			includeDeps:      true,
			problems:         nil,
			wantStatusCode:   http.StatusOK,
			wantStatus:       "ready",
			wantDependencies: true,
		},
	}

	for _, tt := range tests {
		t.Run(tt.name, func(t *testing.T) {
			t.Parallel()
			assertReadyPayloadShape(t, tt.includeDeps, tt.problems, tt.wantStatusCode, tt.wantStatus, tt.wantDependencies)
		})
	}
}

func assertReadyPayloadShape(t *testing.T, includeDeps bool, problems []string, wantStatusCode int, wantStatus string, wantDependencies bool) {
	t.Helper()

	mux := http.NewServeMux()
	RegisterHealthRoutes(mux, HealthRoutesOptions{
		DependencyStatus: func(context.Context) (admin.DependencyStatus, []string) {
			return admin.DependencyStatus{Valkey: true, Postgres: true, Iris: true}, problems
		},
		ReadyIncludeDependency: includeDeps,
	})

	healthRec := httptest.NewRecorder()
	mux.ServeHTTP(healthRec, httptest.NewRequestWithContext(t.Context(), http.MethodGet, "/health", http.NoBody))

	if healthRec.Code != http.StatusOK {
		t.Fatalf("health status = %d, want %d", healthRec.Code, http.StatusOK)
	}

	readyRec := httptest.NewRecorder()
	mux.ServeHTTP(readyRec, httptest.NewRequestWithContext(t.Context(), http.MethodGet, "/ready", http.NoBody))

	if readyRec.Code != wantStatusCode {
		t.Fatalf("ready status = %d, want %d", readyRec.Code, wantStatusCode)
	}

	var readyBody map[string]any

	if err := json.Unmarshal(readyRec.Body.Bytes(), &readyBody); err != nil {
		t.Fatalf("json.Unmarshal() error = %v", err)
	}

	if readyBody["status"] != wantStatus {
		t.Fatalf("ready body status = %v, want %s", readyBody["status"], wantStatus)
	}

	_, hasDeps := readyBody["dependencies"]
	if hasDeps != wantDependencies {
		t.Fatalf("has dependencies = %t, want %t; body=%s", hasDeps, wantDependencies, readyRec.Body.String())
	}
}

func TestAppDependencyStatusMapsFields(t *testing.T) {
	t.Parallel()

	tests := []struct {
		name              string
		irisFallbackReady bool
		wantIris          bool
		wantProblems      []string
	}{
		{
			name:              "iris fallback ready",
			irisFallbackReady: true,
			wantIris:          true,
			wantProblems:      []string{"valkey"},
		},
		{
			name:              "iris fallback fails",
			irisFallbackReady: false,
			wantIris:          false,
			wantProblems:      []string{"valkey", "iris"},
		},
	}

	for _, tt := range tests {
		t.Run(tt.name, func(t *testing.T) {
			t.Parallel()

			app := &App{
				cfg:        &config.Config{LongTermMemoryEnabled: false},
				irisClient: boolCloserStub(tt.irisFallbackReady),
			}

			status := app.dependencyStatus(t.Context())

			if status.Deps.Iris != tt.wantIris {
				t.Fatalf("Deps.Iris = %t, want %t", status.Deps.Iris, tt.wantIris)
			}

			if status.Deps.Postgres {
				t.Fatal("Deps.Postgres = true, want false (memory disabled)")
			}

			if status.Deps.Valkey {
				t.Fatal("Deps.Valkey = true, want false (nil client)")
			}

			if status.Deps.QuotaDB {
				t.Fatal("Deps.QuotaDB = true, want false (nil quotaDB)")
			}

			if !equalStringSlices(status.Problems, tt.wantProblems) {
				t.Fatalf("Problems = %#v, want %#v", status.Problems, tt.wantProblems)
			}
		})
	}
}

func equalStringSlices(got, want []string) bool {
	if len(got) != len(want) {
		return false
	}

	for i := range got {
		if got[i] != want[i] {
			return false
		}
	}

	return true
}

func TestReadyStatusText(t *testing.T) {
	t.Parallel()

	tests := []struct {
		name     string
		problems []string
		want     string
	}{
		{name: "no problems", problems: nil, want: "ready"},
		{name: "with problems", problems: []string{"iris"}, want: "degraded"},
	}

	for _, tt := range tests {
		t.Run(tt.name, func(t *testing.T) {
			t.Parallel()

			if got := admin.ReadyStatusText(tt.problems); got != tt.want {
				t.Fatalf("admin.ReadyStatusText(%v) = %q, want %q", tt.problems, got, tt.want)
			}
		})
	}
}
