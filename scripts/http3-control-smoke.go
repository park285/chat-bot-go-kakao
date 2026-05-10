//go:build ignore

package main

import (
	"context"
	"crypto/tls"
	"crypto/x509"
	"fmt"
	"io"
	"net"
	"net/http"
	"os"
	"strings"
	"time"

	"github.com/quic-go/quic-go"
	"github.com/quic-go/quic-go/http3"
)

func main() {
	baseURL := strings.TrimRight(os.Getenv("IRIS_BASE_URL"), "/")
	caFile := os.Getenv("IRIS_H3_CA_CERT_FILE")
	serverName := os.Getenv("IRIS_H3_SERVER_NAME")
	if baseURL == "" || caFile == "" {
		fatalf("IRIS_BASE_URL and IRIS_H3_CA_CERT_FILE are required")
	}

	caPEM, err := os.ReadFile(caFile)
	if err != nil {
		fatalf("read IRIS_H3_CA_CERT_FILE: %v", err)
	}
	roots := x509.NewCertPool()
	if !roots.AppendCertsFromPEM(caPEM) {
		fatalf("IRIS_H3_CA_CERT_FILE has no PEM certificates")
	}

	transport := &http3.Transport{TLSClientConfig: &tls.Config{
		MinVersion: tls.VersionTLS13,
		RootCAs:    roots,
		ServerName: serverName,
	}, Dial: dialHTTP3UDP4}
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

func dialHTTP3UDP4(ctx context.Context, addr string, tlsCfg *tls.Config, cfg *quic.Config) (*quic.Conn, error) {
	udpAddr, err := net.ResolveUDPAddr("udp4", addr)
	if err != nil {
		return nil, err
	}

	packetConn, err := net.ListenUDP("udp4", nil)
	if err != nil {
		return nil, err
	}

	conn, err := quic.Dial(ctx, packetConnNoOOB{PacketConn: packetConn}, udpAddr, tlsCfg, cfg)
	if err != nil {
		_ = packetConn.Close()
		return nil, err
	}

	return conn, nil
}

type packetConnNoOOB struct {
	net.PacketConn
}

func (c packetConnNoOOB) SetReadBuffer(bytes int) error {
	if conn, ok := c.PacketConn.(interface{ SetReadBuffer(int) error }); ok {
		return conn.SetReadBuffer(bytes)
	}
	return nil
}

func (c packetConnNoOOB) SetWriteBuffer(bytes int) error {
	if conn, ok := c.PacketConn.(interface{ SetWriteBuffer(int) error }); ok {
		return conn.SetWriteBuffer(bytes)
	}
	return nil
}

func fatalf(format string, args ...any) {
	fmt.Fprintf(os.Stderr, format+"\n", args...)
	os.Exit(1)
}
