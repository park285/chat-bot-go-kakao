package image

import (
	"context"
	"log/slog"
	"strings"

	promptguard "github.com/park285/shared-go/pkg/promptguard"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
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
	if !parsed.Accepted || strings.TrimSpace(parsed.Prompt) == "" {
		return false
	}

	switch parsed.Kind {
	case parse.CommandDrawImage, parse.CommandDrawImageEdit:
		c.Deps.Draw.HandleIncomingDrawImageEdit(ctx, meta, imageURL, parsed.Prompt, true)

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

		if c.EnqueueImageQuestion(ctx, meta, imageURL, parsed.Prompt) {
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
	if parsed.Kind != parse.CommandDrawImage {
		return c.HandleIncomingReferencedImageCommand(ctx, meta, imageURL, parsed)
	}

	if !parsed.Accepted || strings.TrimSpace(parsed.Prompt) == "" {
		return false
	}

	c.Deps.Draw.HandleIncomingThreadReferencedDrawImage(ctx, meta, imageURL, parsed.Prompt)

	return true
}

func (c Controller) HandleUnavailableReferencedImageCommand(
	ctx context.Context,
	meta *types.MessageContext,
	msgType string,
	attachmentPresent bool,
	parsed parse.ParsedCommand,
) bool {
	if !parsed.Accepted || parsed.Kind != parse.CommandDrawImage || strings.TrimSpace(parsed.Prompt) == "" {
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

	c.Deps.Runtime.SendReplyWithPolicy(ctx, meta, c.Deps.Messages.Get("bot.draw.reference_unavailable"), types.ReplyPolicy{
		FailureLog: "send_draw_reference_unavailable_message_failed",
	})

	return true
}

func (c Controller) ProcessImageQuestion(ctx context.Context, meta *types.MessageContext, imageURL, prompt string) {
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

	result, err := c.Deps.Runtime.DownloadImage(ctx, imageURL)
	if err != nil {
		c.Deps.Runtime.LogImageDownloadFailure(userID, err, imageURL)
		c.Deps.Runtime.SendReplyWithPolicy(ctx, meta, c.Deps.Messages.Get("bot.image.download_failed"), types.ReplyPolicy{
			FailureLog: "send_image_download_failure_message_failed",
		})

		return
	}

	if c.Deps.Logger != nil {
		c.Deps.Logger.Debug("image_download_success",
			slog.String("room", meta.RoomID),
			slog.String("user_id", userID),
			slog.Int("size_bytes", len(result.Data)),
			slog.String("mime_type", result.MIMEType),
		)
	}

	c.Deps.Answer.RunImageAnswerPipeline(ctx, meta, prompt, result.Data, result.MIMEType)
}

func (c Controller) LogImageDownloadFailure(userID string, _ error, _ string) {
	if c.Deps.Logger == nil {
		return
	}

	c.Deps.Logger.Error("image_download_failed",
		slog.String("user_id", userID),
	)
}
