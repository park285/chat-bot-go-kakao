package openaicompat

import (
	"bytes"
	"context"
	"errors"
	"io"
	"log/slog"
	"net/http"
	"net/http/httptest"
	"strings"
	"syscall"
	"testing"
	"testing/synctest"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/testutil"
)

const testImageEditModel = "gpt-image-2"

func TestGenerateImageEditWaitsForBufferedResponseHeaders(t *testing.T) {
	t.Parallel()

	synctest.Test(t, func(t *testing.T) {
		server := httptest.NewTestServer(t, http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
			time.Sleep(40 * time.Millisecond)
			writeImageEditResponse(t, w)
		}))

		client := newTestClient(t, "http://example.com/v1", "api-key", "gpt-test", reasoningEffortLow, &ClientOptions{
			ResponseHeaderTimeout: 10 * time.Millisecond,
			BreakerEnabled:        false,
		})

		dialInMemoryImageServer(t, client.imagesHTTP, server)

		ctx, cancel := context.WithTimeout(t.Context(), time.Second)
		defer cancel()

		if _, err := client.GenerateImageEdit(ctx, testImageEditRequest()); err != nil {
			t.Fatalf("GenerateImageEdit() error = %v, want parent deadline to own buffered edit", err)
		}
	})
}

func TestGenerateImageEditHonorsParentDeadline(t *testing.T) {
	t.Parallel()

	server := httptest.NewServer(http.HandlerFunc(func(_ http.ResponseWriter, r *http.Request) {
		select {
		case <-r.Context().Done():
		case <-time.After(250 * time.Millisecond):
		}
	}))
	defer server.Close()

	client := newTestClient(t, server.URL+"/v1", "api-key", "gpt-test", reasoningEffortLow, &ClientOptions{
		ResponseHeaderTimeout: 10 * time.Millisecond,
		BreakerEnabled:        false,
	})

	ctx, cancel := context.WithTimeout(t.Context(), 40*time.Millisecond)
	defer cancel()

	_, err := client.GenerateImageEdit(ctx, testImageEditRequest())
	if !errors.Is(err, context.DeadlineExceeded) {
		t.Fatalf("GenerateImageEdit() error = %v, want parent deadline", err)
	}
}

func TestGenerateImageEditUsesMultipartImagesEndpoint(t *testing.T) {
	t.Parallel()

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		assertImageEditMultipartRequest(t, w, r)
		writeImageEditResponse(t, w)
	}))
	defer server.Close()

	client := newTestClient(t, server.URL+"/v1", "api-key", "gpt-test", reasoningEffortLow, &ClientOptions{
		Timeout:        time.Second,
		BreakerEnabled: false,
	})

	got, err := client.GenerateImageEdit(t.Context(), &ai.ImageGenerationRequest{
		Prompt:       "clean up the skin",
		Model:        testImageEditModel,
		Size:         "1024x1536",
		Quality:      imageGenerationQualityHigh,
		Moderation:   "low",
		OutputFormat: "png",
		InputImages: []ai.ImageGenerationInputImage{{
			Data:     []byte("previous-image"),
			MIMEType: imageEditPNGMediaType,
		}},
	})
	if err != nil {
		t.Fatalf("GenerateImageEdit() error = %v", err)
	}

	if string(got.ImageData) != testGeneratedImagePayload || got.MIMEType != imageEditPNGMediaType || got.Model != testImageEditModel {
		t.Fatalf("GenerateImageEdit() = %#v, want decoded PNG from gpt-image-2", got)
	}
}

func testImageEditRequest() *ai.ImageGenerationRequest {
	return &ai.ImageGenerationRequest{
		Prompt:       "clean up the skin",
		Model:        testImageEditModel,
		Size:         "1024x1536",
		Quality:      imageGenerationQualityHigh,
		Moderation:   "low",
		OutputFormat: "png",
		InputImages: []ai.ImageGenerationInputImage{{
			Data:     []byte("previous-image"),
			MIMEType: imageEditPNGMediaType,
		}},
	}
}

func writeImageEditResponse(t *testing.T, w http.ResponseWriter) {
	t.Helper()

	testutil.WriteImageEditCompleted(t, w, "aGVsbG8=", "")
}

