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

func TestCB03gDoneBeforeTerminalIsMalformed_77d00ed6(t *testing.T) {
	client := newGoldenStreamClient(t)

	raw := strings.Join([]string{
		goldenDeltaEventLine,
		`data: {"type":"response.output_text.delta","delta":"partial buffer"}`,
		"",
		goldenDoneDataLine,
		"",
	}, "\n")

	_, err := runGoldenSSE(t, client, raw, nil)
	if !errors.Is(err, ErrMalformedProviderEnvelope) {
		t.Fatalf("error = %v, want ErrMalformedProviderEnvelope when [DONE] precedes a terminal event", err)
	}
}

func TestCB03gCompletedStreamSucceeds_77d00ed6(t *testing.T) {
	client := newGoldenStreamClient(t)

	raw := strings.Join([]string{
		goldenDeltaEventLine,
		`data: {"type":"response.output_text.delta","delta":"final answer"}`,
		"",
		goldenCompletedEventLine,
		goldenCompletedDataLine,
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
