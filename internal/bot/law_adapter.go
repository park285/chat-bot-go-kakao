package bot

import (
	"context"
	"time"

	answerpkg "github.com/kapu/chat-bot-go-kakao/internal/bot/answer"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/law"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
)

//nolint:maintidx // 의존성 매핑 함수로 구조적 복잡도가 높지만 실제 분기 로직은 단순
func newLawPackageController(s *Service) law.Controller {
	s = ensureServiceNilGuards(s)

	return law.NewController(law.Dependencies{
		LawProvider:                s.lawProvider,
		LawSystemPrompt:            s.lawSystemPrompt,
		LawStructuredSystemPrompt:  s.lawStructuredSystemPrompt,
		LawKeywordExtractionPrompt: s.lawKeywordExtractionPrompt,
		LawNoResultsMsg:            s.lawNoResultsMsg,
		GenerationTimeout:          s.generationTimeout,
		KeywordExtractionTimeout:   s.lawKeywordExtractionTimeout,
		Generator:                  s.generator,
		Guard:                      s.guard,
		Messages:                   s.messages,
		Logger:                     s.logger,
		Metrics:                    lawMetricsAdapter{s.metrics},
		Sessions:                   s.sessions,
		RejectIfBanned: func(meta *law.MessageMeta) bool {
			return s.rejectIfBanned(meta)
		},
		SendReplyWithPolicy: func(ctx context.Context, meta *law.MessageMeta, message string, policy law.ReplyPolicy) bool {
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

			return s.sendReplyWithPolicy(ctx, meta, message, botPolicy)
		},
		ResolveActiveSessionUnderLock: func(ctx context.Context, meta *law.MessageMeta) bool {
			return s.resolveActiveSessionUnderLock(ctx, meta)
		},
		AcquireUserLock: func(ctx context.Context, meta *law.MessageMeta, scope law.LockScope, ttl time.Duration) (func(), bool) {
			return s.acquireUserLock(ctx, meta, userLockScope(scope), ttl)
		},
		CommandLockTimeout: func(jobTimeout time.Duration) time.Duration {
			return commandLockTimeout(s, jobTimeout)
		},
		EnqueueCommandJob: func(ctx context.Context, meta *law.MessageMeta, release func(), run func(context.Context, *law.MessageMeta)) bool {
			return enqueueCommandJob(ctx, s, string(parse.CommandLaw), meta, release, func(jobCtx context.Context, jobMeta *messageContext) {
				run(jobCtx, jobMeta)
			})
		},
		NewDependencyContext: s.newDependencyContext,
		NewGenerationContext: s.newGenerationContext,
		PrepareAnswerOutput: func(meta *law.MessageMeta, query, model, rawAnswer string) law.AnswerOutput {
			output := s.prepareAnswerOutput(meta, query, parse.CommandLaw, model, rawAnswer)

			return law.AnswerOutput{ReplyText: output.ReplyText, StorageText: output.StorageText}
		},
		ValidateAnswerOutputs: func(output law.AnswerOutput) error {
			return validateAnswerOutputs(answerOutput{ReplyText: output.ReplyText, StorageText: output.StorageText})
		},
		HandleAnswerBlocked: func(ctx context.Context, meta *law.MessageMeta, err error) {
			s.handleAnswerBlocked(ctx, meta, err)
		},
		HandleGuardFailure: func(ctx context.Context, meta *law.MessageMeta, err error) {
			s.handleGuardFailure(ctx, meta, err)
		},
		FinalizeAnswer: func(ctx context.Context, meta *law.MessageMeta, promptText, answer, modelAnswer string, usage cliproxy.TokenUsage, model string) {
			(answerpkg.Controller{Deps: answerDepsVal(s)}).FinalizeAnswer(ctx, meta, promptText, answer, modelAnswer, usage, model)
		},
		ShouldUseStructuredOutputs: func() bool {
			return s.shouldUseStructuredOutputs(parse.CommandLaw)
		},
		StructuredResponseFormat: func() *cliproxy.ResponseFormat {
			return s.structuredResponseFormat(parse.CommandLaw)
		},
		PromptCacheKey:      promptCacheKey,
		WithDetachedTimeout: withDetachedTimeout,
		IsNilLawProvider: func() bool {
			return isNilDependency(s.lawProvider)
		},
	})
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

func (a lawMetricsAdapter) ObserveLLMGeneration(d time.Duration, inputTokens, cachedInputTokens int) {
	if a.inner != nil {
		a.inner.ObserveLLMGeneration(d, inputTokens, cachedInputTokens)
	}
}
