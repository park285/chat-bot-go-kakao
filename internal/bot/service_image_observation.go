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

// observeIncomingAttachedImage은 직접 수신한 이미지의 media marker source를 관찰 저장한다.
// 관찰 저장과 이후 명령 pipeline을 분리해 observer route도 저장만 수행할 수 있게 한다.
// Iris webhook은 직접 이미지 attachment에 url을 싣지 않으므로 marker가 없는 메시지는 관찰하지 않는다.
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

	// Observer anchor는 durable inbox row의 처리 결과다. 일시 저장 실패를 성공으로 삼으면
	// row가 확정되어 이미지 thread가 영구 유실되므로 반드시 재시도 상태로 보고한다.
	if errors.Is(err, imageobserved.ErrAnchorKey) || errors.Is(err, media.ErrInvalidMediaMarker) {
		webhookinbox.ReportProcessingPermanentFailure(ctx)

		return
	}

	webhookinbox.ReportProcessingFailure(ctx)
}