func TestGenerateImageEditRejectsProviderStatusWithoutReadingErrorBody(t *testing.T) {
	t.Parallel()

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		http.Error(w, strings.Repeat("private-provider-body", 1024), http.StatusBadRequest)
	}))
	defer server.Close()

	client := newTestClient(t, server.URL+"/v1", "api-key", "gpt-test", reasoningEffortLow, &ClientOptions{
		Timeout:        time.Second,
		BreakerEnabled: false,
	})

	_, err := client.GenerateImageEdit(t.Context(), &ai.ImageGenerationRequest{
		Prompt: "clean up the skin",
		Model:  testImageEditModel,
		InputImages: []ai.ImageGenerationInputImage{{
			Data:     []byte("previous-image"),
			MIMEType: imageEditPNGMediaType,
		}},
	})
	if !ai.IsProviderStatus(err, http.StatusBadRequest) {
		t.Fatalf("GenerateImageEdit() error = %v, want content-free provider status 400", err)
	}

	if strings.Contains(err.Error(), "private-provider-body") {
		t.Fatalf("GenerateImageEdit() leaked provider body: %v", err)
	}
}

func TestGenerateImageEditMapsModerationBlockWithoutLeakingProviderBody(t *testing.T) {
	t.Parallel()

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		w.Header().Set("Content-Type", "application/json")
		w.WriteHeader(http.StatusBadRequest)

		testutil.WriteResponse(t, w, `{"error":{"message":"private-provider-message","type":"image_generation_user_error","code":"moderation_blocked"}}`)
	}))
	defer server.Close()

	client := newTestClient(t, server.URL+"/v1", "api-key", "gpt-test", reasoningEffortLow, &ClientOptions{
		Timeout:        time.Second,
		BreakerEnabled: false,
	})

	_, err := client.GenerateImageEdit(t.Context(), testImageEditRequest())
	if !errors.Is(err, ai.ErrImageGenerationRefused) {
		t.Fatalf("GenerateImageEdit() error = %v, want ErrImageGenerationRefused", err)
	}

	if !ai.IsProviderStatus(err, http.StatusBadRequest) {
		t.Fatalf("GenerateImageEdit() error = %v, want preserved provider status 400", err)
	}

	if strings.Contains(err.Error(), "private-provider-message") {
		t.Fatalf("GenerateImageEdit() leaked provider message: %v", err)
	}
}

func TestGenerateImageEditDoesNotClassifyOversizedProviderErrorBody(t *testing.T) {
	t.Parallel()

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		w.Header().Set("Content-Type", "application/json")
		w.WriteHeader(http.StatusBadRequest)

		body := `{"error":{"message":"` + strings.Repeat("private-provider-body", maxImageAPIErrorResponseBytes) + `","code":"moderation_blocked"}}`
		if _, err := io.WriteString(w, body); err != nil && !errors.Is(err, syscall.EPIPE) && !errors.Is(err, syscall.ECONNRESET) {
			t.Errorf("WriteString() error = %v", err)
		}
	}))
	defer server.Close()

	client := newTestClient(t, server.URL+"/v1", "api-key", "gpt-test", reasoningEffortLow, &ClientOptions{
		Timeout:        time.Second,
		BreakerEnabled: false,
	})

	_, err := client.GenerateImageEdit(t.Context(), testImageEditRequest())
	if errors.Is(err, ai.ErrImageGenerationRefused) {
		t.Fatalf("GenerateImageEdit() error = %v, oversized body must not be classified", err)
	}

	if !ai.IsProviderStatus(err, http.StatusBadRequest) {
		t.Fatalf("GenerateImageEdit() error = %v, want content-free provider status 400", err)
	}

	if strings.Contains(err.Error(), "private-provider-body") {
		t.Fatalf("GenerateImageEdit() leaked provider body: %v", err)
	}
}

