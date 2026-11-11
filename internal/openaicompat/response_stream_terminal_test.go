package openaicompat

import (
	"errors"
	"strconv"
	"strings"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
)

func TestConsumeSSEStreamRejectsDeltaAfterCompleted(t *testing.T) {
	client := newGoldenStreamClient(t)

	raw := strings.Join([]string{
		goldenDeltaEventLine,
		`data: {"type":"response.output_text.delta","delta":"first"}`,
		"",
		goldenCompletedEventLine,
		goldenCompletedDataLine,
		"",
		goldenDoneDataLine,
		"",
		goldenDeltaEventLine,
		`data: {"type":"response.output_text.delta","delta":"late"}`,
		"",
	}, "\n")

	_, err := runGoldenSSE(t, client, raw)
	if !errors.Is(err, ai.ErrMalformedProviderEnvelope) {
		t.Fatalf("error = %v, want %v for delta after response.completed", err, ai.ErrMalformedProviderEnvelope)
	}
}

func TestConsumeSSEStreamRejectsOtherSemanticEventsAfterCompleted(t *testing.T) {
	client := newGoldenStreamClient(t)
	completed := strings.Join([]string{
		goldenCompletedEventLine,
		goldenCompletedDataLine,
		"",
	}, "\n")

	for name, late := range map[string]string{
		"duplicate completion": strings.Join([]string{
			goldenCompletedEventLine,
			goldenCompletedDataLine,
			"",
		}, "\n"),
		"failure": strings.Join([]string{
			"event: response.failed",
			`data: {"type":"response.failed"}`,
			"",
		}, "\n"),
		"opaque event": strings.Join([]string{
			"event: response.output_item.added",
			`data: {"type":"response.output_item.added"}`,
			"",
		}, "\n"),
	} {
		t.Run(name, func(t *testing.T) {
			_, err := runGoldenSSE(t, client, completed+"\n"+late)
			if !errors.Is(err, ai.ErrMalformedProviderEnvelope) {
				t.Fatalf("error = %v, want %v", err, ai.ErrMalformedProviderEnvelope)
			}
		})
	}
}

func TestConsumeSSEStreamRejectsOversizedMultilineEvent(t *testing.T) {
	client := newGoldenStreamClient(t)

	const eventLimit = 10 * 1024 * 1024

	chunk := strings.Repeat("x", 64*1024)

	var raw strings.Builder

	raw.WriteString("event: response.output_item.added\n")
	raw.WriteString(`data: {"type":"response.output_item.added","padding":{`)
	raw.WriteByte('\n')

	for index := 0; raw.Len() <= eventLimit+len(chunk); index++ {
		raw.WriteString(`data: "part`)
		raw.WriteString(strconv.Itoa(index))
		raw.WriteString(`":"`)
		raw.WriteString(chunk)
		raw.WriteString(`",`)
		raw.WriteByte('\n')
	}

	raw.WriteString(`data: "end":"x"}}`)
	raw.WriteString("\n\n")

	_, err := runGoldenSSE(t, client, raw.String())
	if !errors.Is(err, ai.ErrMalformedProviderEnvelope) {
		t.Fatalf("error = %v, want %v for oversized multiline event", err, ai.ErrMalformedProviderEnvelope)
	}
}

func TestSSEEventBufferCountsRawWhitespaceTowardByteLimit(t *testing.T) {
	t.Parallel()

	event := sseEventBuffer{}
	paddedLine := "data: x" + strings.Repeat(" ", maxSSEEventBytes/2)

	if err := event.addLine(paddedLine); err != nil {
		t.Fatalf("first addLine() error = %v", err)
	}

	err := event.addLine(paddedLine)
	if !errors.Is(err, ai.ErrMalformedProviderEnvelope) {
		t.Fatalf("second addLine() error = %v, want %v", err, ai.ErrMalformedProviderEnvelope)
	}
}

func TestSSEEventBufferCountsRawEventWhitespaceTowardTypeLimit(t *testing.T) {
	t.Parallel()

	event := sseEventBuffer{}
	err := event.addLine("event: x" + strings.Repeat(" ", maxSSEEventTypeBytes))

	if !errors.Is(err, ai.ErrMalformedProviderEnvelope) {
		t.Fatalf("addLine() error = %v, want %v", err, ai.ErrMalformedProviderEnvelope)
	}
}

