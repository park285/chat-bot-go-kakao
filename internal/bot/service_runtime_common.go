package bot

import (
	"context"
	"time"

	answerpipeline "github.com/kapu/chat-bot-go-kakao/internal/bot/answer/pipeline"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
)

// serviceRuntime은 모든 feature가 사용하는 단일 Service 연결부다. 소비자는 필요한
// 메서드만 가진 자체 port를 유지하며 큐 종류와 세션 잠금이 다른 동작은 이름으로 구분한다.
type serviceRuntime struct{ *Service }

func (r serviceRuntime) AcquireUserLock(ctx context.Context, meta *types.MessageContext, scope types.LockScope, ttl time.Duration) (func(), bool) {
	return r.acquireUserLock(ctx, meta, scope, ttl)
}

func (r serviceRuntime) FinalizeAnswer(ctx context.Context, meta *types.MessageContext, promptText, answer string, usage cliproxy.TokenUsage, model string) {
	(answerpipeline.Controller{Deps: answerDepsVal(r.Service)}).FinalizeAnswer(ctx, meta, promptText, answer, usage, model)
}

func (r serviceRuntime) HandleAnswerBlocked(ctx context.Context, meta *types.MessageContext, err error) {
	r.handleAnswerBlocked(ctx, meta, err)
}

func (r serviceRuntime) HandleGenerationError(ctx context.Context, meta *types.MessageContext, promptText string, generationTimeout time.Duration, err error) {
	r.handleGenerationError(ctx, meta, promptText, generationTimeout, err)
}

func (r serviceRuntime) HandleGuardFailure(ctx context.Context, meta *types.MessageContext, err error) {
	r.handleGuardFailure(ctx, meta, err)
}

func (r serviceRuntime) ImageLockTimeout() time.Duration {
	return imageLockTimeout(r.Service)
}

func (r serviceRuntime) LogImageDownloadFailure(userID string, err error, imageURL string) {
	r.controllers.image.LogImageDownloadFailure(userID, err, imageURL)
}

func (r serviceRuntime) NewDependencyContext(ctx context.Context) (context.Context, context.CancelFunc) {
	return r.newDependencyContext(ctx)
}

func (r serviceRuntime) NewGenerationContext(ctx context.Context, timeout time.Duration) (context.Context, context.CancelFunc) {
	return r.newGenerationContext(ctx, timeout)
}

func (r serviceRuntime) NotifyQueueFull(ctx context.Context, meta *types.MessageContext, failureLog string) {
	notifyQueueFull(ctx, r.Service, meta, "bot.errors.queue_full", failureLog)
}

func (r serviceRuntime) ObserveIgnoredCommand() {
	r.observeIgnoredCommand()
}

func (r serviceRuntime) PromptCacheKey(meta *types.MessageContext) string {
	return promptCacheKey(meta)
}

func (r serviceRuntime) RejectIfBanned(meta *types.MessageContext) bool {
	return r.rejectIfBanned(meta)
}

func (r serviceRuntime) ResolveActiveSessionUnderLock(ctx context.Context, meta *types.MessageContext) bool {
	return r.resolveActiveSessionUnderLock(ctx, meta)
}

func (r serviceRuntime) SendReplyWithLog(ctx context.Context, meta *types.MessageContext, message, failureLog string) bool {
	return r.sendReplyWithPolicy(ctx, meta, message, types.ReplyPolicy{FailureLog: failureLog})
}

func (r serviceRuntime) SendReplyWithPolicy(ctx context.Context, meta *types.MessageContext, message string, policy types.ReplyPolicy) bool {
	return r.sendReplyWithPolicy(ctx, meta, message, policy)
}

func (r serviceRuntime) SendResponseMention(ctx context.Context, meta *types.MessageContext, failureLog string) {
	r.sendResponseMention(ctx, meta, failureLog)
}

func (r serviceRuntime) ShouldUseStructuredOutputs(commandKind parse.CommandKind) bool {
	return r.shouldUseStructuredOutputs(commandKind)
}

func (r serviceRuntime) StructuredResponseFormat(commandKind parse.CommandKind) *cliproxy.ResponseFormat {
	return r.structuredResponseFormat(commandKind)
}
