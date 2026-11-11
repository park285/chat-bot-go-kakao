package app

import (
	"context"
	"errors"
	"io"
	"net"
	"net/http"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/admin"
	"github.com/kapu/chat-bot-go-kakao/internal/config"
)

const (
	testPprofAdminToken = "pprof-admin-secret" // #nosec G101 -- 테스트 픽스처 토큰(실제 자격증명 아님).
	testPprofAdminUser  = "pprof-admin-1"
)

func TestPprofListenerEnabled(t *testing.T) {
	t.Parallel()

	enabledCfg := &config.Config{}

	enabledCfg.PprofListenAddr = testLocalhostAddr

	type listenerCase struct {
		name string
		app  *App
		want bool
	}

	cases := []listenerCase{
		{"enabled", &App{cfg: enabledCfg}, true},
		{"no addr", &App{cfg: &config.Config{}}, false},
		{"nil config", &App{}, false},
	}

	for _, tc := range cases {
		if got := tc.app.pprofListenerEnabled(); got != tc.want {
			t.Fatalf("%s: pprofListenerEnabled() = %v, want %v", tc.name, got, tc.want)
		}
	}
}

func startPprofServerForTest(t *testing.T, server *http.Server) string {
	t.Helper()

	ln, err := (&net.ListenConfig{}).Listen(t.Context(), "tcp", testLocalhostAddr)
	if err != nil {
		t.Fatalf("listen: %v", err)
	}

	serveErr := make(chan error, 1)

	go func() {
		serveErr <- server.Serve(ln)
	}()

	t.Cleanup(func() {
		shutdownCtx, cancel := context.WithTimeout(context.WithoutCancel(t.Context()), 5*time.Second)
		defer cancel()

		if shutdownErr := server.Shutdown(shutdownCtx); shutdownErr != nil {
			t.Errorf("shutdown: %v", shutdownErr)
		}

		if serveResult := <-serveErr; serveResult != nil && !errors.Is(serveResult, http.ErrServerClosed) {
			t.Errorf("serve: %v", serveResult)
		}
	})

	return ln.Addr().String()
}

func fetchPprofProfile(t *testing.T, addr string) []byte {
	t.Helper()

	reqCtx, cancel := context.WithTimeout(t.Context(), 10*time.Second)
	defer cancel()

	url := "http://" + addr + "/debug/pprof/profile?seconds=1"

	req, err := http.NewRequestWithContext(reqCtx, http.MethodGet, url, http.NoBody)
	if err != nil {
		t.Fatalf("new request: %v", err)
	}

	req.Header.Set(admin.HeaderAdminToken, testPprofAdminToken)
	req.Header.Set(admin.HeaderAdminUserID, testPprofAdminUser)

	resp, err := http.DefaultClient.Do(req)
	if err != nil {
		t.Fatalf("do request: %v", err)
	}

	if resp == nil {
		t.Fatal("do request: response is nil")
	}

	defer func() { _ = resp.Body.Close() }()

	if resp.StatusCode != http.StatusOK {
		t.Fatalf("/debug/pprof/profile status = %d, want %d", resp.StatusCode, http.StatusOK)
	}

	body, err := io.ReadAll(resp.Body)
	if err != nil {
		t.Fatalf("read body: %v", err)
	}

	return body
}

func TestNewPprofListenerServesProfile(t *testing.T) {
	t.Parallel()

	cfg := &config.Config{}

	cfg.PprofListenAddr = testLocalhostAddr
	cfg.HTTPReadHeaderTimeout = 5 * time.Second
	cfg.AdminToken = testPprofAdminToken
	cfg.AdminUserIDs = []string{testPprofAdminUser}
	cfg.AdminUserRoles = map[string]string{testPprofAdminUser: "admin"}
	cfg.AdminRateLimit = 100
	cfg.AdminRateWindow = time.Minute

	server := newPprofListener(cfg, newAdminAuthorizer(cfg))

	if server.WriteTimeout != 0 {
		t.Fatalf("WriteTimeout = %v, want 0 (profile?seconds=N must not be cut off)", server.WriteTimeout)
	}

	if server.ReadTimeout != 0 {
		t.Fatalf("ReadTimeout = %v, want 0", server.ReadTimeout)
	}

	if server.ReadHeaderTimeout != cfg.HTTPReadHeaderTimeout {
		t.Fatalf("ReadHeaderTimeout = %v, want %v", server.ReadHeaderTimeout, cfg.HTTPReadHeaderTimeout)
	}

	addr := startPprofServerForTest(t, server)

	if body := fetchPprofProfile(t, addr); len(body) == 0 {
		t.Fatal("/debug/pprof/profile body is empty")
	}
}
