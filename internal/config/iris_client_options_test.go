package config

import (
	"errors"
	"net/http"
	"net/http/httptest"
	"sync/atomic"
	"testing"

	iris "github.com/park285/iris-client-go/v3/iris"
)

func TestIrisClientOptionsSkipsH3DialGuardForHTTP1LoopbackDiagnostics(t *testing.T) {
	t.Parallel()

	cfg := &Config{
		IrisTransport: protocolHTTP1,
		IrisBaseURL:   "http://127.0.0.1:3000",
	}

	if _, err := IrisClientOptions(t.Context(), cfg, nil); err != nil {
		t.Fatalf("IrisClientOptions() error = %v", err)
	}
}

func TestIrisClientOptionsRetainsHTTPSBoundaryForH3DialGuard(t *testing.T) {
	t.Parallel()

	cfg := &Config{
		IrisTransport: "h3",
		IrisBaseURL:   "http://127.0.0.1:3001",
	}

	if _, err := IrisClientOptions(t.Context(), cfg, nil); err == nil {
		t.Fatal("IrisClientOptions() error = nil, want H3 HTTPS rejection")
	}
}

// ChatBotGo의 bot token으로 /config*를 서명할 수 없어야 한다. Inbound secret이 없어 전송 전에 거절한다.
func TestIrisClientOptionsDoNotGrantBotTokenToInboundRole(t *testing.T) {
	t.Parallel()

	var requests atomic.Int32

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		requests.Add(1)
		w.WriteHeader(http.StatusUnauthorized)
	}))
	t.Cleanup(server.Close)

	cfg := &Config{
		IrisTransport: protocolHTTP1,
		IrisBaseURL:   server.URL,
	}

	options, err := IrisClientOptions(t.Context(), cfg, nil)
	if err != nil {
		t.Fatalf("IrisClientOptions() error = %v", err)
	}

	client, err := iris.NewClient(append([]iris.ClientOption{
		iris.WithBaseURL(server.URL),
		iris.WithBotToken("bot-token"),
	}, options...)...)
	if err != nil {
		t.Fatalf("iris.NewClient() error = %v", err)
	}

	t.Cleanup(func() {
		if err := client.Close(); err != nil {
			t.Errorf("client.Close() error = %v", err)
		}
	})

	if _, err := client.GetConfig(t.Context()); !errors.Is(err, iris.ErrInboundSecretRequired) {
		t.Fatalf("GetConfig() error = %v, want %v", err, iris.ErrInboundSecretRequired)
	}

	if got := requests.Load(); got != 0 {
		t.Fatalf("inbound requests sent = %d, want 0", got)
	}
}
