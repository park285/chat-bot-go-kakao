package bot

import (
	"context"
	"fmt"
	"time"

	promptguard "github.com/park285/shared-go/pkg/promptguard"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/draw"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/image"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
)

var ErrObservedImageAnchorKey = image.ErrObservedAnchorKey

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
		CanonicalMessageID:     meta.CanonicalMessageID,
		ThreadFromChatLogGraft: meta.ThreadFromChatLogGraft,
		ThreadRepliesEnabled:   meta.ThreadRepliesEnabled,
		ThreadRepliesKnown:     meta.ThreadRepliesKnown,
	}
}

type imageDrawBridgeAdapter struct{ s *Service }

func (a *imageDrawBridgeAdapter) HandleIncomingDrawImageEdit(ctx context.Context, meta *image.MessageMeta, imageURL, prompt string, observeAccepted bool) {
	newDrawPackageController(a.s).HandleIncomingDrawImageEdit(ctx, meta, imageURL, prompt, observeAccepted)
}

func (a *imageDrawBridgeAdapter) HandleIncomingThreadReferencedDrawImage(ctx context.Context, meta *image.MessageMeta, imageURL, prompt string) {
	draw.NewThreadReferenceHandler(newDrawPackageController(a.s)).HandleIncomingDrawImage(ctx, meta, imageURL, prompt)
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

type serviceImageRuntime struct{ *Service }

func (r serviceImageRuntime) RejectIfBanned(meta *image.MessageMeta) bool {
	return r.rejectIfBanned(meta)
}

func (r serviceImageRuntime) ObserveIgnoredCommand() {
	r.observeIgnoredCommand()
}

func (r serviceImageRuntime) SendReplyWithPolicy(ctx context.Context, meta *image.MessageMeta, message string, policy image.ReplyPolicy) bool {
	return r.sendReplyWithPolicy(ctx, meta, message, replyPolicy{failureLog: policy.FailureLog})
}

func (r serviceImageRuntime) NotifyQueueFull(ctx context.Context, meta *image.MessageMeta, failureLog string) {
	notifyQueueFull(ctx, r.Service, meta, "bot.errors.queue_full", failureLog)
}

func (r serviceImageRuntime) ResolveActiveSessionUnderLock(ctx context.Context, meta *image.MessageMeta) bool {
	return r.resolveActiveSessionUnderLock(ctx, meta)
}

func (r serviceImageRuntime) NewDependencyContext(ctx context.Context) (context.Context, context.CancelFunc) {
	return r.newDependencyContext(ctx)
}

func (r serviceImageRuntime) AcquireUserLock(ctx context.Context, meta *image.MessageMeta, scope image.LockScope, ttl time.Duration) (func(), bool) {
	return r.acquireUserLock(ctx, meta, userLockScope(scope), ttl)
}

func (r serviceImageRuntime) ImageLockTimeout() time.Duration {
	return imageLockTimeout(r.Service)
}

func (r serviceImageRuntime) EnqueueCommandJob(ctx context.Context, meta *image.MessageMeta, release func(), task func(jobCtx context.Context)) bool {
	return enqueueCommandJob(ctx, r.Service, "image", meta, release, func(jobCtx context.Context, _ *messageContext) {
		task(jobCtx)
	})
}

func (r serviceImageRuntime) HandleGuardFailure(ctx context.Context, meta *image.MessageMeta, err error) {
	r.handleGuardFailure(ctx, meta, err)
}

func (r serviceImageRuntime) Check(req promptguard.CheckRequest) (promptguard.Evaluation, error) {
	return r.guard.Check(req) //nolint:wrapcheck // guard 위반 에러를 그대로 전달해 image guard 실패 처리 계약을 보존한다.
}

func imageDownloadImageAdapter(s *Service) func(context.Context, string) (*image.ImageDownloadResult, error) {
	return func(ctx context.Context, imageURL string) (*image.ImageDownloadResult, error) {
		result, err := s.downloadImageFn(ctx, imageURL)
		if err != nil {
			return nil, fmt.Errorf("download image: %w", err)
		}

		if result == nil {
			return nil, nil
		}

		return &image.ImageDownloadResult{Data: result.Data, MIMEType: result.MIMEType}, nil
	}
}

func (r serviceImageRuntime) DownloadImage(ctx context.Context, imageURL string) (*image.ImageDownloadResult, error) {
	return imageDownloadImageAdapter(r.Service)(ctx, imageURL)
}

func (r serviceImageRuntime) LogImageDownloadFailure(userID string, err error, imageURL string) {
	newImagePackageController(r.Service).LogImageDownloadFailure(userID, err, imageURL)
}

func imageDepsVal(s *Service) image.Deps {
	return image.Deps{
		Runtime: serviceImageRuntime{s},

		ObservedImages: s.observedImages,
		Metrics:        s.metrics,
		Messages:       s.messages,
		Logger:         s.logger,
		Draw:           &imageDrawBridgeAdapter{s},
		Answer:         &imageAnswerBridgeAdapter{s},
	}
}

var _ image.Runtime = serviceImageRuntime{}

func newImagePackageController(s *Service) image.Controller {
	return image.Controller{Deps: imageDepsVal(s)}
}
