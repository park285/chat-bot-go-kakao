package openaicompat

import (
	"errors"
	"net/http"
	"net/http/httptest"
	"strings"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/testutil"
)

func TestCountInputTokensErrorOmitsProviderResponseBody(t *testing.T) {
	t.Parallel()

	const promptCanary = "카나리프롬프트-8691114094424718810"

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		w.WriteHeader(http.StatusBadRequest)

		testutil.WriteResponse(t, w, `{"error":{"message":"invalid input: `+promptCanary+`","type":"invalid_request_error","code":"unknown_parameter","param":"temperature"}}`)
	}))
	defer server.Close()

	client := newTestClient(t, server.URL+"/v1", "api-key", "gpt-test", reasoningEffortLow, &ClientOptions{Timeout: time.Second})

	_, err := client.CountInputTokens(t.Context(), &ai.CompletionRequest{
		Messages: []ai.Message{{Role: testRoleUser, Content: promptCanary}},
	})
	if err == nil {
		t.Fatal("CountInputTokens() error = nil, want a provider status error")
	}

	if strings.Contains(err.Error(), promptCanary) {
		t.Fatalf("provider response body leaked into error: %q", err.Error())
	}

	if !errors.Is(err, ai.ErrInputTokenCountUnsupported) {
		t.Fatalf("CountInputTokens() error = %v, want %v", err, ai.ErrInputTokenCountUnsupported)
	}

	status, ok := ai.ProviderStatusCode(err)
	if !ok || status != http.StatusBadRequest {
		t.Fatalf("ProviderStatusCode() = (%d, %t), want (%d, true)", status, ok, http.StatusBadRequest)
	}

	if !strings.Contains(err.Error(), "type=invalid_request_error") ||
		!strings.Contains(err.Error(), "code=unknown_parameter") ||
		!strings.Contains(err.Error(), "param=temperature") {
		t.Fatalf("CountInputTokens() error = %q, want type/code/param metadata", err.Error())
	}
}
