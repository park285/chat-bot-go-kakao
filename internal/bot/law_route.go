package bot

import (
	"context"
	"log/slog"
	"strings"
	"time"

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

func parseLawRoute(raw, originalQuery string) lawRoute {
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

			return lawRoute{kind: lawRouteFollowUp, plan: lawbot.NormalizeRetrievalPlan(&followUpPlan)}
		}

		applyLawPlanLine(&plan, &legacySearches, trimmed)
	}

	if plan.Search == "" && len(legacySearches) > 0 {
		plan.Search = strings.Join(legacySearches, " ")
	}

	return lawRoute{kind: lawRouteSearch, plan: lawbot.NormalizeRetrievalPlan(&plan)}
}

func (s lawController) routeLawQuery(ctx context.Context, meta *messageContext, query string, sess session.Session) lawRoute {
	if strings.TrimSpace(s.lawKeywordExtractionPrompt) == "" {
		return lawRoute{kind: lawRouteSearch, plan: lawbot.DefaultRetrievalPlan(query)}
	}

	messages := []cliproxy.Message{
		{Role: "system", Content: s.lawKeywordExtractionPrompt},
	}

	messages = append(messages, normalizeSessionTurns(sess.Turns)...)
	messages = append(messages, cliproxy.Message{Role: "user", Content: query})

	timeout := s.generationTimeout
	if s.lawKeywordExtractionTimeout > 0 {
		timeout = s.lawKeywordExtractionTimeout
	}

	startedAt := time.Now()

	routeCtx, cancel := withDetachedTimeout(ctx, timeout)
	defer cancel()

	raw, err := s.generator.Complete(routeCtx, &cliproxy.CompletionRequest{
		Messages:       messages,
		CacheKey:       promptCacheKey(meta),
		AllowWebSearch: false,
		Model:          s.lawCompletionModel(),
	})
	if err != nil {
		if s.logger != nil {
			s.logger.Warn("law_route_query_failed", slog.Duration("timeout", timeout), slog.Duration("elapsed", time.Since(startedAt)), slog.Any("error", err))
		}

		return lawRoute{kind: lawRouteSearch, plan: lawbot.DefaultRetrievalPlan(query)}
	}

	route := parseLawRoute(raw.Text, query)
	if route.kind == lawRouteFollowUp && !canUseLawFollowUp(sess, query) {
		if s.logger != nil {
			s.logger.Info("law_followup_rejected", slog.Bool("has_grounded_context", hasGroundedLawTurn(sess)))
		}

		route = lawRoute{kind: lawRouteSearch, plan: lawbot.DefaultRetrievalPlan(query)}
	}

	if s.logger != nil {
		s.logger.Info("law_route_decided",
			slog.String("kind", string(route.plan.Mode)),
			slog.String("mode", string(route.plan.Mode)),
			slog.String("primary", route.plan.Primary),
			slog.Int("related_count", len(route.plan.Related)),
			slog.String("case_mode", string(route.plan.CaseMode)),
			slog.String("search", route.plan.Search),
			slog.Duration("elapsed", time.Since(startedAt)),
			slog.Duration("timeout", timeout))
	}

	return route
}
