package bot

import (
	"context"
	"fmt"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/image"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
)

var (
	ErrPendingImageCoordinationKey = image.ErrPendingCoordinationKey
	ErrObservedImageAnchorKey      = image.ErrObservedAnchorKey
)

func newInMemoryPendingImageStore() image.PendingRepository {
	return image.NewInMemoryPendingStore()
}

func newInMemoryObservedImageStore() image.ObservedRepository {
	return image.NewInMemoryObservedStore()
}

func imageMetaFromMessageContext(meta *messageContext) *image.MessageMeta {
	if meta == nil {
		return &image.MessageMeta{}
	}

	return &image.MessageMeta{
		RoomID:                 meta.RoomID,
		ThreadID:               meta.ThreadID,
		ActiveSessionID:        meta.ActiveSessionID,
		ActiveThreadID:         meta.ActiveThreadID,
		SessionModel:           meta.SessionModel,
		SessionTemperature:     meta.SessionTemperature,
		ThreadScope:            meta.ThreadScope,
		ObservedThreadID:       meta.ObservedThreadID,
		ChatLogID:              meta.ChatLogID,
		RoomType:               meta.RoomType,
		RoomLinkID:             meta.RoomLinkID,
		UserID:                 meta.UserID,
		SenderName:             meta.SenderName,
		ThreadFromChatLogGraft: meta.ThreadFromChatLogGraft,
	}
}

type imageDrawBridgeAdapter struct{ s *Service }

func (a *imageDrawBridgeAdapter) HandleIncomingDrawImageEdit(ctx context.Context, meta *image.MessageMeta, imageURL, prompt string, observeAccepted bool) {
	newDrawPackageController(a.s).HandleIncomingDrawImageEdit(ctx, meta, imageURL, prompt, observeAccepted)
}

func (a *imageDrawBridgeAdapter) LoadPreviousDrawState(ctx context.Context, meta *image.MessageMeta, prompt string) bool {
	_, hasState := newDrawPackageController(a.s).LoadPreviousDrawState(ctx, meta, prompt)

	return hasState
}

func (a *imageDrawBridgeAdapter) HandleDrawImageCommand(ctx context.Context, meta *image.MessageMeta, parsed parse.ParsedCommand) {
	newDrawPackageController(a.s).HandleDrawImageCommand(ctx, meta, parsed)
}

type imageAnswerBridgeAdapter struct{ s *Service }

func (a *imageAnswerBridgeAdapter) RunImageAnswerPipeline(ctx context.Context, meta *image.MessageMeta, prompt string, imageData []byte, mimeType string) {
	a.s.runImageAnswer(ctx, &pendingImageQuestionCompat{prompt: prompt, meta: *meta}, &image.ImageDownloadResult{Data: imageData, MIMEType: mimeType})
}

func (a *imageAnswerBridgeAdapter) SupportsVision() bool {
	return a.s != nil && a.s.generator != nil
}

type pendingImageQuestionCompat struct {
	prompt string
	meta   messageContext
}

func newImagePackageController(s *Service) image.Controller {
	s = ensureServiceNilGuards(s)

	return image.NewController(image.Dependencies{
		PendingImages:  s.pendingImages,
		ObservedImages: s.observedImages,
		Sessions:       s.sessions,
		Metrics:        s.metrics,
		Messages:       s.messages,
		Logger:         s.logger,
		Draw:           &imageDrawBridgeAdapter{s},
		Answer:         &imageAnswerBridgeAdapter{s},
		DownloadImage: func(ctx context.Context, imageURL string) (*image.ImageDownloadResult, error) {
			result, err := s.downloadImageFn(ctx, imageURL)
			if err != nil {
				return nil, fmt.Errorf("download image: %w", err)
			}

			if result == nil {
				return nil, nil
			}

			return &image.ImageDownloadResult{Data: result.Data, MIMEType: result.MIMEType}, nil
		},
		RejectIfBanned: func(meta *image.MessageMeta) bool {
			return s.rejectIfBanned(meta)
		},
		ObserveIgnoredCommand: s.observeIgnoredCommand,
		SendReplyWithPolicy: func(ctx context.Context, meta *image.MessageMeta, message string, policy image.ReplyPolicy) bool {
			return s.sendReplyWithPolicy(ctx, meta, message, replyPolicy{failureLog: policy.FailureLog})
		},
		ResolveActiveSessionUnderLock: func(ctx context.Context, meta *image.MessageMeta) bool {
			return s.resolveActiveSessionUnderLock(ctx, meta)
		},
		NewDependencyContext: s.newDependencyContext,
		AcquireUserLock: func(ctx context.Context, meta *image.MessageMeta, scope image.LockScope, ttl time.Duration) (func(), bool) {
			return s.acquireUserLock(ctx, meta, userLockScope(scope), ttl)
		},
		ImageLockTimeout: s.imageLockTimeout,
		EnqueueCommandJob: func(ctx context.Context, meta *image.MessageMeta, task func(jobCtx context.Context)) bool {
			return enqueueCommandJob(ctx, s, "image", meta, nil, func(jobCtx context.Context, _ *messageContext) {
				task(jobCtx)
			})
		},
		HandleGuardFailure: func(ctx context.Context, meta *image.MessageMeta, err error) {
			s.handleGuardFailure(ctx, meta, err)
		},
		EnsureSafeFrom: func(input, source string) error {
			return s.guard.EnsureSafeFrom(input, source)
		},
		LogImageDownloadFailure: func(userID string, err error, imageURL string) {
			ctrl := newImagePackageController(s)
			ctrl.LogImageDownloadFailure(userID, err, imageURL)
		},
	})
}
