package bot

import (
	"context"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
	answerpipeline "github.com/kapu/chat-bot-go-kakao/internal/bot/answer/pipeline"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

type serviceRuntime struct{ *Service }

func (r serviceRuntime) AcquireUserLock(ctx context.Context, meta *types.MessageContext, scope types.LockScope, ttl time.Duration) (func(), bool) {
	return r.acquireUserLock(ctx, meta, scope, ttl)
}

func (r serviceRuntime) FinalizeAnswer(ctx context.Context, meta *types.MessageContext, promptText, answer string, usage ai.TokenUsage, model string) bool {
	return (answerpipeline.Controller{Deps: answerDepsVal(r.Service)}).FinalizeAnswer(ctx, meta, promptText, answer, usage, model)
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

func (r serviceRuntime) StructuredResponseFormat(commandKind parse.CommandKind) *ai.ResponseFormat {
	return r.structuredResponseFormat(commandKind)
}
