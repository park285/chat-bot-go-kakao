package anthropicmessages

import (
	jsonv2 "encoding/json/v2"
	"errors"
	"fmt"
	"io"
	"strings"

	"github.com/park285/shared-go/v2/pkg/sse"

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
)

const (
	maxStreamEventTypeBytes = 64
	maxStreamEventDataLines = 64
	textDeltaType           = "text_delta"
)

var streamLimits = sse.Limits{MaxEventBytes: maxResponseBody, MaxTypeBytes: maxStreamEventTypeBytes, MaxDataLines: maxStreamEventDataLines}

type streamEvent struct {
	Type         string            `json:"type"`
	Index        *int              `json:"index"`
	Message      *messagesResponse `json:"message"`
	ContentBlock *contentBlock     `json:"content_block"`
	Delta        *streamDelta      `json:"delta"`
	Usage        *usageDelta       `json:"usage"`
	Error        *struct {
		Type string `json:"type"`
	} `json:"error"`
}

type streamDelta struct {
	Type       string `json:"type"`
	Text       string `json:"text"`
	StopReason string `json:"stop_reason"`
}

type usageDelta struct {
	InputTokens   *int64           `json:"input_tokens"`
	OutputTokens  *int64           `json:"output_tokens"`
	CachedInput   *int64           `json:"cache_read_input_tokens"`
	CacheWrite    *int64           `json:"cache_creation_input_tokens"`
	ServerToolUse *serverToolUsage `json:"server_tool_use"`
}

func readStream(body io.Reader, decoded *messagesResponse) error {
	var finalUsage bool

	err := readStreamEvents(body, decoded, &finalUsage)

	for index, text := range decoded.texts {
		decoded.Content[index].Text = text.String()
	}

	if err != nil && !finalUsage {
		decoded.Usage = usage{}
	}

	return err
}

func readStreamEvents(body io.Reader, decoded *messagesResponse, finalUsage *bool) error {
	bounded := &boundedReader{reader: body, remaining: maxStreamBody}

	for event, err := range sse.Events(bounded, streamLimits) {
		if errors.Is(err, sse.ErrEventTooLarge) || errors.Is(err, ErrResponseTooLarge) {
			return ErrResponseTooLarge
		}

		if err != nil {
			return fmt.Errorf("scan anthropic messages stream: %w", err)
		}

		stopped, err := applyStreamEvent(decoded, event.Data, finalUsage)
		if err != nil {
			return err
		}

		if stopped {
			return nil
		}
	}

	return fmt.Errorf("anthropic messages stream ended before message_stop: %w", ai.ErrStreamIncomplete)
}

func applyStreamEvent(decoded *messagesResponse, data string, finalUsage *bool) (bool, error) {
	var event streamEvent

	if err := jsonv2.Unmarshal([]byte(data), &event); err != nil {
		return false, fmt.Errorf("decode anthropic messages stream event: %w", ai.ErrMalformedProviderEnvelope)
	}

	if event.Error != nil {
		return false, fmt.Errorf("%w: anthropic messages stream error type=%s", ai.ErrStreamFailed, providerToken(event.Error.Type))
	}

	switch event.Type {
	case "message_start":
		if event.Message == nil {
			return false, fmt.Errorf("message_start without message: %w", ai.ErrMalformedProviderEnvelope)
		}

		decoded.Usage = event.Message.Usage
	case "content_block_start":
		return false, decoded.startBlock(&event)
	case "content_block_delta":
		return false, decoded.appendDelta(&event)
	case "message_delta":
		if event.Delta != nil && event.Delta.StopReason != "" {
			decoded.StopReason = event.Delta.StopReason
		}

		decoded.Usage.merge(event.Usage)

		*finalUsage = *finalUsage || event.Usage != nil
	case "message_stop":
		return true, nil
	}

	return false, nil
}

func (decoded *messagesResponse) startBlock(event *streamEvent) error {
	if event.ContentBlock == nil || event.Index == nil || *event.Index != len(decoded.Content) {
		return fmt.Errorf("content_block_start out of order: %w", ai.ErrMalformedProviderEnvelope)
	}

	text := &strings.Builder{}
	text.WriteString(event.ContentBlock.Text)

	decoded.Content = append(decoded.Content, *event.ContentBlock)
	decoded.texts = append(decoded.texts, text)

	return nil
}

func (decoded *messagesResponse) appendDelta(event *streamEvent) error {
	if event.Delta == nil || event.Index == nil || *event.Index < 0 || *event.Index >= len(decoded.Content) {
		return fmt.Errorf("content_block_delta without open block: %w", ai.ErrMalformedProviderEnvelope)
	}

	if event.Delta.Type == textDeltaType {
		text := decoded.texts[*event.Index]
		text.WriteString(event.Delta.Text)
	}

	return nil
}

func (u *usage) merge(delta *usageDelta) {
	if delta == nil {
		return
	}

	if delta.InputTokens != nil {
		u.InputTokens = delta.InputTokens
	}

	if delta.OutputTokens != nil {
		u.OutputTokens = delta.OutputTokens
	}

	if delta.CachedInput != nil {
		u.CachedInput = *delta.CachedInput
	}

	if delta.CacheWrite != nil {
		u.CacheWrite = *delta.CacheWrite
	}

	if delta.ServerToolUse != nil {
		u.ServerToolUse = delta.ServerToolUse
	}
}

type boundedReader struct {
	reader    io.Reader
	remaining int64
}

func (b *boundedReader) Read(p []byte) (int, error) {
	if b.remaining <= 0 {
		var probe [1]byte

		n, err := b.reader.Read(probe[:])
		if n > 0 {
			return 0, ErrResponseTooLarge
		}

		return 0, err
	}

	if int64(len(p)) > b.remaining {
		p = p[:b.remaining]
	}

	n, err := b.reader.Read(p)

	b.remaining -= int64(n)

	return n, err
}
