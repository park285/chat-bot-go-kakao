package openaicompat

import (
	"encoding/json/jsontext"
	jsonv2 "encoding/json/v2"
	"errors"
	"fmt"
	"io"
	"mime"
	"net/http"
	"strings"

	"github.com/park285/shared-go/v2/pkg/sse"

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
)

const (
	maxSSEEventBytes     = 10 << 20
	maxSSEEventTypeBytes = 256
	maxSSEEventDataLines = 1024

	outputTextDeltaEventType = "response.output_text.delta"
	eventStreamMediaType     = "text/event-stream"
)

var sseLimits = sse.Limits{MaxEventBytes: maxSSEEventBytes, MaxTypeBytes: maxSSEEventTypeBytes, MaxDataLines: maxSSEEventDataLines}

type sseStreamOrder struct {
	terminal bool
	done     bool
}

type responseStreamEnvelope struct {
	Type  string         `json:"type"`
	Delta jsontext.Value `json:"delta"`
	Error jsontext.Value `json:"error"`
}

type sseEventHandler func(envelope responseStreamEnvelope, payload string) (terminal bool, err error)

type responseSSEHandlers struct {
	semantic map[string]sseEventHandler
	failure  func(payload string)
}

func requireEventStream(header http.Header) error {
	mediaType, _, err := mime.ParseMediaType(header.Get("Content-Type"))
	if err != nil || mediaType != eventStreamMediaType {
		return fmt.Errorf("response is not %s: %w", eventStreamMediaType, ai.ErrMalformedProviderEnvelope)
	}

	return nil
}

func readResponseSSE(body io.Reader, order *sseStreamOrder, handlers responseSSEHandlers) error {
	for event, err := range sse.Events(body, sseLimits) {
		if errors.Is(err, sse.ErrEventTooLarge) {
			return fmt.Errorf("buffer sse event: %w: %w", ai.ErrMalformedProviderEnvelope, err)
		}

		if err != nil {
			return fmt.Errorf("scan streaming response: %w", err)
		}

		if err := order.dispatch(event, handlers); err != nil {
			return fmt.Errorf("process sse event: %w", err)
		}
	}

	return nil
}

func (order *sseStreamOrder) dispatch(event sse.Event, handlers responseSSEHandlers) error {
	if strings.TrimSpace(event.Data) == "[DONE]" {
		if strings.TrimSpace(event.Type) != "" {
			return fmt.Errorf("semantic header on [DONE] event: %w", ai.ErrMalformedProviderEnvelope)
		}

		if !order.terminal || order.done {
			return fmt.Errorf("invalid [DONE] event: %w", ai.ErrMalformedProviderEnvelope)
		}

		order.done = true

		return nil
	}

	if order.terminal {
		return fmt.Errorf("semantic event after stream terminal state: %w", ai.ErrMalformedProviderEnvelope)
	}

	terminal, err := handlers.process(event.Type, event.Data)
	if err != nil {
		return err
	}

	order.terminal = terminal

	return nil
}

func (handlers responseSSEHandlers) process(eventType, payload string) (bool, error) {
	headerType := strings.TrimSpace(eventType)
	if isStreamFailureEventType(headerType) {
		return false, handlers.fail(headerType, payload)
	}

	var envelope responseStreamEnvelope

	if err := jsonv2.Unmarshal([]byte(payload), &envelope); err != nil {
		return false, fmt.Errorf("decode response stream envelope: %w", ai.ErrMalformedProviderEnvelope)
	}

	payloadType := strings.TrimSpace(envelope.Type)

	switch {
	case payloadType == "" && envelope.Error.Kind() == '{':
		return false, handlers.fail(bareErrorEventType, payload)
	case payloadType == "":
		return false, fmt.Errorf("missing response stream event type: %w", ai.ErrMalformedProviderEnvelope)
	case headerType != "" && headerType != payloadType:
		return false, fmt.Errorf("response stream event type mismatch: %w", ai.ErrMalformedProviderEnvelope)
	case isStreamFailureEventType(payloadType):
		return false, handlers.fail(payloadType, payload)
	}

	handle, ok := handlers.semantic[payloadType]
	if !ok {
		var opaque map[string]any

		if err := jsonv2.Unmarshal([]byte(payload), &opaque); err != nil {
			return false, fmt.Errorf("decode opaque stream event: %w", ai.ErrMalformedProviderEnvelope)
		}

		return false, nil
	}

	return handle(envelope, payload)
}

func (handlers responseSSEHandlers) fail(eventType, payload string) error {
	if handlers.failure != nil {
		handlers.failure(payload)
	}

	return fmt.Errorf("%w: %s", ai.ErrStreamFailed, describeStreamFailure(eventType, payload))
}

func isStreamFailureEventType(eventType string) bool {
	switch eventType {
	case bareErrorEventType, "response.error", responseFailedEventType, "response.incomplete":
		return true
	default:
		return false
	}
}

func appendOutputTextDelta(text *boundedTextAccumulator, envelope responseStreamEnvelope) error {
	if envelope.Type != outputTextDeltaEventType {
		return fmt.Errorf("validate output_text.delta type: %w", ai.ErrMalformedProviderEnvelope)
	}

	var delta string

	if len(envelope.Delta) > 0 {
		if err := jsonv2.Unmarshal(envelope.Delta, &delta); err != nil {
			return fmt.Errorf("decode output_text.delta: %w", ai.ErrMalformedProviderEnvelope)
		}
	}

	if err := text.writeDelta(delta); err != nil {
		return fmt.Errorf("append output_text.delta: %w", err)
	}

	return nil
}
