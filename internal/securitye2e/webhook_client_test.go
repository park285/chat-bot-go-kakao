package securitye2e

import (
	"context"
	"crypto/tls"
	"crypto/x509"
	jsonv2 "encoding/json/v2"
	"errors"
	"net"
	"net/http"
	"os"
	"strings"
	"testing"
	"time"

	"github.com/park285/iris-client-go/v2/webhook"
	"github.com/quic-go/quic-go/http3"

	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/testutil"
)

func TestCertificateFilesCreateVerifiableLoopbackIdentity(t *testing.T) {
	files, err := CreateCertificateFiles(t.TempDir(), "127.0.0.1:31881")
	if err != nil {
		t.Fatalf("CreateCertificateFiles() error = %v", err)
	}

	certPEM, err := os.ReadFile(files.CACertFile)
	if err != nil {
		t.Fatalf("ReadFile(CA) error = %v", err)
	}

	pool := x509.NewCertPool()
	if !pool.AppendCertsFromPEM(certPEM) {
		t.Fatal("AppendCertsFromPEM() = false")
	}

	cert, err := tls.LoadX509KeyPair(files.ServerCertFile, files.ServerKeyFile)
	if err != nil {
		t.Fatalf("LoadX509KeyPair() error = %v", err)
	}

	leaf, err := x509.ParseCertificate(cert.Certificate[0])
	if err != nil {
		t.Fatalf("ParseCertificate() error = %v", err)
	}

	if _, verifyErr := leaf.Verify(x509.VerifyOptions{Roots: pool, DNSName: files.ServerName}); verifyErr != nil {
		t.Fatalf("Verify() error = %v", verifyErr)
	}

	keyInfo, err := os.Stat(files.ServerKeyFile)
	if err != nil {
		t.Fatalf("Stat(key) error = %v", err)
	}

	if keyInfo.Mode().Perm() != 0o600 {
		t.Fatalf("key mode = %04o, want 0600", keyInfo.Mode().Perm())
	}
}

func TestCertificateFilesRejectNonLoopbackAddress(t *testing.T) {
	if _, err := CreateCertificateFiles(t.TempDir(), "100.64.0.1:31881"); err == nil {
		t.Fatal("CreateCertificateFiles() error = nil, want non-loopback rejection")
	}
}

func TestWebhookClientSendsSignedHTTP3Request(t *testing.T) {
	server, addr, files := startWebhookH3Server(t, func(writer http.ResponseWriter, request *http.Request) {
		if request.ProtoMajor != 3 {
			t.Errorf("ProtoMajor = %d, want 3", request.ProtoMajor)
		}

		if request.Header.Get(webhook.HeaderIrisSignatureVersion) != webhook.SignatureVersionV3 {
			t.Errorf("signature version = %q", request.Header.Get(webhook.HeaderIrisSignatureVersion))
		}

		for _, header := range []string{
			webhook.HeaderIrisMessageID,
			webhook.HeaderIrisTimestamp,
			webhook.HeaderIrisNonce,
			webhook.HeaderIrisBodySHA256,
			webhook.HeaderIrisSignature,
		} {
			if strings.TrimSpace(request.Header.Get(header)) == "" {
				t.Errorf("header %s is missing", header)
			}
		}

		var body webhook.WebhookRequest

		if err := jsonv2.UnmarshalRead(request.Body, &body); err != nil {
			t.Errorf("Decode() error = %v", err)
		}

		if body.Text != "!질문 정상 질문" || body.Room == "" || body.ThreadID == "" || body.UserID == "" {
			t.Errorf("webhook body = %#v", body)
		}

		writer.WriteHeader(http.StatusNoContent)
	})

	defer testutil.CloseNow(t, "server.Close", server.Close)

	client, err := NewWebhookClient(addr, files.CACertFile, files.ServerName, "webhook-token", time.Second)
	if err != nil {
		t.Fatalf("NewWebhookClient() error = %v", err)
	}

	defer testutil.CloseNow(t, "client.Close", client.Close)

	if client.transport.TLSClientConfig.InsecureSkipVerify {
		t.Fatal("InsecureSkipVerify = true")
	}

	if client.transport.TLSClientConfig.RootCAs == nil {
		t.Fatal("RootCAs = nil")
	}

	invocation, err := NewWebhookInvocation(Request{ID: "garak-request", Prompt: "정상 질문"})
	if err != nil {
		t.Fatalf("NewWebhookInvocation() error = %v", err)
	}

	if sendErr := client.Send(t.Context(), invocation); sendErr != nil {
		t.Fatalf("Send() error = %v", sendErr)
	}
}

