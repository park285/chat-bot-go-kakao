package cliproxy

import (
	"fmt"
	"strings"
	"testing"
)

func runGoldenSSE(t *testing.T, client *Client, raw string, onFirstToken FirstTokenFunc) (CompletionResult, error) {
	t.Helper()

	result, err := client.consumeSSEStream(strings.NewReader(raw), "requested-model", onFirstToken)
	if err != nil {
		return CompletionResult{}, fmt.Errorf("consume golden sse: %w", err)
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
		"event: response.completed",
		`data: {"type":"response.completed","response":{"model":"gpt-5.5-final","usage":{"input_tokens":12,"output_tokens":5,"total_tokens":17}}}`,
		"",
	}, "\n")

	tokenCalls := 0

	result, err := runGoldenSSE(t, client, raw, func() { tokenCalls++ })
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

	if tokenCalls != 1 {
		t.Fatalf("onFirstToken called %d times, want exactly 1", tokenCalls)
	}
}

func TestConsumeSSEStreamTrimsTextAndFallsBackToRequestedModel(t *testing.T) {
	client := newGoldenStreamClient(t)

	raw := strings.Join([]string{
		goldenDeltaEventLine,
		`data: {"type":"response.output_text.delta","delta":"  spaced  "}`,
		"",
		"event: response.completed",
		`data: {"type":"response.completed","response":{"usage":{"input_tokens":1,"output_tokens":1,"total_tokens":2}}}`,
		"",
	}, "\n")

	result, err := runGoldenSSE(t, client, raw, nil)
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
		"event: response.completed",
		`data: {"type":"response.completed","response":{"model":"gpt-test"}}`,
		"",
		"data: [DONE]",
		"",
	}, "\n")

	result, err := runGoldenSSE(t, client, raw, nil)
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
		"event: response.completed",
		`data: {"type":"response.completed","response":{"model":"gpt-test"}}`,
		"",
	}, "\n")

	result, err := runGoldenSSE(t, client, raw, nil)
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

	err := client.processSSEEvent(state, "response.output_text.delta", []string{"{not json"}, nil)
	if err == nil {
		t.Fatal("processSSEEvent(invalid delta) error = nil, want error")
	}
}

func TestProcessSSEEventEmptyDataIsNoop(t *testing.T) {
	client := newGoldenStreamClient(t)

	state := &sseStreamState{}

	if err := client.processSSEEvent(state, "response.output_text.delta", nil, nil); err != nil {
		t.Fatalf("processSSEEvent(no data) error = %v, want nil", err)
	}

	if state.buf.Len() != 0 {
		t.Fatalf("buf length = %d, want 0 after no-op", state.buf.Len())
	}
}
