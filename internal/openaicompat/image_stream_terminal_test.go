package openaicompat

import (
	"errors"
	"fmt"
	"io"
	"net/http"
	"net/http/httptest"
	"strings"
	"sync"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/testutil"
)

const imageCompletedPayload = `{"type":"response.completed","response":{"id":"resp-1","model":"gpt-test","status":"completed","output":[{"id":"img-1","type":"image_generation_call","status":"completed","result":"aGVsbG8="}]}}`

func TestImageGenerationSSERejectsInvalidTerminalOrdering(t *testing.T) {
	completed := imageSSEEvent(responseCompletedEventType, imageCompletedPayload)
	delta := imageSSEEvent("response.output_text.delta", `{"type":"response.output_text.delta","delta":"late"}`)
	outputItem := imageSSEEvent("response.output_item.done", `{"type":"response.output_item.done","item":{"id":"img-2","type":"image_generation_call","status":"completed","result":"d29ybGQ="}}`)
	done := "data: [DONE]\n\n"

	tests := []struct {
		name string
		raw  string
	}{
		{name: "done before terminal", raw: done},
		{name: "duplicate done", raw: completed + done + done},
		{name: "duplicate completed", raw: completed + completed},
		{name: "delta after completed", raw: completed + delta},
		{name: "output item after completed", raw: completed + outputItem},
		{name: "semantic header on done", raw: completed + "event: response.failed\ndata: [DONE]\n\n"},
	}
	for _, test := range tests {
		t.Run(test.name, func(t *testing.T) {
			_, err := consumeImageSSEForTest(test.raw)
			if !errors.Is(err, ai.ErrMalformedProviderEnvelope) {
				t.Fatalf("error = %v, want ErrMalformedProviderEnvelope", err)
			}
		})
	}
}

func TestImageGenerationSSERejectsHeaderBodyTypeMismatch(t *testing.T) {
	raw := imageSSEEvent("response.output_text.delta", imageCompletedPayload)

	_, err := consumeImageSSEForTest(raw)
	if !errors.Is(err, ai.ErrMalformedProviderEnvelope) {
		t.Fatalf("error = %v, want ErrMalformedProviderEnvelope", err)
	}
}

func TestImageGenerationSSEFailureErrorsAreContentFree(t *testing.T) {
	const providerSecret = "provider-secret-must-not-escape"

	for _, eventType := range []string{bareErrorEventType, "response.error", "response.failed", "response.incomplete"} {
		t.Run(eventType, func(t *testing.T) {
			raw := imageSSEEvent(eventType, `{"type":"`+eventType+`","error":{"message":"`+providerSecret+`"}}`)

			_, err := consumeImageSSEForTest(raw)
			if !errors.Is(err, ai.ErrStreamFailed) {
				t.Fatalf("error = %v, want ErrStreamFailed", err)
			}

			if strings.Contains(err.Error(), providerSecret) {
				t.Fatalf("error leaked provider payload: %v", err)
			}
		})
	}
}

func TestImageGenerationSSEFailureDescribesProviderCodeLikeText(t *testing.T) {
	const providerSecret = "provider-secret-must-not-escape"

	for _, test := range []struct {
		name      string
		eventType string
		payload   string
		want      string
	}{
		{name: "bare code", eventType: bareErrorEventType, payload: `{"type":"error","code":"server_error","message":"` + providerSecret + `"}`, want: "error (server_error)"},
		{name: "nested code", eventType: "response.failed", payload: `{"type":"response.failed","error":{"code":"rate_limit_exceeded","message":"` + providerSecret + `"}}`, want: "response.failed (rate_limit_exceeded)"},
		{name: "incomplete reason", eventType: "response.incomplete", payload: `{"type":"response.incomplete","response":{"incomplete_details":{"reason":"max_output_tokens"}}}`, want: "response.incomplete (max_output_tokens)"},
		{name: "free text code", eventType: "response.error", payload: `{"type":"response.error","code":"` + providerSecret + ` sk-abc"}`, want: "response.error"},
	} {
		t.Run(test.name, func(t *testing.T) {
			raw := imageSSEEvent(test.eventType, test.payload)
			_, imageErr := consumeImageSSEForTest(raw)
			_, textErr := runGoldenSSE(t, newGoldenStreamClient(t), raw)

			for path, err := range map[string]error{"image": imageErr, "text": textErr} {
				if !errors.Is(err, ai.ErrStreamFailed) {
					t.Fatalf("%s error = %v, want ErrStreamFailed", path, err)
				}

				if want := ai.ErrStreamFailed.Error() + ": " + test.want; !strings.HasSuffix(err.Error(), want) {
					t.Fatalf("%s error = %q, want suffix %q", path, err, want)
				}

				if strings.Contains(err.Error(), providerSecret) {
					t.Fatalf("%s error leaked provider payload: %v", path, err)
				}
			}
		})
	}
}

