package law

import (
	"context"
	"log/slog"
	"regexp"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/lawbot"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

const LawUsageTip = "사용법: !법령 <법령명 또는 조문>\n예시: !법령 민법 제750조\n예시: !법령 개인정보보호법 동의"

var lawFollowUpArticlePattern = regexp.MustCompile(`제\d+조`)

var lawFollowUpCasePattern = regexp.MustCompile(`\d{4}[가-힣]+\d+`)

type RouteKind int

const (
	RouteSearch   RouteKind = iota
	RouteFollowUp
)

type Route struct {
	Kind RouteKind
	Plan lawbot.RetrievalPlan
}

func (c Controller) HandleLawTipCommand(ctx context.Context, meta *MessageMeta, _ parse.ParsedCommand) {
	if c.rejectIfBanned(meta) {
		return
	}

	c.metrics.ObserveBotAskAccepted()

	c.sendReplyWithPolicy(ctx, meta, LawUsageTip, ReplyPolicy{
		FailureLog: "send law usage message failed",
		ObserveSuccess: func(metrics Metrics) {
			metrics.ObserveBotUsageReply()
		},
	})
}

func (c Controller) HandleLawCommand(ctx context.Context, meta *MessageMeta, parsed parse.ParsedCommand) {
	if c.rejectIfBanned(meta) {
		return
	}

	if c.isNilLawProvider() {
		c.sendReplyWithPolicy(ctx, meta, c.messages.Get("bot.errors.generation_failed"), ReplyPolicy{
			FailureLog: "send law unavailable message failed",
		})

		return
	}

	if !c.resolveActiveSessionUnderLock(ctx, meta) {
		return
	}

	release, ok := c.acquireUserLock(ctx, meta, LockScope("ask"), c.commandLockTimeout(c.generationTimeout))
	if !ok {
		return
	}

	if !c.enqueueCommandJob(ctx, meta, release, func(jobCtx context.Context, jobMeta *MessageMeta) {
		c.HandleLaw(jobCtx, jobMeta, parsed.Prompt)
	}) {
		release()
		c.sendReplyWithPolicy(ctx, meta, c.messages.Get("bot.errors.generation_failed"), ReplyPolicy{
			FailureLog: "send law queue full message failed",
		})

		return
	}

	c.metrics.ObserveBotAskAccepted()
}

func (c Controller) HandleLaw(ctx context.Context, meta *MessageMeta, query string) {
	if !c.ensureLawPromptConfigured(ctx, meta) {
		return
	}

	if !c.ensureLawQueryAllowed(ctx, meta, query) {
		return
	}

	sess := c.loadLawSession(ctx, meta)

	route := c.RouteLawQuery(ctx, meta, query, sess)

	var result AnswerResult

	var ok bool

	switch route.Kind {
	case RouteFollowUp:
		result, ok = c.handleLawFollowUp(ctx, meta, query, sess)
	default:
		result, ok = c.handleLawSearchWithFallback(ctx, meta, query, &route.Plan, sess)
	}

	if !ok {
		return
	}

	if !c.sendReplyWithPolicy(ctx, meta, result.ReplyText, ReplyPolicy{
		FailureLog: "send law answer failed",
		ObserveSuccess: func(metrics Metrics) {
			metrics.ObserveBotAnswerReply()
		},
		ObserveFailure: func(metrics Metrics) {
			metrics.ObserveBotReplyFailure()
		},
	}) {
		return
	}

	c.finalizeAnswer(ctx, meta, query, result.StorageText, result.RawAnswer, result.Usage, result.Model)
}

func (c Controller) loadLawSession(ctx context.Context, meta *MessageMeta) session.Session {
	loadCtx, cancel := c.dependencyContext(ctx)
	defer cancel()

	keys := meta.sessionKeyArgs()

	sess, err := c.sessions.Load(loadCtx, keys.roomID, keys.threadID, keys.userID)
	if err != nil {
		if c.logger != nil {
			c.logger.Warn("law_session_load_failed", slog.Any("error", err))
		}

		return session.Session{}
	}

	return sess
}
