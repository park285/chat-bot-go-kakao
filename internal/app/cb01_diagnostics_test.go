package app

import (
	"crypto/tls"
	"net/http"
	"net/http/httptest"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/admin"
	"github.com/kapu/chat-bot-go-kakao/internal/config"
)

func TestCB01PprofRequiresAdminTokenWhenEnabled_9c149273(t *testing.T) {
	t.Parallel()

	cfg := &config.Config{}

	cfg.PprofListenAddr = testLocalhostAddr
	cfg.HTTPReadHeaderTimeout = 5 * time.Second
	cfg.AdminToken = testPprofAdminToken
	cfg.AdminUserIDs = []string{testPprofAdminUser}
	cfg.AdminUserRoles = map[string]string{testPprofAdminUser: "admin"}
	cfg.AdminRateLimit = 100
	cfg.AdminRateWindow = time.Minute

	server := newPprofListener(cfg)

	rec := httptest.NewRecorder()
	server.Handler.ServeHTTP(rec, httptest.NewRequestWithContext(t.Context(), http.MethodGet, "/debug/pprof/", http.NoBody))

	if rec.Code != http.StatusUnauthorized {
		t.Fatalf("unauthenticated pprof status = %d, want 401", rec.Code)
	}

	authed := httptest.NewRecorder()
	req := httptest.NewRequestWithContext(t.Context(), http.MethodGet, "/debug/pprof/", http.NoBody)
	req.Header.Set(admin.HeaderAdminToken, testPprofAdminToken)
	req.Header.Set(admin.HeaderAdminUserID, testPprofAdminUser)
	server.Handler.ServeHTTP(authed, req)

	if authed.Code != http.StatusOK {
		t.Fatalf("authenticated pprof status = %d, want 200", authed.Code)
	}
}

func TestCB01ReadyRuntimeRequiresAdminAuth_e40db99f(t *testing.T) {
	t.Parallel()

	cache := newReadyStatusCache(time.Second)
	cache.Store(time.Now().UTC(), admin.DependencyStatus{Valkey: true, Iris: true}, nil)

	app := &App{
		cfg: &config.Config{
			AdminConfig: config.AdminConfig{
				AdminEnabled:    true,
				AdminToken:      "ready-secret",
				AdminUserIDs:    []string{testViewerUserID},
				AdminUserRoles:  map[string]string{testViewerUserID: "viewer"},
				AdminRateLimit:  100,
				AdminRateWindow: time.Minute,
			},
		},
		webhook:    newTestWebhook(t.Context()),
		readyCache: cache,
	}
	handler := app.routes()

	rec := httptest.NewRecorder()
	handler.ServeHTTP(rec, httptest.NewRequestWithContext(t.Context(), http.MethodGet, "/ready/runtime", http.NoBody))

	if rec.Code != http.StatusUnauthorized {
		t.Fatalf("unauthenticated /ready/runtime status = %d, want 401", rec.Code)
	}

	authed := httptest.NewRecorder()
	req := httptest.NewRequestWithContext(t.Context(), http.MethodGet, "/ready/runtime", http.NoBody)
	req.Header.Set(admin.HeaderAdminToken, "ready-secret")
	req.Header.Set(admin.HeaderAdminUserID, testViewerUserID)
	handler.ServeHTTP(authed, req)

	if authed.Code != http.StatusOK {
		t.Fatalf("authenticated /ready/runtime status = %d, want 200", authed.Code)
	}
}

func TestCB01ReadyRuntimePublicRedactsQueueInternals_e40db99f(t *testing.T) {
	t.Parallel()

	cache := newReadyStatusCache(time.Second)
	cache.Store(time.Now().UTC(), admin.DependencyStatus{Valkey: true, Iris: true}, nil)

	app := &App{
		cfg: &config.Config{
			ObservabilityConfig: config.ObservabilityConfig{ReadyRuntimePublic: true},
		},
		webhook:    newTestWebhook(t.Context()),
		readyCache: cache,
	}

	rec := httptest.NewRecorder()
	app.routes().ServeHTTP(rec, httptest.NewRequestWithContext(t.Context(), http.MethodGet, "/ready/runtime", http.NoBody))

	if rec.Code != http.StatusOK {
		t.Fatalf("public /ready/runtime status = %d, want 200", rec.Code)
	}

	body := rec.Body.String()

	for _, leaked := range []string{"queueSize", "enqueueRejected", "queueFullCount", "inFlight", "pending", "runtime"} {
		if contains(body, leaked) {
			t.Fatalf("public /ready/runtime leaked %q: %s", leaked, body)
		}
	}
}

func TestCB01ReadyRuntimeNotRegisteredWithoutAdminOrPublic_e40db99f(t *testing.T) {
	t.Parallel()

	cache := newReadyStatusCache(time.Second)
	cache.Store(time.Now().UTC(), admin.DependencyStatus{Valkey: true, Iris: true}, nil)

	app := &App{
		cfg:        &config.Config{},
		webhook:    newTestWebhook(t.Context()),
		readyCache: cache,
	}

	rec := httptest.NewRecorder()
	app.routes().ServeHTTP(rec, httptest.NewRequestWithContext(t.Context(), http.MethodGet, "/ready/runtime", http.NoBody))

	if rec.Code != http.StatusNotFound {
		t.Fatalf("/ready/runtime status = %d, want 404 when neither admin nor public", rec.Code)
	}
}

func TestCB01H3CertNotReparsedPerHandshake_679125bf(t *testing.T) {
	t.Parallel()

	certFile, keyFile := writeH3ServerCertificate(t)

	reloader, err := newReloadingTLSCertificate(certFile, keyFile, nil)
	if err != nil {
		t.Fatalf("newReloadingTLSCertificate() error = %v", err)
	}

	clock := reloader.lastReloadAt

	reloader.now = func() time.Time { return clock }

	for range 50 {
		if _, err := reloader.GetCertificate(&tls.ClientHelloInfo{}); err != nil {
			t.Fatalf("GetCertificate() error = %v", err)
		}
	}

	if !reloader.lastReloadAt.Equal(clock) {
		t.Fatalf("lastReloadAt advanced within interval: %v != %v", reloader.lastReloadAt, clock)
	}
}

func contains(haystack, needle string) bool {
	for i := 0; i+len(needle) <= len(haystack); i++ {
		if haystack[i:i+len(needle)] == needle {
			return true
		}
	}

	return false
}