func TestGenerateImageStatusErrorKeepsSanitizedRequestID(t *testing.T) {
	t.Parallel()

	const providerSecret = "provider-secret-must-not-escape"

	for _, test := range []struct {
		name      string
		requestID string
		want      string
	}{
		{name: "token request id", requestID: "req_image123", want: "image generation streaming status 400 request_id=req_image123"},
		{name: "unsafe request id", requestID: providerSecret + " injected", want: "image generation streaming status 400"},
	} {
		t.Run(test.name, func(t *testing.T) {
			t.Parallel()

			server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
				w.Header().Set("Content-Type", "application/json")
				w.Header().Set("X-Request-Id", test.requestID)
				w.WriteHeader(http.StatusBadRequest)
				testutil.WriteResponse(t, w, `{"error":{"message":"`+providerSecret+`","type":"invalid_request_error","code":"unknown_parameter"}}`)
			}))
			defer server.Close()

			client := newTestClient(t, server.URL+"/v1", "test-key", "gpt-test", "", &ClientOptions{Timeout: time.Second})

			image, err := client.GenerateImage(t.Context(), &ai.ImageGenerationRequest{Prompt: "draw", Model: "gpt-test"})
			if image != nil || !ai.IsProviderStatus(err, http.StatusBadRequest) {
				t.Fatalf("GenerateImage() = (%v, %v), want status 400 without image", image, err)
			}

			if !strings.HasSuffix(err.Error(), test.want) {
				t.Fatalf("GenerateImage() error = %q, want suffix %q", err, test.want)
			}

			if strings.Contains(err.Error(), providerSecret) {
				t.Fatalf("GenerateImage() error leaked provider payload: %v", err)
			}
		})
	}
}

func TestGenerateImageRejectsBareErrorBeforeEOFOrCompletion(t *testing.T) {
	t.Parallel()

	failure := imageSSEEvent(bareErrorEventType, `{"type":"error","code":"server_error","message":"provider-body-canary"}`)
	completed := imageSSEEvent(responseCompletedEventType, imageCompletedPayload)

	for _, test := range []struct {
		name string
		raw  string
	}{
		{name: "failure then EOF", raw: failure},
		{name: "failure then completed image", raw: failure + completed},
	} {
		t.Run(test.name, func(t *testing.T) {
			t.Parallel()

			server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
				w.Header().Set("Content-Type", "text/event-stream")
				testutil.WriteResponse(t, w, test.raw)
			}))
			defer server.Close()

			client := newTestClient(t, server.URL+"/v1", "test-key", "gpt-test", "", &ClientOptions{Timeout: time.Second})
			image, err := client.GenerateImage(t.Context(), &ai.ImageGenerationRequest{Prompt: "draw", Model: "gpt-test"})

			if !errors.Is(err, ai.ErrStreamFailed) || image != nil {
				t.Fatalf("GenerateImage() = (%v, %v), want terminal failure without image", image, err)
			}

			if errors.Is(err, ai.ErrIncompleteImageStream) || errors.Is(err, ai.ErrNoGeneratedImage) {
				t.Fatalf("provider failure changed to a no-image outcome: %v", err)
			}

			if strings.Contains(err.Error(), "provider-body-canary") {
				t.Fatal("provider failure leaked its body")
			}
		})
	}
}

func TestImageGenerationBareErrorStopsReadingImmediately(t *testing.T) {
	t.Parallel()

	body := newBlockingProviderStatusBody()

	testutil.CloseOnCleanup(t, "terminal image stream", body.Close)

	failure := imageSSEEvent(bareErrorEventType, `{"type":"error","code":"server_error"}`)
	stream := io.MultiReader(strings.NewReader(failure), body)
	result := make(chan error, 1)
	client := &Client{}

	go func() {
		_, err := client.consumeImageGenerationSSEStream(stream, "gpt-test", "png")
		result <- err
	}()

	select {
	case err := <-result:
		if !errors.Is(err, ai.ErrStreamFailed) {
			t.Fatalf("stream error = %v, want ErrStreamFailed", err)
		}
	case <-body.readStarted:
		if err := body.Close(); err != nil {
			t.Errorf("close terminal image stream: %v", err)
		}

		t.Fatalf("read beyond terminal error; error after release = %v", <-result)
	case <-time.After(time.Second):
		if err := body.Close(); err != nil {
			t.Errorf("close terminal image stream: %v", err)
		}

		t.Fatalf("terminal error did not finish; error after release = %v", <-result)
	}
}

