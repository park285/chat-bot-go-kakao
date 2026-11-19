package openaicompat

import (
	"bufio"
	"encoding/json/jsontext"
	jsonv2 "encoding/json/v2"
	"fmt"
	"io"
	"strings"

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
)

const (
	maxSSEEventBytes      = 10 << 20
	maxSSEEventTypeBytes  = 256
	maxSSEEventDataLines  = 1024
	maxSSEScannerLineSize = maxSSEEventBytes

	outputTextDeltaEventType = "response.output_text.delta"
)

type sseStreamOrder struct {
	terminal bool
	done     bool
}

type responseStreamEnvelope struct {
	Type  string         `json:"type"`
	Delta jsontext.Value `json:"delta"`
}

type sseEventHandler func(envelope responseStreamEnvelope, payload string) (terminal bool, err error)

type responseSSEHandlers struct {
	semantic map[string]sseEventHandler
	failure  func(payload string)
}

func readResponseSSE(body io.Reader, order *sseStreamOrder, handlers responseSSEHandlers) error {
	scanner := bufio.NewScanner(body)
	scanner.Buffer(make([]byte, 0, 64*1024), maxSSEScannerLineSize)

	event := sseEventBuffer{}

	for scanner.Scan() {
		line := scanner.Text()
		if line == "" {
			if err := order.dispatch(&event, handlers); err != nil {
				return fmt.Errorf("process sse event: %w", err)
			}

			event.reset()

			continue
		}

		if err := event.addLine(line); err != nil {
			return fmt.Errorf("buffer sse event: %w", err)
		}
	}

	if err := scanner.Err(); err != nil {
		return fmt.Errorf("scan streaming response: %w", err)
	}

	if err := order.dispatch(&event, handlers); err != nil {
		return fmt.Errorf("process trailing sse event: %w", err)
	}

	return nil
}

func (order *sseStreamOrder) dispatch(event *sseEventBuffer, handlers responseSSEHandlers) error {
	if len(event.dataLines) == 0 {
		return nil
	}

	payload := strings.Join(event.dataLines, "\n")

	if payload == "[DONE]" {
		if strings.TrimSpace(event.eventType) != "" {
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

	terminal, err := handlers.process(event.eventType, payload)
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
	case bareErrorEventType, "response.error", "response.failed", "response.incomplete":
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

type sseEventBuffer struct {
	eventType string
	dataLines []string
	dataBytes int
}

func (event *sseEventBuffer) reset() {
	event.eventType = ""
	event.dataLines = nil
	event.dataBytes = 0
}

func (event *sseEventBuffer) addLine(line string) error {
	if value, ok := strings.CutPrefix(line, "event:"); ok {
		if len(value) > maxSSEEventTypeBytes {
			return fmt.Errorf("sse event type exceeds %d bytes: %w", maxSSEEventTypeBytes, ai.ErrMalformedProviderEnvelope)
		}

		event.eventType = strings.TrimSpace(value)

		return nil
	}

	value, ok := strings.CutPrefix(line, "data:")
	if !ok {
		return nil
	}

	if len(event.dataLines) >= maxSSEEventDataLines {
		return fmt.Errorf("sse event exceeds %d data lines: %w", maxSSEEventDataLines, ai.ErrMalformedProviderEnvelope)
	}

	separatorBytes := 0

	if len(event.dataLines) > 0 {
		separatorBytes = 1
	}

	remaining := maxSSEEventBytes - event.dataBytes
	if separatorBytes > remaining || len(value) > remaining-separatorBytes {
		return fmt.Errorf("sse event data exceeds %d bytes: %w", maxSSEEventBytes, ai.ErrMalformedProviderEnvelope)
	}

	event.dataLines = append(event.dataLines, strings.TrimSpace(value))

	event.dataBytes += separatorBytes + len(value)

	return nil
}
