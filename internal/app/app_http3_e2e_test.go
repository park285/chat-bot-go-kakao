package app

import (
	"bytes"
	"crypto/tls"
	"io"
	"net"
	"net/http"
	"strconv"
	"testing"

	"github.com/quic-go/quic-go/http3"

	"github.com/kapu/chat-bot-go-kakao/internal/config"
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
		HTTPServerConfig: config.HTTPServerConfig{HTTPTransports: []string{"h3"}}, H3Config: config.H3Config{
			H3Addr:     testLocalhostAddr,
			H3CertFile: certFile,
			H3KeyFile:  keyFile,
		},
	}

	received := make(chan *http.Request, 1)
	bodyBytes := make(chan []byte, 1)
	handler := http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		b, _ := io.ReadAll(r.Body)
		received <- r

		bodyBytes <- b

		w.WriteHeader(http.StatusNoContent)
	})

	udp, err := (&net.ListenConfig{}).ListenPacket(t.Context(), "udp", testLocalhostAddr)
	if err != nil {
		t.Fatal(err)
	}

	t.Cleanup(func() { _ = udp.Close() })

	srv, err := newBotHTTP3Server(cfg, handler, nil)
	if err != nil {
		t.Fatal(err)
	}

	go func() { _ = srv.Serve(udp) }()

	t.Cleanup(func() { _ = srv.Close() })

	tr := &http3.Transport{TLSClientConfig: &tls.Config{
		MinVersion: tls.VersionTLS13,
		RootCAs:    caPool,
		ServerName: "localhost",
	}}

	t.Cleanup(func() { _ = tr.Close() })

	return h3TestEnv{
		received:  received,
		bodyBytes: bodyBytes,
		client:    &http.Client{Transport: tr},
		baseURL:   "https://localhost:" + strconv.Itoa(udp.LocalAddr().(*net.UDPAddr).Port),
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
