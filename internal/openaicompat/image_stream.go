package openaicompat

import (
	"bytes"
	"context"
	jsonv2 "encoding/json/v2"
	"errors"
	"fmt"
	"io"
	"log/slog"
	"net/http"
	"strings"

	"github.com/openai/openai-go/v3/responses"

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
)

type imageGenerationStreamState struct {
	sseStreamOrder

	usage          ai.TokenUsage
	usageReported  bool
	text           boundedTextAccumulator
	imageData      []byte
	imageResult    string
	mimeType       string
	model          string
	completed      bool
	textSuppressed bool
	refusalCode    string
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

	if resp.StatusCode != http.StatusOK {
		return nil, imageStreamStatusError(resp)
	}

	state, err := c.consumeImageGenerationSSEStream(resp.Body, requestedModel, outputFormat)
	receipt := state.usageReceipt()

	if err != nil && state.refusalCode != "" {
		logImageRefusal(c.logger, "image_generation_refused", state.refusalCode, imageModerationDetails{})

		return receipt, fmt.Errorf("%w: consume image generation sse stream: %w", ai.ErrImageGenerationRefused, err) //nolint:nilnil // 생성 실패와 별개로 이미 관측한 사용량 영수증을 보존한다.
	}

	if err != nil {
		return receipt, fmt.Errorf("consume image generation sse stream: %w", err) //nolint:nilnil // 생성 실패와 별개로 이미 관측한 사용량 영수증을 보존한다.
	}

	if !state.completed {
		return receipt, ai.ErrIncompleteImageStream //nolint:nilnil // 생성 실패와 별개로 이미 관측한 사용량 영수증을 보존한다.
	}

	if len(state.imageData) == 0 {
		return receipt, ai.ErrNoGeneratedImage //nolint:nilnil // 생성 실패와 별개로 이미 관측한 사용량 영수증을 보존한다.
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

func (state *imageGenerationStreamState) usageReceipt() *ai.ImageGenerationResult {
	if state == nil || (!state.usageReported && state.usage == (ai.TokenUsage{})) {
		return nil
	}

	return &ai.ImageGenerationResult{Usage: state.usage, UsageReported: state.usageReported, Model: strings.TrimSpace(state.model)}
}

func imageStreamStatusError(resp *http.Response) *ai.ProviderStatusError {
	statusErr := providerStatusErrorFromBody("image generation streaming", resp.StatusCode, readStreamErrorBody(resp.Body))

	statusErr.RequestID = resp.Header.Get(providerRequestIDHeader)

	return statusErr
}

func (c *Client) consumeImageGenerationSSEStream(body io.Reader, requestedModel, outputFormat string) (*imageGenerationStreamState, error) {
	state := &imageGenerationStreamState{model: strings.TrimSpace(requestedModel)}

	if err := readResponseSSE(body, &state.sseStreamOrder, state.sseHandlers(outputFormat)); err != nil {
		return state, err //nolint:nilnil // 생성 실패와 별개로 이미 관측한 사용량 영수증을 보존한다.
	}

	return state, nil
}

type imageGenerationOutputItemDoneEvent struct {
	Type string                            `json:"type"`
	Item responses.ResponseOutputItemUnion `json:"item"`
}

type imageGenerationCompletedEvent struct {
	Type     string              `json:"type"`
	Response *responses.Response `json:"response"`
}

func (state *imageGenerationStreamState) sseHandlers(outputFormat string) responseSSEHandlers {
	return responseSSEHandlers{semantic: map[string]sseEventHandler{
		outputTextDeltaEventType: func(envelope responseStreamEnvelope, _ string) (bool, error) {
			if err := appendOutputTextDelta(&state.text, envelope); err != nil {
				return false, fmt.Errorf("process image generation text delta: %w", err)
			}

			return false, nil
		},
		"response.output_item.done": func(_ responseStreamEnvelope, payload string) (bool, error) {
			if err := processImageGenerationOutputItemDone(state, payload, outputFormat); err != nil {
				return false, fmt.Errorf("process image generation output item done: %w", err)
			}

			return false, nil
		},
		responseCompletedEventType: func(_ responseStreamEnvelope, payload string) (bool, error) {
			if err := processImageGenerationCompleted(state, payload, outputFormat); err != nil {
				return false, fmt.Errorf("process image generation completed: %w", err)
			}

			return true, nil
		},
	}, failure: func(payload string) {
		state.refusalCode, _ = refusalStreamCode(payload)
	}}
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

func consumeCompletedImageGenerationResponse(state *imageGenerationStreamState, response *responses.Response, outputFormat string) error {
	completion, provided := responseMessageCompletion(response, state.model)
	if provided {
		state.textSuppressed = strings.TrimSpace(completion.Text) == ""
	}

	if provided || state.textSuppressed {
		state.text = boundedTextAccumulator{}
	}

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
		response := &responses.Response{Output: []responses.ResponseOutputItemUnion{*item}}
		completion, provided := responseMessageCompletion(response, "")

		if provided {
			state.textSuppressed = strings.TrimSpace(completion.Text) == ""
		}

		if state.textSuppressed {
			state.text = boundedTextAccumulator{}

			return nil
		}

		if state.text.Len() == 0 {
			if err := state.text.writeDelta(completion.Text); err != nil {
				return fmt.Errorf("append image generation output item text: %w", err)
			}
		}
	}

	return nil
}
