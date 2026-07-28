package image

import (
	"context"
	"errors"
	"fmt"
	"log/slog"
	"strings"

	promptguard "github.com/park285/shared-go/pkg/promptguard"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/workerbudget"
)

var (
	errImageDownloadReturnedNoResult = errors.New("image download returned no result")
	errReferencedImagesTooLarge      = errors.New("referenced images exceed cumulative byte limit")
)

func (c Controller) HandleAskImageCommand(ctx context.Context, meta *types.MessageContext, _ parse.ParsedCommand) {
	if c.Deps.Runtime.RejectIfBanned(meta) {
		return
	}

	userID := strings.TrimSpace(meta.UserID)
	if userID == "" {
		c.Deps.Runtime.ObserveIgnoredCommand()

		return
	}

	c.Deps.Runtime.SendReplyWithPolicy(ctx, meta, c.Deps.Messages.Get("bot.image.usage"), types.ReplyPolicy{
		FailureLog: "send_image_usage_message_failed",
	})
}

func (c Controller) HandleAskImageTipCommand(ctx context.Context, meta *types.MessageContext, _ parse.ParsedCommand) {
	c.Deps.Runtime.SendReplyWithPolicy(ctx, meta, c.Deps.Messages.Get("bot.image.usage"), types.ReplyPolicy{
		FailureLog: "send_image_usage_message_failed",
	})
}

func (c Controller) HandleIncomingImageCommand(ctx context.Context, meta *types.MessageContext, imageURL string, parsed parse.ParsedCommand) bool {
	if !parsed.Accepted || strings.TrimSpace(parsed.Prompt) == "" {
		return false
	}

	if parsed.Kind == parse.CommandDrawImage || parsed.Kind == parse.CommandDrawImageEdit {
		c.Deps.Draw.HandleIncomingDrawImageEdit(ctx, meta, imageURL, parsed.Prompt, true)

		return true
	}

	if parsed.Kind != parse.CommandAsk && parsed.Kind != parse.CommandAskImage {
		return false
	}

	if c.Deps.Runtime.RejectIfBanned(meta) {
		return true
	}

	if strings.TrimSpace(meta.UserID) == "" {
		c.Deps.Runtime.ObserveIgnoredCommand()

		return true
	}

	if !c.Deps.Runtime.ResolveActiveSessionUnderLock(ctx, meta) {
		return true
	}

	if c.EnqueueImageQuestion(ctx, meta, imageURL, parsed.Prompt) {
		c.Deps.Metrics.ObserveBotAskAccepted()
	}

	return true
}

func (c Controller) HandleIncomingReferencedImageCommand(ctx context.Context, meta *types.MessageContext, imageURL string, parsed parse.ParsedCommand) bool {
	return c.HandleIncomingReferencedImagesCommand(ctx, meta, []string{imageURL}, parsed, false)
}

func (c Controller) HandleIncomingReferencedImagesCommand(
	ctx context.Context,
	meta *types.MessageContext,
	imageURLs []string,
	parsed parse.ParsedCommand,
	threadReference bool,
) bool {
	if !parsed.Accepted || strings.TrimSpace(parsed.Prompt) == "" {
		return false
	}

	switch parsed.Kind {
	case parse.CommandDrawImage, parse.CommandDrawImageEdit:
		if len(imageURLs) != 1 {
			if c.Deps.Runtime.RejectIfBanned(meta) {
				return true
			}

			if meta == nil || strings.TrimSpace(meta.UserID) == "" {
				c.Deps.Runtime.ObserveIgnoredCommand()

				return true
			}

			c.Deps.Runtime.SendReplyWithPolicy(ctx, meta, c.Deps.Messages.Get("bot.draw.multiple_references_unsupported"), types.ReplyPolicy{
				FailureLog: "send_draw_multiple_references_unsupported_failed",
			})

			return true
		}

		if threadReference && parsed.Kind == parse.CommandDrawImage {
			c.Deps.Draw.HandleIncomingThreadReferencedDrawImage(ctx, meta, imageURLs[0], parsed.Prompt)

			return true
		}

		c.Deps.Draw.HandleIncomingDrawImageEdit(ctx, meta, imageURLs[0], parsed.Prompt, true)

		return true
	case parse.CommandAsk, parse.CommandAskImage:
		if c.Deps.Runtime.RejectIfBanned(meta) {
			return true
		}

		if strings.TrimSpace(meta.UserID) == "" {
			c.Deps.Runtime.ObserveIgnoredCommand()

			return true
		}

		if !c.Deps.Runtime.ResolveActiveSessionUnderLock(ctx, meta) {
			return true
		}

		if c.EnqueueImageQuestions(ctx, meta, imageURLs, parsed.Prompt) {
			c.Deps.Metrics.ObserveBotAskAccepted()
		}

		return true
	default:
		return false
	}
}

func (c Controller) HandleIncomingThreadReferencedImageCommand(
	ctx context.Context,
	meta *types.MessageContext,
	imageURL string,
	parsed parse.ParsedCommand,
) bool {
	return c.HandleIncomingReferencedImagesCommand(ctx, meta, []string{imageURL}, parsed, true)
}

