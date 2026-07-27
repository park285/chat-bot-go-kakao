package law

import (
	"context"
	"log/slog"
	"strings"
	"time"
	"unicode/utf8"

	generationprotect "github.com/kapu/chat-bot-go-kakao/internal/bot/generationprotect"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/law/lawbot"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

const (
	maxLawRouteOutputBytes  = 16 << 10
	maxLawRouteOutputRunes  = 4096
	maxLawRoutePrimaryRunes = 128
	maxLawRouteRelatedRunes = 128
	maxLawRouteRelatedCount = 2
	maxLawRouteSearchRunes  = 512
)

func boundedLawRouteValue(value string, maxRunes int) (string, bool) {
	trimmed := strings.TrimSpace(value)
	return trimmed, utf8.RuneCountInString(trimmed) <= maxRunes
}

func appendLawSearchTerm(plan *lawbot.RetrievalPlan, legacySearches *[]string, value string) bool {
	search := strings.TrimSpace(value)
	if search == "" {
		return true
	}

	var ok bool

	search, ok = boundedLawRouteValue(search, maxLawRouteSearchRunes)

	if !ok {
		return false
	}

	*legacySearches = append(*legacySearches, search)

	if plan.Search == "" {
		plan.Search = search
	}

	return true
}

func applyLawPlanLine(plan *lawbot.RetrievalPlan, legacySearches *[]string, trimmed string) bool {
	head, value, ok := strings.Cut(trimmed, " ")
	if !ok {
		head = trimmed
		value = ""
	}

	switch strings.ToUpper(strings.TrimSpace(head)) {
	case "MODE":
		plan.Mode = lawbot.ParseRetrievalMode(value)
	case "PRIMARY":
		primary, valid := boundedLawRouteValue(value, maxLawRoutePrimaryRunes)
		if !valid {
			return false
		}

		plan.Primary = primary
	case "RELATED":
		related, valid := boundedLawRouteValue(value, maxLawRouteRelatedRunes)
		if !valid {
			return false
		}

		if related != "" {
			if len(plan.Related) >= maxLawRouteRelatedCount {
				return false
			}

			plan.Related = append(plan.Related, related)
		}
	case "SEARCH":
		if !appendLawSearchTerm(plan, legacySearches, value) {
			return false
		}
	case "CASE":
		plan.CaseMode = lawbot.ParseCaseMode(value)
	}

	return true
}

func ParseLawRoute(raw, originalQuery string) Route {
	if len(raw) > maxLawRouteOutputBytes || utf8.RuneCountInString(raw) > maxLawRouteOutputRunes {
		return Route{Kind: RouteSearch, Plan: lawbot.DefaultRetrievalPlan(originalQuery)}
	}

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

		if !applyLawPlanLine(&plan, &legacySearches, trimmed) {
			return Route{Kind: RouteSearch, Plan: lawbot.DefaultRetrievalPlan(originalQuery)}
		}
	}

	if plan.Search == "" && len(legacySearches) > 0 {
		plan.Search = strings.Join(legacySearches, " ")
	}

	return Route{Kind: RouteSearch, Plan: lawbot.NormalizeRetrievalPlan(&plan)}
}

func (c Controller) RouteLawQuery(ctx context.Context, meta *types.MessageContext, query string, sess session.Session) Route {
	if strings.TrimSpace(c.Deps.LawKeywordExtractionPrompt) == "" {
		return defaultLawQueryRoute(query)
	}

	filteredSession, ok := c.lawRouteSession(sess)
	if !ok {
		return defaultLawQueryRoute(query)
	}

	sess = filteredSession

	messages := c.lawRouteMessages(sess, query)

	protection, err := generationprotect.NewGenerationProtection(messages)
	if err != nil {
		if c.Deps.Logger != nil {
			c.Deps.Logger.Warn("law_route_output_protection_unavailable")
		}

		return defaultLawQueryRoute(query)
	}

	timeout := c.lawRouteTimeout()
	raw, elapsed, ok := c.completeLawRoute(ctx, meta, messages, timeout)

	if !ok {
		return defaultLawQueryRoute(query)
	}

	if !validLawRouteOutput(raw.Text, protection) {
		if c.Deps.Logger != nil {
			c.Deps.Logger.Warn("law_route_output_rejected", slog.Duration("elapsed", elapsed))
		}

		return defaultLawQueryRoute(query)
	}

	route := ParseLawRoute(raw.Text, query)

	route = c.validateLawFollowUp(route, sess, query)
	c.logLawRouteDecision(route, elapsed, timeout)

	return route
}

