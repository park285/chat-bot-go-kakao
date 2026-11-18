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

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/analytics"
)

const (
	maxImageAPIResponseBytes      = maxSSEEventBytes
	maxImageAPIErrorResponseBytes = 4 << 10
	imageAPIModerationBlockedCode = "moderation_blocked"
)

type imageAPIResponse struct {
	Usage *struct {
		Input        int            `json:"input_tokens"`
		Output       int            `json:"output_tokens"`
		Total        int            `json:"total_tokens"`
		InputDetails jsontext.Value `json:"input_tokens_details"`
	} `json:"usage"`
	Data []struct {
		B64JSON string `json:"b64_json"`
	} `json:"data"`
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

func decodeImageAPIResponse(body io.Reader, source *ai.ImageGenerationRequest) (*ai.ImageGenerationResult, error) {
	if body == nil || source == nil {
		return nil, ai.ErrMalformedProviderEnvelope
	}

	raw, err := httputil.ReadAllLimited(body, maxImageAPIResponseBytes)
	if err != nil {
		if errors.Is(err, httputil.ErrResponseBodyTooLarge) {
			return nil, ai.ErrResponseOutputTooLarge
		}

		return nil, fmt.Errorf("read Images API response: %w", err)
	}

	var decoded imageAPIResponse

	if decodeErr := jsonv2.Unmarshal(raw, &decoded); decodeErr != nil {
		return nil, ai.ErrMalformedProviderEnvelope
	}

	var usage ai.TokenUsage

	var billing analytics.Billing

	if decoded.Usage != nil {
		usage = ai.TokenUsage{InputTokens: decoded.Usage.Input, OutputTokens: decoded.Usage.Output, TotalTokens: decoded.Usage.Total}
		billing = directImageBilling(decoded.Usage.InputDetails)
	}

	result := &ai.ImageGenerationResult{
		Usage: usage, UsageReported: decoded.Usage != nil, Billing: billing, Model: strings.TrimSpace(source.Model),
	}
	if len(decoded.Data) == 0 {
		if !result.UsageReported {
			return nil, ai.ErrMalformedProviderEnvelope
		}

		return result, ai.ErrMalformedProviderEnvelope //nolint:nilnil // 생성 실패와 별개로 이미 관측한 사용량 영수증을 보존한다.
	}

	imageData, err := base64.StdEncoding.DecodeString(strings.TrimSpace(decoded.Data[0].B64JSON))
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
