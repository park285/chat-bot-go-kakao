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

type imageModerationDetails struct {
	ModerationStage string   `json:"moderation_stage"`
	Categories      []string `json:"categories"`
}

type imageAPIErrorResponse struct {
	Error struct {
		Code              string                 `json:"code"`
		ModerationDetails imageModerationDetails `json:"moderation_details"`
	} `json:"error"`
}

func consumeImageEditStream(body io.Reader, source *ai.ImageGenerationRequest, logger *slog.Logger) (*ai.ImageGenerationResult, error) {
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
		var code string

		code, refused = refusalStreamCode(payload)
		if refused {
			logImageRefusal(logger, "image_edit_refused", code, streamModerationDetails(payload))
		}
	}}

	if err := readResponseSSE(body, &order, handlers); err != nil {
		return imageEditReceipt(completed, source), imageEditStreamError(err, refused) //nolint:nilnil // 생성 실패와 별개로 이미 관측한 사용량 영수증을 보존한다.
	}

	if completed == nil {
		return nil, ai.ErrIncompleteImageStream
	}

	return imageEditResult(completed, source)
}

func imageEditStreamError(err error, refused bool) error {
	switch {
	case refused:
		return fmt.Errorf("%w: %w", ai.ErrImageGenerationRefused, err)
	case errors.Is(err, sse.ErrEventTooLarge):
		return ai.ErrResponseOutputTooLarge
	default:
		return fmt.Errorf("read image edit stream: %w", err)
	}
}

func imageEditReceipt(completed *imageEditCompletedEvent, source *ai.ImageGenerationRequest) *ai.ImageGenerationResult {
	if completed == nil || completed.Usage == nil {
		return nil
	}

	return &ai.ImageGenerationResult{
		Usage:         ai.TokenUsage{InputTokens: completed.Usage.Input, OutputTokens: completed.Usage.Output, TotalTokens: completed.Usage.Total},
		UsageReported: true,
		Billing:       directImageBilling(completed.Usage.InputDetails),
		Model:         strings.TrimSpace(source.Model),
	}
}

func imageEditResult(completed *imageEditCompletedEvent, source *ai.ImageGenerationRequest) (*ai.ImageGenerationResult, error) {
	result := imageEditReceipt(completed, source)
	if result == nil {
		result = &ai.ImageGenerationResult{Model: strings.TrimSpace(source.Model)}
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

	logImageRefusal(logger, logEvent, imageAPIModerationBlockedCode, decoded.Error.ModerationDetails)

	return fmt.Errorf("%w: %w", ai.ErrImageGenerationRefused, statusErr)
}

func streamModerationDetails(payload string) imageModerationDetails {
	var decoded imageAPIErrorResponse

	if err := jsonv2.Unmarshal([]byte(payload), &decoded); err != nil {
		return imageModerationDetails{}
	}

	return decoded.Error.ModerationDetails
}

func logImageRefusal(logger *slog.Logger, logEvent, code string, details imageModerationDetails) {
	if logger == nil {
		return
	}

	attrs := []any{"code", code}

	if stage := strings.TrimSpace(details.ModerationStage); stage != "" {
		attrs = append(attrs, "moderation_stage", stage)
	}

	if len(details.Categories) > 0 {
		attrs = append(attrs, "categories", strings.Join(details.Categories, ","))
	}

	logger.Warn(logEvent, attrs...)
}
