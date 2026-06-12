package app

import (
	"context"
	"io"
	"net"
	"net/http"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/config"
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

func TestNewPprofListenerServesProfile(t *testing.T) {
	t.Parallel()

	cfg := &config.Config{}

	cfg.PprofListenAddr = testLocalhostAddr
	cfg.HTTPReadHeaderTimeout = 5 * time.Second

	server := newPprofListener(cfg)

	if server.WriteTimeout != 0 {
		t.Fatalf("WriteTimeout = %v, want 0 (profile?seconds=N must not be cut off)", server.WriteTimeout)
	}

	if server.ReadTimeout != 0 {
		t.Fatalf("ReadTimeout = %v, want 0", server.ReadTimeout)
	}

	if server.ReadHeaderTimeout != cfg.HTTPReadHeaderTimeout {
		t.Fatalf("ReadHeaderTimeout = %v, want %v", server.ReadHeaderTimeout, cfg.HTTPReadHeaderTimeout)
	}

	ln, err := net.Listen("tcp", testLocalhostAddr)
	if err != nil {
		t.Fatalf("listen: %v", err)
	}

	serveErr := make(chan error, 1)

	go func() {
		serveErr <- server.Serve(ln)
	}()

	t.Cleanup(func() {
		shutdownCtx, cancel := context.WithTimeout(context.Background(), 5*time.Second)
		defer cancel()

		if err := server.Shutdown(shutdownCtx); err != nil {
			t.Errorf("shutdown: %v", err)
		}

		if err := <-serveErr; err != nil && err != http.ErrServerClosed {
			t.Errorf("serve: %v", err)
		}
	})

	url := "http://" + ln.Addr().String() + "/debug/pprof/profile?seconds=1"

	reqCtx, cancel := context.WithTimeout(t.Context(), 10*time.Second)
	defer cancel()

	req, err := http.NewRequestWithContext(reqCtx, http.MethodGet, url, http.NoBody)
	if err != nil {
		t.Fatalf("new request: %v", err)
	}

	resp, err := http.DefaultClient.Do(req)
	if err != nil {
		t.Fatalf("do request: %v", err)
	}

	defer func() { _ = resp.Body.Close() }()

	if resp.StatusCode != http.StatusOK {
		t.Fatalf("/debug/pprof/profile status = %d, want %d", resp.StatusCode, http.StatusOK)
	}

	body, err := io.ReadAll(resp.Body)
	if err != nil {
		t.Fatalf("read body: %v", err)
	}

	if len(body) == 0 {
		t.Fatalf("/debug/pprof/profile body is empty")
	}
}
