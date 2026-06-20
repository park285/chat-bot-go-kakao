package cliproxy

import (
	"errors"
	"strings"
	"testing"
)

func TestCB03gStreamErrorEventTreatedAsFailure_77d00ed6(t *testing.T) {
	client := newGoldenStreamClient(t)

	raw := strings.Join([]string{
		goldenDeltaEventLine,
		`data: {"type":"response.output_text.delta","delta":"partial"}`,
		"",
		"event: response.error",
		`data: {"type":"response.error","error":{"message":"backend exploded"}}`,
		"",
	}, "\n")

	_, err := runGoldenSSE(t, client, raw, nil)
	if !errors.Is(err, ErrStreamFailed) {
		t.Fatalf("error = %v, want ErrStreamFailed for response.error event", err)
	}
}

func TestCB03gIncompleteStreamWithoutCompletedIsFailure_77d00ed6(t *testing.T) {
	client := newGoldenStreamClient(t)

	raw := strings.Join([]string{
		goldenDeltaEventLine,
		`data: {"type":"response.output_text.delta","delta":"partial buffer"}`,
		"",
		"data: [DONE]",
		"",
	}, "\n")

	_, err := runGoldenSSE(t, client, raw, nil)
	if !errors.Is(err, ErrStreamIncomplete) {
		t.Fatalf("error = %v, want ErrStreamIncomplete when response.completed is absent", err)
	}
}

func TestCB03gCompletedStreamSucceeds_77d00ed6(t *testing.T) {
	client := newGoldenStreamClient(t)

	raw := strings.Join([]string{
		goldenDeltaEventLine,
		`data: {"type":"response.output_text.delta","delta":"final answer"}`,
		"",
		"event: response.completed",
		`data: {"type":"response.completed","response":{"model":"gpt-test"}}`,
		"",
	}, "\n")

	result, err := runGoldenSSE(t, client, raw, nil)
	if err != nil {
		t.Fatalf("completed stream error = %v", err)
	}

	if result.Text != "final answer" {
		t.Fatalf("Text = %q, want final answer", result.Text)
	}
}
