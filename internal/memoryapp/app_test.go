package memoryapp

import (
	"net/http"
	"net/http/httptest"
	"strings"
	"testing"
	"time"

	sharedapp "github.com/kapu/chat-bot-go-kakao/internal/app"
	jsonx "github.com/kapu/chat-bot-go-kakao/internal/json"
)

func TestReadyIncludesDependencies(t *testing.T) {
	t.Parallel()

	app := &App{readyCache: sharedapp.NewReadyStatusCache(time.Second)}
	mux := http.NewServeMux()
	sharedapp.RegisterHealthRoutes(mux, sharedapp.HealthRoutesOptions{
		DependencyStatus:       app.cachedDependencyStatus,
		ReadyIncludeDependency: true,
	})

	rec := httptest.NewRecorder()
	mux.ServeHTTP(rec, httptest.NewRequest(http.MethodGet, "/ready", nil))

	if rec.Code != http.StatusServiceUnavailable {
		t.Fatalf("ready status = %d, want %d", rec.Code, http.StatusServiceUnavailable)
	}
	if !strings.Contains(rec.Body.String(), `"dependencies"`) {
		t.Fatalf("ready body should include dependencies: %s", rec.Body.String())
	}

	var payload struct {
		Status       string `json:"status"`
		Dependencies struct {
			Valkey   bool `json:"valkey"`
			Postgres bool `json:"postgres"`
		} `json:"dependencies"`
	}
	if err := jsonx.Unmarshal(rec.Body.Bytes(), &payload); err != nil {
		t.Fatalf("unmarshal ready body: %v", err)
	}
	if payload.Status != "degraded" {
		t.Fatalf("status = %q, want degraded", payload.Status)
	}
	if payload.Dependencies.Valkey || payload.Dependencies.Postgres {
		t.Fatalf("dependencies = %+v, want all false", payload.Dependencies)
	}
}
