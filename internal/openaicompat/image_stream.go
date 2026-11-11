package openaicompat

import (
	"bytes"
	"context"
	"encoding/base64"
	jsonv2 "encoding/json/v2"
	"errors"
	"fmt"
	"io"
	"log/slog"
	"net/http"
	"strings"

	"github.com/openai/openai-go/v3/responses"
	"github.com/park285/shared-go/v2/pkg/llm/openaipreset"

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
)

type imageGenerationStreamState struct {
	sseStreamOrder

	usage         ai.TokenUsage
	usageReported bool
	text          boundedTextAccumulator
	imageData     []byte
	// imageResult는 imageData로 푼 base64 원문이다. completed 응답이 같은 원문을 다시 실어 오면 또 풀지 않는다.
	imageResult      string
	partialImageData []byte
	mimeType         string
	model            string
	completed        bool
}

func (c *Client) runImageGenerationStream(ctx context.Context, payload []byte, requestedModel, outputFormat string) (*ai.ImageGenerationResult, error) {
	if c == nil || c.streamHTTP == nil {
		return nil, errors.New("image generation streaming http client unavailable")
	}

	req, err := http.NewRequestWithContext(ctx, http.MethodPost, c.baseURL+"/responses", bytes.NewReader(payload))
	if err != nil {
		return nil, fmt.Errorf("build image generation streaming request: %w", err)
	}

	req.Header.Set("Authorization", "Bearer "+c.apiKey)
	req.Header.Set("Content-Type", "application/json")

	resp, err := doHTTP(c.streamHTTP, req)
	if err != nil {
		return nil, fmt.Errorf("do image generation streaming request: %w", err)
	}

	defer func() {
		if closeErr := resp.Body.Close(); closeErr != nil && c.logger != nil {
			c.logger.Warn("openaicompat_image_generation_stream_body_close_failed", slog.Any("error", closeErr))
		}
	}()

	// 이 client에는 전체 timeout이 없어 오류 본문을 읽지 않고 header의 request ID만 남긴다.
	if resp.StatusCode != http.StatusOK {
		return nil, &ai.ProviderStatusError{
			Operation: "image generation streaming", StatusCode: resp.StatusCode, RequestID: resp.Header.Get(providerRequestIDHeader),
		}
	}

	state, err := c.consumeImageGenerationSSEStream(resp.Body, requestedModel, outputFormat)
	if err != nil {
		return nil, fmt.Errorf("consume image generation sse stream: %w", err)
	}

	if !state.completed {
		return nil, ai.ErrIncompleteImageStream
	}

	if len(state.imageData) == 0 {
		return nil, ai.ErrNoGeneratedImage
	}

	return &ai.ImageGenerationResult{
		Usage:         state.usage,
		UsageReported: state.usageReported,
		Text:          strings.TrimSpace(state.text.String()),
		ImageData:     state.imageData,
		MIMEType:      state.mimeType,
		Model:         strings.TrimSpace(state.model),
	}, nil
}

