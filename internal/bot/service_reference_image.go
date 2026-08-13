package bot

import (
	"context"
	"log/slog"
	"strings"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/image"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/media"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

func (s *Service) handleIncomingReferencedImage(
	ctx context.Context,
	msg *types.IncomingMessage,
	meta *types.MessageContext,
	parsed parse.ParsedCommand,
	reference referencedReplyContext,
) bool {
	if msg == nil || !reference.Applicable {
		return false
	}

	if invalidThreadSourceImageReference(msg, parsed, reference) {
		if reference.MediaDeclared {
			return newImagePackageController(s).HandleUnavailableReferencedImageCommand(
				ctx,
				imageMetaFromMessageContext(meta),
				msg.Type,
				strings.TrimSpace(msg.Attachment) != "",
				parsed,
			)
		}

		return false
	}

	observeReferencedContext(s.logger, reference)

	controller := newImagePackageController(s)
	imageMeta := imageMetaFromMessageContext(meta)

	if handleReferencedVisualSources(ctx, msg, meta, parsed, reference, controller, imageMeta, s.logger) {
		return true
	}

	return handleUnavailableReferencedVisual(ctx, msg, meta, parsed, reference, controller, imageMeta, s.logger)
}

func invalidThreadSourceImageReference(
	msg *types.IncomingMessage,
	parsed parse.ParsedCommand,
	reference referencedReplyContext,
) bool {
	return reference.ThreadReference && isQuestionCommand(parsed.Kind) &&
		!reference.matchesThreadSourceImage(msg.ThreadID)
}

func handleReferencedVisualSources(
	ctx context.Context,
	msg *types.IncomingMessage,
	meta *types.MessageContext,
	parsed parse.ParsedCommand,
	reference referencedReplyContext,
	controller image.Controller,
	imageMeta *types.MessageContext,
	logger *slog.Logger,
) bool {
	if len(reference.ImageSources) > 0 {
		if controller.HandleIncomingReferencedSourcesCommand(
			ctx,
			imageMeta,
			reference.ImageSources,
			parsed,
			reference.ThreadReference,
		) {
			logHandledImageCommand(logger, msg, meta, parsed)

			return true
		}
	}

	if len(reference.ImageURLs) > 0 {
		if controller.HandleIncomingReferencedImagesCommand(
			ctx,
			imageMeta,
			reference.ImageURLs,
			parsed,
			reference.ThreadReference,
		) {
			logHandledImageCommand(logger, msg, meta, parsed)

			return true
		}
	}

	return false
}

func handleUnavailableReferencedVisual(
	ctx context.Context,
	msg *types.IncomingMessage,
	meta *types.MessageContext,
	parsed parse.ParsedCommand,
	reference referencedReplyContext,
	controller image.Controller,
	imageMeta *types.MessageContext,
	logger *slog.Logger,
) bool {
	visualUnavailable := reference.VisualDeclared && referencedImageCount(reference) == 0
	legacyExplicitUnavailable := reference.ExplicitReply &&
		(parsed.Kind == parse.CommandDrawImage || parsed.Kind == parse.CommandDrawImageEdit)

	if (visualUnavailable || legacyExplicitUnavailable) && controller.HandleUnavailableReferencedImageCommand(
		ctx,
		imageMeta,
		msg.Type,
		strings.TrimSpace(msg.Attachment) != "",
		parsed,
	) {
		logHandledImageCommand(logger, msg, meta, parsed)

		return true
	}

	return false
}

func (r referencedReplyContext) matchesThreadSourceImage(threadID string) bool {
	threadID = strings.TrimSpace(threadID)

	if threadID == "" || r.SourceLogID != threadID {
		return false
	}

	if r.SourceType == media.MessageTypeImage || r.SourceType == media.MessageTypeFile {
		return referencedImageCount(r) == 1
	}

	return r.SourceType == media.MessageTypeMultiImage && len(r.ImageSources) > 0
}

func observeReferencedContext(logger *slog.Logger, reference referencedReplyContext) {
	if logger == nil || !reference.Applicable {
		return
	}

	kind := "thread"

	if reference.ExplicitReply {
		kind = "explicit"
	}

	logger.Info("referenced_context_grounding",
		slog.String("reference_kind", kind),
		slog.String("source_type", reference.SourceType),
		slog.Int("image_count", referencedImageCount(reference)),
		slog.Bool("text_present", reference.SourceText != ""),
		slog.Bool("visual_declared", reference.VisualDeclared),
		slog.Bool("truncated", reference.Truncated),
	)
}
