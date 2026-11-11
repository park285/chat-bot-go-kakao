package openaicompat

import (
	"context"
	"fmt"
	"io"
	"net/http"
	"strings"
	"testing"
	"testing/synctest"
	"time"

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

// streamHTTP client에는 전체 timeout이 없으므로 오류 본문이 멈춰도 읽기 상한 뒤에는 상태 오류로 끝나야 한다.
func TestStreamHTTPStatusErrorBoundsStalledProviderBody(t *testing.T) {
	tests := []struct {
		name      string
		operation string
		call      func(context.Context, *Client) error
	}{
		{
			name:      "image generation",
			operation: "image generation streaming",
			call: func(ctx context.Context, client *Client) error {
				_, err := client.runImageGenerationStream(ctx, nil, "gpt-test", "png")

				return err
			},
		},
		{
			name:      "input token count",
			operation: "input token",
			call: func(ctx context.Context, client *Client) error {
				_, err := client.CountInputTokens(ctx, &ai.CompletionRequest{Messages: []ai.Message{{Role: testRoleUser, Content: "hi"}}})

				return err
			},
		},
	}

	for _, tt := range tests {
		t.Run(tt.name, func(t *testing.T) {
			synctest.Test(t, func(t *testing.T) {
				assertStalledStatusBodyBounded(t, tt.operation, tt.call)
			})
		})
	}
}

func assertStalledStatusBodyBounded(t *testing.T, operation string, call func(context.Context, *Client) error) {
	t.Helper()

	const providerSecret = "provider-secret-must-not-escape"

	stalled := newBlockingProviderStatusBody()
	body := struct {
		io.Reader
		io.Closer
	}{
		Reader: io.MultiReader(strings.NewReader(`{"error":{"type":"server_error","code":"`+providerSecret), stalled),
		Closer: stalled,
	}
	client := newTestClient(t, "https://provider.test/v1", "test-key", "gpt-test", "", nil)

	client.streamHTTP = &http.Client{Transport: providerStatusTestTransport{body: body}}

	started := time.Now()
	result := make(chan error, 1)

	go func() {
		result <- call(t.Context(), client)
	}()

	select {
	case err := <-result:
		if elapsed := time.Since(started); elapsed < providerErrorBodyReadTimeout {
			t.Fatalf("returned after %v, want the stalled body read to last until %v", elapsed, providerErrorBodyReadTimeout)
		}

		if !ai.IsProviderStatus(err, http.StatusBadGateway) {
			t.Fatalf("error = %v, want provider status 502", err)
		}

		if got, want := err.Error(), operation+" status 502"; !strings.HasSuffix(got, want) {
			t.Fatalf("error = %q, want suffix %q", got, want)
		}

		if strings.Contains(err.Error(), providerSecret) || strings.Contains(err.Error(), "provider-controlled-read-error") {
			t.Fatalf("error leaked provider body: %v", err)
		}
	case <-time.After(providerErrorBodyReadTimeout + time.Second):
		if err := stalled.Close(); err != nil {
			t.Errorf("Close() error = %v", err)
		}

		t.Fatalf("stalled error body was not bounded; result after Close = %v", <-result)
	}
}