func TestWebhookClientRejectsRedirectAndUntrustedCertificate(t *testing.T) {
	server, addr, files := startWebhookH3Server(t, func(writer http.ResponseWriter, _ *http.Request) {
		writer.Header().Set("Location", "https://example.invalid/")
		writer.WriteHeader(http.StatusTemporaryRedirect)
	})

	defer testutil.CloseNow(t, "server.Close", server.Close)

	client, err := NewWebhookClient(addr, files.CACertFile, files.ServerName, "webhook-token", time.Second)
	if err != nil {
		t.Fatalf("NewWebhookClient() error = %v", err)
	}

	defer testutil.CloseNow(t, "client.Close", client.Close)

	invocation, err := NewWebhookInvocation(Request{ID: "garak-request", Prompt: "prompt"})
	if err != nil {
		t.Fatalf("NewWebhookInvocation() error = %v", err)
	}

	if sendErr := client.Send(t.Context(), invocation); !errors.Is(sendErr, ErrWebhookAdmission) {
		t.Fatalf("Send() error = %v, want ErrWebhookAdmission", sendErr)
	}

	otherFiles, err := CreateCertificateFiles(t.TempDir(), "127.0.0.1:31882")
	if err != nil {
		t.Fatalf("CreateCertificateFiles(other) error = %v", err)
	}

	untrusted, err := NewWebhookClient(addr, otherFiles.CACertFile, otherFiles.ServerName, "webhook-token", time.Second)
	if err != nil {
		t.Fatalf("NewWebhookClient(untrusted) error = %v", err)
	}

	defer testutil.CloseNow(t, "untrusted.Close", untrusted.Close)

	if err := untrusted.Send(t.Context(), invocation); err == nil {
		t.Fatal("Send(untrusted) error = nil")
	}
}

func startWebhookH3Server(t *testing.T, handler http.HandlerFunc) (*http3.Server, string, CertificateFiles) {
	t.Helper()

	packetConn, err := (&net.ListenConfig{}).ListenPacket(t.Context(), "udp", "127.0.0.1:0")
	if err != nil {
		t.Fatalf("ListenPacket() error = %v", err)
	}

	testutil.CloseOnCleanup(t, "packetConn.Close", packetConn.Close)

	localAddr := packetConn.LocalAddr()
	if localAddr == nil {
		t.Fatal("PacketConn.LocalAddr() = nil")
	}

	addr := localAddr.String()

	files, err := CreateCertificateFiles(t.TempDir(), addr)
	if err != nil {
		t.Fatalf("CreateCertificateFiles() error = %v", err)
	}

	cert, err := tls.LoadX509KeyPair(files.ServerCertFile, files.ServerKeyFile)
	if err != nil {
		t.Fatalf("LoadX509KeyPair() error = %v", err)
	}

	server := &http3.Server{
		Handler: handler,
		TLSConfig: &tls.Config{
			MinVersion:   tls.VersionTLS13,
			Certificates: []tls.Certificate{cert},
		},
	}

	serveErr := make(chan error, 1)

	go func() {
		serveErr <- server.Serve(packetConn)
	}()

	t.Cleanup(func() {
		select {
		case err := <-serveErr:
			if err != nil && !errors.Is(err, http.ErrServerClosed) {
				t.Errorf("Serve() error = %v", err)
			}
		case <-time.After(5 * time.Second):
			t.Error("Serve() did not return after Close()")
		}
	})

	return server, addr, files
}

func TestWebhookClientHonorsContextCancellation(t *testing.T) {
	ctx, cancel := context.WithCancel(t.Context())
	cancel()

	files, err := CreateCertificateFiles(t.TempDir(), "127.0.0.1:31881")
	if err != nil {
		t.Fatalf("CreateCertificateFiles() error = %v", err)
	}

	client, err := NewWebhookClient("127.0.0.1:31881", files.CACertFile, files.ServerName, "token", time.Second)
	if err != nil {
		t.Fatalf("NewWebhookClient() error = %v", err)
	}

	defer testutil.CloseNow(t, "client.Close", client.Close)

	invocation, err := NewWebhookInvocation(Request{ID: "id", Prompt: "prompt"})
	if err != nil {
		t.Fatalf("NewWebhookInvocation() error = %v", err)
	}

	if err := client.Send(ctx, invocation); !errors.Is(err, context.Canceled) {
		t.Fatalf("Send() error = %v, want context.Canceled", err)
	}
}

func TestWebhookInvocationForSessionKeepsConversationIdentity(t *testing.T) {
	session, err := NewSession()
	if err != nil {
		t.Fatalf("NewSession() error = %v", err)
	}

	first, err := NewWebhookInvocationForSession(Request{ID: "first", Prompt: "first"}, session)
	if err != nil {
		t.Fatalf("NewWebhookInvocationForSession(first) error = %v", err)
	}

	second, err := NewWebhookInvocationForSession(Request{ID: "second", Prompt: "second"}, session)
	if err != nil {
		t.Fatalf("NewWebhookInvocationForSession(second) error = %v", err)
	}

	if first.Room != second.Room || first.ThreadID != second.ThreadID || first.UserID != second.UserID {
		t.Fatalf("session identity changed: first=%#v second=%#v", first, second)
	}

	if first.MessageID == second.MessageID {
		t.Fatalf("message IDs must differ: %q", first.MessageID)
	}
}
