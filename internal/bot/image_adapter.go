package bot

import (
	"context"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/image"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
)

type (
	imagePendingRepository  = image.PendingRepository
	imageObservedRepository = image.ObservedRepository
	imagePendingQuestion    = image.PendingQuestion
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
		RoomID:             meta.roomID,
		ThreadID:           meta.threadID,
		ActiveSessionID:    meta.activeSessionID,
		ActiveThreadID:     meta.activeThreadID,
		SessionModel:       meta.sessionModel,
		SessionTemperature: meta.sessionTemperature,
		ThreadScope:        meta.threadScope,
		ObservedThreadID:   meta.observedThreadID,
		ChatLogID:          meta.chatLogID,
		RoomType:           meta.roomType,
		RoomLinkID:         meta.roomLinkID,
		UserID:             meta.userID,
		SenderName:         meta.senderName,
	}
}

func messageContextFromImageMeta(meta *image.MessageMeta) *messageContext {
	if meta == nil {
		return &messageContext{}
	}

	return &messageContext{
		roomID:             meta.RoomID,
		threadID:           meta.ThreadID,
		activeSessionID:    meta.ActiveSessionID,
		activeThreadID:     meta.ActiveThreadID,
		sessionModel:       meta.SessionModel,
		sessionTemperature: meta.SessionTemperature,
		threadScope:        meta.ThreadScope,
		observedThreadID:   meta.ObservedThreadID,
		chatLogID:          meta.ChatLogID,
		roomType:           meta.RoomType,
		roomLinkID:         meta.RoomLinkID,
		userID:             meta.UserID,
		senderName:         meta.SenderName,
	}
}

func syncImageMeta(dst *image.MessageMeta, src *messageContext) {
	if dst == nil || src == nil {
		return
	}

	*dst = *imageMetaFromMessageContext(src)
}

type imageDrawBridgeAdapter struct{ s *Service }

func (a *imageDrawBridgeAdapter) HandleIncomingDrawImageEdit(ctx context.Context, meta *image.MessageMeta, imageURL, prompt string, observeAccepted bool) {
	(drawController{a.s}).handleIncomingDrawImageEdit(ctx, messageContextFromImageMeta(meta), imageURL, prompt, observeAccepted)
}

func (a *imageDrawBridgeAdapter) LoadPreviousDrawState(ctx context.Context, meta *image.MessageMeta, prompt string) bool {
	_, hasState := (drawController{a.s}).loadPreviousDrawState(ctx, messageContextFromImageMeta(meta), prompt)

	return hasState
}

func (a *imageDrawBridgeAdapter) HandleDrawImageCommand(ctx context.Context, meta *image.MessageMeta, parsed parse.ParsedCommand) {
	(drawController{a.s}).handleDrawImageCommand(ctx, messageContextFromImageMeta(meta), parsed)
}

type imageAnswerBridgeAdapter struct{ s *Service }

func (a *imageAnswerBridgeAdapter) RunImageAnswerPipeline(ctx context.Context, meta *image.MessageMeta, prompt string, imageData []byte, mimeType string) {
	botMeta := messageContextFromImageMeta(meta)
	(imageController{a.s}).runImageAnswer(ctx, &pendingImageQuestionCompat{prompt: prompt, meta: *botMeta}, &image.ImageDownloadResult{Data: imageData, MIMEType: mimeType})
}

type pendingImageQuestionCompat struct {
	prompt string
	meta   messageContext
}