func defaultLawQueryRoute(query string) Route {
	return Route{Kind: RouteSearch, Plan: lawbot.DefaultRetrievalPlan(query)}
}

func (c Controller) lawRouteSession(sess session.Session) (session.Session, bool) {
	filtered, err := c.filterLawSessionContext(sess)
	if err == nil {
		return filtered, true
	}

	if c.Deps.Logger != nil {
		c.Deps.Logger.Warn("law_route_session_guard_unavailable")
	}

	return session.Session{}, false
}

func (c Controller) lawRouteMessages(sess session.Session, query string) []cliproxy.Message {
	messages := make([]cliproxy.Message, 0, 2+len(sess.Turns)+1)

	messages = append(messages,
		cliproxy.Message{Role: messageRoleSystem, Content: c.Deps.LawKeywordSystemPrompt},
		cliproxy.Message{Role: messageRoleDeveloper, Content: c.Deps.LawKeywordExtractionPrompt},
	)
	messages = append(messages, session.NormalizeTurnMessages(sess.Turns)...)

	return append(messages, cliproxy.Message{Role: messageRoleUser, Content: query})
}

func (c Controller) lawRouteTimeout() time.Duration {
	if c.Deps.KeywordExtractionTimeout > 0 {
		return c.Deps.KeywordExtractionTimeout
	}

	return c.Deps.GenerationTimeout
}

func (c Controller) completeLawRoute(
	ctx context.Context,
	meta *types.MessageContext,
	messages []cliproxy.Message,
	timeout time.Duration,
) (cliproxy.CompletionResult, time.Duration, bool) {
	startedAt := time.Now()
	routeCtx, cancel := c.Deps.Runtime.WithTimeout(ctx, timeout)

	defer cancel()

	raw, err := c.Deps.Generator.Complete(routeCtx, &cliproxy.CompletionRequest{
		Messages:       messages,
		CacheKey:       c.Deps.Runtime.PromptCacheKey(meta),
		AllowWebSearch: false,
		Model:          c.lawCompletionModel(),
	})
	elapsed := time.Since(startedAt)

	if err == nil {
		return raw, elapsed, true
	}

	if c.Deps.Logger != nil {
		c.Deps.Logger.Warn("law_route_query_failed", slog.Duration("timeout", timeout), slog.Duration("elapsed", elapsed))
	}

	return cliproxy.CompletionResult{}, elapsed, false
}

func validLawRouteOutput(text string, protection generationprotect.GenerationProtection) bool {
	return len(text) <= maxLawRouteOutputBytes &&
		utf8.RuneCountInString(text) <= maxLawRouteOutputRunes &&
		protection.Validate(text) == nil
}

func (c Controller) validateLawFollowUp(route Route, sess session.Session, query string) Route {
	if route.Kind != RouteFollowUp || CanUseLawFollowUp(sess, query) {
		return route
	}

	if c.Deps.Logger != nil {
		c.Deps.Logger.Info("law_followup_rejected", slog.Bool("has_grounded_context", HasGroundedLawTurn(sess)))
	}

	return defaultLawQueryRoute(query)
}

func (c Controller) logLawRouteDecision(route Route, elapsed, timeout time.Duration) {
	if c.Deps.Logger == nil {
		return
	}

	c.Deps.Logger.Info("law_route_decided",
		slog.String("kind", string(route.Plan.Mode)),
		slog.String("mode", string(route.Plan.Mode)),
		slog.Int("primary_length", utf8.RuneCountInString(strings.TrimSpace(route.Plan.Primary))),
		slog.Int("related_count", len(route.Plan.Related)),
		slog.String("case_mode", string(route.Plan.CaseMode)),
		slog.Int("search_length", utf8.RuneCountInString(strings.TrimSpace(route.Plan.Search))),
		slog.Duration("elapsed", elapsed),
		slog.Duration("timeout", timeout))
}
