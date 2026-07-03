//go:build ignore

package main

import (
	"crypto/tls"
	"crypto/x509"
	"fmt"
	"io"
	"net/http"
	"os"
	"strings"
	"time"

	"github.com/quic-go/quic-go"
	"github.com/quic-go/quic-go/http3"
)

func main() {
	baseURL := strings.TrimRight(os.Getenv("IRIS_BASE_URL"), "/")
	caFile := envWithLegacy("IRIS_H3_CA_FILE", "IRIS_H3_CA_CERT_FILE")
	serverName := os.Getenv("IRIS_H3_SERVER_NAME")
	if baseURL == "" || caFile == "" {
		fatalf("IRIS_BASE_URL and IRIS_H3_CA_FILE are required")
	}

	caPEM, err := os.ReadFile(caFile)
	if err != nil {
		fatalf("read IRIS_H3_CA_FILE: %v", err)
	}
	roots := x509.NewCertPool()
	if !roots.AppendCertsFromPEM(caPEM) {
		fatalf("IRIS_H3_CA_FILE has no PEM certificates")
	}

	transport := &http3.Transport{TLSClientConfig: &tls.Config{
		MinVersion: tls.VersionTLS13,
		RootCAs:    roots,
		ServerName: serverName,
	}, QUICConfig: &quic.Config{
		InitialPacketSize: 1200,
	}}
	defer func() { _ = transport.Close() }()

	client := &http.Client{
		Transport: transport,
		Timeout:   10 * time.Second,
	}
	resp, err := client.Get(baseURL + "/ready")
	if err != nil {
		fatalf("GET /ready over HTTP/3: %v", err)
	}
	defer func() { _ = resp.Body.Close() }()

	body, err := io.ReadAll(io.LimitReader(resp.Body, 4096))
	if err != nil {
		fatalf("read response body: %v", err)
	}
	if resp.StatusCode != http.StatusOK {
		fatalf("GET /ready status=%d body=%s", resp.StatusCode, strings.TrimSpace(string(body)))
	}
	fmt.Printf("HTTP/3 /ready ok: status=%d body=%s\n", resp.StatusCode, strings.TrimSpace(string(body)))
}

func envWithLegacy(newKey, oldKey string) string {
	if value := strings.TrimSpace(os.Getenv(newKey)); value != "" {
		return value
	}

	if value := strings.TrimSpace(os.Getenv(oldKey)); value != "" {
		fmt.Fprintf(os.Stderr, "%s is deprecated; set %s instead\n", oldKey, newKey)

		return value
	}

	return ""
}

func fatalf(format string, args ...any) {
	fmt.Fprintf(os.Stderr, format+"\n", args...)
	os.Exit(1)
}
