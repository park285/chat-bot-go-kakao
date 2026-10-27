//go:build ignore

package main

import (
	"bytes"
	"crypto/tls"
	"crypto/x509"
	jsonv2 "encoding/json/v2"
	"flag"
	"fmt"
	"io"
	"net/http"
	"os"
	"strings"
	"time"

	"github.com/park285/iris-client-go/v4/webhooksign"
	"github.com/quic-go/quic-go"
	"github.com/quic-go/quic-go/http3"
)

func main() {
	var targetURL string
	var caFile string
	var serverName string
	var tokenEnv string
	var messageID string
	var timeout time.Duration

	flag.StringVar(&targetURL, "url", "https://127.0.0.1:31001/webhook/iris", "HTTP/3 webhook URL")
	flag.StringVar(&caFile, "ca", "", "PEM CA file")
	flag.StringVar(&serverName, "server-name", "", "TLS server name override")
	flag.StringVar(&tokenEnv, "token-env", "IRIS_WEBHOOK_TOKEN", "environment variable containing X-Iris-Token")
	flag.StringVar(&messageID, "message-id", "", "optional X-Iris-Message-Id value; must match stdin JSON messageId")
	flag.DurationVar(&timeout, "timeout", 20*time.Second, "request timeout")
	flag.Parse()

	if caFile == "" {
		fatalf("-ca is required")
	}
	token := strings.TrimSpace(os.Getenv(tokenEnv))
	if token == "" {
		fatalf("%s is required", tokenEnv)
	}

	body, err := io.ReadAll(io.LimitReader(os.Stdin, 1<<20))
	if err != nil {
		fatalf("read stdin: %v", err)
	}
	if len(bytes.TrimSpace(body)) == 0 {
		fatalf("stdin JSON body is required")
	}

	var payload struct {
		MessageID string `json:"messageId"`
	}

	if err := jsonv2.Unmarshal(body, &payload); err != nil {
		fatalf("stdin must be valid JSON with a string messageId")
	}

	bodyMessageID := strings.TrimSpace(payload.MessageID)
	if bodyMessageID == "" {
		fatalf("stdin JSON messageId is required")
	}

	if messageID != "" && strings.TrimSpace(messageID) != bodyMessageID {
		fatalf("-message-id must match stdin JSON messageId")
	}

	messageID = bodyMessageID

	roots := x509.NewCertPool()
	caPEM, err := os.ReadFile(caFile)
	if err != nil {
		fatalf("read ca: %v", err)
	}
	if !roots.AppendCertsFromPEM(caPEM) {
		fatalf("ca file has no PEM certificates")
	}

	transport := &http3.Transport{
		TLSClientConfig: &tls.Config{
			MinVersion: tls.VersionTLS13,
			RootCAs:    roots,
			ServerName: serverName,
		},
		QUICConfig: &quic.Config{
			InitialPacketSize: 1200,
		},
	}
	defer func() { _ = transport.Close() }()

	client := &http.Client{Transport: transport, Timeout: timeout}
	req, err := http.NewRequest(http.MethodPost, targetURL, bytes.NewReader(body))
	if err != nil {
		fatalf("create request: %v", err)
	}
	req.Header.Set("Content-Type", "application/json")
	req.Header.Set("X-Iris-Token", token)
	req.Header.Set("X-Iris-Message-Id", messageID)
	if err := webhooksign.SignRequest(req, token, body); err != nil {
		fatalf("sign request: %v", err)
	}

	resp, err := client.Do(req)
	if err != nil {
		fatalf("POST webhook over HTTP/3: %v", err)
	}
	defer func() { _ = resp.Body.Close() }()

	respBody, err := io.ReadAll(io.LimitReader(resp.Body, 4096))
	if err != nil {
		fatalf("read response: %v", err)
	}
	if resp.StatusCode < 200 || resp.StatusCode >= 300 {
		fatalf("POST webhook status=%d body=%s", resp.StatusCode, strings.TrimSpace(string(respBody)))
	}
	fmt.Printf("HTTP/3 webhook ok: status=%d message_id=%s body=%s\n", resp.StatusCode, messageID, strings.TrimSpace(string(respBody)))
}

func fatalf(format string, args ...any) {
	fmt.Fprintf(os.Stderr, format+"\n", args...)
	os.Exit(1)
}
