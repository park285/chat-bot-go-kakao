package cliproxy

import (
	"fmt"
	"net/http"
	"testing"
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
