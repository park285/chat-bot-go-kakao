package admin

import (
	"context"
	"encoding/json/v2"
	"net/http"
	"net/http/httptest"
	"testing"
	"time"

	"github.com/park285/shared-go/v2/pkg/httputil"
)

func TestRateLimitedAdminRequestReturnsJSONWithRetryAfter(t *testing.T) {
	t.Parallel()

	limiter := NewRateLimiter(1, 90*time.Second, httputil.FixedWindowOptions{})
	auth := NewAuthorizer("secret", []string{testAdminID}, nil, limiter)
	handler := NewHandlerWithAuthorizer(auth, time.Now(), func(context.Context) StatusResponse {
		return StatusResponse{Status: "ok"}
	}, &fakeSessions{}, &fakeAuditLog{}, nil)

	first := httptest.NewRequestWithContext(t.Context(), http.MethodGet, "/admin/status", http.NoBody)
	first.Header.Set(HeaderAdminToken, "secret")
	first.Header.Set(HeaderAdminUserID, testAdminID)

	firstRec := httptest.NewRecorder()
	handler.ServeHTTP(firstRec, first)

	if firstRec.Code != http.StatusOK {
		t.Fatal("first request was not allowed")
	}

	for name, serve := range map[string]func(*http.Request) *httptest.ResponseRecorder{
		"handler": func(req *http.Request) *httptest.ResponseRecorder {
			rec := httptest.NewRecorder()
			handler.ServeHTTP(rec, req)

			return rec
		},
		"wrap": func(req *http.Request) *httptest.ResponseRecorder {
			rec := httptest.NewRecorder()
			auth.Wrap(RoleViewer, http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) { w.WriteHeader(http.StatusOK) })).ServeHTTP(rec, req)

			return rec
		},
	} {
		t.Run(name, func(t *testing.T) {
			t.Parallel()

			req := httptest.NewRequestWithContext(t.Context(), http.MethodGet, "/admin/status", http.NoBody)
			req.Header.Set(HeaderAdminToken, "secret")
			req.Header.Set(HeaderAdminUserID, testAdminID)

			rec := serve(req)
			if rec.Code != http.StatusTooManyRequests {
				t.Fatalf("status = %d, want 429 after the shared limit was spent", rec.Code)
			}

			if got := rec.Header().Get("Retry-After"); got != "90" {
				t.Fatalf("Retry-After = %q, want 90", got)
			}

			var body map[string]string

			if err := json.Unmarshal(rec.Body.Bytes(), &body); err != nil {
				t.Fatalf("429 body is not JSON: %v (%q)", err, rec.Body.String())
			}

			if body["status"] != "error" || body["error"] != http.StatusText(http.StatusTooManyRequests) {
				t.Fatalf("429 body = %#v", body)
			}
		})
	}
}
