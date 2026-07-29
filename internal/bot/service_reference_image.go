package bot

import (
	"context"
	"log/slog"
	"strings"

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

	if reference.ThreadReference && isQuestionCommand(parsed.Kind) {
		return false
	}

	observeReferencedContext(s.logger, reference)

	controller := newImagePackageController(s)
	imageMeta := imageMetaFromMessageContext(meta)

	if len(reference.ImageURLs) > 0 {
		if controller.HandleIncomingReferencedImagesCommand(
			ctx,
			imageMeta,
			reference.ImageURLs,
			parsed,
			reference.ThreadReference,
		) {
			logHandledImageCommand(s.logger, msg, meta, parsed)

			return true
		}
	}

	visualUnavailable := reference.VisualDeclared && len(reference.ImageURLs) == 0
	legacyExplicitUnavailable := reference.ExplicitReply &&
		(parsed.Kind == parse.CommandDrawImage || parsed.Kind == parse.CommandDrawImageEdit)

	if (visualUnavailable || legacyExplicitUnavailable) && controller.HandleUnavailableReferencedImageCommand(
		ctx,
		imageMeta,
		msg.Type,
		strings.TrimSpace(msg.Attachment) != "",
		parsed,
	) {
		logHandledImageCommand(s.logger, msg, meta, parsed)

		return true
	}

	return false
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
		slog.Int("image_count", len(reference.ImageURLs)),
		slog.Bool("text_present", reference.SourceText != ""),
		slog.Bool("visual_declared", reference.VisualDeclared),
		slog.Bool("truncated", reference.Truncated),
	)
}
