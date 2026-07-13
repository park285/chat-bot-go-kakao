package cliproxy

import (
	"bufio"
	"bytes"
	"context"
	"encoding/base64"
	"errors"
	"fmt"
	"io"
	"log/slog"
	"net/http"
	"strings"

	"github.com/openai/openai-go/v3/responses"
	json "github.com/park285/shared-go/pkg/json"
	"github.com/park285/shared-go/pkg/llm/openaipreset"
)

type imageGenerationStreamState struct {
	text             strings.Builder
	imageData        []byte
	partialImageData []byte
	mimeType         string
	model            string
	completed        bool
}

func (c *Client) runImageGenerationStream(ctx context.Context, payload []byte, requestedModel, outputFormat string) (*ImageGenerationResult, error) {
	if c == nil || c.streamHTTP == nil {
		return nil, errors.New("image generation streaming http client unavailable")
	}

	req, err := http.NewRequestWithContext(ctx, http.MethodPost, c.baseURL+"/responses", bytes.NewReader(payload))
	if err != nil {
		return nil, fmt.Errorf("build image generation streaming request: %w", err)
	}

	req.Header.Set("Authorization", "Bearer "+c.apiKey)
	req.Header.Set("Content-Type", "application/json")

	resp, err := c.streamHTTP.Do(req)
	if err != nil {
		return nil, fmt.Errorf("do image generation streaming request: %w", err)
	}

	defer func() {
		if closeErr := resp.Body.Close(); closeErr != nil && c.logger != nil {
			c.logger.Warn("cliproxy_image_generation_stream_body_close_failed", slog.Any("error", closeErr))
		}
	}()

	if resp.StatusCode != http.StatusOK {
		body, readErr := io.ReadAll(io.LimitReader(resp.Body, 4096))
		if readErr != nil {
			return nil, fmt.Errorf("read image generation error body: %w", readErr)
		}

		return nil, fmt.Errorf("image generation streaming status %d: %s", resp.StatusCode, strings.TrimSpace(string(body)))
	}

	state, err := c.consumeImageGenerationSSEStream(resp.Body, requestedModel, outputFormat)
	if err != nil {
		return nil, fmt.Errorf("consume image generation sse stream: %w", err)
	}

	if !state.completed {
		return nil, ErrIncompleteImageStream
	}

	if len(state.imageData) == 0 {
		return nil, ErrNoGeneratedImage
	}

	return &ImageGenerationResult{
		Text:      strings.TrimSpace(state.text.String()),
		ImageData: append([]byte(nil), state.imageData...),
		MIMEType:  state.mimeType,
		Model:     strings.TrimSpace(state.model),
	}, nil
}

func (c *Client) consumeImageGenerationSSEStream(body io.Reader, requestedModel, outputFormat string) (*imageGenerationStreamState, error) {
	scanner := bufio.NewScanner(body)
	scanner.Buffer(make([]byte, 0, 64*1024), 10*1024*1024)

	state := &imageGenerationStreamState{model: strings.TrimSpace(requestedModel)}

	var (
		eventType string
		dataLines []string
	)

	for scanner.Scan() {
		line := scanner.Text()
		if line == "" {
			if err := processImageGenerationSSEEvent(state, eventType, dataLines, outputFormat); err != nil {
				return nil, fmt.Errorf("process image generation sse event: %w", err)
			}

			eventType = ""
			dataLines = nil

			continue
		}

		if value, ok := strings.CutPrefix(line, "event:"); ok {
			eventType = strings.TrimSpace(value)

			continue
		}

		if value, ok := strings.CutPrefix(line, "data:"); ok {
			dataLines = append(dataLines, strings.TrimSpace(value))
		}
	}

	if err := scanner.Err(); err != nil {
		return nil, fmt.Errorf("scan image generation streaming response: %w", err)
	}

	if err := processImageGenerationSSEEvent(state, eventType, dataLines, outputFormat); err != nil {
		return nil, fmt.Errorf("process trailing image generation sse event: %w", err)
	}

	return state, nil
}

type imageGenerationTextDeltaEvent struct {
	Type  string `json:"type"`
	Delta string `json:"delta"`
}

type imageGenerationOutputItemDoneEvent struct {
	Type string                            `json:"type"`
	Item responses.ResponseOutputItemUnion `json:"item"`
}

type imageGenerationCompletedEvent struct {
	Type     string              `json:"type"`
	Response *responses.Response `json:"response"`
}

type imageGenerationPartialImageEvent struct {
	Type            string `json:"type"`
	PartialImageB64 string `json:"partial_image_b64"`
}

type imageGenerationEventEnvelope struct {
	Type string `json:"type"`
}

func processImageGenerationSSEEvent(state *imageGenerationStreamState, eventType string, dataLines []string, outputFormat string) error {
	if len(dataLines) == 0 {
		return nil
	}

	payload := strings.Join(dataLines, "\n")
	if payload == "[DONE]" {
		return nil
	}

	effectiveType := strings.TrimSpace(eventType)
	if effectiveType == "" {
		var envelope imageGenerationEventEnvelope

		if err := json.Unmarshal([]byte(payload), &envelope); err != nil {
			return fmt.Errorf("decode image generation event envelope: %w", ErrMalformedProviderEnvelope)
		}

		effectiveType = strings.TrimSpace(envelope.Type)
	}

	if err := processKnownImageGenerationSSEEvent(state, effectiveType, payload, outputFormat); err != nil {
		return fmt.Errorf("process known image generation sse event: %w", err)
	}

	return nil
}

