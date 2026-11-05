package image

import (
	"context"
	"errors"
	"fmt"
	"log/slog"
	"net"
	"strings"

	iris "github.com/park285/iris-client-go/v5/iris"
	"github.com/park285/iris-client-go/v5/webhook"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/media"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/privacylog"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/workerbudget"
)

const (
	imageDownloadSourceURL       = "url"
	imageDownloadSourceIrisMedia = "iris_media"

	imageDownloadFailureInvalid    = "invalid"
	imageDownloadFailureIris4xx    = "iris_4xx"
	imageDownloadFailureIris5xx    = "iris_5xx"
	imageDownloadFailureTransport  = "transport"
	imageDownloadFailureTimeout    = "timeout"
	imageDownloadFailureFormat     = "format"
	imageDownloadFailureIntegrity  = "integrity"
	imageDownloadFailureSize       = "size"
	imageDownloadFailureIncomplete = "incomplete"
	imageDownloadFailureUnknown    = "unknown"
)

func (c Controller) downloadImageSources(
	ctx context.Context,
	sources []media.ImageSource,
) ([]types.ImageDownloadResult, int, string, error) {
	downloadCtx, cancel := context.WithTimeout(ctx, workerbudget.ReferencedImageDownloadBudget)
	defer cancel()

	budget, err := mediaBatchBudget(sources)
	if err != nil {
		return nil, 0, "", fmt.Errorf("prepare referenced image media budget: %w", err)
	}

	results := make([]types.ImageDownloadResult, 0, len(sources))
	totalBytes := 0

	for _, source := range sources {
		failedURL := strings.TrimSpace(source.URL)
		remainingBytes := MaxImageDownloadSize - totalBytes

		if remainingBytes <= 0 {
			return nil, 0, failedURL, errReferencedImagesTooLarge
		}

		result, err := c.downloadImageSource(WithDownloadByteLimit(downloadCtx, remainingBytes), source, budget)
		if err != nil {
			return nil, 0, failedURL, fmt.Errorf("download referenced image: %w", err)
		}

		if result == nil {
			return nil, 0, failedURL, errImageDownloadReturnedNoResult
		}

		totalBytes += len(result.Data)
		if totalBytes > MaxImageDownloadSize {
			return nil, 0, failedURL, errReferencedImagesTooLarge
		}

		results = append(results, *result)
	}

	return results, totalBytes, "", nil
}

func (c Controller) downloadImageSource(ctx context.Context, source media.ImageSource, budget *media.BatchBudget) (*types.ImageDownloadResult, error) {
	if err := source.Validate(); err != nil {
		return nil, fmt.Errorf("validate image source: %w", err)
	}

	if source.MediaRef == nil {
		result, err := c.Deps.Runtime.DownloadImage(ctx, strings.TrimSpace(source.URL))
		if err != nil {
			return nil, fmt.Errorf("download image source URL: %w", err)
		}

		return result, nil
	}

	if source.MediaRef.Type == webhook.MessageTypeFile {
		result, err := c.downloadFileImageSource(ctx, *source.MediaRef, budget)
		if err != nil {
			return nil, fmt.Errorf("download file image source: %w", err)
		}

		return result, nil
	}

	result, err := c.downloadImageCapabilitySource(ctx, *source.MediaRef, budget)
	if err != nil {
		return nil, fmt.Errorf("download image capability source: %w", err)
	}

	return result, nil
}

func (c Controller) downloadFileImageSource(
	ctx context.Context,
	ref media.MediaRef,
	budget *media.BatchBudget,
) (*types.ImageDownloadResult, error) {
	if c.Deps.MediaAssembler == nil {
		return nil, errFileAnalysisUnsupported
	}

	assembled, err := c.Deps.MediaAssembler.AssembleWithByteLimit(ctx, ref, budget, imageDownloadByteLimit(ctx))
	if err != nil {
		if errors.Is(err, media.ErrMediaFormat) {
			return nil, fmt.Errorf("%w: %w", errFileAnalysisUnsupported, err)
		}

		return nil, fmt.Errorf("assemble file image source: %w", err)
	}

	if err := assembled.ValidateImage(); err != nil {
		return nil, fmt.Errorf("%w: %w", errFileAnalysisUnsupported, err)
	}

	return &types.ImageDownloadResult{Data: assembled.Data, MIMEType: assembled.MIMEType}, nil
}

func (c Controller) downloadImageCapabilitySource(
	ctx context.Context,
	ref media.MediaRef,
	budget *media.BatchBudget,
) (*types.ImageDownloadResult, error) {
	if c.Deps.MediaAssembler == nil {
		return nil, media.ErrMediaFormat
	}

	assembled, err := c.Deps.MediaAssembler.Assemble(ctx, ref, budget)
	if err != nil {
		return nil, fmt.Errorf("assemble image source: %w", err)
	}

	return &types.ImageDownloadResult{Data: assembled.Data, MIMEType: assembled.MIMEType}, nil
}

