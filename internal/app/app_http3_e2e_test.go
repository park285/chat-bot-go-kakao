package app

import (
	"bytes"
	"crypto/tls"
	"errors"
	"io"
	"net"
	"net/http"
	"strconv"
	"testing"

	"github.com/quic-go/quic-go/http3"

	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/testutil"
)

const testLocalhostAddr = "127.0.0.1:0"

type h3TestEnv struct {
	received  chan *http.Request
	bodyBytes chan []byte
	client    *http.Client
	baseURL   string
}

func newH3TestEnv(t *testing.T) h3TestEnv {
	t.Helper()

	certFile, keyFile, caPool := writeLocalhostTestCert(t)
	cfg := &config.Config{
		HTTPTransports: []string{"h3"},
		H3Addr:         testLocalhostAddr,
		H3CertFile:     certFile,
		H3KeyFile:      keyFile,
	}

	received := make(chan *http.Request, 1)
	bodyBytes := make(chan []byte, 1)
	handler := http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		b, err := io.ReadAll(r.Body)
		if err != nil {
			t.Errorf("ReadAll() error = %v", err)
		}

		received <- r

		bodyBytes <- b

		w.WriteHeader(http.StatusNoContent)
	})

	udp, err := (&net.ListenConfig{}).ListenPacket(t.Context(), "udp", testLocalhostAddr)
	if err != nil {
		t.Fatal(err)
	}

	testutil.CloseOnCleanup(t, "udp.Close", udp.Close)

	srv, err := newBotHTTP3Server(cfg, handler, nil)
	if err != nil {
		t.Fatal(err)
	}

	serveErr := make(chan error, 1)

	go func() { serveErr <- srv.Serve(udp) }()

	t.Cleanup(func() {
		if err := srv.Close(); err != nil {
			t.Errorf("Close() error = %v", err)
		}

		if err := <-serveErr; err != nil && !errors.Is(err, http.ErrServerClosed) {
			t.Errorf("Serve() error = %v", err)
		}
	})

	tr := &http3.Transport{TLSClientConfig: &tls.Config{
		MinVersion: tls.VersionTLS13,
		RootCAs:    caPool,
		ServerName: "localhost",
	}}

	testutil.CloseOnCleanup(t, "tr.Close", tr.Close)

	addr, ok := udp.LocalAddr().(*net.UDPAddr)
	if !ok {
		t.Fatalf("LocalAddr() type = %T, want *net.UDPAddr", udp.LocalAddr())
	}

	return h3TestEnv{
		received:  received,
		bodyBytes: bodyBytes,
		client:    &http.Client{Transport: tr},
		baseURL:   "https://localhost:" + strconv.Itoa(addr.Port),
	}
}

func TestHTTP3WebhookReceivesSignedJSON(t *testing.T) {
	t.Parallel()

	env := newH3TestEnv(t)

	req, err := http.NewRequestWithContext(t.Context(), http.MethodPost, env.baseURL+"/webhook/iris", bytes.NewReader([]byte(`{"ok":true}`)))
	if err != nil {
		t.Fatal(err)
	}

	req.Header.Set("Content-Type", "application/json")
	req.Header.Set("X-Iris-Signature", "test")

	resp, err := env.client.Do(req)
	if err != nil {
		t.Fatal(err)
	}

	if resp == nil {
		t.Fatal("Do() response = nil")
	}

	defer func() { _ = resp.Body.Close() }()

	if resp.StatusCode != http.StatusNoContent {
		t.Fatalf("status = %d, want 204", resp.StatusCode)
	}

	gotReq := <-env.received
	if gotReq.ProtoMajor != 3 {
		t.Fatalf("ProtoMajor = %d, want 3", gotReq.ProtoMajor)
	}

	if got := string(<-env.bodyBytes); got != `{"ok":true}` {
		t.Fatalf("body = %q", got)
	}

	if got := gotReq.Header.Get("X-Iris-Signature"); got != "test" {
		t.Fatalf("X-Iris-Signature = %q, want %q", got, "test")
	}
}
