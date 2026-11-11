package ai

import (
	"errors"
	"fmt"
	"net"
	"net/http"
	"strings"
	"testing"
)

func TestIsProviderStatusMatchesWrappedContentFreeStatus(t *testing.T) {
	t.Parallel()

	err := fmt.Errorf("generate image: %w", &ProviderStatusError{Operation: "image generation streaming", StatusCode: http.StatusBadRequest})

	if !IsProviderStatus(err, http.StatusBadRequest) {
		t.Fatal("IsProviderStatus(400) = false, want true")
	}

	if IsProviderStatus(err, http.StatusBadGateway) {
		t.Fatal("IsProviderStatus(502) = true, want false")
	}

	if got, want := err.Error(), "image generation streaming status 400"; !strings.HasSuffix(got, want) {
		t.Fatalf("Error() = %q, want suffix %q", got, want)
	}
}

func TestProviderStatusErrorKeepsOnlyTokenMetadata(t *testing.T) {
	t.Parallel()

	safe := &ProviderStatusError{
		Operation: "input token", StatusCode: http.StatusBadRequest,
		Code: "unknown_parameter", Type: "invalid_request_error", Param: "input[0].content", RequestID: "req_011CS",
	}
	if got, want := safe.Error(), "input token status 400 type=invalid_request_error code=unknown_parameter param=input[0].content request_id=req_011CS"; got != want {
		t.Fatalf("Error() = %q, want %q", got, want)
	}

	if got := ProviderErrorCode(fmt.Errorf("wrapped: %w", safe)); got != "unknown_parameter" {
		t.Fatalf("ProviderErrorCode() = %q, want unknown_parameter", got)
	}

	unsafe := &ProviderStatusError{
		Operation:  "claude",
		StatusCode: http.StatusTooManyRequests,
		Code:       "unknown parameter",
		Type:       "echo user prompt secret",
		Param:      "제1원리",
		RequestID:  strings.Repeat("a", 65),
	}
	if got, want := unsafe.Error(), "claude status 429"; got != want {
		t.Fatalf("Error() = %q, want %q", got, want)
	}

	if got := ProviderErrorCode(unsafe); got != "" {
		t.Fatalf("ProviderErrorCode() = %q, want empty", got)
	}
}

func TestProviderTransportErrorDropsMessageAndKeepsNetError(t *testing.T) {
	t.Parallel()

	cause := &net.DNSError{Err: "private response body", Name: "secret.example", IsTimeout: true}
	err := fmt.Errorf("stream: %w", NewProviderTransportError("vertex ai", cause))

	netErr, ok := errors.AsType[net.Error](err)
	if !ok || !netErr.Timeout() {
		t.Fatalf("errors.AsType[net.Error](%q) = (%v, %v), want timeout net.Error", err, netErr, ok)
	}

	if got := err.Error(); strings.Contains(got, "private") || strings.Contains(got, "secret") {
		t.Fatalf("Error() leaked transport message: %q", got)
	}

	if errors.Is(err, cause) {
		t.Fatal("transport error kept the original cause chain")
	}
}
