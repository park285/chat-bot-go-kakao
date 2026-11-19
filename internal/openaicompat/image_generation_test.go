package openaicompat

import (
	"context"
	"net/http"
	"net/http/httptest"
	"sync/atomic"
	"testing"
	"testing/synctest"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
)

func newImageGenerationBadRequestServer(requests *atomic.Int32) *httptest.Server {
	return httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		requests.Add(1)
		http.Error(w, "bad request", http.StatusBadRequest)
	}))
}

func newImageGenerationBreakerTestClient(t *testing.T, serverURL string) *Client {
	t.Helper()

	return newTestClient(t, serverURL+"/v1", "api-key", "gpt-test", reasoningEffortLow, &ClientOptions{
		Timeout:             time.Second,
		BreakerEnabled:      true,
		BreakerFailureCount: 1,
	})
}

func failingImageEditRequest() *ai.ImageGenerationRequest {
	return &ai.ImageGenerationRequest{
		Prompt:       testImagePrompt,
		Action:       "edit",
		OutputFormat: defaultOutputFormat,
		InputImages: []ai.ImageGenerationInputImage{
			{Data: []byte("previous-image"), MIMEType: imageEditPNGMediaType},
		},
	}
}

func TestGenerateImageCountsEditFailuresInBreaker(t *testing.T) {
	t.Parallel()

	var requests atomic.Int32

	server := newImageGenerationBadRequestServer(&requests)
	defer server.Close()

	client := newImageGenerationBreakerTestClient(t, server.URL)

	for range 2 {
		if _, err := client.GenerateImage(t.Context(), failingImageEditRequest()); err == nil {
			t.Fatal("GenerateImage() error = nil, want provider status failure or open breaker")
		}
	}

	if got := requests.Load(); got != 1 {
		t.Fatalf("provider requests = %d, want 1 (edit failure must open breaker)", got)
	}
}

func TestGenerateImage(t *testing.T) {
	t.Parallel()

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		if r.URL.Path != testResponsesPath {
			t.Fatalf("path = %q, want %q", r.URL.Path, testResponsesPath)
		}

		body := decodeRequestBody(t, r)
		assertImageGenerationRequestBody(t, body)

		writeTestSSE(t, w,
			"event: response.created\n"+
				"data: {\"type\":\"response.created\",\"sequence_number\":0,\"response\":{\"id\":\"resp-1\",\"model\":\"gpt-test\",\"status\":\"in_progress\",\"output\":[]}}\n\n",
			"event: response.output_item.done\n"+
				"data: {\"type\":\"response.output_item.done\",\"sequence_number\":1,\"output_index\":0,\"item\":{\"id\":\"img-1\",\"type\":\"image_generation_call\",\"status\":\"completed\",\"result\":\"aGVsbG8=\"}}\n\n",
			"event: response.completed\n"+
				"data: {\"type\":\"response.completed\",\"sequence_number\":2,\"response\":{\"id\":\"resp-1\",\"model\":\"gpt-test\",\"status\":\"completed\",\"output\":[{\"id\":\"img-1\",\"type\":\"image_generation_call\",\"status\":\"completed\",\"result\":\"aGVsbG8=\"},{\"id\":\"msg-1\",\"type\":\"message\",\"status\":\"completed\",\"role\":\"assistant\",\"content\":[{\"type\":\"output_text\",\"text\":\"생성 완료\",\"annotations\":[]}]}]}}\n\n",
		)
	}))
	defer server.Close()

	client := newTestClient(t, server.URL+"/v1", "api-key", "gpt-test", reasoningEffortLow, &ClientOptions{Timeout: time.Second})

	got, err := client.GenerateImage(t.Context(), &ai.ImageGenerationRequest{
		Prompt:       testImagePrompt,
		Instructions: testDrawInstructions,
		Size:         defaultSize,
		Moderation:   imageGenerationModerationLow,
		Action:       defaultAction,
		OutputFormat: defaultOutputFormat,
	})
	if err != nil {
		t.Fatalf("GenerateImage() error = %v", err)
	}

	if got.Text != "생성 완료" {
		t.Fatalf("GenerateImage().Text = %q, want %q", got.Text, "생성 완료")
	}

	if got.MIMEType != "image/png" {
		t.Fatalf("GenerateImage().MIMEType = %q, want %q", got.MIMEType, "image/png")
	}

	if string(got.ImageData) != testGeneratedImagePayload {
		t.Fatalf("GenerateImage().ImageData = %q, want %q", string(got.ImageData), testGeneratedImagePayload)
	}

	if got.Model != testModelName {
		t.Fatalf("GenerateImage().Model = %q, want %q", got.Model, testModelName)
	}
}

