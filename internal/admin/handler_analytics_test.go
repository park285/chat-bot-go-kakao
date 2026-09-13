package admin

import (
	"context"
	"errors"
	"net/http"
	"net/http/httptest"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/platform/analytics"
)

type analyticsReaderStub struct {
	calls int
	err   error
}

func (s *analyticsReaderStub) Read(_ context.Context, window string) (analytics.Snapshot, error) {
	s.calls++
	return analytics.Snapshot{Status: "ok", Window: window, Coverage: "recorded_calls"}, s.err
}

const analyticsFixtureToken = "fixture"

func TestAnalyticsRequiresViewerAndBoundedWindow(t *testing.T) {
	auth := NewAuthorizer(analyticsFixtureToken, nil, map[string]string{roleNameViewer: roleNameViewer}, nil)

	for _, tc := range []struct {
		query, token, user, method string
		status, calls              int
	}{
		{"window=24h", "", roleNameViewer, http.MethodGet, 401, 0},
		{"window=24h", analyticsFixtureToken, "absent", http.MethodGet, 401, 0},
		{"window=24h", analyticsFixtureToken, roleNameViewer, http.MethodGet, 200, 1},
		{"window=7d", analyticsFixtureToken, roleNameViewer, http.MethodGet, 200, 1},
		{"window=30d", analyticsFixtureToken, roleNameViewer, http.MethodGet, 200, 1},
		{"window=1y", analyticsFixtureToken, roleNameViewer, http.MethodGet, 400, 0},
		{"window=24h&window=7d", analyticsFixtureToken, roleNameViewer, http.MethodGet, 400, 0},
		{"window=24h&provider=secret", analyticsFixtureToken, roleNameViewer, http.MethodGet, 400, 0},
		{"window=24h", analyticsFixtureToken, roleNameViewer, http.MethodPost, 405, 0},
	} {
		t.Run(tc.query+tc.user+tc.method+tc.token, func(t *testing.T) {
			reader := &analyticsReaderStub{}
			req := httptest.NewRequestWithContext(t.Context(), tc.method, "/admin/analytics?"+tc.query, http.NoBody)
			req.Header.Set(HeaderAdminToken, tc.token)
			req.Header.Set(HeaderAdminUserID, tc.user)

			response := httptest.NewRecorder()
			NewAnalyticsHandler(auth, reader).ServeHTTP(response, req)

			if response.Code != tc.status || reader.calls != tc.calls {
				t.Fatalf("status=%d calls=%d", response.Code, reader.calls)
			}
		})
	}

	reader := &analyticsReaderStub{err: errors.New("private database address")}
	req := httptest.NewRequestWithContext(t.Context(), http.MethodGet, "/admin/analytics?window=24h", http.NoBody)
	req.Header.Set(HeaderAdminToken, analyticsFixtureToken)
	req.Header.Set(HeaderAdminUserID, roleNameViewer)

	response := httptest.NewRecorder()
	NewAnalyticsHandler(auth, reader).ServeHTTP(response, req)

	if response.Code != 503 || response.Header().Get("Cache-Control") != "no-store" {
		t.Fatal(response)
	}
}
