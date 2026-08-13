package image

import (
	"context"
	"errors"
	"fmt"
	"log/slog"
	"strings"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/media"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/workerbudget"
)

func (c Controller) downloadReferencedImages(
	ctx context.Context,
	imageURLs []string,
) ([]ImageDownloadResult, int, string, error) {
	return c.downloadImageSources(ctx, URLSources(imageURLs))
}

func (c Controller) downloadImageSources(
	ctx context.Context,
	sources []media.ImageSource,
) ([]ImageDownloadResult, int, string, error) {
	downloadCtx, cancel := context.WithTimeout(ctx, workerbudget.ReferencedImageDownloadBudget)
	defer cancel()

	budget, err := mediaBatchBudget(sources)
	if err != nil {
		return nil, 0, "", err
	}

	results := make([]ImageDownloadResult, 0, len(sources))
	totalBytes := 0

	for _, source := range sources {
		failedURL := strings.TrimSpace(source.URL)
		remainingBytes := MaxImageDownloadSize - totalBytes

		if remainingBytes <= 0 {
			return nil, 0, failedURL, errReferencedImagesTooLarge
		}

		result, err := c.downloadImageSource(withImageDownloadByteLimit(downloadCtx, remainingBytes), source, budget)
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

func (c Controller) downloadImageSource(ctx context.Context, source media.ImageSource, budget *media.BatchBudget) (*ImageDownloadResult, error) {
	if err := source.Validate(); err != nil {
		return nil, err
	}

	if source.MediaRef == nil {
		return c.Deps.Runtime.DownloadImage(ctx, strings.TrimSpace(source.URL))
	}

	if source.MediaRef.Type == media.MessageTypeFile {
		if c.Deps.MediaAssembler == nil {
			return nil, errFileAnalysisUnsupported
		}

		assembled, err := c.Deps.MediaAssembler.AssembleWithByteLimit(
			ctx,
			*source.MediaRef,
			budget,
			imageDownloadByteLimit(ctx),
		)
		if err != nil {
			if errors.Is(err, media.ErrMediaFormat) {
				return nil, fmt.Errorf("%w: %w", errFileAnalysisUnsupported, err)
			}

			return nil, err
		}

		if err := assembled.ValidateImage(); err != nil {
			return nil, fmt.Errorf("%w: %w", errFileAnalysisUnsupported, err)
		}

		return &ImageDownloadResult{Data: assembled.Data, MIMEType: assembled.MIMEType}, nil
	}

	if c.Deps.MediaAssembler == nil {
		return nil, media.ErrMediaFormat
	}

	assembled, err := c.Deps.MediaAssembler.Assemble(ctx, *source.MediaRef, budget)
	if err != nil {
		return nil, err
	}

	return &ImageDownloadResult{Data: assembled.Data, MIMEType: assembled.MIMEType}, nil
}

func mediaBatchBudget(sources []media.ImageSource) (*media.BatchBudget, error) {
	for _, source := range sources {
		if err := source.Validate(); err != nil {
			return nil, err
		}

		if source.MediaRef != nil && source.MediaRef.Type == media.MessageTypeMultiImage {
			return media.NewBatchBudget(*source.MediaRef)
		}
	}

	return nil, nil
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

func (c Controller) LogImageDownloadFailure(userID string, _ error, _ string) {
	if c.Deps.Logger == nil {
		return
	}

	c.Deps.Logger.Error("image_download_failed",
		slog.String("user_id", userID),
	)
}
