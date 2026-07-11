package law

import (
	"context"
	"log/slog"
	"strings"
	"time"
	"unicode/utf8"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/lawbot"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

func appendLawSearchTerm(plan *lawbot.RetrievalPlan, legacySearches *[]string, value string) {
	search := strings.TrimSpace(value)
	if search == "" {
		return
	}

	*legacySearches = append(*legacySearches, search)

	if plan.Search == "" {
		plan.Search = search
	}
}

func applyLawPlanLine(plan *lawbot.RetrievalPlan, legacySearches *[]string, trimmed string) {
	head, value, ok := strings.Cut(trimmed, " ")
	if !ok {
		head = trimmed
		value = ""
	}

	switch strings.ToUpper(strings.TrimSpace(head)) {
	case "MODE":
		plan.Mode = lawbot.ParseRetrievalMode(value)
	case "PRIMARY":
		plan.Primary = strings.TrimSpace(value)
	case "RELATED":
		if related := strings.TrimSpace(value); related != "" {
			plan.Related = append(plan.Related, related)
		}
	case "SEARCH":
		appendLawSearchTerm(plan, legacySearches, value)
	case "CASE":
		plan.CaseMode = lawbot.ParseCaseMode(value)
	}
}

func ParseLawRoute(raw, originalQuery string) Route {
	lines := strings.Split(strings.TrimSpace(raw), "\n")
	plan := lawbot.RetrievalPlan{OriginalQuery: originalQuery}
	legacySearches := make([]string, 0, len(lines))

	for _, line := range lines {
		trimmed := strings.TrimSpace(line)
		if trimmed == "" {
			continue
		}

		if strings.EqualFold(trimmed, "FOLLOWUP") {
			followUpPlan := lawbot.RetrievalPlan{Mode: lawbot.RetrievalModeFollowUp, OriginalQuery: originalQuery}

			return Route{Kind: RouteFollowUp, Plan: lawbot.NormalizeRetrievalPlan(&followUpPlan)}
		}

		applyLawPlanLine(&plan, &legacySearches, trimmed)
	}

	if plan.Search == "" && len(legacySearches) > 0 {
		plan.Search = strings.Join(legacySearches, " ")
	}

	return Route{Kind: RouteSearch, Plan: lawbot.NormalizeRetrievalPlan(&plan)}
}

func (c Controller) RouteLawQuery(ctx context.Context, meta *MessageMeta, query string, sess session.Session) Route {
	if strings.TrimSpace(c.Deps.LawKeywordExtractionPrompt) == "" {
		return Route{Kind: RouteSearch, Plan: lawbot.DefaultRetrievalPlan(query)}
	}

	messages := make([]cliproxy.Message, 0, 2+len(sess.Turns)+1)

	messages = append(messages,
		cliproxy.Message{Role: messageRoleSystem, Content: c.Deps.LawKeywordSystemPrompt},
		cliproxy.Message{Role: messageRoleDeveloper, Content: c.Deps.LawKeywordExtractionPrompt},
	)

	messages = append(messages, normalizeSessionTurns(sess.Turns)...)
	messages = append(messages, cliproxy.Message{Role: messageRoleUser, Content: query})

	timeout := c.Deps.GenerationTimeout
	if c.Deps.KeywordExtractionTimeout > 0 {
		timeout = c.Deps.KeywordExtractionTimeout
	}

	startedAt := time.Now()

	routeCtx, cancel := c.Deps.Runtime.WithDetachedTimeout(ctx, timeout)
	defer cancel()

	raw, err := c.Deps.Generator.Complete(routeCtx, &cliproxy.CompletionRequest{
		Messages:       messages,
		CacheKey:       c.Deps.Runtime.PromptCacheKey(meta),
		AllowWebSearch: false,
		Model:          c.lawCompletionModel(),
	})
	if err != nil {
		if c.Deps.Logger != nil {
			c.Deps.Logger.Warn("law_route_query_failed", slog.Duration("timeout", timeout), slog.Duration("elapsed", time.Since(startedAt)), slog.Any("error", err))
		}

		return Route{Kind: RouteSearch, Plan: lawbot.DefaultRetrievalPlan(query)}
	}

	route := ParseLawRoute(raw.Text, query)
	if route.Kind == RouteFollowUp && !CanUseLawFollowUp(sess, query) {
		if c.Deps.Logger != nil {
			c.Deps.Logger.Info("law_followup_rejected", slog.Bool("has_grounded_context", HasGroundedLawTurn(sess)))
		}

		route = Route{Kind: RouteSearch, Plan: lawbot.DefaultRetrievalPlan(query)}
	}

	if c.Deps.Logger != nil {
		c.Deps.Logger.Info("law_route_decided",
			slog.String("kind", string(route.Plan.Mode)),
			slog.String("mode", string(route.Plan.Mode)),
			slog.Int("primary_length", utf8.RuneCountInString(strings.TrimSpace(route.Plan.Primary))),
			slog.Any("primary_hash", lazyHash(route.Plan.Primary)),
			slog.Int("related_count", len(route.Plan.Related)),
			slog.String("case_mode", string(route.Plan.CaseMode)),
			slog.Int("search_length", utf8.RuneCountInString(strings.TrimSpace(route.Plan.Search))),
			slog.Any("search_hash", lazyHash(route.Plan.Search)),
			slog.Duration("elapsed", time.Since(startedAt)),
			slog.Duration("timeout", timeout))
	}

	return route
}
