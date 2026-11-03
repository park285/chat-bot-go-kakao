package image

import (
	"context"
	"errors"
	"log/slog"
	"strings"

	promptguard "github.com/park285/shared-go/v2/pkg/promptguard"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/media"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/privacylog"
)

var (
	errImageDownloadReturnedNoResult = errors.New("image download returned no result")
	errReferencedImagesTooLarge      = errors.New("referenced images exceed cumulative byte limit")
	errFileAnalysisUnsupported       = errors.New("file analysis unsupported")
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
	return c.HandleIncomingImageSourcesCommand(ctx, meta, URLSources([]string{imageURL}), parsed)
}

func (c Controller) HandleIncomingImageSourcesCommand(
	ctx context.Context,
	meta *types.MessageContext,
	sources []media.ImageSource,
	parsed parse.ParsedCommand,
) bool {
	if !parsed.Accepted || strings.TrimSpace(parsed.Prompt) == "" {
		return false
	}

	if !validVisionSources(sources) {
		return c.handleUnavailableDirectSource(ctx, meta, parsed)
	}

	if parsed.Kind.IsDrawImage() {
		return c.handleDirectDrawSources(ctx, meta, sources, parsed)
	}

	if parsed.Kind != parse.CommandAsk && parsed.Kind != parse.CommandAskImage {
		return false
	}

	return c.handleImageQuestionSources(ctx, meta, sources, parsed.Prompt)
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
	return c.HandleIncomingReferencedSourcesCommand(ctx, meta, URLSources(imageURLs), parsed, threadReference)
}

func (c Controller) HandleIncomingReferencedSourcesCommand(
	ctx context.Context,
	meta *types.MessageContext,
	sources []media.ImageSource,
	parsed parse.ParsedCommand,
	threadReference bool,
) bool {
	if !parsed.Accepted || strings.TrimSpace(parsed.Prompt) == "" {
		return false
	}

	if !validVisionSources(sources) {
		return c.HandleUnavailableReferencedImageCommand(ctx, meta, "", true, parsed)
	}

	if parsed.Kind.IsDrawImage() {
		return c.handleReferencedDrawSources(ctx, meta, sources, parsed, threadReference)
	}

	if parsed.Kind.IsQuestion() {
		return c.handleImageQuestionSources(ctx, meta, sources, parsed.Prompt)
	}

	return false
}

func (c Controller) handleDirectDrawSources(
	ctx context.Context,
	meta *types.MessageContext,
	sources []media.ImageSource,
	parsed parse.ParsedCommand,
) bool {
	if len(sources) != 1 {
		return c.handleUnavailableDirectSource(ctx, meta, parsed)
	}

	if sources[0].MediaRef != nil {
		c.Deps.Draw.HandleIncomingDrawImageEditSource(ctx, meta, sources[0], parsed.Prompt, true)

		return true
	}

	imageURL, ok := singleURLSource(sources)
	if !ok {
		return c.handleUnavailableDirectSource(ctx, meta, parsed)
	}

	c.Deps.Draw.HandleIncomingDrawImageEdit(ctx, meta, imageURL, parsed.Prompt, true)

	return true
}

func (c Controller) handleReferencedDrawSources(
	ctx context.Context,
	meta *types.MessageContext,
	sources []media.ImageSource,
	parsed parse.ParsedCommand,
	threadReference bool,
) bool {
	if len(sources) != 1 {
		return c.rejectMultipleReferencedDrawSources(ctx, meta)
	}

	if threadReference && parsed.Kind == parse.CommandDrawImage {
		return c.handleThreadReferencedDrawSource(ctx, meta, sources, parsed)
	}

	if sources[0].MediaRef != nil {
		c.Deps.Draw.HandleIncomingDrawImageEditSource(ctx, meta, sources[0], parsed.Prompt, true)

		return true
	}

	imageURL, ok := singleURLSource(sources)
	if !ok {
		return c.HandleUnavailableReferencedImageCommand(ctx, meta, "", true, parsed)
	}

	c.Deps.Draw.HandleIncomingDrawImageEdit(ctx, meta, imageURL, parsed.Prompt, true)

	return true
}

