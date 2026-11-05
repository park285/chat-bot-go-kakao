package app

import (
	"net/http"
	"net/http/httptest"
	"strings"
	"testing"

	"github.com/park285/iris-client-go/v5/webhook"
	"github.com/park285/iris-client-go/v5/webhooksign"
)

//nolint:gosec // 테스트용 webhook auth fixture다.
const testConfiguredWebhookToken = "cfg-webhook-token"

func serveIrisWebhookForTest(
	t *testing.T,
	wh *webhook.Handler,
	messageID string,
	body string,
) *httptest.ResponseRecorder {
	t.Helper()

	req := httptest.NewRequestWithContext(t.Context(), http.MethodPost, "https://chatbotgo.example"+webhook.PathWebhook, strings.NewReader(body))
	req.Header.Set("Content-Type", "application/json")
	req.Header.Set(webhook.HeaderIrisMessageID, messageID)
	signIrisWebhookTestRequest(t, req, testConfiguredWebhookToken, body)

	rec := httptest.NewRecorder()
	wh.ServeHTTP(rec, req)

	return rec
}

func signIrisWebhookTestRequest(tb testing.TB, req *http.Request, secret, body string) {
	tb.Helper()

	if err := webhooksign.SignRequest(req, secret, []byte(body)); err != nil {
		tb.Fatalf("SignRequest() error = %v", err)
	}
}
