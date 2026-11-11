package openaicompat

import (
	"errors"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
)

func TestCB02FailedImageStreamDoesNotReturnPartialPreview_46d97e36(t *testing.T) {
	state := &imageGenerationStreamState{}

	partialEvent := `{"type":"response.image_generation_call.partial_image","partial_image_b64":"aGVsbG8="}`
	if err := processKnownImageGenerationSSEEvent(state, "response.image_generation_call.partial_image", partialEvent, "png"); err != nil {
		t.Fatalf("partial image event error = %v", err)
	}

	if len(state.partialImageData) == 0 {
		t.Fatal("partial image was not captured into preview field")
	}

	if len(state.imageData) != 0 {
		t.Fatalf("partial preview leaked into final imageData: %q", state.imageData)
	}

	if state.completed {
		t.Fatal("stream marked completed without a response.completed event")
	}
}

func TestCB02CompletedImageStreamReturnsFinalImage_46d97e36(t *testing.T) {
	state := &imageGenerationStreamState{}

	doneEvent := `{"type":"response.output_item.done","item":{"id":"img-1","type":"image_generation_call","status":"completed","result":"aGVsbG8="}}`
	if err := processKnownImageGenerationSSEEvent(state, "response.output_item.done", doneEvent, "png"); err != nil {
		t.Fatalf("output item done event error = %v", err)
	}

	completedEvent := `{"type":"response.completed","response":{"id":"resp-1","model":"gpt-test","status":"completed","output":[{"id":"img-1","type":"image_generation_call","status":"completed","result":"aGVsbG8="}]}}`
	if err := processKnownImageGenerationSSEEvent(state, responseCompletedEventType, completedEvent, "png"); err != nil {
		t.Fatalf("completed event error = %v", err)
	}

	if !state.completed {
		t.Fatal("response.completed did not set completed flag")
	}

	if len(state.imageData) == 0 {
		t.Fatal("final imageData empty after completed terminal event")
	}
}

func TestCodexTerminalImageCallWithoutStatusReturnsFinalImage(t *testing.T) {
	state := &imageGenerationStreamState{}

	doneEvent := `{"type":"response.output_item.done","item":{"id":"img-1","type":"image_generation_call","output_format":"png","result":"aGVsbG8="}}`
	if err := processKnownImageGenerationSSEEvent(state, "response.output_item.done", doneEvent, "png"); err != nil {
		t.Fatalf("output item done event error = %v", err)
	}

	completedEvent := `{"type":"response.completed","response":{"id":"resp-1","model":"gpt-test","status":"completed","output":[{"id":"img-1","type":"image_generation_call","output_format":"png","result":"aGVsbG8="}]}}`
	if err := processKnownImageGenerationSSEEvent(state, responseCompletedEventType, completedEvent, "png"); err != nil {
		t.Fatalf("completed event error = %v", err)
	}

	if !state.completed {
		t.Fatal("response.completed did not set completed flag")
	}

	if got := string(state.imageData); got != testGeneratedImagePayload {
		t.Fatalf("final imageData = %q, want %q", got, testGeneratedImagePayload)
	}
}

func TestCodexNonFinalOutputItemDefersToCompletedResponse(t *testing.T) {
	tests := []struct {
		name string
		item string
	}{
		{
			name: "missing result",
			item: `{"id":"img-1","type":"image_generation_call","output_format":"png"}`,
		},
		{
			name: "in progress without result",
			item: `{"id":"img-1","type":"image_generation_call","status":"in_progress","output_format":"png"}`,
		},
	}

	for _, test := range tests {
		t.Run(test.name, func(t *testing.T) {
			state := &imageGenerationStreamState{}
			doneEvent := `{"type":"response.output_item.done","item":` + test.item + `}`

			if err := processKnownImageGenerationSSEEvent(state, "response.output_item.done", doneEvent, "png"); err != nil {
				t.Fatalf("non-final output item error = %v", err)
			}

			if len(state.imageData) != 0 {
				t.Fatalf("non-final output item populated imageData = %q", state.imageData)
			}

			completedEvent := `{"type":"response.completed","response":{"id":"resp-1","model":"gpt-test","status":"completed","output":[{"id":"img-1","type":"image_generation_call","output_format":"png","result":"aGVsbG8="}]}}`
			if err := processKnownImageGenerationSSEEvent(state, responseCompletedEventType, completedEvent, "png"); err != nil {
				t.Fatalf("completed event error = %v", err)
			}

			if got := string(state.imageData); got != testGeneratedImagePayload {
				t.Fatalf("final imageData = %q, want %q", got, testGeneratedImagePayload)
			}
		})
	}
}