func TestImageGenerationSSEBoundsAccumulatedText(t *testing.T) {
	oversize := strings.Repeat("a", maxTextStreamBytes+1)
	tests := []struct {
		name string
		raw  string
	}{
		{
			name: "delta",
			raw:  imageSSEEvent("response.output_text.delta", `{"type":"response.output_text.delta","delta":"`+oversize+`"}`),
		},
		{
			name: "completed response fallback",
			raw:  imageSSEEvent(responseCompletedEventType, `{"type":"response.completed","response":{"id":"resp-1","model":"gpt-test","status":"completed","output":[{"id":"msg-1","type":"message","status":"completed","role":"assistant","content":[{"type":"output_text","text":"`+oversize+`","annotations":[]}]},{"id":"img-1","type":"image_generation_call","status":"completed","result":"aGVsbG8="}]}}`),
		},
	}

	for _, test := range tests {
		t.Run(test.name, func(t *testing.T) {
			_, err := consumeImageSSEForTest(test.raw)
			if !errors.Is(err, ai.ErrResponseOutputTooLarge) {
				t.Fatalf("error = %v, want ErrResponseOutputTooLarge", err)
			}
		})
	}
}

func TestImageGenerationSSEBoundsRetainedDataLines(t *testing.T) {
	var raw strings.Builder

	raw.WriteString("event: response.output_text.delta\n")

	for range maxSSEEventDataLines + 1 {
		raw.WriteString("data: {\"type\":\"response.output_text.delta\",\"delta\":\"a\"}\n")
	}

	_, err := consumeImageSSEForTest(raw.String())
	if !errors.Is(err, ai.ErrMalformedProviderEnvelope) {
		t.Fatalf("error = %v, want ErrMalformedProviderEnvelope", err)
	}
}

func TestImageGenerationSSERejectsSingleLineScannerOverflow(t *testing.T) {
	const providerData = "QUJD"

	raw := "event: response.image_generation_call.partial_image\n" +
		`data: {"type":"response.image_generation_call.partial_image","partial_image_b64":"` +
		strings.Repeat(providerData, maxSSEScannerLineSize/len(providerData)+1) + `"}` +
		"\n\n"

	_, err := consumeImageSSEForTest(raw)
	if err == nil {
		t.Fatal("error = nil, want scanner overflow error")
	}

	if strings.Contains(err.Error(), providerData) {
		t.Fatalf("error leaked provider payload: %v", err)
	}
}

func TestImageGenerationSSEDoesNotAccumulateDecodedImageEvents(t *testing.T) {
	raw := imageSSEEvent(
		"response.image_generation_call.partial_image",
		`{"type":"response.image_generation_call.partial_image","partial_image_b64":"Zmlyc3QtcHJldmlldw=="}`,
	) + imageSSEEvent(
		"response.image_generation_call.partial_image",
		`{"type":"response.image_generation_call.partial_image","partial_image_b64":"eA=="}`,
	) + imageSSEEvent(
		"response.output_item.done",
		`{"type":"response.output_item.done","item":{"id":"img-1","type":"image_generation_call","status":"completed","result":"Zmlyc3QtaW1hZ2U="}}`,
	) + imageSSEEvent(
		"response.output_item.done",
		`{"type":"response.output_item.done","item":{"id":"img-2","type":"image_generation_call","status":"completed","result":"eQ=="}}`,
	)

	state, err := consumeImageSSEForTest(raw)
	if err != nil {
		t.Fatalf("consume image stream error = %v", err)
	}

	if got, want := string(state.partialImageData), "x"; got != want {
		t.Fatalf("partial image data = %q, want latest value %q", got, want)
	}

	if got, want := string(state.imageData), "y"; got != want {
		t.Fatalf("final image data = %q, want latest value %q", got, want)
	}
}

func TestImageGenerationSSECompletedThenDoneSucceeds(t *testing.T) {
	raw := imageSSEEvent(responseCompletedEventType, imageCompletedPayload) + "data: [DONE]\n\n"

	state, err := consumeImageSSEForTest(raw)
	if err != nil {
		t.Fatalf("consume image stream error = %v", err)
	}

	if !state.completed || !state.done {
		t.Fatalf("state = %#v, want completed and done", state)
	}

	if string(state.imageData) != "hello" {
		t.Fatalf("image data = %q, want hello", state.imageData)
	}
}

