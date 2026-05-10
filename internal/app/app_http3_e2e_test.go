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

func TestHTTP3WebhookReceivesSignedJSON(t *testing.T) {
	t.Parallel()

	certFile, keyFile, caPool := writeLocalhostTestCert(t)
	cfg := &config.Config{
		HTTPTransports: []string{"h3"},
		H3Addr:         "127.0.0.1:0",
		H3CertFile:     certFile,
		H3KeyFile:      keyFile,
	}

	received := make(chan *http.Request, 1)
	bodyBytes := make(chan []byte, 1)
	handler := http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		b, _ := io.ReadAll(r.Body)
		received <- r
		bodyBytes <- b
		w.WriteHeader(http.StatusNoContent)
	})

	udp, err := net.ListenPacket("udp", "127.0.0.1:0")
	if err != nil {
		t.Fatal(err)
	}
	defer func() { _ = udp.Close() }()

	srv, err := newBotHTTP3Server(cfg, handler)
	if err != nil {
		t.Fatal(err)
	}
	go func() { _ = srv.Serve(udp) }()
	defer func() { _ = srv.Close() }()

	tr := &http3.Transport{TLSClientConfig: &tls.Config{
		MinVersion: tls.VersionTLS13,
		RootCAs:    caPool,
		ServerName: "localhost",
	}}
	defer func() { _ = tr.Close() }()

	client := &http.Client{Transport: tr}
	url := "https://localhost:" + strconv.Itoa(udp.LocalAddr().(*net.UDPAddr).Port) + "/webhook/iris"
	req, err := http.NewRequest(http.MethodPost, url, bytes.NewReader([]byte(`{"ok":true}`)))
	if err != nil {
		t.Fatal(err)
	}
	req.Header.Set("Content-Type", "application/json")
	req.Header.Set("X-Iris-Signature", "test")

	resp, err := client.Do(req)
	if err != nil {
		t.Fatal(err)
	}
	defer func() { _ = resp.Body.Close() }()

	if resp.StatusCode != http.StatusNoContent {
		t.Fatalf("status = %d, want 204", resp.StatusCode)
	}

	gotReq := <-received
	if gotReq.ProtoMajor != 3 {
		t.Fatalf("ProtoMajor = %d, want 3", gotReq.ProtoMajor)
	}

	if got := string(<-bodyBytes); got != `{"ok":true}` {
		t.Fatalf("body = %q", got)
	}

	if got := gotReq.Header.Get("X-Iris-Signature"); got != "test" {
		t.Fatalf("X-Iris-Signature = %q, want %q", got, "test")
	}
}