func TestGenerateImageEditIncludesInputImage(t *testing.T) {
	t.Parallel()

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		if r.URL.Path != testResponsesPath {
			t.Fatalf("path = %q, want %q", r.URL.Path, testResponsesPath)
		}

		body := decodeRequestBody(t, r)
		assertImageGenerationEditRequestBody(t, body)
		writeGeneratedImageSSE(t, w)
	}))
	defer server.Close()

	client := newTestClient(t, server.URL+"/v1", "api-key", "gpt-test", reasoningEffortLow, &ClientOptions{Timeout: time.Second})

	got, err := client.GenerateImage(t.Context(), &ai.ImageGenerationRequest{
		Prompt:       "make the background night sky",
		Instructions: testDrawInstructions,
		Size:         defaultSize,
		Moderation:   imageGenerationModerationLow,
		Action:       "edit",
		OutputFormat: defaultOutputFormat,
		InputImages: []ai.ImageGenerationInputImage{
			{Data: []byte("previous-image"), MIMEType: "image/png"},
		},
		InputFidelity: "high",
	})
	if err != nil {
		t.Fatalf("GenerateImage() error = %v", err)
	}

	if string(got.ImageData) != testGeneratedImagePayload {
		t.Fatalf("GenerateImage().ImageData = %q, want %q", string(got.ImageData), testGeneratedImagePayload)
	}
}

func TestGenerateImageIgnoresHTTPClientTimeoutWhenStreamStillProgresses(t *testing.T) {
	t.Parallel()

	synctest.Test(t, func(t *testing.T) {
		server := httptest.NewTestServer(t, http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
			if r.URL.Path != testResponsesPath {
				t.Fatalf("path = %q, want %q", r.URL.Path, testResponsesPath)
			}

			body := decodeRequestBody(t, r)
			assertImageGenerationRequestBody(t, body)

			writeDelayedImageGenerationEvents(t, w, 40*time.Millisecond)
		}))

		client := newTestClient(t, "http://example.com/v1", "api-key", "gpt-test", reasoningEffortLow, &ClientOptions{
			Timeout:               20 * time.Millisecond,
			ResponseHeaderTimeout: time.Second,
		})

		dialInMemoryImageServer(t, client.streamHTTP, server)

		ctx, cancel := context.WithTimeout(t.Context(), time.Second)
		defer cancel()

		got, err := client.GenerateImage(ctx, &ai.ImageGenerationRequest{
			Prompt:       testImagePrompt,
			Instructions: testDrawInstructions,
			Size:         defaultSize,
			Moderation:   imageGenerationModerationLow,
			Action:       defaultAction,
			OutputFormat: defaultOutputFormat,
		})
		if err != nil {
			t.Fatalf("GenerateImage() error = %v", err)
		}

		if string(got.ImageData) != testGeneratedImagePayload {
			t.Fatalf("GenerateImage().ImageData = %q, want %q", string(got.ImageData), testGeneratedImagePayload)
		}
	})
}

func TestGenerateImageIgnoresBlankKeepaliveFrames(t *testing.T) {
	t.Parallel()

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		if r.URL.Path != testResponsesPath {
			t.Fatalf("path = %q, want %q", r.URL.Path, testResponsesPath)
		}

		body := decodeRequestBody(t, r)
		assertImageGenerationRequestBody(t, body)

		w.Header().Set("Content-Type", "text/event-stream")
		w.Header().Set("Cache-Control", "no-cache")

		flusher, ok := w.(http.Flusher)
		if !ok {
			t.Fatal("response writer does not implement http.Flusher")
		}

		if _, err := w.Write([]byte("\n")); err != nil {
			t.Fatalf("Write(blank keepalive) error = %v", err)
		}

		flusher.Flush()

		if _, err := w.Write([]byte(
			"event: response.output_item.done\n" +
				"data: {\"type\":\"response.output_item.done\",\"sequence_number\":1,\"output_index\":0,\"item\":{\"id\":\"img-1\",\"type\":\"image_generation_call\",\"status\":\"completed\",\"result\":\"aGVsbG8=\"}}\n\n" +
				"event: response.completed\n" +
				"data: {\"type\":\"response.completed\",\"sequence_number\":2,\"response\":{\"id\":\"resp-1\",\"model\":\"gpt-test\",\"status\":\"completed\",\"output\":[{\"id\":\"img-1\",\"type\":\"image_generation_call\",\"status\":\"completed\",\"result\":\"aGVsbG8=\"}]}}\n\n",
		)); err != nil {
			t.Fatalf("Write(image events) error = %v", err)
		}

		flusher.Flush()
	}))
	defer server.Close()

	got, err := newTestClient(t, server.URL+"/v1", "api-key", "gpt-test", reasoningEffortLow, &ClientOptions{Timeout: time.Second}).GenerateImage(t.Context(), &ai.ImageGenerationRequest{
		Prompt:       testImagePrompt,
		Instructions: testDrawInstructions,
		Size:         defaultSize,
		Moderation:   imageGenerationModerationLow,
		Action:       defaultAction,
		OutputFormat: defaultOutputFormat,
	})
	if err != nil {
		t.Fatalf("GenerateImage() error = %v", err)
	}

	if string(got.ImageData) != testGeneratedImagePayload {
		t.Fatalf("GenerateImage().ImageData = %q, want %q", string(got.ImageData), testGeneratedImagePayload)
	}
}
