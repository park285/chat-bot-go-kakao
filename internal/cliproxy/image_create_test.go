package cliproxy

import (
	"bytes"
	"context"
	"errors"
	"net/http"
	"net/http/httptest"
	"strings"
	"sync/atomic"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/testutil"
)

const testImagesAPIModel = "gpt-image-2"

func testImagesAPIGenerationRequest() *ImageGenerationRequest {
	return &ImageGenerationRequest{
		Prompt:       testImagePrompt,
		Model:        testImagesAPIModel,
		Size:         defaultSize,
		Quality:      imageGenerationQualityHigh,
		Moderation:   imageGenerationModerationLow,
		Action:       defaultAction,
		OutputFormat: defaultOutputFormat,
	}
}

func TestImagesAPIClientGenerateImage(t *testing.T) {
	t.Parallel()

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		if r.URL.Path != "/v1/images/generations" {
			t.Fatalf("path = %q, want /v1/images/generations", r.URL.Path)
		}

		body := decodeRequestBody(t, r)

		for field, want := range map[string]any{
			payloadFieldModel:   testImagesAPIModel,
			"n":                 float64(1),
			payloadFieldSize:    defaultSize,
			payloadFieldQuality: imageGenerationQualityHigh,
			"moderation":        imageGenerationModerationLow,
			payloadFieldOutput:  defaultOutputFormat,
		} {
			if got := body[field]; got != want {
				t.Fatalf("%s = %#v, want %#v", field, got, want)
			}
		}

		prompt := testutil.AssertType[string](t, "prompt", body["prompt"])

		if prompt != testImagePrompt {
			t.Fatalf("prompt = %q, want user prompt only", prompt)
		}

		for _, field := range []string{"action", payloadFieldInput, "parallel_tool_calls", "store", payloadFieldStream, "tool_choice", "tools"} {
			if _, exists := body[field]; exists {
				t.Fatalf("%s = %#v, want omitted from Images API request", field, body[field])
			}
		}

		writeTestJSONResponse(t, w, `{"created":1,"data":[{"b64_json":"aGVsbG8="}]}`)
	}))
	defer server.Close()

	client := NewImagesAPIClient(NewClient(server.URL, "api-key", "gpt-test", reasoningEffortLow, 0.4, &ClientOptions{Timeout: time.Second}))

	got, err := client.GenerateImage(t.Context(), testImagesAPIGenerationRequest())
	if err != nil {
		t.Fatalf("ImagesAPIClient.GenerateImage() error = %v", err)
	}

	if got.Text != "" || got.MIMEType != imageEditPNGMediaType || got.Model != testImagesAPIModel || string(got.ImageData) != testGeneratedImagePayload {
		t.Fatalf("ImagesAPIClient.GenerateImage() = %#v, want decoded gpt-image-2 PNG", got)
	}
}

func TestImagesAPIClientRejectsInstructionsWithoutSendingRequest(t *testing.T) {
	t.Parallel()

	var requests atomic.Int32

	server := httptest.NewServer(http.HandlerFunc(func(http.ResponseWriter, *http.Request) {
		requests.Add(1)
	}))

	defer server.Close()

	req := testImagesAPIGenerationRequest()

	req.Instructions = testDrawInstructions

	client := NewImagesAPIClient(NewClient(server.URL, "api-key", "gpt-test", reasoningEffortLow, 0.4, nil))

	_, err := client.GenerateImage(t.Context(), req)
	if err == nil || !strings.Contains(err.Error(), "cannot preserve instruction role separation") {
		t.Fatalf("ImagesAPIClient.GenerateImage() error = %v, want role-separation rejection", err)
	}

	if got := requests.Load(); got != 0 {
		t.Fatalf("provider requests = %d, want 0", got)
	}
}

