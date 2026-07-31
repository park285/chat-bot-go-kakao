package cliproxy

import (
	"net/http"
	"net/http/httptest"
	"strings"
	"testing"
	"time"
)

func TestCountInputTokensErrorOmitsProviderResponseBody(t *testing.T) {
	t.Parallel()

	const promptCanary = "카나리프롬프트-8691114094424718810"

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		w.WriteHeader(http.StatusBadRequest)

		_, _ = w.Write([]byte(`{"error":{"message":"invalid input: ` + promptCanary + `"}}`))
	}))
	defer server.Close()

	client := NewClient(server.URL, "api-key", "gpt-test", reasoningEffortLow, 0.4, &ClientOptions{Timeout: time.Second})

	_, err := client.CountInputTokens(t.Context(), &CompletionRequest{
		Messages: []Message{{Role: testRoleUser, Content: promptCanary}},
	})
	if err == nil {
		t.Fatal("CountInputTokens() error = nil, want a provider status error")
	}

	if strings.Contains(err.Error(), promptCanary) {
		t.Fatalf("provider response body leaked into error: %q", err.Error())
	}

	status, ok := ProviderStatusCode(err)
	if !ok || status != http.StatusBadRequest {
		t.Fatalf("ProviderStatusCode() = (%d, %t), want (%d, true)", status, ok, http.StatusBadRequest)
	}
}
