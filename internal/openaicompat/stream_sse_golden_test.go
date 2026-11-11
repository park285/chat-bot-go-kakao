package openaicompat

import (
	"fmt"
	"strings"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
)

func runGoldenSSE(t *testing.T, client *Client, raw string) (ai.CompletionResult, error) {
	t.Helper()

	result, err := client.consumeSSEStream(strings.NewReader(raw), "requested-model")
	if err != nil {
		return ai.CompletionResult{}, fmt.Errorf("consume golden sse: %w", err)
	}

	return result, nil
}

func TestConsumeSSEStreamAggregatesDeltasAndUsage(t *testing.T) {
	client := newGoldenStreamClient(t)

	raw := strings.Join([]string{
		goldenDeltaEventLine,
		`data: {"type":"response.output_text.delta","delta":"Hel"}`,
		"",
		goldenDeltaEventLine,
		`data: {"type":"response.output_text.delta","delta":"lo!"}`,
		"",
		goldenCompletedEventLine,
		`data: {"type":"response.completed","response":{"model":"gpt-5.5-final","usage":{"input_tokens":12,"output_tokens":5,"total_tokens":17}}}`,
		"",
	}, "\n")

	result, err := runGoldenSSE(t, client, raw)
	if err != nil {
		t.Fatalf("consumeSSEStream error = %v", err)
	}

	if result.Text != "Hello!" {
		t.Fatalf("Text = %q, want %q", result.Text, "Hello!")
	}

	if result.Model != "gpt-5.5-final" {
		t.Fatalf("Model = %q, want completed model", result.Model)
	}

	if result.Usage.InputTokens != 12 || result.Usage.OutputTokens != 5 || result.Usage.TotalTokens != 17 {
		t.Fatalf("Usage = %#v, want input=12 output=5 total=17", result.Usage)
	}
}

func TestConsumeSSEStreamTrimsTextAndFallsBackToRequestedModel(t *testing.T) {
	client := newGoldenStreamClient(t)

	raw := strings.Join([]string{
		goldenDeltaEventLine,
		`data: {"type":"response.output_text.delta","delta":"  spaced  "}`,
		"",
		goldenCompletedEventLine,
		`data: {"type":"response.completed","response":{"usage":{"input_tokens":1,"output_tokens":1,"total_tokens":2}}}`,
		"",
	}, "\n")

	result, err := runGoldenSSE(t, client, raw)
	if err != nil {
		t.Fatalf("consumeSSEStream error = %v", err)
	}

	if result.Text != "spaced" {
		t.Fatalf("Text = %q, want trimmed %q", result.Text, "spaced")
	}

	if result.Model != "requested-model" {
		t.Fatalf("Model = %q, want fallback to requested model", result.Model)
	}
}

func TestConsumeSSEStreamHandlesDoneSentinelAndOpaqueEvents(t *testing.T) {
	client := newGoldenStreamClient(t)

	raw := strings.Join([]string{
		"event: response.created",
		`data: {"type":"response.created","response":{"id":"resp_1"}}`,
		"",
		goldenDeltaEventLine,
		`data: {"type":"response.output_text.delta","delta":"ok"}`,
		"",
		goldenCompletedEventLine,
		goldenCompletedDataLine,
		"",
		goldenDoneDataLine,
		"",
	}, "\n")

	result, err := runGoldenSSE(t, client, raw)
	if err != nil {
		t.Fatalf("consumeSSEStream error = %v", err)
	}

	if result.Text != "ok" {
		t.Fatalf("Text = %q, want %q", result.Text, "ok")
	}
}

func TestConsumeSSEStreamIgnoresOpaqueEventWithNonStringDelta(t *testing.T) {
	client := newGoldenStreamClient(t)

	raw := strings.Join([]string{
		"event: response.custom.delta",
		`data: {"type":"response.custom.delta","delta":{"index":1}}`,
		"",
		goldenDeltaEventLine,
		`data: {"type":"response.output_text.delta","delta":"ok"}`,
		"",
		goldenCompletedEventLine,
		goldenCompletedDataLine,
		"",
	}, "\n")

	result, err := runGoldenSSE(t, client, raw)
	if err != nil {
		t.Fatalf("consumeSSEStream error = %v", err)
	}

	if result.Text != "ok" {
		t.Fatalf("Text = %q, want %q", result.Text, "ok")
	}
}

func TestConsumeSSEStreamMultiLineDataJoined(t *testing.T) {
	client := newGoldenStreamClient(t)

	raw := strings.Join([]string{
		goldenDeltaEventLine,
		`data: {"type":"response.output_text.delta",`,
		`data: "delta":"joined"}`,
		"",
		goldenCompletedEventLine,
		goldenCompletedDataLine,
		"",
	}, "\n")

	result, err := runGoldenSSE(t, client, raw)
	if err != nil {
		t.Fatalf("consumeSSEStream error = %v", err)
	}

	if result.Text != "joined" {
		t.Fatalf("Text = %q, want joined multi-line data %q", result.Text, "joined")
	}
}

func TestProcessSSEEventInvalidDeltaJSON(t *testing.T) {
	client := newGoldenStreamClient(t)

	state := &sseStreamState{}

	err := client.processSSEEvent(state, "response.output_text.delta", []string{"{not json"})
	if err == nil {
		t.Fatal("processSSEEvent(invalid delta) error = nil, want error")
	}
}

func TestProcessSSEEventRejectsOpaqueEventWithOutOfRangeNumber(t *testing.T) {
	client := newGoldenStreamClient(t)

	err := client.processSSEEvent(&sseStreamState{}, "", []string{`{"type":"response.in_progress","n":1e400}`})
	if err == nil {
		t.Fatal("processSSEEvent(out-of-range opaque number) error = nil, want error")
	}
}

func TestProcessSSEEventEmptyDataIsNoop(t *testing.T) {
	client := newGoldenStreamClient(t)

	state := &sseStreamState{}

	if err := client.processSSEEvent(state, "response.output_text.delta", nil); err != nil {
		t.Fatalf("processSSEEvent(no data) error = %v, want nil", err)
	}

	if state.buf.Len() != 0 {
		t.Fatalf("buf length = %d, want 0 after no-op", state.buf.Len())
	}
}
