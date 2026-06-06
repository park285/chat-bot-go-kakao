package app

import (
	"crypto/tls"
	"crypto/x509"
	"net/http"
	"net/http/httptest"
	"os"
	"strings"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/config"
)

func TestNewBotHTTP3ServerLoadsTLS13Config(t *testing.T) {
	t.Parallel()

	certFile, keyFile := writeH3ServerCertificate(t)
	cfg := &config.Config{
		H3Config: config.H3Config{
			H3Addr:     testLocalhostAddr,
			H3CertFile: certFile,
			H3KeyFile:  keyFile,
		},
	}

	server, err := newBotHTTP3Server(cfg, http.NewServeMux(), nil)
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

	if server.TLSConfig.GetCertificate == nil {
		t.Fatal("TLSConfig.GetCertificate = nil")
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

func TestNewBotHTTP3ServerReloadsCertificateFiles(t *testing.T) {
	t.Parallel()

	certFile, keyFile := writeH3ServerCertificate(t)
	cfg := &config.Config{
		H3Config: config.H3Config{
			H3Addr:     testLocalhostAddr,
			H3CertFile: certFile,
			H3KeyFile:  keyFile,
		},
	}

	server, err := newBotHTTP3Server(cfg, http.NewServeMux(), nil)
	if err != nil {
		t.Fatalf("newBotHTTP3Server() error = %v", err)
	}

	if server.TLSConfig.GetCertificate == nil {
		t.Fatal("TLSConfig.GetCertificate = nil")
	}

	first, err := server.TLSConfig.GetCertificate(&tls.ClientHelloInfo{})
	if err != nil {
		t.Fatalf("first GetCertificate() error = %v", err)
	}

	firstSerial := certificateSerial(t, first)

	overwriteH3ServerCertificate(t, certFile, keyFile)

	second, err := server.TLSConfig.GetCertificate(&tls.ClientHelloInfo{})
	if err != nil {
		t.Fatalf("second GetCertificate() error = %v", err)
	}

	secondSerial := certificateSerial(t, second)

	if secondSerial == firstSerial {
		t.Fatalf("certificate serial did not reload: %s", secondSerial)
	}
}

func TestNewBotHTTP3ServerKeepsPreviousCertificateWhenReloadFails(t *testing.T) {
	t.Parallel()

	certFile, keyFile := writeH3ServerCertificate(t)
	cfg := &config.Config{
		H3Config: config.H3Config{
			H3Addr:     testLocalhostAddr,
			H3CertFile: certFile,
			H3KeyFile:  keyFile,
		},
	}

	server, err := newBotHTTP3Server(cfg, http.NewServeMux(), nil)
	if err != nil {
		t.Fatalf("newBotHTTP3Server() error = %v", err)
	}

	if server.TLSConfig.GetCertificate == nil {
		t.Fatal("TLSConfig.GetCertificate = nil")
	}

	first, err := server.TLSConfig.GetCertificate(&tls.ClientHelloInfo{})
	if err != nil {
		t.Fatalf("first GetCertificate() error = %v", err)
	}

	firstSerial := certificateSerial(t, first)

	writeErr := os.WriteFile(keyFile, []byte("not a private key"), 0o600)
	if writeErr != nil {
		t.Fatalf("write invalid key: %v", writeErr)
	}

	second, err := server.TLSConfig.GetCertificate(&tls.ClientHelloInfo{})
	if err != nil {
		t.Fatalf("second GetCertificate() error = %v", err)
	}

	secondSerial := certificateSerial(t, second)

	if secondSerial != firstSerial {
		t.Fatalf("certificate serial = %s, want previous %s", secondSerial, firstSerial)
	}
}

func TestNewBotHTTP3ServerIgnoresClientCAUnlessClientCertRequired(t *testing.T) {
	t.Parallel()

	certFile, keyFile := writeH3ServerCertificate(t)
	caFile := writeH3ClientCA(t)
	cfg := &config.Config{
		H3Config: config.H3Config{
			H3Addr:         testLocalhostAddr,
			H3CertFile:     certFile,
			H3KeyFile:      keyFile,
			H3ClientCAFile: caFile,
		},
	}

	server, err := newBotHTTP3Server(cfg, http.NewServeMux(), nil)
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
		H3Config: config.H3Config{
			H3Addr:              testLocalhostAddr,
			H3CertFile:          certFile,
			H3KeyFile:           keyFile,
			H3ClientCAFile:      caFile,
			H3RequireClientCert: true,
		},
	}

	server, err := newBotHTTP3Server(cfg, http.NewServeMux(), nil)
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

	app := &App{cfg: &config.Config{H3Config: config.H3Config{H3RequireWebhook: true}}}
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

	app := &App{cfg: &config.Config{H3Config: config.H3Config{H3RequireWebhook: true}}}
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

func overwriteH3ServerCertificate(t *testing.T, certFile, keyFile string) {
	t.Helper()

	certPEM, keyPEM := generateLocalhostTestCertificate(t, false)
	if err := os.WriteFile(certFile, certPEM, 0o600); err != nil {
		t.Fatalf("write replacement cert: %v", err)
	}

	if err := os.WriteFile(keyFile, keyPEM, 0o600); err != nil {
		t.Fatalf("write replacement key: %v", err)
	}
}

func certificateSerial(t *testing.T, cert *tls.Certificate) string {
	t.Helper()

	if cert == nil || len(cert.Certificate) == 0 {
		t.Fatal("certificate chain is empty")
	}

	parsed, err := x509.ParseCertificate(cert.Certificate[0])
	if err != nil {
		t.Fatalf("parse certificate: %v", err)
	}

	return parsed.SerialNumber.String()
}
