package law

import (
	"context"
	"time"

	answercontracts "github.com/kapu/chat-bot-go-kakao/internal/bot/answer/contracts"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
)

type lawRuntimeStub struct {
	h *lawControllerHarness
}

var _ Runtime = lawRuntimeStub{}

func (r lawRuntimeStub) RejectIfBanned(meta *types.MessageContext) bool {
	return r.h.rejectIfBanned(meta)
}

func (r lawRuntimeStub) SendReplyWithPolicy(ctx context.Context, meta *types.MessageContext, message string, policy types.ReplyPolicy) bool {
	return r.h.sendReplyWithPolicy(ctx, meta, message, policy)
}

func (r lawRuntimeStub) NotifyQueueFull(ctx context.Context, meta *types.MessageContext, failureLog string) {
	r.h.sendReplyWithPolicy(ctx, meta, r.h.messages.Get("bot.errors.queue_full"), types.ReplyPolicy{FailureLog: failureLog})
}

func (r lawRuntimeStub) ResolveActiveSessionUnderLock(_ context.Context, meta *types.MessageContext) bool {
	if !r.h.resolveOK {
		return false
	}

	if r.h.activeSessionID != "" {
		meta.ActiveSessionID = r.h.activeSessionID
	}

	return true
}

func (r lawRuntimeStub) AcquireUserLock(context.Context, *types.MessageContext, types.LockScope, time.Duration) (func(), bool) {
	if !r.h.lockOK {
		return nil, false
	}

	return func() { r.h.releaseCalls.Add(1) }, true
}

func (r lawRuntimeStub) CommandLockTimeout(jobTimeout time.Duration) time.Duration {
	return jobTimeout
}

func (r lawRuntimeStub) EnqueueCommandJob(ctx context.Context, meta *types.MessageContext, release func(), run func(context.Context, *types.MessageContext)) bool {
	return r.h.enqueueCommandJob(ctx, meta, release, run)
}

func (r lawRuntimeStub) NewDependencyContext(ctx context.Context) (context.Context, context.CancelFunc) {
	return context.WithCancel(ctx)
}

func (r lawRuntimeStub) NewGenerationContext(ctx context.Context, timeout time.Duration) (context.Context, context.CancelFunc) {
	return context.WithTimeout(ctx, timeout)
}

func (r lawRuntimeStub) PrepareAnswerOutput(meta *types.MessageContext, query, model, rawAnswer string) answercontracts.AnswerOutput {
	return r.h.prepareAnswer(meta, query, model, rawAnswer)
}

func (r lawRuntimeStub) ValidateAnswerOutputs(output answercontracts.AnswerOutput) error {
	return r.h.validateAnswer(output)
}

func (r lawRuntimeStub) HandleAnswerBlocked(ctx context.Context, meta *types.MessageContext, err error) {
	r.h.handleAnswerBlocked(ctx, meta, err)
}

func (r lawRuntimeStub) HandleGuardFailure(ctx context.Context, meta *types.MessageContext, err error) {
	r.h.handleGuardFailure(ctx, meta, err)
}

func (r lawRuntimeStub) FinalizeAnswer(ctx context.Context, meta *types.MessageContext, promptText, answer string, usage cliproxy.TokenUsage, model string) {
	r.h.finalizeAnswer(ctx, meta, promptText, answer, usage, model)
}

func (r lawRuntimeStub) ShouldUseStructuredOutputs() bool {
	return r.h.structuredOutputs
}

func (r lawRuntimeStub) StructuredResponseFormat() *cliproxy.ResponseFormat {
	return r.h.responseFormat
}

func (r lawRuntimeStub) PromptCacheKey(meta *types.MessageContext) string {
	return "law-cache:" + meta.RoomID + ":" + meta.ThreadID + ":" + meta.UserID
}

func (r lawRuntimeStub) WithTimeout(ctx context.Context, timeout time.Duration) (context.Context, context.CancelFunc) {
	base := context.WithoutCancel(ctx)

	if timeout <= 0 {
		return base, func() {}
	}

	return context.WithTimeout(base, timeout)
}

func (r lawRuntimeStub) IsNilLawProvider() bool {
	return r.h.lawProvider == nil
}