func TestStreamingStatusErrorsExcludeProviderBody(t *testing.T) {
	const providerSecret = "provider-secret-must-not-escape"

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		w.WriteHeader(http.StatusBadGateway)

		testutil.WriteResponse(t, w, providerSecret)
	}))

	defer server.Close()

	client := &Client{
		streamHTTP: server.Client(),
		baseURL:    server.URL,
		apiKey:     "test-key",
	}

	t.Run("text", func(t *testing.T) {
		textClient := newTestClient(t, server.URL+"/v1", "test-key", "gpt-test", "", &ClientOptions{Timeout: time.Second})

		_, err := textClient.runStream(t.Context(), &ai.CompletionRequest{DisableRetries: true}, nil, "gpt-test")
		assertContentFreeStatusError(t, err, providerSecret)
	})

	t.Run("image", func(t *testing.T) {
		_, err := client.runImageGenerationStream(t.Context(), nil, "gpt-test", "png")
		assertContentFreeStatusError(t, err, providerSecret)
	})
}

func TestStreamingStatusErrorsReturnWithoutReadingProviderBody(t *testing.T) {
	tests := []struct {
		name      string
		operation string
		run       func(*Client) error
	}{
		{
			name:      "image",
			operation: "image generation streaming",
			run: func(client *Client) error {
				_, err := client.runImageGenerationStream(t.Context(), nil, "gpt-test", "png")
				if err != nil {
					return fmt.Errorf("run image status stream: %w", err)
				}

				return nil
			},
		},
	}

	for _, test := range tests {
		t.Run(test.name, func(t *testing.T) {
			body := newBlockingProviderStatusBody()
			client := &Client{
				streamHTTP: &http.Client{Transport: providerStatusTestTransport{body: body}},
				baseURL:    "https://provider.test",
				apiKey:     "test-key",
			}
			result := make(chan error, 1)

			go func() {
				result <- test.run(client)
			}()

			select {
			case err := <-result:
				if err == nil {
					t.Fatal("error = nil, want non-success status error")
				}

				if got, want := err.Error(), test.operation+" status 502"; !strings.HasSuffix(got, want) {
					t.Fatalf("error = %q, want %q", got, want)
				}

				select {
				case <-body.readStarted:
					t.Fatal("read provider status body")
				default:
				}
			case <-time.After(100 * time.Millisecond):
				if err := body.Close(); err != nil {
					t.Errorf("Close() error = %v", err)
				}

				t.Fatalf("non-success status did not return without reading provider body; result after Close = %v", <-result)
			}
		})
	}
}

func consumeImageSSEForTest(raw string) (*imageGenerationStreamState, error) {
	client := &Client{}

	state, err := client.consumeImageGenerationSSEStream(strings.NewReader(raw), "gpt-test", "png")
	if err != nil {
		return nil, fmt.Errorf("consume image SSE for test: %w", err)
	}

	return state, nil
}

func imageSSEEvent(eventType, payload string) string {
	return "event: " + eventType + "\ndata: " + payload + "\n\n"
}

func assertContentFreeStatusError(t *testing.T, err error, providerSecret string) {
	t.Helper()

	if err == nil {
		t.Fatal("error = nil, want non-success status error")
	}

	if strings.Contains(err.Error(), providerSecret) {
		t.Fatalf("error leaked provider payload: %v", err)
	}

	if !strings.Contains(err.Error(), "502") {
		t.Fatalf("error = %v, want status code", err)
	}
}

type providerStatusTestTransport struct {
	body io.ReadCloser
}

func (transport providerStatusTestTransport) RoundTrip(*http.Request) (*http.Response, error) {
	return &http.Response{
		StatusCode: http.StatusBadGateway,
		Header:     make(http.Header),
		Body:       transport.body,
	}, nil
}

type blockingProviderStatusBody struct {
	readStarted chan struct{}
	release     chan struct{}
	closeOnce   sync.Once
}

func newBlockingProviderStatusBody() *blockingProviderStatusBody {
	return &blockingProviderStatusBody{
		readStarted: make(chan struct{}, 1),
		release:     make(chan struct{}),
	}
}

func (body *blockingProviderStatusBody) Read([]byte) (int, error) {
	select {
	case body.readStarted <- struct{}{}:
	default:
	}

	<-body.release

	return 0, errors.New("provider-controlled-read-error")
}

func (body *blockingProviderStatusBody) Close() error {
	body.closeOnce.Do(func() {
		close(body.release)
	})

	return nil
}
