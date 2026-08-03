package cliproxy

import (
	"encoding/base64"
	"errors"
	"fmt"
	"io"
	"log/slog"
	"net/http"
	"strings"

	json "github.com/park285/shared-go/pkg/json"
)

const (
	maxImageAPIResponseBytes      = maxSSEEventBytes
	maxImageAPIErrorResponseBytes = 4 << 10
	imageAPIModerationBlockedCode = "moderation_blocked"
)

type imageAPIResponse struct {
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

func decodeImageAPIResponse(body io.Reader, source *ImageGenerationRequest, emptyDataErr error) (*ImageGenerationResult, error) {
	if body == nil || source == nil {
		return nil, ErrMalformedProviderEnvelope
	}

	raw, err := io.ReadAll(io.LimitReader(body, maxImageAPIResponseBytes+1))
	if err != nil {
		return nil, fmt.Errorf("read Images API response: %w", err)
	}

	if len(raw) > maxImageAPIResponseBytes {
		return nil, ErrResponseOutputTooLarge
	}

	var decoded imageAPIResponse

	if decodeErr := json.Unmarshal(raw, &decoded); decodeErr != nil {
		return nil, ErrMalformedProviderEnvelope
	}

	if len(decoded.Data) == 0 {
		if emptyDataErr == nil {
			emptyDataErr = ErrMalformedProviderEnvelope
		}

		return nil, emptyDataErr
	}

	imageData, err := base64.StdEncoding.DecodeString(strings.TrimSpace(decoded.Data[0].B64JSON))
	if err != nil || len(imageData) == 0 {
		return nil, ErrMalformedProviderEnvelope
	}

	return &ImageGenerationResult{
		ImageData: imageData,
		MIMEType:  imageGenerationMIMEType(source.OutputFormat),
		Model:     strings.TrimSpace(source.Model),
	}, nil
}

func imageAPIProviderError(resp *http.Response, logger *slog.Logger, operation, logEvent string) error {
	if resp == nil {
		return errors.New("images API provider response is nil")
	}

	statusErr := contentFreeProviderStatusError(operation, resp.StatusCode)

	raw, err := io.ReadAll(io.LimitReader(resp.Body, maxImageAPIErrorResponseBytes+1))
	if err != nil || len(raw) > maxImageAPIErrorResponseBytes {
		return statusErr
	}

	var decoded imageAPIErrorResponse

	if err := json.Unmarshal(raw, &decoded); err != nil {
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

	return fmt.Errorf("%w: %w", ErrImageGenerationRefused, statusErr)
}
