package bot

import (
	"context"
	"errors"
	"strings"

	"github.com/park285/iris-client-go/v5/webhook"

	imageobserved "github.com/kapu/chat-bot-go-kakao/internal/bot/image/observed"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/media"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/storage/webhookinbox"
)

type incomingAttachedImageObservation struct {
	ImageSources       []media.ImageSource
	ImageMeta          *types.MessageContext
	CapabilityDeclared bool
	StoreErr           error
}

func observeIncomingAttachedImage(
	ctx context.Context,
	s *Service,
	msg *types.IncomingMessage,
	meta *types.MessageContext,
) incomingAttachedImageObservation {
	if msg == nil {
		return incomingAttachedImageObservation{}
	}

	sources, declared, parseErr := media.ParseDirectSources(msg.Type, msg.Attachment, mediaCapabilityIdentity(msg))
	if declared {
		observation := incomingAttachedImageObservation{CapabilityDeclared: true, StoreErr: parseErr}
		if parseErr != nil || !imageCapabilitySourcesUsable(sources) {
			return observation
		}

		imageMeta := imageMetaFromMessageContext(meta)

		observation.ImageSources = sources
		observation.ImageMeta = imageMeta

		if imageSourcesOnly(sources) {
			observation.StoreErr = s.controllers.image.RememberObservedSources(ctx, imageMeta, sources)
		}

		return observation
	}

	return incomingAttachedImageObservation{}
}

func mediaCapabilityIdentity(msg *types.IncomingMessage) media.CapabilityIdentity {
	if msg == nil {
		return media.CapabilityIdentity{}
	}

	return media.CapabilityIdentity{
		MessageID:          strings.TrimSpace(msg.MessageID),
		SourceGenerationID: msg.SourceGenerationID,
		RawSourceLogID:     msg.RawSourceLogID,
		SourceLogID:        msg.SourceLogID,
		ChatID:             strings.TrimSpace(msg.RoomID),
		ChatLogID:          strings.TrimSpace(msg.ChatLogID),
	}
}

func imageSourcesOnly(sources []media.ImageSource) bool {
	if !imageCapabilitySourcesUsable(sources) {
		return false
	}

	for _, source := range sources {
		if source.MediaRef.Type == webhook.MessageTypeFile {
			return false
		}
	}

	return true
}

func imageCapabilitySourcesUsable(sources []media.ImageSource) bool {
	if len(sources) == 0 {
		return false
	}

	for _, source := range sources {
		if source.MediaRef == nil {
			return false
		}

		switch source.MediaRef.Type {
		case webhook.MessageTypePhoto, webhook.MessageTypeFile, webhook.MessageTypeMultiPhoto:
		default:
			return false
		}
	}

	return true
}

func reportObserverImageObservation(ctx context.Context, err error) {
	if err == nil {
		return
	}

	if errors.Is(err, imageobserved.ErrAnchorKey) || errors.Is(err, media.ErrInvalidMediaMarker) {
		webhookinbox.ReportProcessingPermanentFailure(ctx)

		return
	}

	webhookinbox.ReportProcessingFailure(ctx)
}
