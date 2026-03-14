package app

import (
	"context"
	"encoding/json"
	"net/http"
	"net/http/httptest"
	"sync/atomic"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/admin"
)

func TestCachedDependencyStatusUsesCache(t *testing.T) {
	t.Parallel()

	cache := NewReadyStatusCache(time.Minute)
	var calls int32
	load := func(context.Context) (admin.DependencyStatus, []string) {
		atomic.AddInt32(&calls, 1)
		return admin.DependencyStatus{Valkey: true, Postgres: true}, []string{"stale-problem"}
	}

	deps1, problems1 := CachedDependencyStatus(context.Background(), cache, load)
	deps2, problems2 := CachedDependencyStatus(context.Background(), cache, load)

	if calls != 1 {
		t.Fatalf("load calls = %d, want 1", calls)
	}
	if !deps1.Valkey || !deps1.Postgres || !deps2.Valkey || !deps2.Postgres {
		t.Fatalf("deps = %#v / %#v, want cached ready deps", deps1, deps2)
	}
	if len(problems1) != 1 || len(problems2) != 1 || problems1[0] != "stale-problem" || problems2[0] != "stale-problem" {
		t.Fatalf("problems = %#v / %#v", problems1, problems2)
	}
	problems1[0] = "mutated"
	_, problems3 := CachedDependencyStatus(context.Background(), cache, load)
	if problems3[0] != "stale-problem" {
		t.Fatalf("cached problems must be copied, got %#v", problems3)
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

			mux := http.NewServeMux()
			RegisterHealthRoutes(mux, HealthRoutesOptions{
				DependencyStatus: func(context.Context) (admin.DependencyStatus, []string) {
					return admin.DependencyStatus{Valkey: true, Postgres: true, Iris: true, MemoryService: true}, tt.problems
				},
				ReadyIncludeDependency: tt.includeDeps,
			})

			healthRec := httptest.NewRecorder()
			mux.ServeHTTP(healthRec, httptest.NewRequest(http.MethodGet, "/health", nil))
			if healthRec.Code != http.StatusOK {
				t.Fatalf("health status = %d, want %d", healthRec.Code, http.StatusOK)
			}

			readyRec := httptest.NewRecorder()
			mux.ServeHTTP(readyRec, httptest.NewRequest(http.MethodGet, "/ready", nil))
			if readyRec.Code != tt.wantStatusCode {
				t.Fatalf("ready status = %d, want %d", readyRec.Code, tt.wantStatusCode)
			}

			var readyBody map[string]any
			if err := json.Unmarshal(readyRec.Body.Bytes(), &readyBody); err != nil {
				t.Fatalf("json.Unmarshal() error = %v", err)
			}
			if readyBody["status"] != tt.wantStatus {
				t.Fatalf("ready body status = %v, want %s", readyBody["status"], tt.wantStatus)
			}
			_, hasDeps := readyBody["dependencies"]
			if hasDeps != tt.wantDependencies {
				t.Fatalf("has dependencies = %t, want %t; body=%s", hasDeps, tt.wantDependencies, readyRec.Body.String())
			}
		})
	}
}