func assertImageEditMultipartRequest(t *testing.T, w http.ResponseWriter, r *http.Request) {
	t.Helper()

	if r.URL.Path != "/v1/images/edits" {
		t.Fatalf("path = %q, want /v1/images/edits", r.URL.Path)
	}

	r.Body = http.MaxBytesReader(w, r.Body, 1<<20)
	//nolint:gosec // httptest body는 바로 위 MaxBytesReader로 1MiB 제한된다.
	if err := r.ParseMultipartForm(1 << 20); err != nil {
		t.Fatalf("ParseMultipartForm() error = %v", err)
	}

	assertImageEditFields(t, r)
	assertImageEditFile(t, r)
}

func assertImageEditFields(t *testing.T, r *http.Request) {
	t.Helper()

	for field, want := range map[string]string{
		payloadFieldModel: testImageEditModel,
		"prompt":          "clean up the skin",
		"size":            "1024x1536",
		"quality":         imageGenerationQualityHigh,
		"moderation":      "low",
		"output_format":   "png",
	} {
		if got := r.FormValue(field); got != want {
			t.Fatalf("form %s = %q, want %q", field, got, want)
		}
	}

	if got := r.FormValue("response_format"); got != "" {
		t.Fatalf("form response_format = %q, want empty: gpt-image models reject the parameter with 400", got)
	}

	if got := r.FormValue("stream"); got != "true" {
		t.Fatalf("form stream = %q, want true", got)
	}
}

func assertImageEditFile(t *testing.T, r *http.Request) {
	t.Helper()

	file, header, err := r.FormFile("image")
	if err != nil {
		t.Fatalf("FormFile(image) error = %v", err)
	}

	defer func() {
		if closeErr := file.Close(); closeErr != nil {
			t.Errorf("Close(image) error = %v", closeErr)
		}
	}()

	if got := header.Header.Get("Content-Type"); got != imageEditPNGMediaType {
		t.Fatalf("image Content-Type = %q, want %s", got, imageEditPNGMediaType)
	}

	if got := header.Filename; got != "input.png" {
		t.Fatalf("image filename = %q, want input.png", got)
	}

	data, err := io.ReadAll(file)
	if err != nil {
		t.Fatalf("ReadAll(image) error = %v", err)
	}

	if string(data) != "previous-image" {
		t.Fatalf("image data = %q, want previous-image", data)
	}
}

func TestGenerateImageEditLogsModerationDetails(t *testing.T) {
	t.Parallel()

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		w.Header().Set("Content-Type", "application/json")
		w.WriteHeader(http.StatusBadRequest)

		testutil.WriteResponse(t, w, `{"error":{"message":"private-provider-message","type":"image_generation_user_error","code":"moderation_blocked","moderation_details":{"moderation_stage":"input","categories":["sexual","violence"]}}}`)
	}))
	defer server.Close()

	var logs bytes.Buffer

	client := newTestClient(t, server.URL+"/v1", "api-key", "gpt-test", reasoningEffortLow, &ClientOptions{
		Timeout:        time.Second,
		BreakerEnabled: false,
		Logger:         slog.New(slog.NewTextHandler(&logs, nil)),
	})

	_, err := client.GenerateImageEdit(t.Context(), testImageEditRequest())
	if !errors.Is(err, ai.ErrImageGenerationRefused) {
		t.Fatalf("GenerateImageEdit() error = %v, want ErrImageGenerationRefused", err)
	}

	logged := logs.String()

	for _, want := range []string{"image_edit_moderation_blocked", "moderation_stage=input", "categories=sexual,violence"} {
		if !strings.Contains(logged, want) {
			t.Fatalf("logs = %q, want substring %q", logged, want)
		}
	}

	if strings.Contains(logged, "private-provider-message") {
		t.Fatalf("logs leaked provider message: %q", logged)
	}
}

