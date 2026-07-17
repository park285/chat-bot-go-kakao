package law

import (
	"context"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/cliproxy"
)

type lawRuntimeStub struct {
	h *lawControllerHarness
}

var _ Runtime = lawRuntimeStub{}

func (r lawRuntimeStub) RejectIfBanned(meta *MessageMeta) bool {
	return r.h.rejectIfBanned(meta)
}

func (r lawRuntimeStub) SendReplyWithPolicy(ctx context.Context, meta *MessageMeta, message string, policy ReplyPolicy) bool {
	return r.h.sendReplyWithPolicy(ctx, meta, message, policy)
}

func (r lawRuntimeStub) NotifyQueueFull(ctx context.Context, meta *MessageMeta, failureLog string) {
	r.h.sendReplyWithPolicy(ctx, meta, r.h.messages.Get("bot.errors.queue_full"), ReplyPolicy{FailureLog: failureLog})
}

func (r lawRuntimeStub) ResolveActiveSessionUnderLock(_ context.Context, meta *MessageMeta) bool {
	if !r.h.resolveOK {
		return false
	}

	if r.h.activeSessionID != "" {
		meta.ActiveSessionID = r.h.activeSessionID
	}

	return true
}

func (r lawRuntimeStub) AcquireUserLock(context.Context, *MessageMeta, LockScope, time.Duration) (func(), bool) {
	if !r.h.lockOK {
		return nil, false
	}

	return func() { r.h.releaseCalls.Add(1) }, true
}

func (r lawRuntimeStub) CommandLockTimeout(jobTimeout time.Duration) time.Duration {
	return jobTimeout
}

func (r lawRuntimeStub) EnqueueCommandJob(ctx context.Context, meta *MessageMeta, release func(), run func(context.Context, *MessageMeta)) bool {
	return r.h.enqueueCommandJob(ctx, meta, release, run)
}

func (r lawRuntimeStub) NewDependencyContext(ctx context.Context) (context.Context, context.CancelFunc) {
	return context.WithCancel(ctx)
}

func (r lawRuntimeStub) NewGenerationContext(ctx context.Context, timeout time.Duration) (context.Context, context.CancelFunc) {
	return context.WithTimeout(ctx, timeout)
}

func (r lawRuntimeStub) PrepareAnswerOutput(meta *MessageMeta, query, model, rawAnswer string) AnswerOutput {
	return r.h.prepareAnswer(meta, query, model, rawAnswer)
}

func (r lawRuntimeStub) ValidateAnswerOutputs(output AnswerOutput) error {
	return r.h.validateAnswer(output) //nolint:wrapcheck // 테스트 더블은 주입된 error를 그대로 반환해 호출측 계약을 보존한다.
}

func (r lawRuntimeStub) HandleAnswerBlocked(ctx context.Context, meta *MessageMeta, err error) {
	r.h.handleAnswerBlocked(ctx, meta, err)
}

func (r lawRuntimeStub) HandleGuardFailure(ctx context.Context, meta *MessageMeta, err error) {
	r.h.handleGuardFailure(ctx, meta, err)
}

func (r lawRuntimeStub) FinalizeAnswer(ctx context.Context, meta *MessageMeta, promptText, answer string, usage cliproxy.TokenUsage, model string) {
	r.h.finalizeAnswer(ctx, meta, promptText, answer, usage, model)
}

func (r lawRuntimeStub) ShouldUseStructuredOutputs() bool {
	return r.h.structuredOutputs
}

func (r lawRuntimeStub) StructuredResponseFormat() *cliproxy.ResponseFormat {
	return r.h.responseFormat
}

func (r lawRuntimeStub) PromptCacheKey(meta *MessageMeta) string {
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
