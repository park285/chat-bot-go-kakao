package runtimekit

import (
	"crypto/ecdsa"
	"crypto/elliptic"
	"crypto/rand"
	"crypto/tls"
	"crypto/x509"
	"encoding/pem"
	"math/big"
	"net"
	"os"
	"path/filepath"
	"strings"
	"testing"
	"time"

	"github.com/alicebob/miniredis/v2"

	"github.com/kapu/chat-bot-go-kakao/internal/config"
)

func TestValkeyClientAuthenticatesWithoutCredentialsInURL(t *testing.T) {
	t.Parallel()

	server, caFile := newTLSValkeyTestServer(t)
	password := rand.Text()
	server.RequireAuth(password)

	client, err := NewValkeyClient(config.ValkeyConfig{
		ValkeyURL: "rediss://" + server.Addr(), ValkeyDisableCache: true,
		ValkeyUsername: "default", ValkeyPassword: password, ValkeyTLSCAFile: caFile,
	})
	if err != nil {
		t.Fatal(err)
	}
	defer client.Close()

	if err := client.Do(t.Context(), client.B().Set().Key("authenticated-write").Value("retained").Build()).Error(); err != nil {
		t.Fatal(err)
	}

	if value, err := server.Get("authenticated-write"); err != nil || value != "retained" {
		t.Fatalf("authenticated write was not stored: value=%q error=%v", value, err)
	}
}

func TestValkeyClientRejectsAuthenticationWithoutTrustedTLS(t *testing.T) {
	t.Parallel()

	server, _ := newTLSValkeyTestServer(t)
	password := rand.Text()
	server.RequireAuth(password)

	for _, scheme := range []string{"redis", "rediss"} {
		client, err := NewValkeyClient(config.ValkeyConfig{
			ValkeyURL: scheme + "://" + server.Addr(), ValkeyDisableCache: true,
			ValkeyUsername: "default", ValkeyPassword: password,
		})
		if client != nil {
			client.Close()
			t.Fatal("unprotected or untrusted connection was accepted")
		}

		if err == nil || server.CommandCount() != 0 {
			t.Fatalf("authentication reached an untrusted transport: %v", err)
		}
	}
}

func TestValkeyClientRejectsInvalidEndpointWithoutLeakingCredentials(t *testing.T) {
	t.Parallel()

	secret := rand.Text()
	for _, endpoint := range []string{
		"redis://user:" + secret + "%zz@localhost:6379",
		"redis://user:" + secret + "@localhost:6379",
		"https://localhost:6379",
		"redis://localhost:6379/-1",
		"redis://localhost:6379?host=elsewhere",
	} {
		client, err := NewValkeyClient(config.ValkeyConfig{ValkeyURL: endpoint, ValkeyDisableCache: true})
		if client != nil {
			client.Close()
			t.Fatal("invalid connection configuration created a client")
		}

		if err == nil || strings.Contains(err.Error(), secret) {
			t.Fatalf("invalid endpoint must fail without disclosing credentials: %v", err)
		}
	}
}

func TestValkeyClientRejectsIncompleteSentinelWithoutDirectFallback(t *testing.T) {
	t.Parallel()

	server := miniredis.RunT(t)

	_, err := NewValkeyClient(config.ValkeyConfig{
		ValkeyURL: "redis://" + server.Addr(), ValkeyDisableCache: true,
		ValkeySentinelMasterSet: "chatbotgo",
	})
	if err == nil {
		t.Fatal("partial Sentinel settings silently selected the direct server")
	}

	if server.CommandCount() != 0 {
		t.Fatal("invalid Sentinel configuration contacted the direct server")
	}
}

func TestValkeyAddressAndServerName(t *testing.T) {
	t.Parallel()

	for _, tc := range []struct{ host, address, name string }{
		{"valkey", "valkey:6379", "valkey"},
		{"valkey:6380", "valkey:6380", "valkey"},
		{"127.0.0.1", "127.0.0.1:6379", "127.0.0.1"},
		{"[::1]", "[::1]:6379", "::1"},
		{"[::1]:6380", "[::1]:6380", "::1"},
	} {
		address, name, err := valkeyAddressAndServerName(tc.host)
		if err != nil || address != tc.address || name != tc.name {
			t.Fatalf("endpoint %q: address=%q name=%q error=%v", tc.host, address, name, err)
		}
	}
}

func TestValkeyClientRejectsTLS12OnlyServer(t *testing.T) {
	t.Parallel()

	server, caFile := newTLSValkeyTestServerWithMaxVersion(t, tls.VersionTLS12)

	client, err := NewValkeyClient(config.ValkeyConfig{
		ValkeyURL: "rediss://" + server.Addr(), ValkeyDisableCache: true, ValkeyTLSCAFile: caFile,
	})
	if client != nil {
		client.Close()
		t.Fatal("TLS 1.2 Valkey connection was accepted")
	}

	if err == nil || server.CommandCount() != 0 {
		t.Fatalf("client reached a TLS 1.2 server: %v", err)
	}
}

func newTLSValkeyTestServer(t *testing.T) (*miniredis.Miniredis, string) {
	t.Helper()

	return newTLSValkeyTestServerWithMaxVersion(t, tls.VersionTLS13)
}

func newTLSValkeyTestServerWithMaxVersion(t *testing.T, maxVersion uint16) (*miniredis.Miniredis, string) {
	t.Helper()

	key, err := ecdsa.GenerateKey(elliptic.P256(), rand.Reader)
	if err != nil {
		t.Fatal(err)
	}

	certificate := &x509.Certificate{
		SerialNumber: big.NewInt(1), NotBefore: time.Unix(0, 0), NotAfter: time.Unix(4102444800, 0),
		IPAddresses:           []net.IP{net.ParseIP("127.0.0.1")},
		BasicConstraintsValid: true, IsCA: true,
		KeyUsage:    x509.KeyUsageCertSign | x509.KeyUsageDigitalSignature,
		ExtKeyUsage: []x509.ExtKeyUsage{x509.ExtKeyUsageServerAuth},
	}

	der, err := x509.CreateCertificate(rand.Reader, certificate, certificate, &key.PublicKey, key)
	if err != nil {
		t.Fatal(err)
	}

	server := miniredis.NewMiniRedis()
	if err := server.StartTLS(&tls.Config{
		MinVersion:   tls.VersionTLS12,
		MaxVersion:   maxVersion,
		Certificates: []tls.Certificate{{Certificate: [][]byte{der}, PrivateKey: key}},
	}); err != nil {
		t.Fatal(err)
	}

	t.Cleanup(server.Close)

	caFile := filepath.Join(t.TempDir(), "ca.pem")
	if err := os.WriteFile(caFile, pem.EncodeToMemory(&pem.Block{Type: "CERTIFICATE", Bytes: der}), 0o600); err != nil {
		t.Fatal(err)
	}

	return server, caFile
}