func processKnownImageGenerationSSEEvent(state *imageGenerationStreamState, eventType, payload, outputFormat string) error {
	switch eventType {
	case "response.output_text.delta":
		if err := processImageGenerationTextDelta(state, payload); err != nil {
			return fmt.Errorf("process image generation text delta: %w", err)
		}

		return nil
	case "response.output_item.done":
		if err := processImageGenerationOutputItemDone(state, payload, outputFormat); err != nil {
			return fmt.Errorf("process image generation output item done: %w", err)
		}

		return nil
	case "response.completed":
		if err := processImageGenerationCompleted(state, payload, outputFormat); err != nil {
			return fmt.Errorf("process image generation completed: %w", err)
		}

		return nil
	case "response.image_generation_call.partial_image":
		if err := processImageGenerationPartialImage(state, payload, outputFormat); err != nil {
			return fmt.Errorf("process image generation partial image: %w", err)
		}

		return nil
	default:
		return nil
	}
}

func processImageGenerationTextDelta(state *imageGenerationStreamState, payload string) error {
	var event imageGenerationTextDeltaEvent

	if err := json.Unmarshal([]byte(payload), &event); err != nil {
		return fmt.Errorf("decode image generation text delta: %w", ErrMalformedProviderEnvelope)
	}

	state.text.WriteString(event.Delta)

	return nil
}

func processImageGenerationOutputItemDone(state *imageGenerationStreamState, payload, outputFormat string) error {
	var event imageGenerationOutputItemDoneEvent

	if err := json.Unmarshal([]byte(payload), &event); err != nil {
		return fmt.Errorf("decode image generation output item done: %w", ErrMalformedProviderEnvelope)
	}

	if err := consumeImageGenerationOutputItem(state, &event.Item, outputFormat); err != nil {
		return fmt.Errorf("consume image generation output item: %w", err)
	}

	return nil
}

func processImageGenerationCompleted(state *imageGenerationStreamState, payload, outputFormat string) error {
	var event imageGenerationCompletedEvent

	if err := json.Unmarshal([]byte(payload), &event); err != nil {
		return fmt.Errorf("decode image generation completed event: %w", ErrMalformedProviderEnvelope)
	}

	if event.Type != "response.completed" || event.Response == nil || strings.TrimSpace(event.Response.ID) == "" || event.Response.Status != "completed" || event.Response.Output == nil {
		return fmt.Errorf("validate image generation completed event: %w", ErrMalformedProviderEnvelope)
	}

	if err := consumeCompletedImageGenerationResponse(state, event.Response, outputFormat); err != nil {
		return fmt.Errorf("consume completed image generation response: %w", err)
	}

	return nil
}

func processImageGenerationPartialImage(state *imageGenerationStreamState, payload, outputFormat string) error {
	var event imageGenerationPartialImageEvent

	if err := json.Unmarshal([]byte(payload), &event); err != nil {
		return fmt.Errorf("decode image generation partial image event: %w", ErrMalformedProviderEnvelope)
	}

	if strings.TrimSpace(event.PartialImageB64) == "" {
		return nil
	}

	imageData, err := base64.StdEncoding.DecodeString(event.PartialImageB64)
	if err != nil {
		return fmt.Errorf("decode image generation partial image: %w", ErrMalformedProviderEnvelope)
	}

	state.partialImageData = imageData
	state.mimeType = imageGenerationMIMEType(outputFormat)

	return nil
}

func consumeCompletedImageGenerationResponse(state *imageGenerationStreamState, response *responses.Response, outputFormat string) error {
	state.completed = true

	completion := openaipreset.CompletionFromResponse(response, state.model)

	if model := strings.TrimSpace(completion.Model); model != "" {
		state.model = model
	}

	if state.text.Len() == 0 {
		state.text.WriteString(completion.Text)
	}

	imageData, mimeType, err := extractGeneratedImage(response, outputFormat)
	if err != nil {
		if errors.Is(err, ErrNoGeneratedImage) {
			if len(state.imageData) > 0 {
				return nil
			}

			return nil
		}

		return fmt.Errorf("extract generated image from completed response: %w", err)
	}

	if len(state.imageData) == 0 {
		state.imageData = imageData
		state.mimeType = mimeType
	}

	return nil
}

func consumeImageGenerationOutputItem(state *imageGenerationStreamState, item *responses.ResponseOutputItemUnion, outputFormat string) error {
	switch item.Type {
	case "image_generation_call":
		imageData, mimeType, err := extractGeneratedImageFromOutputItem(item, outputFormat)
		if err != nil {
			return fmt.Errorf("extract generated image from output item: %w", err)
		}

		state.imageData = imageData
		state.mimeType = mimeType
	case "message":
		if state.text.Len() == 0 {
			response := &responses.Response{Output: []responses.ResponseOutputItemUnion{*item}}
			state.text.WriteString(openaipreset.CompletionFromResponse(response, "").Text)
		}
	}

	return nil
}
