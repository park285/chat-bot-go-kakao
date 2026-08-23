package bot

import (
	"context"
	"crypto/sha256"
	"encoding/hex"
	"errors"
	"fmt"
	"time"

	answerpipeline "github.com/kapu/chat-bot-go-kakao/internal/bot/answer/pipeline"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/draw"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/quota"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
)

func newInMemoryDrawStateStore() draw.StateRepository {
	return draw.NewInMemoryStateStore()
}

func cloneMessageContext(meta *types.MessageContext) *types.MessageContext {
	if meta == nil {
		return &types.MessageContext{}
	}

	cloned := *meta

	return &cloned
}

func imageReplyCommandWithMIME(meta *types.MessageContext, imageData []byte, mimeType string) draw.ImageReplyCommand {
	if meta == nil {
		return draw.ImageReplyCommand{ImageData: append([]byte(nil), imageData...), MIMEType: mimeType}
	}

	threadID, threadScope := meta.OutboundThread()

	return draw.ImageReplyCommand{
		RoomID:          meta.RoomID,
		ImageData:       append([]byte(nil), imageData...),
		MIMEType:        mimeType,
		ClientRequestID: imageReplyClientRequestID(meta, imageData),
		ThreadID:        threadID,
		ThreadScope:     threadScope,
	}
}

func imageReplyClientRequestID(meta *types.MessageContext, imageData []byte) string {
	sum := sha256.Sum256(imageData)
	return replyClientRequestID(meta, "image", hex.EncodeToString(sum[:]))
}

func drawDownloadImageAdapter(s *Service) func(context.Context, string) (*draw.ImageDownloadResult, error) {
	return func(ctx context.Context, imageURL string) (*draw.ImageDownloadResult, error) {
		result, err := s.downloadImageFn(ctx, imageURL)
		if err != nil {
			return nil, fmt.Errorf("download draw image: %w", err)
		}

		if result == nil {
			return nil, nil
		}

		return &draw.ImageDownloadResult{Data: result.Data, MIMEType: result.MIMEType}, nil
	}
}

func drawReserveQuotaAdapter(s *Service) func(context.Context, string) (draw.QuotaReservation, *draw.QuotaExceeded, bool, error) {
	return func(ctx context.Context, userID string) (draw.QuotaReservation, *draw.QuotaExceeded, bool, error) {
		if s.quotaEnforcer == nil {
			return draw.QuotaReservation{Remaining: -1}, nil, false, nil
		}

		reservation, err := s.quotaEnforcer.Reserve(ctx, userID)
		drawReservation := draw.QuotaReservation{
			Remaining: reservation.Remaining,
			UsedDate:  reservation.UsedDate,
		}

		if err == nil {
			return drawReservation, nil, false, nil
		}

		wrappedErr := fmt.Errorf("reserve draw quota: %w", err)

		if qe, ok := errors.AsType[*quota.ExceededError](err); ok {
			return drawReservation, &draw.QuotaExceeded{Used: qe.Used, Limit: qe.Limit}, false, wrappedErr
		}

		return drawReservation, nil, errors.Is(err, quota.ErrUnavailable), wrappedErr
	}
}

type serviceDrawRuntime struct{ *Service }

func (r serviceDrawRuntime) DownloadImage(ctx context.Context, imageURL string) (*draw.ImageDownloadResult, error) {
	return drawDownloadImageAdapter(r.Service)(ctx, imageURL)
}

func (r serviceDrawRuntime) ReserveQuota(ctx context.Context, userID string) (draw.QuotaReservation, *draw.QuotaExceeded, bool, error) {
	return drawReserveQuotaAdapter(r.Service)(ctx, userID)
}

func (r serviceDrawRuntime) ReleaseQuota(ctx context.Context, userID string, reservation draw.QuotaReservation) bool {
	if r.quotaEnforcer == nil {
		return false
	}

	return r.quotaEnforcer.Release(ctx, userID, reservation.UsedDate)
}

func (r serviceDrawRuntime) QuotaLimit() int {
	if r.quotaEnforcer == nil {
		return 0
	}

	return r.quotaEnforcer.Limit()
}

func (r serviceDrawRuntime) NewGenerationContext(ctx context.Context, timeout time.Duration) (context.Context, context.CancelFunc) {
	return r.newGenerationContext(ctx, timeout)
}

