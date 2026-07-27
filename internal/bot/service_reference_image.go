package bot

import (
	"context"
	"strings"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/image"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

func (s *Service) handleIncomingReferencedImage(ctx context.Context, msg *types.IncomingMessage, meta *types.MessageContext, parsed parse.ParsedCommand) bool {
	if msg == nil {
		return false
	}

	resolution := image.ResolveReferencedImage(msg.Type, msg.Attachment, msg.ThreadID, msg.ThreadScope)
	controller := newImagePackageController(s)

	switch resolution.Status {
	case image.ReferencedImageExplicitReplyResolved:
		if controller.HandleIncomingReferencedImageCommand(ctx, imageMetaFromMessageContext(meta), resolution.URL, parsed) {
			logHandledImageCommand(s.logger, msg, meta, parsed)

			return true
		}
	case image.ReferencedImageThreadResolved:
		if controller.HandleIncomingThreadReferencedImageCommand(ctx, imageMetaFromMessageContext(meta), resolution.URL, parsed) {
			logHandledImageCommand(s.logger, msg, meta, parsed)

			return true
		}
	case image.ReferencedImageExplicitReplyUnavailable:
		if parsed.Kind != parse.CommandDrawImage {
			return false
		}

		if controller.HandleUnavailableReferencedImageCommand(
			ctx,
			imageMetaFromMessageContext(meta),
			msg.Type,
			strings.TrimSpace(msg.Attachment) != "",
			parsed,
		) {
			logHandledImageCommand(s.logger, msg, meta, parsed)

			return true
		}
	case image.ReferencedImageNotApplicable:
		return false
	default:
		return false
	}

	return false
}