func TestGenerateImageEditStreamRequiresCompletedEvent(t *testing.T) {
	t.Parallel()

	for name, test := range map[string]struct {
		stream string
		want   error
	}{
		"partial only": {
			stream: "event: image_edit.partial_image\n" + `data: {"type":"image_edit.partial_image","b64_json":"cGFydGlhbA==","partial_image_index":0}` + "\n\n",
			want:   ai.ErrIncompleteImageStream,
		},
		"error event": {
			stream: "event: error\n" + `data: {"type":"error","error":{"code":"server_error","message":"private-provider-message"}}` + "\n\n",
			want:   ai.ErrStreamFailed,
		},
		"moderation error event": {
			stream: "event: error\n" + `data: {"type":"error","error":{"code":"moderation_blocked","message":"private-provider-message"}}` + "\n\n",
			want:   ai.ErrImageGenerationRefused,
		},
		"content policy error event": {
			stream: "event: error\n" + `data: {"type":"error","error":{"code":"image_content_policy_violation","message":"private-provider-message"}}` + "\n\n",
			want:   ai.ErrImageGenerationRefused,
		},
		"untyped moderation error frame": {
			stream: `data: {"error":{"code":"moderation_blocked","message":"private-provider-message"}}` + "\n\n",
			want:   ai.ErrImageGenerationRefused,
		},
		"untyped error frame": {
			stream: `data: {"error":{"code":"server_error","message":"private-provider-message"}}` + "\n\n",
			want:   ai.ErrStreamFailed,
		},
		"oversized event": {
			stream: "event: image_edit.completed\n" + `data: {"type":"image_edit.completed","b64_json":"` + strings.Repeat("A", maxSSEEventBytes) + "\"}\n\n",
			want:   ai.ErrResponseOutputTooLarge,
		},
	} {
		t.Run(name, func(t *testing.T) {
			t.Parallel()

			server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
				w.Header().Set("Content-Type", "text/event-stream")
				testutil.WriteResponse(t, w, test.stream)
			}))
			defer server.Close()

			client := newTestClient(t, server.URL+"/v1", "api-key", "gpt-test", reasoningEffortLow, &ClientOptions{Timeout: time.Second})

			result, err := client.GenerateImageEdit(t.Context(), testImageEditRequest())
			if !errors.Is(err, test.want) || result != nil {
				t.Fatalf("GenerateImageEdit() = (%+v, %v), want %v", result, err, test.want)
			}

			if strings.Contains(err.Error(), "private-provider-message") || strings.Contains(err.Error(), "cGFydGlhbA") {
				t.Fatalf("GenerateImageEdit() leaked provider payload: %v", err)
			}
		})
	}
}

func TestGenerateImageEditKeepsReceiptWhenStreamBreaksAfterCompletion(t *testing.T) {
	t.Parallel()

	completed := "event: image_edit.completed\n" +
		`data: {"type":"image_edit.completed","b64_json":"aGVsbG8=","usage":{"input_tokens":300,"output_tokens":400,"total_tokens":700}}` + "\n\n"

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		w.Header().Set("Content-Type", "text/event-stream")
		testutil.WriteResponse(t, w, completed+completed)
	}))
	defer server.Close()

	client := newTestClient(t, server.URL+"/v1", "api-key", "gpt-test", reasoningEffortLow, &ClientOptions{Timeout: time.Second})

	result, err := client.GenerateImageEdit(t.Context(), testImageEditRequest())
	if !errors.Is(err, ai.ErrMalformedProviderEnvelope) || result == nil || !result.UsageReported || result.Usage.TotalTokens != 700 || len(result.ImageData) != 0 {
		t.Fatalf("GenerateImageEdit() = (%+v, %v), want usage receipt with malformed stream error", result, err)
	}
}

func TestGenerateImageEditRejectsNonStreamResponse(t *testing.T) {
	t.Parallel()

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		w.Header().Set("Content-Type", "application/json")
		testutil.WriteResponse(t, w, `{"data":[{"b64_json":"aGVsbG8="}],"usage":{"input_tokens":1,"output_tokens":1,"total_tokens":2}}`)
	}))
	defer server.Close()

	client := newTestClient(t, server.URL+"/v1", "api-key", "gpt-test", reasoningEffortLow, &ClientOptions{Timeout: time.Second})

	result, err := client.GenerateImageEdit(t.Context(), testImageEditRequest())
	if !errors.Is(err, ai.ErrMalformedProviderEnvelope) || errors.Is(err, ai.ErrIncompleteImageStream) || result != nil {
		t.Fatalf("GenerateImageEdit() = (%+v, %v), want malformed envelope", result, err)
	}
}