func newImagePackageController(s *Service) image.Controller {
	if s == nil {
		s = &Service{}
	}
	if s.serviceCoreDeps == nil {
		s.serviceCoreDeps = &serviceCoreDeps{}
	}
	if s.serviceAsyncDeps == nil {
		s.serviceAsyncDeps = &serviceAsyncDeps{}
	}
	if s.serviceFeatureDeps == nil {
		s.serviceFeatureDeps = &serviceFeatureDeps{}
	}
	if s.serviceRuntimeConfig == nil {
		s.serviceRuntimeConfig = &serviceRuntimeConfig{}
	}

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
			if result == nil || err != nil {
				return nil, err
			}

			return &image.ImageDownloadResult{Data: result.Data, MIMEType: result.MIMEType}, nil
		},
		RejectIfBanned: func(meta *image.MessageMeta) bool {
			return s.rejectIfBanned(messageContextFromImageMeta(meta))
		},
		ObserveIgnoredCommand: s.observeIgnoredCommand,
		SendReplyWithPolicy: func(ctx context.Context, meta *image.MessageMeta, message string, policy image.ReplyPolicy) bool {
			return s.sendReplyWithPolicy(ctx, messageContextFromImageMeta(meta), message, replyPolicy{failureLog: policy.FailureLog})
		},
		ResolveActiveSessionUnderLock: func(ctx context.Context, meta *image.MessageMeta) bool {
			botMeta := messageContextFromImageMeta(meta)
			ok := s.resolveActiveSessionUnderLock(ctx, botMeta)
			syncImageMeta(meta, botMeta)

			return ok
		},
		NewDependencyContext: s.newDependencyContext,
		AcquireUserLock: func(ctx context.Context, meta *image.MessageMeta, scope image.LockScope, ttl time.Duration) (func(), bool) {
			return s.acquireUserLock(ctx, messageContextFromImageMeta(meta), userLockScope(scope), ttl)
		},
		ImageLockTimeout: s.imageLockTimeout,
		NewJobContext: func(ctx context.Context) context.Context {
			return withoutCancelWithRequestDeadlineValue(ctx)
		},
		EnqueueCommandJob: func(task func()) bool {
			if s.commandPool == nil {
				return false
			}

			if s.inlineCommandJobs {
				task()

				return true
			}

			s.commandJobs.Add(1)
			if ok := s.commandPool.TrySubmit(func() {
				defer s.commandJobs.Done()
				task()
			}); !ok {
				s.commandJobs.Done()

				return false
			}

			return true
		},
		HandleGuardFailure: func(ctx context.Context, meta *image.MessageMeta, err error) {
			s.handleGuardFailure(ctx, messageContextFromImageMeta(meta), err)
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

func (s imageController) controller() image.Controller {
	return newImagePackageController(s.Service)
}

func (s imageController) handleAskImageCommand(ctx context.Context, meta *messageContext, parsed parse.ParsedCommand) {
	s.controller().HandleAskImageCommand(ctx, imageMetaFromMessageContext(meta), parsed)
}

func (s imageController) handleAskImageTipCommand(ctx context.Context, meta *messageContext, parsed parse.ParsedCommand) {
	s.controller().HandleAskImageTipCommand(ctx, imageMetaFromMessageContext(meta), parsed)
}

func (s imageController) handleIncomingImageCommand(ctx context.Context, msg *IncomingMessage, imageURL string, parsed parse.ParsedCommand) bool {
	return s.controller().HandleIncomingImageCommand(ctx, imageMetaFromMessageContext(messageContextFromIncoming(msg)), imageURL, parsed)
}

func (s imageController) handleIncomingReferencedImageCommand(ctx context.Context, msg *IncomingMessage, imageURL string, parsed parse.ParsedCommand) bool {
	return s.controller().HandleIncomingReferencedImageCommand(ctx, imageMetaFromMessageContext(messageContextFromIncoming(msg)), imageURL, parsed)
}

func (s imageController) handleIncomingImage(ctx context.Context, msg *IncomingMessage, imageURL string) {
	meta := messageContextFromIncoming(msg)
	shouldSkip := shouldSkipContextualImageText(msg)
	s.controller().HandleIncomingImage(ctx, imageMetaFromMessageContext(meta), imageURL, shouldSkip)
}

func shouldSkipContextualImageText(msg *IncomingMessage) bool {
	if msg == nil {
		return false
	}

	parsed := parse.ParseCommand(msg.Text)
	if !parsed.Accepted {
		return false
	}

	return parsed.Kind != parse.CommandAsk && parsed.Kind != parse.CommandAskImage
}

func (s observedImageController) handleIncomingObservedImageCommand(ctx context.Context, meta *messageContext, parsed parse.ParsedCommand) bool {
	return (imageController(s)).controller().HandleIncomingObservedImageCommand(ctx, imageMetaFromMessageContext(meta), parsed)
}

func (s observedImageController) rememberObservedImage(ctx context.Context, meta *messageContext, imageURL string) {
	(imageController(s)).controller().RememberObservedImage(ctx, imageMetaFromMessageContext(meta), imageURL)
}

func (s imageController) logImageDownloadFailure(userID string, err error, imageURL string) {
	s.controller().LogImageDownloadFailure(userID, err, imageURL)
}
