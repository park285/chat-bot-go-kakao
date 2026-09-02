package draw

import (
	"context"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
)

type drawRuntimeStub struct {
	h *drawHandlerHarness
}

var _ Runtime = drawRuntimeStub{}

func (r drawRuntimeStub) DownloadImage(ctx context.Context, imageURL string) (*types.ImageDownloadResult, error) {
	return r.h.downloadImage(ctx, imageURL) //nolint:wrapcheck // 테스트 더블은 주입된 download error를 그대로 반환해 호출측 계약을 보존한다.
}

func (r drawRuntimeStub) ReserveQuota(ctx context.Context, userID string) (QuotaReservation, *QuotaExceeded, bool, error) {
	if r.h.reserveQuota == nil {
		return QuotaReservation{Remaining: -1}, nil, false, nil //nolint:nilnil // quota 미설정 시 (-1,nil,false,nil)은 production 어댑터와 동일한 "no quota" sentinel이다.
	}

	return r.h.reserveQuota(ctx, userID) //nolint:wrapcheck // 테스트 더블은 주입된 quota 결과를 그대로 반환해 호출측 계약을 보존한다.
}

func (r drawRuntimeStub) ReleaseQuota(ctx context.Context, userID string, reservation QuotaReservation) bool {
	if r.h.releaseQuota != nil {
		return r.h.releaseQuota(ctx, userID, reservation)
	}

	return true
}

func (r drawRuntimeStub) QuotaLimit() int {
	return 5
}

func (r drawRuntimeStub) NewGenerationContext(ctx context.Context, timeout time.Duration) (context.Context, context.CancelFunc) {
	if r.h.newGenerationContext != nil {
		return r.h.newGenerationContext(ctx, timeout)
	}

	return context.WithTimeout(ctx, timeout)
}

func (r drawRuntimeStub) NewDependencyContext(ctx context.Context) (context.Context, context.CancelFunc) {
	if r.h.newDependencyContext != nil {
		return r.h.newDependencyContext(ctx)
	}

	return context.WithCancel(ctx)
}

func (r drawRuntimeStub) AcquireUserLock(ctx context.Context, meta *types.MessageContext, scope types.LockScope, ttl time.Duration) (func(), bool) {
	return r.h.acquireUserLock(ctx, meta, scope, ttl)
}

func (r drawRuntimeStub) AskLockTimeout() time.Duration {
	return drawImageTimeout
}

func (r drawRuntimeStub) ImageLockTimeout() time.Duration {
	return drawImageTimeout
}

func (r drawRuntimeStub) DrawLockTimeout() time.Duration {
	return drawMaxQueueAge + drawImageTimeout + lockSlack
}

func (r drawRuntimeStub) RejectIfBanned(meta *types.MessageContext) bool {
	return r.h.rejectIfBanned(meta)
}

func (r drawRuntimeStub) SkipThreadedImageIfGraftNotReady(meta *types.MessageContext) bool {
	return r.h.skipThreadedImageIfGraftNotReady(meta)
}

func (r drawRuntimeStub) ResolveActiveSessionUnderLock(ctx context.Context, meta *types.MessageContext) bool {
	return r.h.resolveActiveSessionUnderLock(ctx, meta)
}

func (r drawRuntimeStub) ObserveIgnoredCommand() {
	r.h.observeIgnoredCommand()
}

func (r drawRuntimeStub) SendReplyWithPolicy(ctx context.Context, meta *types.MessageContext, message string, policy types.ReplyPolicy) bool {
	return r.h.sendReplyWithPolicy(ctx, meta, message, policy)
}

func (r drawRuntimeStub) NotifyQueueFull(ctx context.Context, meta *types.MessageContext, failureLog string) {
	r.h.sendReplyWithPolicy(ctx, meta, r.h.ctrl.Deps.Messages.Get("bot.draw.queue_full"), types.ReplyPolicy{FailureLog: failureLog})
}

func (r drawRuntimeStub) SendResponseMention(ctx context.Context, meta *types.MessageContext, failureLog string) {
	r.h.sendResponseMention(ctx, meta, failureLog)
}

func (r drawRuntimeStub) HandleGuardFailure(ctx context.Context, meta *types.MessageContext, err error) {
	r.h.handleGuardFailure(ctx, meta, err)
}

func (r drawRuntimeStub) FinalizeAnswer(ctx context.Context, meta *types.MessageContext, promptText, answer string, usage cliproxy.TokenUsage, model string) {
	r.h.finalizeAnswer(ctx, meta, promptText, answer, usage, model)
}

func (r drawRuntimeStub) LogImageDownloadFailure(userID string, err error, imageURL string) {
	r.h.logImageDownloadFailure(userID, err, imageURL)
}

func (r drawRuntimeStub) IsImageQuotaExemptRoom(meta *types.MessageContext) bool {
	return r.h.isImageQuotaExemptRoom(meta)
}

func (r drawRuntimeStub) IsImageQuotaExemptUser(meta *types.MessageContext) bool {
	return r.h.isImageQuotaExemptUser(meta)
}