func (c Controller) HandleUnavailableReferencedImageCommand(
	ctx context.Context,
	meta *types.MessageContext,
	msgType string,
	attachmentPresent bool,
	parsed parse.ParsedCommand,
) bool {
	if !parsed.Accepted || strings.TrimSpace(parsed.Prompt) == "" {
		return false
	}

	if parsed.Kind != parse.CommandDrawImage && parsed.Kind != parse.CommandDrawImageEdit &&
		parsed.Kind != parse.CommandAsk && parsed.Kind != parse.CommandAskImage {
		return false
	}

	roomID := ""
	userID := ""
	threadScope := 0

	if meta != nil {
		roomID = meta.RoomID
		userID = strings.TrimSpace(meta.UserID)
		threadScope = meta.ThreadScope
	}

	if c.Deps.Logger != nil {
		c.Deps.Logger.Info("referenced_image_unavailable",
			slog.String("room", roomID),
			slog.String("user_id", userID),
			slog.String("type", strings.TrimSpace(msgType)),
			slog.Int("thread_scope", threadScope),
			slog.Bool("attachment_present", attachmentPresent),
		)
	}

	if c.Deps.Runtime.RejectIfBanned(meta) {
		return true
	}

	if userID == "" {
		c.Deps.Runtime.ObserveIgnoredCommand()

		return true
	}

	messageKey := "bot.image.reference_unavailable"
	failureLog := "send_image_reference_unavailable_message_failed"

	if parsed.Kind == parse.CommandDrawImage || parsed.Kind == parse.CommandDrawImageEdit {
		messageKey = "bot.draw.reference_unavailable"
		failureLog = "send_draw_reference_unavailable_message_failed"
	}

	c.Deps.Runtime.SendReplyWithPolicy(ctx, meta, c.Deps.Messages.Get(messageKey), types.ReplyPolicy{FailureLog: failureLog})

	return true
}

func (c Controller) ProcessImageQuestion(ctx context.Context, meta *types.MessageContext, imageURL, prompt string) {
	c.ProcessImageQuestions(ctx, meta, []string{imageURL}, prompt)
}

func (c Controller) ProcessImageQuestions(ctx context.Context, meta *types.MessageContext, imageURLs []string, prompt string) {
	userID := strings.TrimSpace(meta.UserID)
	if userID == "" {
		return
	}

	_, guardErr := c.Deps.Runtime.Check(promptguard.CheckRequest{
		Text: prompt, Source: promptguard.SourceImagePrompt, Enforcement: promptguard.EnforcementInteractive,
	})
	if guardErr != nil {
		c.Deps.Runtime.HandleGuardFailure(ctx, meta, guardErr)

		return
	}

	if c.Deps.Answer == nil || !c.Deps.Answer.SupportsVision() {
		if c.Deps.Logger != nil {
			c.Deps.Logger.Info("image_question_vision_unsupported",
				slog.String("room", meta.RoomID),
				slog.String("user_id", userID),
			)
		}

		c.Deps.Runtime.SendReplyWithPolicy(ctx, meta, c.Deps.Messages.Get("bot.image.vision_unavailable"), types.ReplyPolicy{
			FailureLog: "send_image_vision_unavailable_message_failed",
		})

		return
	}

	if c.Deps.Logger != nil {
		c.Deps.Logger.Debug("image_download_attempt",
			slog.String("room", meta.RoomID),
			slog.String("user_id", userID),
		)
	}

	results, totalBytes, failedURL, err := c.downloadReferencedImages(ctx, imageURLs)
	if err != nil {
		c.Deps.Runtime.LogImageDownloadFailure(userID, err, failedURL)
		c.Deps.Runtime.SendReplyWithPolicy(ctx, meta, c.Deps.Messages.Get("bot.image.download_failed"), types.ReplyPolicy{
			FailureLog: "send_image_download_failure_message_failed",
		})

		return
	}

	if c.Deps.Logger != nil {
		c.Deps.Logger.Debug("image_download_success",
			slog.String("room", meta.RoomID),
			slog.String("user_id", userID),
			slog.Int("image_count", len(results)),
			slog.Int("size_bytes", totalBytes),
		)
	}

	c.Deps.Answer.RunImageAnswerPipeline(ctx, meta, prompt, results)
}

func (c Controller) downloadReferencedImages(
	ctx context.Context,
	imageURLs []string,
) ([]ImageDownloadResult, int, string, error) {
	downloadCtx, cancel := context.WithTimeout(ctx, workerbudget.ReferencedImageDownloadBudget)
	defer cancel()

	results := make([]ImageDownloadResult, 0, len(imageURLs))
	totalBytes := 0

	for _, imageURL := range imageURLs {
		remainingBytes := MaxImageDownloadSize - totalBytes
		if remainingBytes <= 0 {
			return nil, 0, imageURL, errReferencedImagesTooLarge
		}

		result, err := c.Deps.Runtime.DownloadImage(
			withImageDownloadByteLimit(downloadCtx, remainingBytes),
			imageURL,
		)
		if err != nil {
			return nil, 0, imageURL, fmt.Errorf("download referenced image: %w", err)
		}

		if result == nil {
			return nil, 0, imageURL, errImageDownloadReturnedNoResult
		}

		totalBytes += len(result.Data)
		if totalBytes > MaxImageDownloadSize {
			return nil, 0, imageURL, errReferencedImagesTooLarge
		}

		results = append(results, *result)
	}

	return results, totalBytes, "", nil
}

func (c Controller) LogImageDownloadFailure(userID string, _ error, _ string) {
	if c.Deps.Logger == nil {
		return
	}

	c.Deps.Logger.Error("image_download_failed",
		slog.String("user_id", userID),
	)
}