func mediaBatchBudget(sources []media.ImageSource) (*media.BatchBudget, error) {
	for _, source := range sources {
		if err := source.Validate(); err != nil {
			return nil, fmt.Errorf("validate media batch source: %w", err)
		}

		if source.MediaRef != nil && source.MediaRef.Type == webhook.MessageTypeMultiPhoto {
			budget, err := media.NewBatchBudget(*source.MediaRef)
			if err != nil {
				return nil, fmt.Errorf("create media batch budget: %w", err)
			}

			return budget, nil
		}
	}

	return new(media.BatchBudget), nil
}

func URLSources(imageURLs []string) []media.ImageSource {
	sources := make([]media.ImageSource, 0, len(imageURLs))
	for _, imageURL := range imageURLs {
		source, err := media.NewURLSource(imageURL)
		if err != nil {
			return nil
		}

		sources = append(sources, source)
	}

	return sources
}

func validVisionSources(sources []media.ImageSource) bool {
	if len(sources) > MaxReferencedImageCount || media.ValidateImageSourceSet(sources) != nil {
		return false
	}

	return true
}

func singleURLSource(sources []media.ImageSource) (string, bool) {
	if len(sources) != 1 || sources[0].MediaRef != nil {
		return "", false
	}

	value := strings.TrimSpace(sources[0].URL)

	return value, value != ""
}

func (c Controller) handleUnavailableDirectSource(ctx context.Context, meta *types.MessageContext, parsed parse.ParsedCommand) bool {
	if !parsed.Accepted || strings.TrimSpace(parsed.Prompt) == "" {
		return false
	}

	if parsed.Kind != parse.CommandAsk && parsed.Kind != parse.CommandAskImage &&
		parsed.Kind != parse.CommandDrawImage && parsed.Kind != parse.CommandDrawImageEdit {
		return false
	}

	if c.Deps.Runtime.RejectIfBanned(meta) {
		return true
	}

	if meta == nil || strings.TrimSpace(meta.UserID) == "" {
		c.Deps.Runtime.ObserveIgnoredCommand()

		return true
	}

	c.Deps.Runtime.SendReplyWithPolicy(ctx, meta, c.Deps.Messages.Get("bot.image.download_failed"), types.ReplyPolicy{
		FailureLog: "send_image_download_failure_message_failed",
	})

	return true
}

func (c Controller) LogImageDownloadFailure(userID string, err error, imageURL string) {
	if c.Deps.Logger == nil {
		return
	}

	c.Deps.Logger.Error("image_download_failed",
		slog.String("user_id", privacylog.Ref(userID)),
		slog.String("source_kind", imageDownloadSourceKind(imageURL)),
		slog.String("reason", imageDownloadFailureReason(err)),
	)
}

func imageDownloadSourceKind(imageURL string) string {
	if strings.TrimSpace(imageURL) != "" {
		return imageDownloadSourceURL
	}

	return imageDownloadSourceIrisMedia
}

func imageDownloadFailureReason(err error) string {
	if errors.Is(err, context.DeadlineExceeded) {
		return imageDownloadFailureTimeout
	}

	if httpErr, ok := errors.AsType[*iris.HTTPError](err); ok && httpErr != nil {
		switch {
		case httpErr.StatusCode >= 400 && httpErr.StatusCode < 500:
			return imageDownloadFailureIris4xx
		case httpErr.StatusCode >= 500 && httpErr.StatusCode < 600:
			return imageDownloadFailureIris5xx
		}
	}

	switch {
	case errors.Is(err, media.ErrInvalidImageSource),
		errors.Is(err, media.ErrInvalidMediaRef),
		errors.Is(err, media.ErrInvalidChunkResponse),
		errors.Is(err, media.ErrMediaMetadata),
		errors.Is(err, media.ErrMediaClientNil),
		errors.Is(err, media.ErrMediaBudgetNil),
		errors.Is(err, media.ErrMediaBudgetMismatch),
		errors.Is(err, media.ErrMediaAlreadyConsumed),
		errors.Is(err, ErrImageDownloadNotHTTPS),
		errors.Is(err, ErrImageDownloadHostDenied),
		errors.Is(err, ErrImageDownloadRedirect):
		return imageDownloadFailureInvalid
	case errors.Is(err, media.ErrMediaTooLarge), errors.Is(err, errReferencedImagesTooLarge):
		return imageDownloadFailureSize
	case errors.Is(err, media.ErrMediaIntegrity):
		return imageDownloadFailureIntegrity
	case errors.Is(err, media.ErrMediaFormat), errors.Is(err, ErrImageDownloadContentType):
		return imageDownloadFailureFormat
	case errors.Is(err, media.ErrMediaIncomplete), errors.Is(err, errImageDownloadReturnedNoResult):
		return imageDownloadFailureIncomplete
	}

	if networkErr, ok := errors.AsType[net.Error](err); ok {
		if networkErr.Timeout() {
			return imageDownloadFailureTimeout
		}

		return imageDownloadFailureTransport
	}

	if errors.Is(err, iris.ErrTransport) || errors.Is(err, context.Canceled) {
		return imageDownloadFailureTransport
	}

	return imageDownloadFailureUnknown
}
