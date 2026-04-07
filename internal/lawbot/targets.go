package lawbot

import (
	"context"
	"errors"
	"fmt"
	"strings"

	"github.com/kapu/chat-bot-go-kakao/internal/beopmang"
)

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
