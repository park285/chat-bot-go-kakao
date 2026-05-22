package bot

import (
	"context"
	"log/slog"
	"regexp"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/lawbot"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

const lawUsageTip = "사용법: !법령 <법령명 또는 조문>\n예시: !법령 민법 제750조\n예시: !법령 개인정보보호법 동의"

var lawFollowUpArticlePattern = regexp.MustCompile(`제\d+조`)

var lawFollowUpCasePattern = regexp.MustCompile(`\d{4}[가-힣]+\d+`)

type lawRouteKind int

const (
	lawRouteSearch   lawRouteKind = iota // SEARCH — API 조회 필요
	lawRouteFollowUp                     // FOLLOWUP — 세션 컨텍스트로 응답
)

type lawRoute struct {
	kind lawRouteKind
	plan lawbot.RetrievalPlan
}

type lawAnswerResult struct {
	replyText   string
	storageText string
	rawAnswer   string
	usage       cliproxy.TokenUsage
	model       string
}

func (s lawController) handleLawTipCommand(ctx context.Context, meta *messageContext, _ parse.ParsedCommand) {
	if s.rejectIfBanned(meta) {
		return
	}

	s.metrics.ObserveBotAskAccepted()

	s.sendReplyWithPolicy(ctx, meta, lawUsageTip, replyPolicy{
		failureLog: "send law usage message failed",
		observeSuccess: func(metrics botMetrics) {
			metrics.ObserveBotUsageReply()
		},
	})
}

func (s lawController) handleLawCommand(ctx context.Context, meta *messageContext, parsed parse.ParsedCommand) {
	if s.rejectIfBanned(meta) {
		return
	}

	if isNilDependency(s.lawProvider) {
		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.errors.generation_failed"), replyPolicy{
			failureLog: "send law unavailable message failed",
		})

		return
	}

	if !s.resolveActiveSessionUnderLock(ctx, meta) {
		return
	}

	release, ok := s.acquireUserLock(ctx, meta, userLockScopeAsk, commandLockTimeout(s.Service, s.generationTimeout))
	if !ok {
		return
	}

	if !enqueueCommandJob(s.Service, ctx, meta, release, func(jobCtx context.Context, jobMeta *messageContext) {
		s.handleLaw(jobCtx, jobMeta, parsed.Prompt)
	}) {
		release()
		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.errors.generation_failed"), replyPolicy{
			failureLog: "send law queue full message failed",
		})

		return
	}

	s.metrics.ObserveBotAskAccepted()
}

func (s lawController) handleLaw(ctx context.Context, meta *messageContext, query string) {
	if !s.ensureLawPromptConfigured(ctx, meta) {
		return
	}

	if !s.ensureLawQueryAllowed(ctx, meta, query) {
		return
	}

	sess := s.loadLawSession(ctx, meta)

	route := s.routeLawQuery(ctx, meta, query, sess)

	var result lawAnswerResult

	var ok bool

	switch route.kind {
	case lawRouteFollowUp:
		result, ok = s.handleLawFollowUp(ctx, meta, query, sess)
	default:
		result, ok = s.handleLawSearchWithFallback(ctx, meta, query, &route.plan, sess)
	}

	if !ok {
		return
	}

	if !s.sendReplyWithPolicy(ctx, meta, result.replyText, replyPolicy{
		failureLog: "send law answer failed",
		observeSuccess: func(metrics botMetrics) {
			metrics.ObserveBotAnswerReply()
		},
		observeFailure: func(metrics botMetrics) {
			metrics.ObserveBotReplyFailure()
		},
	}) {
		return
	}

	(answerController(s)).finalizeAnswer(ctx, meta, query, result.storageText, result.rawAnswer, result.usage, result.model)
}

func (s lawController) loadLawSession(ctx context.Context, meta *messageContext) session.Session {
	loadCtx, cancel := s.newDependencyContext(ctx)
	defer cancel()

	keys := meta.sessionKeyArgs()

	sess, err := s.sessions.Load(loadCtx, keys.roomID, keys.threadID, keys.userID)
	if err != nil {
		if s.logger != nil {
			s.logger.Warn("law_session_load_failed", slog.Any("error", err))
		}

		return session.Session{}
	}

	return sess
}
