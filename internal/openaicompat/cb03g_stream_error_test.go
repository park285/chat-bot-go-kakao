package openaicompat

import (
	"errors"
	"strings"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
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

	_, err := runGoldenSSE(t, client, raw)
	if !errors.Is(err, ai.ErrStreamFailed) {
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

	_, err := runGoldenSSE(t, client, raw)
	if !errors.Is(err, ai.ErrMalformedProviderEnvelope) {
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

	result, err := runGoldenSSE(t, client, raw)
	if err != nil {
		t.Fatalf("completed stream error = %v", err)
	}

	if result.Text != "final answer" {
		t.Fatalf("Text = %q, want final answer", result.Text)
	}
}

func TestCB03gBareErrorEventTreatedAsFailure_77d00ed6(t *testing.T) {
	client := newGoldenStreamClient(t)

	raw := strings.Join([]string{
		goldenDeltaEventLine,
		`data: {"type":"response.output_text.delta","delta":"partial"}`,
		"",
		"event: error",
		`data: {"type":"error","code":"credit_balance_exhausted","message":"You have no credits remaining.","sequence_number":0}`,
		"",
	}, "\n")

	_, err := runGoldenSSE(t, client, raw)
	if !errors.Is(err, ai.ErrStreamFailed) {
		t.Fatalf("error = %v, want ErrStreamFailed for bare error event", err)
	}

	if !strings.Contains(err.Error(), "credit_balance_exhausted") {
		t.Fatalf("error = %v, want upstream code in message", err)
	}

	if strings.Contains(err.Error(), "You have no credits remaining.") {
		t.Fatalf("error = %q, must not include provider-controlled message", err)
	}
}

func TestCB03gNestedErrorEventSurfacesReason_77d00ed6(t *testing.T) {
	client := newGoldenStreamClient(t)

	raw := strings.Join([]string{
		"event: response.error",
		`data: {"type":"response.error","error":{"code":"server_error","message":"backend exploded"}}`,
		"",
	}, "\n")

	_, err := runGoldenSSE(t, client, raw)
	if !errors.Is(err, ai.ErrStreamFailed) {
		t.Fatalf("error = %v, want ErrStreamFailed", err)
	}

	if !strings.Contains(err.Error(), "server_error") {
		t.Fatalf("error = %v, want nested code in error", err)
	}

	if strings.Contains(err.Error(), "backend exploded") {
		t.Fatalf("error = %q, must not include provider-controlled message", err)
	}
}

func TestCB03gFreeTextErrorCodeIsDropped_77d00ed6(t *testing.T) {
	client := newGoldenStreamClient(t)

	raw := strings.Join([]string{
		"event: error",
		`data: {"type":"error","code":"leaked secret: sk-abc123","message":"ignored"}`,
		"",
	}, "\n")

	_, err := runGoldenSSE(t, client, raw)
	if !errors.Is(err, ai.ErrStreamFailed) {
		t.Fatalf("error = %v, want ErrStreamFailed", err)
	}

	if strings.Contains(err.Error(), "sk-abc123") {
		t.Fatalf("error = %q, must drop a code that is not an enum-shaped identifier", err)
	}
}
