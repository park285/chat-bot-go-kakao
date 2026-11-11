package openaicompat

import (
	"fmt"
	"net/http"
	"strings"
	"testing"

	"github.com/openai/openai-go/v3"

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
)

func TestProviderStatusErrorOmitsUnsafeMetadata(t *testing.T) {
	t.Parallel()

	got := providerStatusErrorFromBody("input token", http.StatusBadRequest, []byte(
		`{"error":{"message":"invalid input: 카나리","type":"invalid_request_error","code":"unknown_parameter","param":"input[0].content"}}`)).Error()
	if strings.Contains(got, "카나리") {
		t.Fatalf("Error() leaked message: %q", got)
	}

	if !strings.Contains(got, "type=invalid_request_error") || !strings.Contains(got, "code=unknown_parameter") || !strings.Contains(got, "param=input[0].content") {
		t.Fatalf("Error() = %q, want sanitized metadata", got)
	}

	unsafe := providerStatusErrorFromBody("input token", http.StatusBadRequest, []byte(
		`{"error":{"code":"unknown parameter","param":"제1원리","type":"invalid_request_error"}}`))
	if got := unsafe.Error(); got != "input token status 400 type=invalid_request_error" || ai.ProviderErrorCode(unsafe) != "" {
		t.Fatalf("Error() = %q, ProviderErrorCode() = %q, want only type kept", got, ai.ProviderErrorCode(unsafe))
	}
}

func TestProviderStatusCodeReadsSanitizedSDKErrorWithoutBody(t *testing.T) {
	t.Parallel()

	err := fmt.Errorf("wrapped: %w", sanitizeCompletionError("completion", &openai.Error{StatusCode: http.StatusServiceUnavailable}))

	statusCode, ok := ai.ProviderStatusCode(err)
	if !ok || statusCode != http.StatusServiceUnavailable {
		t.Fatalf("ProviderStatusCode() = (%d,%v), want (%d,true)", statusCode, ok, http.StatusServiceUnavailable)
	}
}