func (c Controller) rejectMultipleReferencedDrawSources(ctx context.Context, meta *types.MessageContext) bool {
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

func (c Controller) handleThreadReferencedDrawSource(
	ctx context.Context,
	meta *types.MessageContext,
	sources []media.ImageSource,
	parsed parse.ParsedCommand,
) bool {
	if sources[0].MediaRef != nil {
		c.Deps.Draw.HandleIncomingThreadReferencedDrawImageSource(ctx, meta, sources[0], parsed.Prompt)

		return true
	}

	imageURL, ok := singleURLSource(sources)
	if !ok {
		return c.HandleUnavailableReferencedImageCommand(ctx, meta, "", true, parsed)
	}

	c.Deps.Draw.HandleIncomingThreadReferencedDrawImage(ctx, meta, imageURL, parsed.Prompt)

	return true
}

func (c Controller) handleImageQuestionSources(
	ctx context.Context,
	meta *types.MessageContext,
	sources []media.ImageSource,
	prompt string,
) bool {
	if c.Deps.Runtime.RejectIfBanned(meta) {
		return true
	}

	if strings.TrimSpace(meta.UserID) == "" {
		c.Deps.Runtime.ObserveIgnoredCommand()

		return true
	}

	if !c.Deps.Runtime.ResolveImageSessionUnderLock(ctx, meta) {
		return true
	}

	if c.EnqueueImageSources(ctx, meta, sources, prompt) {
		c.Deps.Metrics.ObserveBotAskAccepted()
	}

	return true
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
			slog.String("user_id", privacylog.Ref(userID)),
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
	c.ProcessImageSources(ctx, meta, URLSources(imageURLs), prompt)
}

func (c Controller) ProcessImageSources(ctx context.Context, meta *types.MessageContext, sources []media.ImageSource, prompt string) {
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

	if c.Deps.Answer == nil {
		c.Deps.Runtime.SendReplyWithPolicy(ctx, meta, c.visionUnavailableReply(meta), types.ReplyPolicy{
			FailureLog: "send_image_vision_unavailable_message_failed",
		})

		return
	}

	c.Deps.Answer.RunImageAnswerPipeline(ctx, meta, prompt, func(prepareCtx context.Context) AnswerImagesPreparation {
		return c.prepareAnswerImages(prepareCtx, meta, sources)
	})
}

func (c Controller) prepareAnswerImages(ctx context.Context, meta *types.MessageContext, sources []media.ImageSource) AnswerImagesPreparation {
	if !c.Deps.Answer.SupportsVision() {
		return AnswerImagesPreparation{ReplyText: c.visionUnavailableReply(meta)}
	}

	userID := strings.TrimSpace(meta.UserID)

	// Debug가 꺼져 있으면 privacylog.Ref의 해시 계산까지 건너뛴다.
	if c.Deps.Logger != nil && c.Deps.Logger.Enabled(ctx, slog.LevelDebug) {
		c.Deps.Logger.Debug("image_download_attempt",
			slog.String("room", meta.RoomID),
			slog.String("user_id", privacylog.Ref(userID)),
		)
	}

	results, totalBytes, failedURL, err := c.downloadImageSources(ctx, sources)
	if err != nil {
		if errors.Is(err, errFileAnalysisUnsupported) {
			return AnswerImagesPreparation{ReplyText: c.Deps.Messages.Get("bot.image.file_analysis_unsupported")}
		}

		c.Deps.Runtime.LogImageDownloadFailure(userID, err, failedURL)

		return AnswerImagesPreparation{ReplyText: c.Deps.Messages.Get("bot.image.download_failed")}
	}

	if c.Deps.Logger != nil && c.Deps.Logger.Enabled(ctx, slog.LevelDebug) {
		c.Deps.Logger.Debug("image_download_success",
			slog.String("room", meta.RoomID),
			slog.String("user_id", privacylog.Ref(userID)),
			slog.Int("image_count", len(results)),
			slog.Int("size_bytes", totalBytes),
		)
	}

	return AnswerImagesPreparation{Images: results, Ready: true}
}

func (c Controller) visionUnavailableReply(meta *types.MessageContext) string {
	if c.Deps.Logger != nil {
		c.Deps.Logger.Info("image_question_vision_unsupported",
			slog.String("room", meta.RoomID),
			slog.String("user_id", privacylog.Ref(strings.TrimSpace(meta.UserID))),
		)
	}

	return c.Deps.Messages.Get("bot.image.vision_unavailable")
}
