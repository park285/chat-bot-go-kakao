package openaicompat

import (
	"encoding/base64"
	"encoding/json/jsontext"
	jsonv2 "encoding/json/v2"
	"errors"
	"fmt"
	"io"
	"log/slog"
	"net/http"
	"strings"

	"github.com/park285/shared-go/v2/pkg/httputil"
	"github.com/park285/shared-go/v2/pkg/sse"

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/analytics"
)

const (
	maxImageAPIErrorResponseBytes = 4 << 10
	imageAPIModerationBlockedCode = "moderation_blocked"
	imageEditCompletedEventType   = "image_edit.completed"
)

type imageEditCompletedEvent struct {
	Type    string `json:"type"`
	B64JSON string `json:"b64_json"`
	Usage   *struct {
		Input        int            `json:"input_tokens"`
		Output       int            `json:"output_tokens"`
		Total        int            `json:"total_tokens"`
		InputDetails jsontext.Value `json:"input_tokens_details"`
	} `json:"usage"`
}

type imageAPIErrorResponse struct {
	Error struct {
		Code              string `json:"code"`
		ModerationDetails struct {
			ModerationStage string   `json:"moderation_stage"`
			Categories      []string `json:"categories"`
		} `json:"moderation_details"`
	} `json:"error"`
}

func consumeImageEditStream(body io.Reader, source *ai.ImageGenerationRequest) (*ai.ImageGenerationResult, error) {
	if body == nil || source == nil {
		return nil, ai.ErrMalformedProviderEnvelope
	}

	var (
		order     sseStreamOrder
		completed *imageEditCompletedEvent
		refused   bool
	)

	handlers := responseSSEHandlers{semantic: map[string]sseEventHandler{
		imageEditCompletedEventType: func(_ responseStreamEnvelope, payload string) (bool, error) {
			var event imageEditCompletedEvent

			if err := jsonv2.Unmarshal([]byte(payload), &event); err != nil {
				return false, fmt.Errorf("decode image_edit.completed: %w", ai.ErrMalformedProviderEnvelope)
			}

			completed = &event

			return true, nil
		},
	}, failure: func(payload string) {
		var envelope streamFailureEnvelope

		refused = jsonv2.Unmarshal([]byte(payload), &envelope) == nil && envelope.code() == imageAPIModerationBlockedCode
	}}

	if err := readResponseSSE(body, &order, handlers); err != nil {
		switch {
		case refused:
			return nil, fmt.Errorf("%w: %w", ai.ErrImageGenerationRefused, err)
		case errors.Is(err, sse.ErrEventTooLarge):
			return nil, ai.ErrResponseOutputTooLarge
		default:
			return nil, fmt.Errorf("read image edit stream: %w", err)
		}
	}

	if completed == nil {
		return nil, ai.ErrIncompleteImageStream
	}

	return imageEditResult(completed, source)
}

func imageEditResult(completed *imageEditCompletedEvent, source *ai.ImageGenerationRequest) (*ai.ImageGenerationResult, error) {
	var usage ai.TokenUsage

	var billing analytics.Billing

	if completed.Usage != nil {
		usage = ai.TokenUsage{InputTokens: completed.Usage.Input, OutputTokens: completed.Usage.Output, TotalTokens: completed.Usage.Total}
		billing = directImageBilling(completed.Usage.InputDetails)
	}

	result := &ai.ImageGenerationResult{
		Usage: usage, UsageReported: completed.Usage != nil, Billing: billing, Model: strings.TrimSpace(source.Model),
	}

	imageData, err := base64.StdEncoding.DecodeString(strings.TrimSpace(completed.B64JSON))
	if err != nil || len(imageData) == 0 {
		if !result.UsageReported {
			return nil, ai.ErrMalformedProviderEnvelope
		}

		return result, ai.ErrMalformedProviderEnvelope //nolint:nilnil // 생성 실패와 별개로 이미 관측한 사용량 영수증을 보존한다.
	}

	result.ImageData = imageData
	result.MIMEType = imageGenerationMIMEType(source.OutputFormat)

	return result, nil
}

func directImageBilling(raw jsontext.Value) analytics.Billing {
	var details struct {
		Text  *int64 `json:"text_tokens"`
		Image *int64 `json:"image_tokens"`
	}

	if err := jsonv2.Unmarshal(raw, &details); err != nil || details.Text == nil || details.Image == nil {
		return analytics.Billing{}
	}

	return analytics.Billing{Image: &analytics.ImageUsage{TextInput: *details.Text, ImageInput: *details.Image}}
}

func imageAPIProviderError(resp *http.Response, logger *slog.Logger, operation, logEvent string) error {
	if resp == nil {
		return errors.New("images API provider response is nil")
	}

	statusErr := &ai.ProviderStatusError{Operation: operation, StatusCode: resp.StatusCode}

	raw, err := httputil.ReadAllLimited(resp.Body, maxImageAPIErrorResponseBytes)
	if err != nil {
		return statusErr
	}

	var decoded imageAPIErrorResponse

	if err := jsonv2.Unmarshal(raw, &decoded); err != nil {
		return statusErr
	}

	if strings.TrimSpace(decoded.Error.Code) != imageAPIModerationBlockedCode {
		return statusErr
	}

	if logger != nil {
		logger.Warn(logEvent,
			"moderation_stage", strings.TrimSpace(decoded.Error.ModerationDetails.ModerationStage),
			"categories", strings.Join(decoded.Error.ModerationDetails.Categories, ","))
	}

	return fmt.Errorf("%w: %w", ai.ErrImageGenerationRefused, statusErr)
}
