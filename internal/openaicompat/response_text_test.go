package openaicompat

import (
	"errors"
	"fmt"
	"strings"
	"testing"

	sharedllm "github.com/park285/shared-go/v2/pkg/llm"
)

func TestTerminalMessageEvidenceControlsDeltaFallback(t *testing.T) {
	t.Parallel()

	for _, test := range []struct {
		name     string
		output   string
		want     string
		rejected bool
	}{
		{name: "omitted output", want: "delta"},
		{name: "empty incomplete text", output: `[{"type":"message","status":"incomplete","content":[{"type":"output_text","text":""}]}]`, rejected: true},
		{name: "incomplete message", output: `[{"type":"message","status":"incomplete","content":[{"type":"output_text","text":"partial"}]}]`, rejected: true},
		{name: "failed message", output: `[{"type":"message","status":"failed","content":[{"type":"output_text","text":"partial"}]}]`, rejected: true},
		{name: "tool envelope", output: `[{"type":"message","status":"completed","content":[{"type":"output_text","text":"{\"tool_calls\":[]}"}]}]`, rejected: true},
		{name: "omitted message status", output: `[{"type":"message","content":[{"type":"output_text","text":"canonical"}]}]`, want: "canonical"},
		{name: "image only output", output: `[{"type":"image_generation_call","status":"completed","result":"aGVsbG8="}]`, want: "delta"},
		{name: "valid final wins", output: `[{"type":"message","status":"incomplete","content":[{"type":"output_text","text":"partial"}]},{"type":"message","status":"completed","phase":"final_answer","content":[{"type":"output_text","text":"terminal-final"}]}]`, want: "terminal-final"},
	} {
		t.Run(test.name, func(t *testing.T) {
			t.Parallel()

			fields := ""

			if test.output != "" {
				fields = `,"output":` + test.output
			}

			raw := `data: {"type":"response.output_text.delta","delta":"delta"}` + "\n\n" + fmt.Sprintf(`data: {"type":"response.completed","response":{"status":"completed"%s}}`, fields) + "\n\n"
			result, err := newGoldenStreamClient(t).consumeSSEStream(strings.NewReader(raw), "model")

			if test.rejected {
				if !errors.Is(err, sharedllm.ErrOpenAIEmptyOutput) {
					t.Fatalf("terminal error = %v, want rejected message evidence", err)
				}

				return
			}

			if err != nil || result.Text != test.want {
				t.Fatalf("terminal result = %q, %v, want %q", result.Text, err, test.want)
			}
		})
	}
}

func TestImageTerminalPreservesOnlyEligibleText(t *testing.T) {
	t.Parallel()

	for _, test := range []struct{ name, message, want string }{
		{name: "image only", want: "delta"},
		{name: "valid terminal message", message: `,{"type":"message","status":"completed","phase":"final_answer","content":[{"type":"output_text","text":"canonical"}]}`, want: "canonical"},
		{name: "incomplete message", message: `,{"type":"message","status":"incomplete","content":[{"type":"output_text","text":"partial"}]}`},
		{name: "tool envelope", message: `,{"type":"message","status":"completed","content":[{"type":"output_text","text":"{\"tool_calls\":[]}"}]}`},
	} {
		t.Run(test.name, func(t *testing.T) {
			t.Parallel()

			raw := imageSSEEvent("response.output_text.delta", `{"type":"response.output_text.delta","delta":"delta"}`)

			raw += imageSSEEvent(responseCompletedEventType, fmt.Sprintf(`{"type":"response.completed","response":{"id":"response","status":"completed","output":[{"type":"image_generation_call","status":"completed","result":"aGVsbG8="}%s]}}`, test.message))

			state, err := consumeImageSSEForTest(raw)
			if err != nil {
				t.Fatal(err)
			}

			if got := state.text.String(); got != test.want {
				t.Fatalf("image text = %q, want %q", got, test.want)
			}

			if string(state.imageData) != testGeneratedImagePayload {
				t.Fatalf("image data = %q, want hello", state.imageData)
			}
		})
	}
}

func TestImageItemSuppressionSurvivesTextOmittingTerminal(t *testing.T) {
	t.Parallel()

	raw := imageSSEEvent("response.output_text.delta", `{"type":"response.output_text.delta","delta":"stale"}`)

	raw += imageSSEEvent("response.output_item.done", `{"type":"response.output_item.done","item":{"type":"message","status":"completed","content":[{"type":"output_text","text":"{\"tool_calls\":[]}"}]}}`)
	raw += imageSSEEvent("response.output_text.delta", `{"type":"response.output_text.delta","delta":"later"}`)
	raw += imageSSEEvent(responseCompletedEventType, imageCompletedPayload)

	state, err := consumeImageSSEForTest(raw)
	if err != nil {
		t.Fatal(err)
	}

	if got := state.text.String(); got != "" {
		t.Fatalf("suppressed image message became %q, want no text", got)
	}

	if len(state.imageData) == 0 {
		t.Fatal("valid final image was discarded")
	}
}