func TestConsumeSSEStreamDoesNotExposePostTerminalEventName(t *testing.T) {
	client := newGoldenStreamClient(t)

	const providerEvent = "PRIVATE_PROVIDER_EVENT_SENTINEL"

	raw := strings.Join([]string{
		goldenCompletedEventLine,
		goldenCompletedDataLine,
		"",
		"event: " + providerEvent,
		`data: {"type":"opaque"}`,
		"",
	}, "\n")

	_, err := runGoldenSSE(t, client, raw)
	if !errors.Is(err, ai.ErrMalformedProviderEnvelope) {
		t.Fatalf("error = %v, want %v", err, ai.ErrMalformedProviderEnvelope)
	}

	if strings.Contains(err.Error(), providerEvent) {
		t.Fatalf("error = %q, must not expose provider event name", err)
	}
}

func TestConsumeSSEStreamRejectsSemanticHeadersOnDone(t *testing.T) {
	client := newGoldenStreamClient(t)
	completed := strings.Join([]string{
		goldenDeltaEventLine,
		`data: {"type":"response.output_text.delta","delta":"final answer"}`,
		"",
		goldenCompletedEventLine,
		goldenCompletedDataLine,
		"",
	}, "\n")

	for _, eventType := range []string{"response.failed", responseCompletedEventType} {
		t.Run(eventType, func(t *testing.T) {
			raw := completed + "\nevent: " + eventType + "\ndata: [DONE]\n\n"

			_, err := runGoldenSSE(t, client, raw)
			if !errors.Is(err, ai.ErrMalformedProviderEnvelope) {
				t.Fatalf("error = %v, want %v", err, ai.ErrMalformedProviderEnvelope)
			}

			if strings.Contains(err.Error(), eventType) {
				t.Fatalf("error = %q, must not expose provider event name", err)
			}
		})
	}
}

func TestConsumeSSEStreamRejectsDoneBeforeTerminal(t *testing.T) {
	client := newGoldenStreamClient(t)

	_, err := runGoldenSSE(t, client, "data: [DONE]\n\n")
	if !errors.Is(err, ai.ErrMalformedProviderEnvelope) {
		t.Fatalf("error = %v, want %v for [DONE] before a terminal event", err, ai.ErrMalformedProviderEnvelope)
	}
}

func TestConsumeSSEStreamRejectsDeltaPayloadTypeMismatch(t *testing.T) {
	client := newGoldenStreamClient(t)

	raw := strings.Join([]string{
		goldenDeltaEventLine,
		`data: {"type":"response.completed","delta":"wrong type"}`,
		"",
	}, "\n")

	_, err := runGoldenSSE(t, client, raw)
	if !errors.Is(err, ai.ErrMalformedProviderEnvelope) {
		t.Fatalf("error = %v, want %v for mismatched delta payload type", err, ai.ErrMalformedProviderEnvelope)
	}
}

func TestConsumeSSEStreamRejectsFailurePayloadTypeMismatch(t *testing.T) {
	client := newGoldenStreamClient(t)

	raw := strings.Join([]string{
		"event: response.error",
		`data: {"type":"response.failed","error":{"message":"wrong type"}}`,
		"",
	}, "\n")

	_, err := runGoldenSSE(t, client, raw)
	if !errors.Is(err, ai.ErrMalformedProviderEnvelope) {
		t.Fatalf("error = %v, want %v for mismatched failure payload type", err, ai.ErrMalformedProviderEnvelope)
	}
}

func TestConsumeSSEStreamRejectsOpaqueHeaderFailurePayloadAfterDelta(t *testing.T) {
	client := newGoldenStreamClient(t)

	raw := strings.Join([]string{
		goldenDeltaEventLine,
		`data: {"type":"response.output_text.delta","delta":"partial"}`,
		"",
		"event: response.created",
		`data: {"type":"response.failed","error":{"message":"provider failed"}}`,
		"",
		goldenCompletedEventLine,
		goldenCompletedDataLine,
		"",
	}, "\n")

	_, err := runGoldenSSE(t, client, raw)
	if !errors.Is(err, ai.ErrMalformedProviderEnvelope) {
		t.Fatalf("error = %v, want %v for mismatched opaque event type", err, ai.ErrMalformedProviderEnvelope)
	}
}

