package app

import (
	"context"
	"crypto/tls"
	"log/slog"
	"net"
	"net/http"
	"strconv"
	"testing"
	"time"

	"github.com/quic-go/quic-go/http3"

	"github.com/kapu/chat-bot-go-kakao/internal/config"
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
		H3Config: config.H3Config{
			H3Addr:     testLocalhostAddr,
			H3CertFile: certFile,
			H3KeyFile:  keyFile,
		},
	}

	udp, err := (&net.ListenConfig{}).ListenPacket(t.Context(), "udp", testLocalhostAddr)
	if err != nil {
		t.Fatal(err)
	}

	t.Cleanup(func() { _ = udp.Close() })

	server, err := newBotHTTP3Server(cfg, handler, nil)
	if err != nil {
		t.Fatal(err)
	}

	t.Cleanup(func() { _ = server.Close() })

	go func() { _ = server.Serve(udp) }()

	transport := &http3.Transport{TLSClientConfig: &tls.Config{
		MinVersion: tls.VersionTLS13,
		RootCAs:    caPool,
		ServerName: "localhost",
	}}

	t.Cleanup(func() { _ = transport.Close() })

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

	select {
	case <-requestDone:
	case <-time.After(2 * time.Second):
		t.Fatal("HTTP/3 request remained blocked after forced close")
	}
}

func startBlockingHTTP3Request(t *testing.T, udp net.PacketConn, transport http.RoundTripper) <-chan error {
	t.Helper()

	url := "https://localhost:" + strconv.Itoa(udp.LocalAddr().(*net.UDPAddr).Port)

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
