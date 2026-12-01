package app

import (
	"crypto/tls"
	"net/http"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/testutil"
)

func TestNewBotHTTP3ServerLoadsTLS13Config(t *testing.T) {
	t.Parallel()

	certFile, keyFile, _ := testutil.WriteLocalhostTestCert(t)
	cfg := &config.Config{
		H3Addr:     testLocalhostAddr,
		H3CertFile: certFile,
		H3KeyFile:  keyFile,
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
