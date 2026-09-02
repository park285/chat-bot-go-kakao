package law

import (
	"context"
	"log/slog"
	"regexp"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/law/lawbot"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

const LawUsageTip = "사용법: !법령 <법령명 또는 조문>\n예시: !법령 민법 제750조\n예시: !법령 개인정보보호법 동의"

var lawFollowUpArticlePattern = regexp.MustCompile(`제\d+조`)

var lawFollowUpCasePattern = regexp.MustCompile(`\d{4}[가-힣]+\d+`)

type RouteKind int

const (
	RouteSearch RouteKind = iota
	RouteFollowUp
)

type Route struct {
	Kind RouteKind
	Plan lawbot.RetrievalPlan
}

func (c Controller) HandleLawTipCommand(ctx context.Context, meta *types.MessageContext, _ parse.ParsedCommand) {
	if c.Deps.Runtime.RejectIfBanned(meta) {
		return
	}

	c.Deps.Metrics.ObserveBotAskAccepted()

	c.Deps.Runtime.SendReplyWithPolicy(ctx, meta, LawUsageTip, types.ReplyPolicy{
		FailureLog: "send_law_usage_message_failed",
		ObserveSuccess: func(metrics types.ReplyObserver) {
			metrics.ObserveBotUsageReply()
		},
	})
}

func (c Controller) HandleLawCommand(ctx context.Context, meta *types.MessageContext, parsed parse.ParsedCommand) {
	if c.Deps.Runtime.RejectIfBanned(meta) {
		return
	}

	if c.Deps.Runtime.IsNilLawProvider() {
		c.Deps.Runtime.SendReplyWithPolicy(ctx, meta, c.Deps.Messages.Get("bot.errors.generation_failed"), types.ReplyPolicy{
			FailureLog: "send_law_unavailable_message_failed",
		})

		return
	}

	if !c.Deps.Runtime.ResolveActiveSessionUnderLock(ctx, meta) {
		return
	}

	release, ok := c.Deps.Runtime.AcquireUserLock(ctx, meta, types.LockScopeAsk, c.Deps.Runtime.CommandLockTimeout(c.Deps.GenerationTimeout))
	if !ok {
		return
	}

	if !c.Deps.Runtime.EnqueueCommandJob(ctx, meta, release, func(jobCtx context.Context, jobMeta *types.MessageContext) {
		c.HandleLaw(jobCtx, jobMeta, parsed.Prompt)
	}) {
		c.Deps.Runtime.NotifyQueueFull(ctx, meta, "send_law_queue_full_message_failed")

		return
	}

	c.Deps.Metrics.ObserveBotAskAccepted()
}

func (c Controller) HandleLaw(ctx context.Context, meta *types.MessageContext, query string) {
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

	if route.Kind == RouteFollowUp {
		result, ok = c.handleLawFollowUp(ctx, meta, query, sess)
	} else {
		result, ok = c.handleLawSearchWithFallback(ctx, meta, query, &route.Plan, sess)
	}

	if !ok {
		return
	}

	if !c.Deps.Runtime.SendReplyWithPolicy(ctx, meta, result.ReplyText, types.ReplyPolicy{
		FailureLog: "send_law_answer_failed",
		ObserveSuccess: func(metrics types.ReplyObserver) {
			metrics.ObserveBotAnswerReply()
		},
		ObserveFailure: func(metrics types.ReplyObserver) {
			metrics.ObserveBotReplyFailure()
		},
	}) {
		return
	}

	c.Deps.Runtime.FinalizeAnswer(ctx, meta, query, result.StorageText, result.Usage, result.Model)
}

func (c Controller) loadLawSession(ctx context.Context, meta *types.MessageContext) session.Session {
	loadCtx, cancel := c.Deps.Runtime.NewDependencyContext(ctx)
	defer cancel()

	keys := meta.SessionKeyArgs()

	sess, err := c.Deps.Sessions.Load(loadCtx, keys.RoomID, keys.ThreadID, keys.UserID)
	if err != nil {
		if c.Deps.Logger != nil {
			c.Deps.Logger.Warn("law_session_load_failed", slog.Any("error", err))
		}

		return session.Session{}
	}

	return sess
}
