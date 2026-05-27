package app

import (
	"crypto/tls"
	"net/http"
	"net/http/httptest"
	"strings"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/config"
)

func TestNewBotHTTP3ServerLoadsTLS13Config(t *testing.T) {
	t.Parallel()

	certFile, keyFile := writeH3ServerCertificate(t)
	cfg := &config.Config{
		H3Addr:     testLocalhostAddr,
		H3CertFile: certFile,
		H3KeyFile:  keyFile,
	}

	server, err := newBotHTTP3Server(cfg, http.NewServeMux())
	if err != nil {
		t.Fatalf("newBotHTTP3Server() error = %v", err)
	}

	if server.Addr != testLocalhostAddr {
		t.Fatalf("Addr = %q, want %q", server.Addr, testLocalhostAddr)
	}

	if server.TLSConfig == nil {
		t.Fatal("TLSConfig = nil")
	}

	if server.TLSConfig.MinVersion != tls.VersionTLS13 {
		t.Fatalf("TLSConfig.MinVersion = %x, want %x", server.TLSConfig.MinVersion, tls.VersionTLS13)
	}

	if len(server.TLSConfig.Certificates) != 1 {
		t.Fatalf("TLSConfig.Certificates len = %d, want 1", len(server.TLSConfig.Certificates))
	}

	if server.QUICConfig == nil {
		t.Fatal("QUICConfig = nil")
	}

	if server.QUICConfig.InitialPacketSize != 1200 {
		t.Fatalf("InitialPacketSize = %d, want 1200", server.QUICConfig.InitialPacketSize)
	}

	if server.QUICConfig.DisablePathMTUDiscovery {
		t.Fatal("DisablePathMTUDiscovery = true, want default PMTUD enabled")
	}
}

func TestNewBotHTTP3ServerIgnoresClientCAUnlessClientCertRequired(t *testing.T) {
	t.Parallel()

	certFile, keyFile := writeH3ServerCertificate(t)
	caFile := writeH3ClientCA(t)
	cfg := &config.Config{
		H3Addr:         testLocalhostAddr,
		H3CertFile:     certFile,
		H3KeyFile:      keyFile,
		H3ClientCAFile: caFile,
	}

	server, err := newBotHTTP3Server(cfg, http.NewServeMux())
	if err != nil {
		t.Fatalf("newBotHTTP3Server() error = %v", err)
	}

	if server.TLSConfig.ClientAuth != tls.NoClientCert {
		t.Fatalf("ClientAuth = %v, want %v", server.TLSConfig.ClientAuth, tls.NoClientCert)
	}

	if server.TLSConfig.ClientCAs != nil {
		t.Fatal("ClientCAs != nil")
	}
}

func TestNewBotHTTP3ServerLoadsClientCAWhenClientCertRequired(t *testing.T) {
	t.Parallel()

	certFile, keyFile := writeH3ServerCertificate(t)
	caFile := writeH3ClientCA(t)
	cfg := &config.Config{
		H3Addr:              testLocalhostAddr,
		H3CertFile:          certFile,
		H3KeyFile:           keyFile,
		H3ClientCAFile:      caFile,
		H3RequireClientCert: true,
	}

	server, err := newBotHTTP3Server(cfg, http.NewServeMux())
	if err != nil {
		t.Fatalf("newBotHTTP3Server() error = %v", err)
	}

	if server.TLSConfig.ClientAuth != tls.RequireAndVerifyClientCert {
		t.Fatalf("ClientAuth = %v, want %v", server.TLSConfig.ClientAuth, tls.RequireAndVerifyClientCert)
	}

	if server.TLSConfig.ClientCAs == nil {
		t.Fatal("ClientCAs = nil")
	}
}

func TestRequireH3WebhookRejectsHTTP2WhenEnabled(t *testing.T) {
	t.Parallel()

	app := &App{cfg: &config.Config{H3RequireWebhook: true}}
	handler := app.requireH3Webhook(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		w.WriteHeader(http.StatusNoContent)
	}))

	req := httptest.NewRequestWithContext(t.Context(), http.MethodPost, "/webhook", http.NoBody)

	req.ProtoMajor = 2

	rec := httptest.NewRecorder()

	handler.ServeHTTP(rec, req)

	if rec.Code != http.StatusUpgradeRequired {
		t.Fatalf("status = %d, want %d", rec.Code, http.StatusUpgradeRequired)
	}

	if !strings.Contains(rec.Body.String(), "HTTP/3 webhook is required") {
		t.Fatalf("body = %q", rec.Body.String())
	}
}

func TestRequireH3WebhookAllowsHTTP3WhenEnabled(t *testing.T) {
	t.Parallel()

	app := &App{cfg: &config.Config{H3RequireWebhook: true}}
	handler := app.requireH3Webhook(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		w.WriteHeader(http.StatusNoContent)
	}))

	req := httptest.NewRequestWithContext(t.Context(), http.MethodPost, "/webhook", http.NoBody)

	req.ProtoMajor = 3

	rec := httptest.NewRecorder()

	handler.ServeHTTP(rec, req)

	if rec.Code != http.StatusNoContent {
		t.Fatalf("status = %d, want %d", rec.Code, http.StatusNoContent)
	}
}
