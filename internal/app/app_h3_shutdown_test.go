package app

import (
	"context"
	"crypto/tls"
	"errors"
	"log/slog"
	"net"
	"net/http"
	"strconv"
	"testing"
	"time"

	"github.com/quic-go/quic-go/http3"

	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/testutil"
)

func TestShutdownHTTP3ServerForcesCloseAfterGraceDeadline(t *testing.T) {
	t.Parallel()

	certFile, keyFile, caPool := writeLocalhostTestCert(t)
	requestStarted := make(chan struct{})
	handler := http.HandlerFunc(func(_ http.ResponseWriter, r *http.Request) {
		close(requestStarted)
		<-r.Context().Done()
	})
	cfg := &config.Config{
		H3Addr:     testLocalhostAddr,
		H3CertFile: certFile,
		H3KeyFile:  keyFile,
	}

	udp, err := (&net.ListenConfig{}).ListenPacket(t.Context(), "udp", testLocalhostAddr)
	if err != nil {
		t.Fatal(err)
	}

	testutil.CloseOnCleanup(t, "udp.Close", udp.Close)

	server, err := newBotHTTP3Server(cfg, handler, nil)
	if err != nil {
		t.Fatal(err)
	}

	serveErr := make(chan error, 1)

	t.Cleanup(func() {
		if err := server.Close(); err != nil {
			t.Errorf("Close() error = %v", err)
		}

		if err := <-serveErr; err != nil && !errors.Is(err, http.ErrServerClosed) {
			t.Errorf("Serve() error = %v", err)
		}
	})

	go func() { serveErr <- server.Serve(udp) }()

	transport := &http3.Transport{TLSClientConfig: &tls.Config{
		MinVersion: tls.VersionTLS13,
		RootCAs:    caPool,
		ServerName: "localhost",
	}}

	testutil.CloseOnCleanup(t, "transport.Close", transport.Close)

	requestDone := startBlockingHTTP3Request(t, udp, transport)

	select {
	case <-requestStarted:
	case <-time.After(2 * time.Second):
		t.Fatal("HTTP/3 request did not reach the handler")
	}

	app := &App{h3Server: server, logger: slog.New(slog.DiscardHandler)}
	shutdownCtx, cancel := context.WithTimeout(t.Context(), 20*time.Millisecond)

	defer cancel()

	if err := app.shutdownHTTP3Server(shutdownCtx); err != nil {
		t.Fatalf("shutdownHTTP3Server() error = %v, want forced close success", err)
	}

	waitForAbortedHTTP3Request(t, requestDone)
}

// waitForAbortedHTTP3Request는 강제 종료가 막힌 요청을 오류로 끝냈는지 확인합니다.
// 막힌 handler는 응답을 쓰지 않으므로 성공 응답은 강제 종료가 요청을 끊지 못했다는 뜻입니다.
func waitForAbortedHTTP3Request(t *testing.T, requestDone <-chan error) {
	t.Helper()

	select {
	case requestErr := <-requestDone:
		if requestErr == nil {
			t.Fatal("HTTP/3 request succeeded, want forced close to abort it")
		}
	case <-time.After(2 * time.Second):
		t.Fatal("HTTP/3 request remained blocked after forced close")
	}
}

func startBlockingHTTP3Request(t *testing.T, udp net.PacketConn, transport http.RoundTripper) <-chan error {
	t.Helper()

	addr, ok := udp.LocalAddr().(*net.UDPAddr)
	if !ok {
		t.Fatalf("LocalAddr() type = %T, want *net.UDPAddr", udp.LocalAddr())
	}

	url := "https://localhost:" + strconv.Itoa(addr.Port)

	request, err := http.NewRequestWithContext(t.Context(), http.MethodGet, url, http.NoBody)
	if err != nil {
		t.Fatal(err)
	}

	client := &http.Client{Transport: transport}
	requestDone := make(chan error, 1)

	go func() {
		resp, requestErr := client.Do(request)

		if resp != nil {
			_ = resp.Body.Close()
		}

		requestDone <- requestErr
	}()

	return requestDone
}