func TestImagesAPIClientMapsModerationRefusalWithoutLeakingProviderBody(t *testing.T) {
	t.Parallel()

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		w.Header().Set("Content-Type", "application/json")
		w.WriteHeader(http.StatusBadRequest)

		testutil.WriteResponse(t, w, `{"error":{"message":"private-provider-message","type":"image_generation_user_error","code":"moderation_blocked","moderation_details":{"moderation_stage":"input","categories":["violence"]}}}`)
	}))
	defer server.Close()

	client := NewImagesAPIClient(NewClient(server.URL, "api-key", "gpt-test", reasoningEffortLow, 0.4, &ClientOptions{
		Timeout:        time.Second,
		BreakerEnabled: false,
	}))

	_, err := client.GenerateImage(t.Context(), testImagesAPIGenerationRequest())
	if !errors.Is(err, ErrImageGenerationRefused) {
		t.Fatalf("ImagesAPIClient.GenerateImage() error = %v, want ErrImageGenerationRefused", err)
	}

	if !IsProviderStatus(err, http.StatusBadRequest) {
		t.Fatalf("ImagesAPIClient.GenerateImage() error = %v, want provider status 400", err)
	}

	if strings.Contains(err.Error(), "private-provider-message") {
		t.Fatalf("ImagesAPIClient.GenerateImage() leaked provider message: %v", err)
	}
}

func TestImagesAPIClientRejectsOversizedResponse(t *testing.T) {
	t.Parallel()

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		w.Header().Set("Content-Type", "application/json")

		if _, err := w.Write(bytes.Repeat([]byte("x"), maxImageAPIResponseBytes+1)); err != nil {
			t.Errorf("Write() error = %v", err)
		}
	}))
	defer server.Close()

	client := NewImagesAPIClient(NewClient(server.URL, "api-key", "gpt-test", reasoningEffortLow, 0.4, &ClientOptions{
		Timeout:        time.Second,
		BreakerEnabled: false,
	}))

	_, err := client.GenerateImage(t.Context(), testImagesAPIGenerationRequest())
	if !errors.Is(err, ErrResponseOutputTooLarge) {
		t.Fatalf("ImagesAPIClient.GenerateImage() error = %v, want ErrResponseOutputTooLarge", err)
	}
}

func TestImagesAPIClientUsesCallerDeadline(t *testing.T) {
	t.Parallel()

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		time.Sleep(75 * time.Millisecond)
		writeTestJSONResponse(t, w, `{"created":1,"data":[{"b64_json":"aGVsbG8="}]}`)
	}))
	defer server.Close()

	client := NewImagesAPIClient(NewClient(server.URL, "api-key", "gpt-test", reasoningEffortLow, 0.4, &ClientOptions{
		Timeout:               10 * time.Millisecond,
		ResponseHeaderTimeout: 10 * time.Millisecond,
		BreakerEnabled:        false,
	}))

	ctx, cancel := context.WithTimeout(t.Context(), time.Second)
	defer cancel()

	result, err := client.GenerateImage(ctx, testImagesAPIGenerationRequest())
	if err != nil {
		t.Fatalf("ImagesAPIClient.GenerateImage() error = %v, want caller deadline to own request", err)
	}

	if string(result.ImageData) != testGeneratedImagePayload {
		t.Fatalf("ImagesAPIClient.GenerateImage().ImageData = %q, want %q", string(result.ImageData), testGeneratedImagePayload)
	}
}

func TestImagesAPIClientRejectsInputImages(t *testing.T) {
	t.Parallel()

	req := testImagesAPIGenerationRequest()

	req.Action = "edit"
	req.InputImages = []ImageGenerationInputImage{{Data: []byte("input"), MIMEType: imageEditPNGMediaType}}

	client := NewImagesAPIClient(NewClient("http://provider.example", "api-key", "gpt-test", reasoningEffortLow, 0.4, nil))
	_, err := client.GenerateImage(t.Context(), req)

	if err == nil || !strings.Contains(err.Error(), "action is \"edit\", want generate") {
		t.Fatalf("ImagesAPIClient.GenerateImage() error = %v, want generate-only validation", err)
	}
}

func TestImagesAPIClientCountsProviderFailuresInBreaker(t *testing.T) {
	t.Parallel()

	var requests atomic.Int32

	server := newImageGenerationBadRequestServer(&requests)
	defer server.Close()

	client := NewImagesAPIClient(newImageGenerationBreakerTestClient(server.URL))

	for range 2 {
		if _, err := client.GenerateImage(t.Context(), testImagesAPIGenerationRequest()); err == nil {
			t.Fatal("ImagesAPIClient.GenerateImage() error = nil, want provider status failure or open breaker")
		}
	}

	if got := requests.Load(); got != 1 {
		t.Fatalf("provider requests = %d, want 1 (Images API failures must open shared breaker)", got)
	}
}
