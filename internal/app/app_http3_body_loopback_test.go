package app

import (
	"crypto/tls"
	"errors"
	"io"
	"log/slog"
	"net"
	"net/http"
	"testing"
	"time"

	"github.com/park285/iris-client-go/v6/webhook"
	"github.com/park285/iris-client-go/v6/webhooksign"
	"github.com/quic-go/quic-go/http3"

	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/testutil"
)

func TestBotHTTP3LoopbackSlowBodyReturns408(t *testing.T) {
	certFile, keyFile, roots := testutil.WriteLocalhostTestCert(t)
	cfg := &config.Config{
		H3Addr: testLocalhostAddr, H3CertFile: certFile, H3KeyFile: keyFile,
		HTTPReadTimeout: 50 * time.Millisecond,
	}
	app, effects := newBodyTimeoutApp(t, cfg)
	address, exited := startBodyTimeoutServer(t, cfg, app.routes())
	transport := &http3.Transport{TLSClientConfig: &tls.Config{
		MinVersion: tls.VersionTLS13, RootCAs: roots,
	}}

	defer closeBodyTimeoutResource(t, transport)

	client := &http.Client{Transport: transport, Timeout: 5 * time.Second}

	reader, writer := io.Pipe()

	defer closeBodyTimeoutResource(t, reader)
	defer closeBodyTimeoutResource(t, writer)

	req, err := http.NewRequestWithContext(t.Context(), http.MethodPost, "https://"+address+webhook.PathWebhook, reader)
	if err != nil {
		t.Fatal(err)
	}

	req.Header.Set(webhook.HeaderIrisMessageID, "slow-body-loopback")

	if signErr := webhooksign.SignRequest(req, "untrusted-test-sender", nil); signErr != nil {
		t.Fatal(signErr)
	}

	req.Body = reader
	req.ContentLength = -1
	req.GetBody = nil

	response, err := client.Do(req)
	if err != nil {
		t.Fatalf("slow body response: %v", err)
	}

	defer closeBodyTimeoutResource(t, response.Body)

	if _, copyErr := io.Copy(io.Discard, response.Body); copyErr != nil {
		t.Fatal(copyErr)
	}

	if response.StatusCode != http.StatusRequestTimeout {
		t.Fatalf("status = %d, want 408", response.StatusCode)
	}

	select {
	case <-exited:
	case <-time.After(5 * time.Second):
		t.Fatal("HTTP/3 webhook handler did not exit")
	}

	if effects.nonces.Load() != 0 || effects.admits.Load() != 0 {
		t.Fatalf("pre-auth side effects: nonces=%d admits=%d", effects.nonces.Load(), effects.admits.Load())
	}
}

func startBodyTimeoutServer(t *testing.T, cfg *config.Config, routes http.Handler) (string, <-chan struct{}) {
	t.Helper()

	exited := make(chan struct{})

	server, err := newBotHTTP3Server(cfg, http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		defer close(exited)

		if r.ProtoMajor != 3 {
			t.Errorf("request protocol = %s, want HTTP/3", r.Proto)
		}

		routes.ServeHTTP(w, r)
	}), slog.New(slog.DiscardHandler))
	if err != nil {
		t.Fatal(err)
	}

	packet, err := (&net.ListenConfig{}).ListenPacket(t.Context(), "udp", testLocalhostAddr)
	if err != nil {
		t.Fatal(err)
	}

	serveDone := make(chan error, 1)

	go func() { serveDone <- server.Serve(packet) }()

	t.Cleanup(func() {
		closeBodyTimeoutResource(t, server)

		if serveErr := <-serveDone; serveErr != nil && !errors.Is(serveErr, http.ErrServerClosed) {
			t.Errorf("serve: %v", serveErr)
		}

		closeBodyTimeoutResource(t, packet)
	})

	addr, ok := packet.LocalAddr().(*net.UDPAddr)
	if !ok {
		t.Fatalf("LocalAddr() type = %T, want *net.UDPAddr", packet.LocalAddr())
	}

	return addr.String(), exited
}
