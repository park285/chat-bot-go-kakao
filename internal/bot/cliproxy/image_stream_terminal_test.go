package cliproxy

import (
	"errors"
	"net/http"
	"net/http/httptest"
	"strings"
	"testing"
)

const imageCompletedPayload = `{"type":"response.completed","response":{"id":"resp-1","model":"gpt-test","status":"completed","output":[{"id":"img-1","type":"image_generation_call","status":"completed","result":"aGVsbG8="}]}}`

func TestImageGenerationSSERejectsInvalidTerminalOrdering(t *testing.T) {
	completed := imageSSEEvent("response.completed", imageCompletedPayload)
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
	}
	for _, test := range tests {
		t.Run(test.name, func(t *testing.T) {
			_, err := consumeImageSSEForTest(test.raw)
			if !errors.Is(err, ErrMalformedProviderEnvelope) {
				t.Fatalf("error = %v, want ErrMalformedProviderEnvelope", err)
			}
		})
	}
}

func TestImageGenerationSSERejectsHeaderBodyTypeMismatch(t *testing.T) {
	raw := imageSSEEvent("response.output_text.delta", imageCompletedPayload)

	_, err := consumeImageSSEForTest(raw)
	if !errors.Is(err, ErrMalformedProviderEnvelope) {
		t.Fatalf("error = %v, want ErrMalformedProviderEnvelope", err)
	}
}

func TestImageGenerationSSEFailureErrorIsContentFree(t *testing.T) {
	const providerSecret = "provider-secret-must-not-escape"
	raw := imageSSEEvent("response.error", `{"type":"response.error","error":{"message":"`+providerSecret+`"}}`)

	_, err := consumeImageSSEForTest(raw)
	if !errors.Is(err, ErrStreamFailed) {
		t.Fatalf("error = %v, want ErrStreamFailed", err)
	}
	if strings.Contains(err.Error(), providerSecret) {
		t.Fatalf("error leaked provider payload: %v", err)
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
			raw:  imageSSEEvent("response.completed", `{"type":"response.completed","response":{"id":"resp-1","model":"gpt-test","status":"completed","output":[{"id":"msg-1","type":"message","status":"completed","role":"assistant","content":[{"type":"output_text","text":"`+oversize+`","annotations":[]}]},{"id":"img-1","type":"image_generation_call","status":"completed","result":"aGVsbG8="}]}}`),
		},
	}
	for _, test := range tests {
		t.Run(test.name, func(t *testing.T) {
			_, err := consumeImageSSEForTest(test.raw)
			if !errors.Is(err, ErrMalformedProviderEnvelope) {
				t.Fatalf("error = %v, want ErrMalformedProviderEnvelope", err)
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
	if !errors.Is(err, ErrMalformedProviderEnvelope) {
		t.Fatalf("error = %v, want ErrMalformedProviderEnvelope", err)
	}
}

func TestImageGenerationSSECompletedThenDoneSucceeds(t *testing.T) {
	raw := imageSSEEvent("response.completed", imageCompletedPayload) + "data: [DONE]\n\n"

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
		_, _ = w.Write([]byte(providerSecret))
	}))
	defer server.Close()

	client := &Client{
		streamHTTP: server.Client(),
		baseURL:    server.URL,
		apiKey:     "test-key",
	}

	t.Run("text", func(t *testing.T) {
		_, err := client.runStream(t.Context(), nil, "gpt-test", nil)
		assertContentFreeStatusError(t, err, providerSecret)
	})

	t.Run("image", func(t *testing.T) {
		_, err := client.runImageGenerationStream(t.Context(), nil, "gpt-test", "png")
		assertContentFreeStatusError(t, err, providerSecret)
	})
}

func consumeImageSSEForTest(raw string) (*imageGenerationStreamState, error) {
	client := &Client{}

	return client.consumeImageGenerationSSEStream(strings.NewReader(raw), "gpt-test", "png")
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
