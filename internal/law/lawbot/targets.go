package lawbot

import (
	"context"
	"errors"
	"fmt"
	"log/slog"
	"strings"

	"github.com/kapu/chat-bot-go-kakao/internal/integrations/beopmang"
)

type resolvedTargets struct {
	primary *beopmang.SearchResult
	related []beopmang.SearchResult
}

type targetCollector struct {
	targets      resolvedTargets
	seenLawIDs   map[string]struct{}
	seenFamilies map[string]struct{}
}

func (p *Provider) resolveTargets(ctx context.Context, plan *RetrievalPlan) (resolvedTargets, error) {
	collector := newTargetCollector()
	firstErr := p.collectNamedTargets(ctx, plan, &collector)

	if shouldSupplementTargets(ctx, plan, &collector) {
		firstErr = firstNonNilError(firstErr, p.collectSearchTargets(ctx, plan.Search, &collector))
	}

	if collector.targets.primary == nil {
		if firstErr != nil {
			return resolvedTargets{}, fmt.Errorf("resolve named targets: %w", firstErr)
		}

		return resolvedTargets{}, errNoLawResults
	}

	return collector.targets, nil
}

func (p *Provider) searchNamedLaw(ctx context.Context, lawName string) (beopmang.SearchResult, bool, error) {
	matches, err := p.law.Search(ctx, lawName)
	if err != nil {
		return beopmang.SearchResult{}, false, fmt.Errorf("search law %q: %w", lawName, err)
	}

	matches = deduplicateByLawFamily(matches)

	filtered := p.filterAndCap(matches)
	if len(filtered) == 0 {
		return beopmang.SearchResult{}, false, nil
	}

	for _, result := range filtered {
		if strings.EqualFold(strings.TrimSpace(result.LawName), strings.TrimSpace(lawName)) {
			return result, true, nil
		}
	}

	return filtered[0], true, nil
}

func (p *Provider) searchTopLaws(ctx context.Context, query string) ([]beopmang.SearchResult, error) {
	results, err := p.law.Search(ctx, query)
	if err != nil {
		return nil, fmt.Errorf("search law: %w", err)
	}

	resolverResults := p.resolveByName(ctx, query)

	results = append(results, resolverResults...)

	if p.logger != nil {
		p.logger.Info("law_search_phase1_done",
			slog.Int("raw_results", len(results)-len(resolverResults)),
			slog.Int("resolver_results", len(resolverResults)))
	}

	results = deduplicateByLawFamily(results)

	filtered := p.filterAndCap(results)
	if len(filtered) == 0 {
		return nil, errNoLawResults
	}

	if p.logger != nil {
		names := make([]string, len(filtered))
		for i, result := range filtered {
			names[i] = result.LawName
		}

		p.logger.Info("law_search_completed", slog.Any("laws", names))
	}

	return filtered, nil
}

func (p *Provider) resolveByName(ctx context.Context, query string) []beopmang.SearchResult {
	if p.resolver == nil {
		return nil
	}

	resolvedNames := p.resolver.Resolve(query)

	if p.logger != nil && len(resolvedNames) > 0 {
		p.logger.Info("law_resolver_matched", slog.Any("names", resolvedNames))
	}

	var results []beopmang.SearchResult

	for _, lawName := range resolvedNames {
		if ctx.Err() != nil {
			break
		}

		matches, err := p.law.Search(ctx, lawName)
		if err != nil {
			if p.logger != nil {
				p.logger.Warn("law_resolver_search_failed",
					slog.String("law_name", lawName),
					slog.Any("error", err))
			}

			continue
		}

		results = append(results, matches...)
	}

	return results
}

func newTargetCollector() targetCollector {
	return targetCollector{
		targets: resolvedTargets{
			related: make([]beopmang.SearchResult, 0, maxRelatedLaws),
		},
		seenLawIDs:   make(map[string]struct{}, maxContextLaws),
		seenFamilies: make(map[string]struct{}, maxContextLaws),
	}
}

func (c *targetCollector) add(result *beopmang.SearchResult) bool {
	if strings.TrimSpace(result.LawID) == "" {
		return false
	}

	familyKey := lawFamilyKey(result.LawName)
	if _, exists := c.seenLawIDs[result.LawID]; exists {
		return false
	}

	if _, exists := c.seenFamilies[familyKey]; exists {
		return false
	}

	c.seenLawIDs[result.LawID] = struct{}{}
	c.seenFamilies[familyKey] = struct{}{}

	if c.targets.primary == nil {
		copied := *result

		c.targets.primary = &copied

		return true
	}

	if len(c.targets.related) < maxRelatedLaws {
		c.targets.related = append(c.targets.related, *result)

		return true
	}

	return false
}

func (c *targetCollector) full() bool {
	return c.targets.primary != nil && len(c.targets.related) == maxRelatedLaws
}

func (c *targetCollector) needsSupplement(plan *RetrievalPlan) bool {
	if plan == nil {
		return false
	}

	if c.targets.primary == nil || strings.TrimSpace(plan.Primary) == "" {
		return true
	}

	if len(plan.Related) == 0 {
		return false
	}

	return len(c.targets.related) < min(len(plan.Related), maxRelatedLaws)
}

func shouldSupplementTargets(ctx context.Context, plan *RetrievalPlan, collector *targetCollector) bool {
	if ctx.Err() != nil || plan == nil || strings.TrimSpace(plan.Search) == "" {
		return false
	}

	return collector.needsSupplement(plan)
}

func collectPlanTargetNames(plan *RetrievalPlan) []string {
	if plan == nil {
		return nil
	}

	names := make([]string, 0, 1+len(plan.Related))

	names = append(names, plan.Primary)
	names = append(names, plan.Related...)

	return names
}

func (p *Provider) collectNamedTargets(ctx context.Context, plan *RetrievalPlan, collector *targetCollector) error {
	var firstErr error

	for _, name := range collectPlanTargetNames(plan) {
		if ctx.Err() != nil || collector.full() {
			break
		}

		trimmed := strings.TrimSpace(name)
		if trimmed == "" {
			continue
		}

		result, ok, err := p.searchNamedLaw(ctx, trimmed)
		if err != nil {
			if firstErr == nil {
				firstErr = err
			}

			continue
		}

		if !ok {
			continue
		}

		collector.add(&result)
	}

	return firstErr
}

func (p *Provider) collectSearchTargets(ctx context.Context, search string, collector *targetCollector) error {
	results, err := p.searchTopLaws(ctx, search)
	if err != nil {
		if errors.Is(err, errNoLawResults) {
			return nil
		}

		return fmt.Errorf("search top laws: %w", err)
	}

	for _, result := range results {
		if collector.add(&result) && collector.full() {
			break
		}
	}

	return nil
}
