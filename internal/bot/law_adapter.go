package bot

import (
	"context"
	"time"

	"github.com/park285/shared-go/v2/pkg/reflectutil"

	answerpipeline "github.com/kapu/chat-bot-go-kakao/internal/bot/answer/pipeline"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/law"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
)

type serviceLawRuntime struct{ *Service }

func (r serviceLawRuntime) RejectIfBanned(meta *types.MessageContext) bool {
	return r.rejectIfBanned(meta)
}

func (r serviceLawRuntime) SendReplyWithPolicy(ctx context.Context, meta *types.MessageContext, message string, policy law.ReplyPolicy) bool {
	botPolicy := replyPolicy{failureLog: policy.FailureLog}
	if policy.ObserveSuccess != nil {
		botPolicy.observeSuccess = func(m botMetrics) {
			policy.ObserveSuccess(lawMetricsAdapter{m})
		}
	}

	if policy.ObserveFailure != nil {
		botPolicy.observeFailure = func(m botMetrics) {
			policy.ObserveFailure(lawMetricsAdapter{m})
		}
	}

	return r.sendReplyWithPolicy(ctx, meta, message, botPolicy)
}

func (r serviceLawRuntime) NotifyQueueFull(ctx context.Context, meta *types.MessageContext, failureLog string) {
	notifyQueueFull(ctx, r.Service, meta, "bot.errors.queue_full", failureLog)
}

func (r serviceLawRuntime) ResolveActiveSessionUnderLock(ctx context.Context, meta *types.MessageContext) bool {
	return r.resolveActiveSessionUnderLock(ctx, meta)
}

func (r serviceLawRuntime) AcquireUserLock(ctx context.Context, meta *types.MessageContext, scope types.LockScope, ttl time.Duration) (func(), bool) {
	return r.acquireUserLock(ctx, meta, userLockScope(scope), ttl)
}

func (r serviceLawRuntime) CommandLockTimeout(_ time.Duration) time.Duration {
	return commandLockTimeout(r.Service, commandJobTimeout(r.Service, string(parse.CommandLaw)))
}

func (r serviceLawRuntime) EnqueueCommandJob(ctx context.Context, meta *types.MessageContext, release func(), run func(context.Context, *types.MessageContext)) bool {
	return enqueueCommandJob(ctx, r.Service, string(parse.CommandLaw), meta, release, func(jobCtx context.Context, jobMeta *types.MessageContext) {
		run(jobCtx, jobMeta)
	})
}

func (r serviceLawRuntime) NewDependencyContext(ctx context.Context) (context.Context, context.CancelFunc) {
	return r.newDependencyContext(ctx)
}

func (r serviceLawRuntime) NewGenerationContext(ctx context.Context, timeout time.Duration) (context.Context, context.CancelFunc) {
	return r.newGenerationContext(ctx, timeout)
}

func (r serviceLawRuntime) PrepareAnswerOutput(meta *types.MessageContext, query, model, rawAnswer string) law.AnswerOutput {
	output := r.prepareAnswerOutput(meta, query, parse.CommandLaw, model, rawAnswer)

	return law.AnswerOutput{ReplyText: output.ReplyText, StorageText: output.StorageText}
}

func (r serviceLawRuntime) ValidateAnswerOutputs(output law.AnswerOutput) error {
	return validateAnswerOutputs(answerOutput{ReplyText: output.ReplyText, StorageText: output.StorageText}) //nolint:wrapcheck // validateAnswerOutputs가 이미 %w로 래핑한 에러를 그대로 반환해 answer_output_blocked 로그 계약을 보존한다.
}

func (r serviceLawRuntime) HandleAnswerBlocked(ctx context.Context, meta *types.MessageContext, err error) {
	r.handleAnswerBlocked(ctx, meta, err)
}

func (r serviceLawRuntime) HandleGuardFailure(ctx context.Context, meta *types.MessageContext, err error) {
	r.handleGuardFailure(ctx, meta, err)
}

func (r serviceLawRuntime) FinalizeAnswer(ctx context.Context, meta *types.MessageContext, promptText, answer string, usage cliproxy.TokenUsage, model string) {
	(answerpipeline.Controller{Deps: answerDepsVal(r.Service)}).FinalizeAnswer(ctx, meta, promptText, answer, usage, model)
}

func (r serviceLawRuntime) ShouldUseStructuredOutputs() bool {
	return r.shouldUseStructuredOutputs(parse.CommandLaw)
}

func (r serviceLawRuntime) StructuredResponseFormat() *cliproxy.ResponseFormat {
	return r.structuredResponseFormat(parse.CommandLaw)
}

func (r serviceLawRuntime) PromptCacheKey(meta *types.MessageContext) string {
	return promptCacheKey(meta)
}

func (r serviceLawRuntime) WithTimeout(ctx context.Context, timeout time.Duration) (context.Context, context.CancelFunc) {
	return withChildTimeout(ctx, timeout)
}

func (r serviceLawRuntime) IsNilLawProvider() bool {
	return reflectutil.IsNil(r.law.provider)
}

func lawDepsVal(s *Service) law.Deps {
	return law.Deps{
		Runtime: serviceLawRuntime{s},

		LawProvider:                s.law.provider,
		LawSystemPrompt:            s.law.systemPrompt,
		LawDeveloperPrompt:         s.law.developerPrompt,
		LawStructuredSystemPrompt:  s.law.structuredSystemPrompt,
		LawKeywordSystemPrompt:     s.law.keywordSystemPrompt,
		LawKeywordExtractionPrompt: s.law.keywordExtractionPrompt,
		LawFollowUpDeveloperPrompt: s.law.followUpDeveloperPrompt,
		LawNoResultsMsg:            s.law.noResultsMsg,
		GenerationTimeout:          s.generationTimeout,
		KeywordExtractionTimeout:   s.lawKeywordExtractionTimeout,
		Generator:                  s.generator,
		Guard:                      s.guard,
		Messages:                   s.messages,
		Logger:                     s.logger,
		Metrics:                    lawMetricsAdapter{s.metrics},
		Sessions:                   s.sessions,
		ChatModel:                  s.defaultChatModel,
	}
}

var _ law.Runtime = serviceLawRuntime{}

func newLawPackageController(s *Service) law.Controller {
	return law.Controller{Deps: lawDepsVal(s)}
}

type lawMetricsAdapter struct {
	inner botMetrics
}

func (a lawMetricsAdapter) ObserveBotAskAccepted() {
	if a.inner != nil {
		a.inner.ObserveBotAskAccepted()
	}
}

func (a lawMetricsAdapter) ObserveBotUsageReply() {
	if a.inner != nil {
		a.inner.ObserveBotUsageReply()
	}
}

func (a lawMetricsAdapter) ObserveBotAnswerReply() {
	if a.inner != nil {
		a.inner.ObserveBotAnswerReply()
	}
}

func (a lawMetricsAdapter) ObserveBotReplyFailure() {
	if a.inner != nil {
		a.inner.ObserveBotReplyFailure()
	}
}

func (a lawMetricsAdapter) ObserveLLMGeneration(d time.Duration, inputTokens, cachedInputTokens, cacheWriteTokens int) {
	if a.inner != nil {
		a.inner.ObserveLLMGeneration(d, inputTokens, cachedInputTokens, cacheWriteTokens)
	}
}
