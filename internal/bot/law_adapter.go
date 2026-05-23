package bot

import (
	"context"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/law"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/lawbot"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

type (
	lawRouteKind    = law.RouteKind
	lawRoute        = law.Route
	lawAnswerResult = law.AnswerResult
)

const (
	lawRouteSearch   = law.RouteSearch
	lawRouteFollowUp = law.RouteFollowUp
	lawUsageTip      = law.LawUsageTip
)

var (
	parseLawRoute               = law.ParseLawRoute
	canUseLawFollowUp           = law.CanUseLawFollowUp
	hasGroundedLawTurn          = law.HasGroundedLawTurn
	containsGroundedLawMaterial = law.ContainsGroundedLawMaterial
	isExplanatoryLawFollowUp    = law.IsExplanatoryLawFollowUp
	preserveLawGrounding        = law.PreserveLawGrounding
)

func lawMetaFromMessageContext(meta *messageContext) *law.MessageMeta {
	if meta == nil {
		return &law.MessageMeta{}
	}

	return &law.MessageMeta{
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

func messageContextFromLawMeta(meta *law.MessageMeta) *messageContext {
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

func syncLawMeta(dst *law.MessageMeta, src *messageContext) {
	if dst == nil || src == nil {
		return
	}

	*dst = *lawMetaFromMessageContext(src)
}

func newLawPackageController(s *Service) law.Controller {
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
			return s.rejectIfBanned(messageContextFromLawMeta(meta))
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

			return s.sendReplyWithPolicy(ctx, messageContextFromLawMeta(meta), message, botPolicy)
		},
		ResolveActiveSessionUnderLock: func(ctx context.Context, meta *law.MessageMeta) bool {
			botMeta := messageContextFromLawMeta(meta)
			ok := s.resolveActiveSessionUnderLock(ctx, botMeta)
			syncLawMeta(meta, botMeta)

			return ok
		},
		AcquireUserLock: func(ctx context.Context, meta *law.MessageMeta, scope law.LockScope, ttl time.Duration) (func(), bool) {
			return s.acquireUserLock(ctx, messageContextFromLawMeta(meta), userLockScope(scope), ttl)
		},
		CommandLockTimeout: func(jobTimeout time.Duration) time.Duration {
			return commandLockTimeout(s, jobTimeout)
		},
		EnqueueCommandJob: func(ctx context.Context, meta *law.MessageMeta, release func(), run func(context.Context, *law.MessageMeta)) bool {
			return enqueueCommandJob(s, ctx, messageContextFromLawMeta(meta), release, func(jobCtx context.Context, jobMeta *messageContext) {
				lawMeta := lawMetaFromMessageContext(jobMeta)
				run(jobCtx, lawMeta)
			})
		},
		NewDependencyContext: s.newDependencyContext,
		NewGenerationContext: s.newGenerationContext,
		PrepareAnswerOutput: func(meta *law.MessageMeta, query string, model, rawAnswer string) law.AnswerOutput {
			output := s.prepareAnswerOutput(messageContextFromLawMeta(meta), query, parse.CommandLaw, model, rawAnswer)

			return law.AnswerOutput{ReplyText: output.ReplyText, StorageText: output.StorageText}
		},
		ValidateAnswerOutputs: func(output law.AnswerOutput) error {
			return validateAnswerOutputs(answerOutput{ReplyText: output.ReplyText, StorageText: output.StorageText})
		},
		HandleAnswerBlocked: func(ctx context.Context, meta *law.MessageMeta, err error) {
			s.handleAnswerBlocked(ctx, messageContextFromLawMeta(meta), err)
		},
		HandleGuardFailure: func(ctx context.Context, meta *law.MessageMeta, err error) {
			s.handleGuardFailure(ctx, messageContextFromLawMeta(meta), err)
		},
		FinalizeAnswer: func(ctx context.Context, meta *law.MessageMeta, promptText, answer, modelAnswer string, usage cliproxy.TokenUsage, model string) {
			(answerController{s}).finalizeAnswer(ctx, messageContextFromLawMeta(meta), promptText, answer, modelAnswer, usage, model)
		},
		ShouldUseStructuredOutputs: func() bool {
			return s.shouldUseStructuredOutputs(parse.CommandLaw)
		},
		StructuredResponseFormat: func() *cliproxy.ResponseFormat {
			return s.structuredResponseFormat(parse.CommandLaw)
		},
		PromptCacheKey: func(meta *law.MessageMeta) string {
			return promptCacheKey(messageContextFromLawMeta(meta))
		},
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

func (s lawController) controller() law.Controller {
	return newLawPackageController(s.Service)
}

func (s lawController) handleLawCommand(ctx context.Context, meta *messageContext, parsed parse.ParsedCommand) {
	s.controller().HandleLawCommand(ctx, lawMetaFromMessageContext(meta), parsed)
}

func (s lawController) handleLawTipCommand(ctx context.Context, meta *messageContext, parsed parse.ParsedCommand) {
	s.controller().HandleLawTipCommand(ctx, lawMetaFromMessageContext(meta), parsed)
}

func (s lawController) handleLaw(ctx context.Context, meta *messageContext, query string) {
	s.controller().HandleLaw(ctx, lawMetaFromMessageContext(meta), query)
}

func (s lawController) routeLawQuery(ctx context.Context, meta *messageContext, query string, sess session.Session) lawRoute {
	return s.controller().RouteLawQuery(ctx, lawMetaFromMessageContext(meta), query, sess)
}

func (s lawController) buildLawContext(ctx context.Context, plan *lawbot.RetrievalPlan) (string, error) {
	return s.controller().BuildLawContext(ctx, plan)
}

func (s lawController) generateLawAnswer(ctx context.Context, meta *messageContext, query, lawContext string, sess session.Session) (cliproxy.CompletionResult, error) {
	return s.controller().GenerateLawAnswer(ctx, lawMetaFromMessageContext(meta), query, lawContext, sess)
}
