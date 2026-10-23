package openaicompat

import (
	"fmt"
	"net/http"
	"strings"
	"testing"

	"github.com/openai/openai-go/v3"

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
)

func TestIsProviderStatusMatchesWrappedContentFreeStatus(t *testing.T) {
	err := fmt.Errorf("generate image: %w", contentFreeProviderStatusError("image generation streaming", http.StatusBadRequest))

	if !ai.IsProviderStatus(err, http.StatusBadRequest) {
		t.Fatal("IsProviderStatus(400) = false, want true")
	}

	if ai.IsProviderStatus(err, http.StatusBadGateway) {
		t.Fatal("IsProviderStatus(502) = true, want false")
	}
}

func TestProviderStatusErrorOmitsUnsafeMetadata(t *testing.T) {
	t.Parallel()

	meta := decodeProviderErrorMeta([]byte(`{"error":{"message":"invalid input: 카나리","type":"invalid_request_error","code":"unknown_parameter","param":"input[0].content"}}`))
	if meta.Type != "invalid_request_error" || meta.Code != "unknown_parameter" || meta.Param != "input[0].content" {
		t.Fatalf("decodeProviderErrorMeta() = %#v", meta)
	}

	unsafe := decodeProviderErrorMeta([]byte(`{"error":{"code":"unknown parameter","param":"제1원리","type":"invalid_request_error"}}`))
	if unsafe.Code != "" || unsafe.Param != "" || unsafe.Type != "invalid_request_error" {
		t.Fatalf("decodeProviderErrorMeta(unsafe) = %#v, want only type kept", unsafe)
	}

	err := contentFreeProviderStatusError("input token", http.StatusBadRequest)
	applyProviderErrorMeta(err, meta)

	got := err.Error()
	if strings.Contains(got, "카나리") {
		t.Fatalf("Error() leaked message: %q", got)
	}

	if !strings.Contains(got, "type=invalid_request_error") || !strings.Contains(got, "code=unknown_parameter") || !strings.Contains(got, "param=input[0].content") {
		t.Fatalf("Error() = %q, want sanitized metadata", got)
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
