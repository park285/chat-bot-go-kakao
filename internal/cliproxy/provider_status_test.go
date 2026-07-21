package cliproxy

import (
	"fmt"
	"net/http"
	"testing"

	"github.com/openai/openai-go/v3"
)

func TestIsProviderStatusMatchesWrappedContentFreeStatus(t *testing.T) {
	err := fmt.Errorf("generate image: %w", contentFreeProviderStatusError("image generation streaming", http.StatusBadRequest))

	if !IsProviderStatus(err, http.StatusBadRequest) {
		t.Fatal("IsProviderStatus(400) = false, want true")
	}

	if IsProviderStatus(err, http.StatusBadGateway) {
		t.Fatal("IsProviderStatus(502) = true, want false")
	}
}

func TestProviderStatusCodeReadsOpenAIErrorWithoutBody(t *testing.T) {
	t.Parallel()

	err := fmt.Errorf("wrapped: %w", &openai.Error{StatusCode: http.StatusServiceUnavailable})

	statusCode, ok := ProviderStatusCode(err)
	if !ok || statusCode != http.StatusServiceUnavailable {
		t.Fatalf("ProviderStatusCode() = (%d,%v), want (%d,true)", statusCode, ok, http.StatusServiceUnavailable)
	}
}
