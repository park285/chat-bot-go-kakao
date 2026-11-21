//go:build ignore

package main

import (
	"bytes"
	"context"
	"crypto/tls"
	"crypto/x509"
	jsonv2 "encoding/json/v2"
	"errors"
	"flag"
	"fmt"
	"io"
	"net/http"
	"os"
	"strings"
	"time"

	"github.com/park285/iris-client-go/v5/webhooksign"
	"github.com/quic-go/quic-go"
	"github.com/quic-go/quic-go/http3"
)

func main() {
	if err := run(); err != nil {
		fmt.Fprintln(os.Stderr, err)
		os.Exit(1)
	}
}

func run() error {
	var (
		targetURL  string
		caFile     string
		serverName string
		tokenEnv   string
		messageID  string
		timeout    time.Duration
	)

	flag.StringVar(&targetURL, "url", "https://127.0.0.1:31001/webhook/iris", "HTTP/3 webhook URL")
	flag.StringVar(&caFile, "ca", "", "PEM CA file")
	flag.StringVar(&serverName, "server-name", "", "TLS server name override")
	flag.StringVar(&tokenEnv, "token-env", "IRIS_WEBHOOK_TOKEN", "environment variable containing the webhook signing secret")
	flag.StringVar(&messageID, "message-id", "", "optional X-Iris-Message-Id value; must match stdin JSON messageId")
	flag.DurationVar(&timeout, "timeout", 20*time.Second, "request timeout")
	flag.Parse()

	if caFile == "" {
		return errors.New("-ca is required")
	}

	token := strings.TrimSpace(os.Getenv(tokenEnv))
	if token == "" {
		return fmt.Errorf("%s is required", tokenEnv)
	}

	body, err := io.ReadAll(io.LimitReader(os.Stdin, 1<<20))
	if err != nil {
		return fmt.Errorf("read stdin: %w", err)
	}

	messageID, err = webhookMessageID(body, messageID)
	if err != nil {
		return err
	}

	roots := x509.NewCertPool()

	caPEM, err := os.ReadFile(caFile) // #nosec G304 -- CA 파일 경로는 호출자가 -ca 인자로 직접 지정한다.
	if err != nil {
		return fmt.Errorf("read ca: %w", err)
	}

	if !roots.AppendCertsFromPEM(caPEM) {
		return errors.New("ca file has no PEM certificates")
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

	defer func() {
		if closeErr := transport.Close(); closeErr != nil {
			fmt.Fprintf(os.Stderr, "close HTTP/3 transport: %v\n", closeErr)
		}
	}()

	client := &http.Client{Transport: transport, Timeout: timeout}

	return sendWebhook(context.Background(), client, targetURL, messageID, token, body)
}

func sendWebhook(ctx context.Context, client *http.Client, targetURL, messageID, token string, body []byte) error {
	req, err := http.NewRequestWithContext(ctx, http.MethodPost, targetURL, bytes.NewReader(body))
	if err != nil {
		return fmt.Errorf("create request: %w", err)
	}

	req.Header.Set("Content-Type", "application/json")
	req.Header.Set("X-Iris-Message-Id", messageID)

	if err = webhooksign.SignRequest(req, token, body); err != nil {
		return fmt.Errorf("sign request: %w", err)
	}

	resp, err := client.Do(req)
	if err != nil {
		return fmt.Errorf("POST webhook over HTTP/3: %w", err)
	}
	defer resp.Body.Close()

	respBody, err := io.ReadAll(io.LimitReader(resp.Body, 4096))
	if err != nil {
		return fmt.Errorf("read response: %w", err)
	}

	if resp.StatusCode < 200 || resp.StatusCode >= 300 {
		return fmt.Errorf("POST webhook status=%d body=%s", resp.StatusCode, strings.TrimSpace(string(respBody)))
	}

	fmt.Printf("HTTP/3 webhook ok: status=%d message_id=%s body=%s\n", resp.StatusCode, messageID, strings.TrimSpace(string(respBody)))

	return nil
}

func webhookMessageID(body []byte, requested string) (string, error) {
	if len(bytes.TrimSpace(body)) == 0 {
		return "", errors.New("stdin JSON body is required")
	}

	var payload struct {
		MessageID string `json:"messageId"`
	}

	if err := jsonv2.Unmarshal(body, &payload); err != nil {
		return "", errors.New("stdin must be valid JSON with a string messageId")
	}

	id := strings.TrimSpace(payload.MessageID)
	if id == "" {
		return "", errors.New("stdin JSON messageId is required")
	}

	if requested != "" && strings.TrimSpace(requested) != id {
		return "", errors.New("-message-id must match stdin JSON messageId")
	}

	return id, nil
}