func (r serviceDrawRuntime) NewDependencyContext(ctx context.Context) (context.Context, context.CancelFunc) {
	return r.newDependencyContext(ctx)
}

func (r serviceDrawRuntime) AcquireUserLock(ctx context.Context, meta *types.MessageContext, scope types.LockScope, ttl time.Duration) (func(), bool) {
	return r.acquireUserLock(ctx, meta, userLockScope(scope), ttl)
}

func (r serviceDrawRuntime) AskLockTimeout() time.Duration {
	return askLockTimeout(r.Service)
}

func (r serviceDrawRuntime) ImageLockTimeout() time.Duration {
	return imageLockTimeout(r.Service)
}

func (r serviceDrawRuntime) DrawLockTimeout() time.Duration {
	return r.workerPolicy.drawMaxQueueAge + r.workerPolicy.drawJobTimeout + r.workerPolicy.drawCleanupTimeout + userLockSlack
}

func (r serviceDrawRuntime) RejectIfBanned(meta *types.MessageContext) bool {
	return r.rejectIfBanned(meta)
}

func (r serviceDrawRuntime) SkipThreadedImageIfGraftNotReady(meta *types.MessageContext) bool {
	return r.skipThreadedImageIfGraftNotReady(meta)
}

func (r serviceDrawRuntime) ResolveActiveSessionUnderLock(ctx context.Context, meta *types.MessageContext) bool {
	return r.resolveActiveSessionUnderLock(ctx, meta)
}

func (r serviceDrawRuntime) ObserveIgnoredCommand() {
	r.observeIgnoredCommand()
}

func (r serviceDrawRuntime) SendReplyWithPolicy(ctx context.Context, meta *types.MessageContext, message string, policy types.ReplyPolicy) bool {
	return r.sendReplyWithPolicy(ctx, meta, message, replyPolicy{failureLog: policy.FailureLog})
}

func (r serviceDrawRuntime) NotifyQueueFull(ctx context.Context, meta *types.MessageContext, failureLog string) {
	notifyQueueFull(ctx, r.Service, meta, "bot.draw.queue_full", failureLog)
}

func (r serviceDrawRuntime) SendResponseMention(ctx context.Context, meta *types.MessageContext, failureLog string) {
	r.sendResponseMention(ctx, meta, failureLog)
}

func (r serviceDrawRuntime) HandleGuardFailure(ctx context.Context, meta *types.MessageContext, err error) {
	r.handleGuardFailure(ctx, meta, err)
}

func (r serviceDrawRuntime) FinalizeAnswer(ctx context.Context, meta *types.MessageContext, promptText, answer string, usage cliproxy.TokenUsage, model string) {
	(answerpipeline.Controller{Deps: answerDepsVal(r.Service)}).FinalizeAnswer(ctx, meta, promptText, answer, usage, model)
}

func (r serviceDrawRuntime) LogImageDownloadFailure(userID string, err error, imageURL string) {
	newImagePackageController(r.Service).LogImageDownloadFailure(userID, err, imageURL)
}

func (r serviceDrawRuntime) IsImageQuotaExemptRoom(meta *types.MessageContext) bool {
	return isImageQuotaExemptRoom(r.imageQuotaExemptRooms, meta)
}

func (r serviceDrawRuntime) IsImageQuotaExemptUser(meta *types.MessageContext) bool {
	return isImageQuotaExemptUser(r.imageQuotaExemptUsers, meta)
}

func drawDepsVal(s *Service) draw.Deps {
	return draw.Deps{
		Runtime: serviceDrawRuntime{s},

		Sessions:     s.sessions,
		ImageCreator: s.imageCreator,
		ImageReplier: s.imageReplier,
		Guard:        s.guard,
		Messages:     s.messages,
		Prompts:      s.prompts,
		Metrics:      s.metrics,
		Logger:       s.logger,
		DrawPool:     s.drawPool,
		DrawStates:   s.drawStates,
		AcquirePaidWork: func(ctx context.Context, meta *types.MessageContext) (func(), bool) {
			return acquirePaidWork(ctx, s, meta, types.ExecutionLaneDraw)
		},
		JobTimeout:  s.workerPolicy.drawJobTimeout,
		MaxQueueAge: s.workerPolicy.drawMaxQueueAge,
	}
}

var _ draw.Runtime = serviceDrawRuntime{}

func newDrawPackageController(s *Service) draw.Controller {
	return draw.Controller{Deps: drawDepsVal(s)}
}
