package bot

import (
	"context"
	"errors"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/image"
	imageobserved "github.com/kapu/chat-bot-go-kakao/internal/bot/image/observed"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/storage/webhookinbox"
)

type incomingAttachedImageObservation struct {
	ImageURL  string
	ImageMeta *types.MessageContext
	StoreErr  error
}

// observeIncomingAttachedImage은 직접 수신한 type-2 이미지의 URL을 관찰 저장한다.
// 관찰 저장과 이후 명령 pipeline을 분리해 observer route도 저장만 수행할 수 있게 한다.
func observeIncomingAttachedImage(
	ctx context.Context,
	s *Service,
	msg *types.IncomingMessage,
	meta *types.MessageContext,
) incomingAttachedImageObservation {
	if msg == nil {
		return incomingAttachedImageObservation{}
	}

	imageURL := image.ExtractImageURL(msg.Type, msg.Attachment)
	if imageURL == "" {
		return incomingAttachedImageObservation{}
	}

	imageMeta := imageMetaFromMessageContext(meta)

	return incomingAttachedImageObservation{
		ImageURL:  imageURL,
		ImageMeta: imageMeta,
		StoreErr:  newImagePackageController(s).RememberObservedImage(ctx, imageMeta, imageURL),
	}
}

func reportObserverImageObservation(ctx context.Context, err error) {
	if err == nil {
		return
	}

	// Observer anchor는 durable inbox row의 처리 결과다. 일시 저장 실패를 성공으로 삼으면
	// row가 확정되어 이미지 thread가 영구 유실되므로 반드시 재시도 상태로 보고한다.
	if errors.Is(err, imageobserved.ErrAnchorKey) {
		webhookinbox.ReportProcessingPermanentFailure(ctx)

		return
	}

	webhookinbox.ReportProcessingFailure(ctx)
}