func TestConsumeSSEStreamRejectsHeaderOnlyNonJSONOpaqueEvent(t *testing.T) {
	client := newGoldenStreamClient(t)

	raw := strings.Join([]string{
		"event: response.created",
		"data: not json",
		"",
		goldenCompletedEventLine,
		goldenCompletedDataLine,
		"",
	}, "\n")

	_, err := runGoldenSSE(t, client, raw)
	if !errors.Is(err, ai.ErrMalformedProviderEnvelope) {
		t.Fatalf("error = %v, want %v for header-only non-JSON opaque event", err, ai.ErrMalformedProviderEnvelope)
	}
}

func TestConsumeSSEStreamRejectsTextPastByteLimit(t *testing.T) {
	client := newGoldenStreamClient(t)

	raw := strings.Join([]string{
		goldenDeltaEventLine,
		`data: {"type":"response.output_text.delta","delta":"` + strings.Repeat("x", maxTextStreamBytes-2) + `"}`,
		"",
		goldenDeltaEventLine,
		`data: {"type":"response.output_text.delta","delta":"한"}`,
		"",
	}, "\n")

	_, err := runGoldenSSE(t, client, raw)
	if !errors.Is(err, ai.ErrResponseOutputTooLarge) {
		t.Fatalf("error = %v, want %v when streamed text exceeds %d bytes", err, ai.ErrResponseOutputTooLarge, maxTextStreamBytes)
	}
}

func TestConsumeSSEStreamRejectsDuplicateDoneAfterCompleted(t *testing.T) {
	client := newGoldenStreamClient(t)

	raw := strings.Join([]string{
		goldenDeltaEventLine,
		`data: {"type":"response.output_text.delta","delta":"final answer"}`,
		"",
		goldenCompletedEventLine,
		goldenCompletedDataLine,
		"",
		goldenDoneDataLine,
		"",
		goldenDoneDataLine,
		"",
	}, "\n")

	_, err := runGoldenSSE(t, client, raw)
	if !errors.Is(err, ai.ErrMalformedProviderEnvelope) {
		t.Fatalf("error = %v, want %v for duplicate [DONE]", err, ai.ErrMalformedProviderEnvelope)
	}
}

func TestConsumeSSEStreamFailureWithDoneReturnsSanitizedStreamError(t *testing.T) {
	client := newGoldenStreamClient(t)

	const providerMessage = "provider-controlled failure detail"

	raw := strings.Join([]string{
		"event: response.error",
		`data: {"type":"response.error","error":{"message":"` + providerMessage + `"}}`,
		"",
		goldenDoneDataLine,
		"",
	}, "\n")

	_, err := runGoldenSSE(t, client, raw)
	if !errors.Is(err, ai.ErrStreamFailed) {
		t.Fatalf("error = %v, want %v for failed stream terminated by [DONE]", err, ai.ErrStreamFailed)
	}

	if strings.Contains(err.Error(), providerMessage) {
		t.Fatalf("error = %q, must not include provider-controlled payload", err)
	}
}

func TestConsumeSSEStreamRejectsDeltaAfterFailure(t *testing.T) {
	client := newGoldenStreamClient(t)

	raw := strings.Join([]string{
		"event: response.failed",
		`data: {"type":"response.failed","error":{"message":"upstream failed"}}`,
		"",
		goldenDeltaEventLine,
		`data: {"type":"response.output_text.delta","delta":"late"}`,
		"",
	}, "\n")

	_, err := runGoldenSSE(t, client, raw)
	if !errors.Is(err, ai.ErrMalformedProviderEnvelope) {
		t.Fatalf("error = %v, want %v for delta after response.failed", err, ai.ErrMalformedProviderEnvelope)
	}
}