func TestCodexCompletedResponseOwnsImageFinality(t *testing.T) {
	for _, status := range []string{"in_progress", "generating", "provider_completed"} {
		t.Run(status, func(t *testing.T) {
			state := &imageGenerationStreamState{}
			doneEvent := `{"type":"response.output_item.done","item":{"id":"img-1","type":"image_generation_call","status":"` + status + `","output_format":"png","result":"aGVsbG8="}}`

			if err := processKnownImageGenerationSSEEvent(state, "response.output_item.done", doneEvent, "png"); err != nil {
				t.Fatalf("non-final output item error = %v", err)
			}

			if len(state.imageData) != 0 {
				t.Fatalf("non-final output item populated imageData = %q", state.imageData)
			}

			completedEvent := `{"type":"response.completed","response":{"id":"resp-1","model":"gpt-test","status":"completed","output":[{"id":"img-1","type":"image_generation_call","status":"` + status + `","output_format":"png","result":"aGVsbG8="}]}}`
			if err := processKnownImageGenerationSSEEvent(state, responseCompletedEventType, completedEvent, "png"); err != nil {
				t.Fatalf("completed event error = %v", err)
			}

			if got := string(state.imageData); got != testGeneratedImagePayload {
				t.Fatalf("final imageData = %q, want %q", got, testGeneratedImagePayload)
			}
		})
	}
}

func TestCompletedResponseFailedImageCallReturnsNoImage(t *testing.T) {
	state := &imageGenerationStreamState{}
	payload := `{"type":"response.completed","response":{"id":"resp-1","model":"gpt-test","status":"completed","output":[{"id":"img-1","type":"image_generation_call","status":"failed"}]}}`

	err := processKnownImageGenerationSSEEvent(state, responseCompletedEventType, payload, "png")
	if err != nil {
		t.Fatalf("failed image call completion error = %v, want nil", err)
	}

	if !state.completed {
		t.Fatal("failed image call did not complete the response stream")
	}

	if len(state.imageData) != 0 {
		t.Fatalf("failed image call imageData = %q, want empty", state.imageData)
	}
}

func TestCompletedResponseClassifiesImageCallAfterOutputItemImage(t *testing.T) {
	doneEvent := `{"type":"response.output_item.done","item":{"id":"img-1","type":"image_generation_call","status":"completed","result":"aGVsbG8="}}`

	for _, test := range []struct {
		name string
		item string
	}{
		{name: "received result marked failed", item: `{"id":"img-1","type":"image_generation_call","status":"failed","result":"aGVsbG8="}`},
		{name: "different invalid base64", item: `{"id":"img-2","type":"image_generation_call","status":"completed","result":"%%%"}`},
	} {
		t.Run(test.name, func(t *testing.T) {
			state := &imageGenerationStreamState{}

			if err := processKnownImageGenerationSSEEvent(state, "response.output_item.done", doneEvent, "png"); err != nil {
				t.Fatalf("output item done event error = %v", err)
			}

			completedEvent := `{"type":"response.completed","response":{"id":"resp-1","model":"gpt-test","status":"completed","output":[` + test.item + `]}}`

			err := processKnownImageGenerationSSEEvent(state, responseCompletedEventType, completedEvent, "png")
			if !errors.Is(err, ai.ErrMalformedProviderEnvelope) {
				t.Fatalf("completed event error = %v, want %v", err, ai.ErrMalformedProviderEnvelope)
			}
		})
	}
}

func TestCB02IncompleteStreamErrorIsDistinct_46d97e36(t *testing.T) {
	if errors.Is(ai.ErrIncompleteImageStream, ai.ErrNoGeneratedImage) {
		t.Fatal("ErrIncompleteImageStream must be distinct from ErrNoGeneratedImage")
	}
}