func (c *Client) consumeImageGenerationSSEStream(body io.Reader, requestedModel, outputFormat string) (*imageGenerationStreamState, error) {
	state := &imageGenerationStreamState{model: strings.TrimSpace(requestedModel)}

	err := readResponseSSE(body, &state.sseStreamOrder, imageSSEWording, func(eventType, payload string) (bool, error) {
		return processImageGenerationSSEEvent(state, eventType, payload, outputFormat)
	})
	if err != nil {
		return nil, err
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

// processImageGenerationSSEEvent는 실패 이벤트를 곧바로 ErrStreamFailed로 돌려주어 이후 이벤트를 읽지 않게 한다.
// 그래서 이미지 스트림의 종단은 response.completed뿐이다.
func processImageGenerationSSEEvent(state *imageGenerationStreamState, eventType, payload, outputFormat string) (bool, error) {
	effectiveType, err := resolveImageGenerationEventType(eventType, payload)
	if err != nil {
		return false, fmt.Errorf("resolve image generation event type: %w", err)
	}

	if err := processKnownImageGenerationSSEEvent(state, effectiveType, payload, outputFormat); err != nil {
		return false, fmt.Errorf("process known image generation sse event: %w", err)
	}

	return state.completed, nil
}

func resolveImageGenerationEventType(eventType, payload string) (string, error) {
	var envelope imageGenerationEventEnvelope

	if err := jsonv2.Unmarshal([]byte(payload), &envelope); err != nil {
		return "", fmt.Errorf("decode image generation event envelope: %w", ai.ErrMalformedProviderEnvelope)
	}

	payloadType := strings.TrimSpace(envelope.Type)
	if payloadType == "" {
		return "", fmt.Errorf("missing image generation event type: %w", ai.ErrMalformedProviderEnvelope)
	}

	headerType := strings.TrimSpace(eventType)
	if headerType != "" && headerType != payloadType {
		return "", fmt.Errorf("image generation event type mismatch: %w", ai.ErrMalformedProviderEnvelope)
	}

	return payloadType, nil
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
	case responseCompletedEventType:
		if err := processImageGenerationCompleted(state, payload, outputFormat); err != nil {
			return fmt.Errorf("process image generation completed: %w", err)
		}

		return nil
	case "response.image_generation_call.partial_image":
		if err := processImageGenerationPartialImage(state, payload, outputFormat); err != nil {
			return fmt.Errorf("process image generation partial image: %w", err)
		}

		return nil
	case bareErrorEventType, "response.error", "response.failed", "response.incomplete":
		if err := validateStreamEventType(eventType, payload); err != nil {
			return fmt.Errorf("validate image generation failure event: %w", err)
		}

		return fmt.Errorf("%w: %s", ai.ErrStreamFailed, describeStreamFailure(eventType, payload))
	default:
		return nil
	}
}

func processImageGenerationTextDelta(state *imageGenerationStreamState, payload string) error {
	var event imageGenerationTextDeltaEvent

	if err := jsonv2.Unmarshal([]byte(payload), &event); err != nil || event.Type != "response.output_text.delta" {
		return fmt.Errorf("decode image generation text delta: %w", ai.ErrMalformedProviderEnvelope)
	}

	if err := state.text.writeDelta(event.Delta); err != nil {
		return fmt.Errorf("append image generation text delta: %w", err)
	}

	return nil
}

func processImageGenerationOutputItemDone(state *imageGenerationStreamState, payload, outputFormat string) error {
	var event imageGenerationOutputItemDoneEvent

	if err := jsonv2.Unmarshal([]byte(payload), &event); err != nil || event.Type != "response.output_item.done" {
		return fmt.Errorf("decode image generation output item done: %w", ai.ErrMalformedProviderEnvelope)
	}

	if err := consumeImageGenerationOutputItem(state, &event.Item, outputFormat); err != nil {
		return fmt.Errorf("consume image generation output item: %w", err)
	}

	return nil
}

func processImageGenerationCompleted(state *imageGenerationStreamState, payload, outputFormat string) error {
	var event imageGenerationCompletedEvent

	if err := jsonv2.Unmarshal([]byte(payload), &event); err != nil {
		return fmt.Errorf("decode image generation completed event: %w", ai.ErrMalformedProviderEnvelope)
	}

	if event.Type != responseCompletedEventType || event.Response == nil || strings.TrimSpace(event.Response.ID) == "" || event.Response.Status != responseStatusCompleted || event.Response.Output == nil {
		return fmt.Errorf("validate image generation completed event: %w", ai.ErrMalformedProviderEnvelope)
	}

	if err := consumeCompletedImageGenerationResponse(state, event.Response, outputFormat); err != nil {
		return fmt.Errorf("consume completed image generation response: %w", err)
	}

	state.completed = true

	return nil
}

func processImageGenerationPartialImage(state *imageGenerationStreamState, payload, outputFormat string) error {
	var event imageGenerationPartialImageEvent

	if err := jsonv2.Unmarshal([]byte(payload), &event); err != nil || event.Type != "response.image_generation_call.partial_image" {
		return fmt.Errorf("decode image generation partial image event: %w", ai.ErrMalformedProviderEnvelope)
	}

	if strings.TrimSpace(event.PartialImageB64) == "" {
		return nil
	}

	imageData, err := base64.StdEncoding.DecodeString(event.PartialImageB64)
	if err != nil {
		return fmt.Errorf("decode image generation partial image: %w", ai.ErrMalformedProviderEnvelope)
	}

	state.partialImageData = imageData
	state.mimeType = imageGenerationMIMEType(outputFormat)

	return nil
}

func consumeCompletedImageGenerationResponse(state *imageGenerationStreamState, response *responses.Response, outputFormat string) error {
	completion := openaipreset.CompletionFromResponse(response, state.model)

	state.usage = tokenUsageFromPreset(completion.Usage)
	state.usageReported = response.JSON.Usage.Valid()

	if model := strings.TrimSpace(completion.Model); model != "" {
		state.model = model
	}

	if state.text.Len() == 0 {
		if err := state.text.writeDelta(completion.Text); err != nil {
			return fmt.Errorf("append completed image generation text: %w", err)
		}
	}

	imageData, mimeType, err := extractGeneratedImage(response, outputFormat, state.imageResult)
	if err != nil {
		if errors.Is(err, ai.ErrNoGeneratedImage) {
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
		imageCall := item.AsImageGenerationCall()
		if !hasFinalGeneratedImageResult(imageCall) {
			return nil
		}

		imageData, mimeType, err := extractGeneratedImageFromOutputItem(imageCall, outputFormat)
		if err != nil {
			return fmt.Errorf("extract generated image from output item: %w", err)
		}

		state.imageData = imageData
		state.imageResult = imageCall.Result
		state.mimeType = mimeType
	case payloadTypeMessage:
		if state.text.Len() == 0 {
			response := &responses.Response{Output: []responses.ResponseOutputItemUnion{*item}}
			completion := openaipreset.CompletionFromResponse(response, "")

			if err := state.text.writeDelta(completion.Text); err != nil {
				return fmt.Errorf("append image generation output item text: %w", err)
			}
		}
	}

	return nil
}
