package app

import (
	"context"
	"errors"
	"io"
	"log/slog"
	"net"
	"net/http"
	"net/http/httptest"
	"sync/atomic"
	"testing"
	"testing/synctest"
	"time"

	"github.com/park285/iris-client-go/v6/webhook"
	"github.com/park285/iris-client-go/v6/webhooksign"

	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/testutil"
)

type bodyTimeoutWebhookEffects struct {
	nonces atomic.Int32
	admits atomic.Int32
}

func (s *bodyTimeoutWebhookEffects) IsDuplicate(context.Context, string, time.Duration) (bool, error) {
	s.nonces.Add(1)

	return false, nil
}

func (*bodyTimeoutWebhookEffects) SetOnceNonce() {}

func (s *bodyTimeoutWebhookEffects) AdmitMessage(context.Context, *webhook.Message, []byte) error {
	s.admits.Add(1)

	return nil
}

func TestBotHTTP3SlowWebhookBodyExitsBeforeAuthentication(t *testing.T) {
	certFile, keyFile, _ := testutil.WriteLocalhostTestCert(t)
	cfg := &config.Config{
		H3Addr: testLocalhostAddr, H3CertFile: certFile, H3KeyFile: keyFile,
		HTTPReadTimeout: 50 * time.Millisecond,
	}

	synctest.Test(t, func(t *testing.T) {
		app, effects := newBodyTimeoutApp(t, cfg)

		server, err := newBotHTTP3Server(cfg, app.routes(), slog.New(slog.DiscardHandler))
		if err != nil {
			t.Fatal(err)
		}

		reader, writer := io.Pipe()

		defer closeBodyTimeoutResource(t, reader)
		defer closeBodyTimeoutResource(t, writer)

		req := httptest.NewRequestWithContext(t.Context(), http.MethodPost, "https://localhost/webhook/iris", reader)
		req.Header.Set(webhook.HeaderIrisMessageID, "slow-body-test")

		if err := webhooksign.SignRequest(req, "untrusted-test-sender", nil); err != nil {
			t.Fatal(err)
		}

		req.Body = reader
		req.ContentLength = -1
		req.GetBody = nil

		recorder := httptest.NewRecorder()
		done := make(chan struct{})

		go func() {
			defer close(done)

			server.Handler.ServeHTTP(recorder, req)
		}()

		synctest.Wait()
		time.Sleep(time.Minute)
		synctest.Wait()

		select {
		case <-done:
		default:
			closeBodyTimeoutResource(t, writer)

			<-done
			t.Fatal("webhook handler remained blocked waiting for body FIN")
		}

		if recorder.Code != http.StatusRequestTimeout {
			t.Fatalf("status = %d, want 408", recorder.Code)
		}

		if effects.nonces.Load() != 0 || effects.admits.Load() != 0 {
			t.Fatalf("pre-auth side effects: nonces=%d admits=%d", effects.nonces.Load(), effects.admits.Load())
		}
	})
}

func closeBodyTimeoutResource(t *testing.T, resource io.Closer) {
	t.Helper()

	if err := resource.Close(); err != nil && !errors.Is(err, net.ErrClosed) {
		t.Error(err)
	}
}

func newBodyTimeoutApp(t *testing.T, cfg *config.Config) (*App, *bodyTimeoutWebhookEffects) {
	t.Helper()

	effects := &bodyTimeoutWebhookEffects{}

	handler, err := webhook.NewDurableHandler(effects,
		webhook.WithContext(t.Context()),
		webhook.WithWebhookToken("body-timeout-test-server"),
		webhook.WithNonceStore(effects),
		webhook.WithWebhookLogger(slog.New(slog.DiscardHandler)),
	)
	if err != nil {
		t.Fatal(err)
	}

	t.Cleanup(func() { closeBodyTimeoutResource(t, handler) })

	return &App{readyCache: newReadyStatusCache(), cfg: cfg, webhook: handler}, effects
}
