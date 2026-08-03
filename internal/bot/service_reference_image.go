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

	// 오픈톡 질문은 Iris가 같은 source row에서 만든 canonical 단일 이미지에만 연결한다.
	// srcLogId가 없거나 현재 threadId와 다르면 사용자·쓰레드 세션 격리를 위해 텍스트 경로로 넘긴다.
	if reference.ThreadReference && isQuestionCommand(parsed.Kind) &&
		!reference.matchesThreadSourceImage(msg.ThreadID) {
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

func (r referencedReplyContext) matchesThreadSourceImage(threadID string) bool {
	threadID = strings.TrimSpace(threadID)

	return r.SourceType == "2" &&
		len(r.ImageURLs) == 1 &&
		threadID != "" &&
		r.SourceLogID == threadID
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
