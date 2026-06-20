package lawbot

import (
	"context"
	"fmt"
	"log/slog"
	"sync"

	"github.com/kapu/chat-bot-go-kakao/internal/beopmang"
)

type materialFetchResults struct {
	primary       []beopmang.Article
	primaryErr    error
	related       [][]beopmang.Article
	relatedErrs   []error
	caseSummaries []beopmang.CaseSearchResult
	caseDetails   []beopmang.CaseDetail
	caseErr       error
}

func (p *Provider) collectMaterials(ctx context.Context, plan *RetrievalPlan, targets resolvedTargets) (collectedMaterials, error) {
	materials := collectedMaterials{
		primary: make([]statuteContext, 0, 1),
		related: make([]statuteContext, 0, len(targets.related)),
	}

	results := p.collectConcurrentMaterials(ctx, plan, targets)

	if targets.primary != nil {
		if results.primaryErr != nil {
			p.logStatuteFetchFailure("law_primary_fetch_failed", targets.primary, results.primaryErr)
		} else if len(results.primary) > 0 {
			materials.primary = append(materials.primary, statuteContext{lawName: targets.primary.LawName, articles: results.primary})
		}
	}

	materials.related = append(materials.related, p.collectRelatedMaterials(targets, results.related, results.relatedErrs)...)
	materials.caseSummaries = results.caseSummaries
	materials.caseDetails = results.caseDetails

	firstFetchErr := firstNonNilError(results.primaryErr, firstNonNilError(results.relatedErrs...), results.caseErr)

	if len(materials.primary) == 0 && len(materials.related) == 0 && len(materials.caseSummaries) == 0 && len(materials.caseDetails) == 0 && firstFetchErr != nil {
		return collectedMaterials{}, fmt.Errorf("no law materials collected: %w", firstFetchErr)
	}

	return materials, nil
}

func (p *Provider) collectConcurrentMaterials(
	ctx context.Context,
	plan *RetrievalPlan,
	targets resolvedTargets,
) materialFetchResults {
	results := materialFetchResults{
		related:     make([][]beopmang.Article, len(targets.related)),
		relatedErrs: make([]error, len(targets.related)),
	}

	if plan == nil || ctx.Err() != nil {
		return results
	}

	var wg sync.WaitGroup

	if targets.primary != nil {
		// crosscutting:allow short-lived fetch joined synchronously by wg.Wait below
		wg.Go(func() {
			results.primary, results.primaryErr = p.fetchPrimaryArticles(ctx, plan, targets.primary)
		})
	}

	for idx := range targets.related {
		// crosscutting:allow short-lived fetch joined synchronously by wg.Wait below
		wg.Go(func() {
			results.related[idx], results.relatedErrs[idx] = p.fetchRelatedArticles(ctx, plan, &targets.related[idx])
		})
	}

	if targets.primary != nil && plan.CaseMode != CaseModeNone {
		// crosscutting:allow short-lived fetch joined synchronously by wg.Wait below
		wg.Go(func() {
			results.caseSummaries, results.caseDetails, results.caseErr = p.fetchCases(ctx, plan, targets.primary)
		})
	}

	wg.Wait()

	return results
}

func (p *Provider) collectRelatedMaterials(
	targets resolvedTargets,
	results [][]beopmang.Article,
	errList []error,
) []statuteContext {
	related := make([]statuteContext, 0, len(targets.related))

	for idx := range targets.related {
		target := &targets.related[idx]
		if errList[idx] != nil {
			p.logStatuteFetchFailure("law_related_fetch_failed", target, errList[idx])

			continue
		}

		if len(results[idx]) == 0 {
			continue
		}

		related = append(related, statuteContext{lawName: target.LawName, articles: results[idx]})
	}

	return related
}

func (p *Provider) fetchPrimaryArticles(
	ctx context.Context,
	plan *RetrievalPlan,
	target *beopmang.SearchResult,
) ([]beopmang.Article, error) {
	switch plan.Mode {
	case RetrievalModeArticle:
		articleNumber := p.extractArticleNumber(plan.Search)
		if articleNumber == "" {
			articleNumber = p.extractArticleNumber(plan.OriginalQuery)
		}

		if articleNumber == "" {
			articles, err := p.fetchGrepArticles(ctx, plan.Search, target)
			if err != nil {
				return nil, fmt.Errorf("fetch grep articles: %w", err)
			}

			return articles, nil
		}

		articles, err := p.fetchArticleByNumber(ctx, target, articleNumber)
		if err != nil {
			return nil, fmt.Errorf("fetch article by number: %w", err)
		}

		return articles, nil
	case RetrievalModeLawOverview:
		articles, err := p.fetchOverviewArticles(ctx, plan.Search, target)
		if err != nil {
			return nil, fmt.Errorf("fetch overview articles: %w", err)
		}

		return articles, nil
	default:
		articles, err := p.fetchGrepArticles(ctx, plan.Search, target)
		if err != nil {
			return nil, fmt.Errorf("fetch grep articles: %w", err)
		}

		return articles, nil
	}
}

func (p *Provider) fetchRelatedArticles(
	ctx context.Context,
	plan *RetrievalPlan,
	target *beopmang.SearchResult,
) ([]beopmang.Article, error) {
	if plan.Mode == RetrievalModeLawOverview {
		articles, err := p.fetchOverviewArticles(ctx, plan.Search, target)
		if err != nil {
			return nil, fmt.Errorf("fetch overview articles: %w", err)
		}

		return articles, nil
	}

	articles, err := p.fetchGrepArticles(ctx, plan.Search, target)
	if err != nil {
		return nil, fmt.Errorf("fetch grep articles: %w", err)
	}

	return articles, nil
}

func appendRemainingGrepArticles(ctx context.Context, resolved *[]beopmang.Article, remaining []beopmang.Article) bool {
	if ctx.Err() == nil {
		return false
	}

	*resolved = append(*resolved, remaining...)

	return true
}

func (p *Provider) resolveSingleGrepArticle(
	ctx context.Context,
	target *beopmang.SearchResult,
	grepResult *beopmang.Article,
	seen map[string]struct{},
) (beopmang.Article, bool) {
	articleNumber := p.extractArticleNumber(grepResult.Label)
	if articleNumber == "" {
		return *grepResult, true
	}

	if _, exists := seen[articleNumber]; exists {
		return beopmang.Article{}, false
	}

	seen[articleNumber] = struct{}{}

	fullArticles, err := p.fetchArticleByNumber(ctx, target, articleNumber)
	if err != nil {
		if p.logger != nil {
			p.logger.Warn("law_article_resolve_failed",
				slog.String("law_id", target.LawID),
				slog.String("law_name", target.LawName),
				slog.String("label", grepResult.Label),
				slog.Any("error", err))
		}

		return *grepResult, true
	}

	if len(fullArticles) == 0 {
		return *grepResult, true
	}

	return fullArticles[0], true
}

func (p *Provider) selectOverviewArticle(
	ctx context.Context,
	target *beopmang.SearchResult,
	overview *beopmang.OverviewResult,
	topArticle beopmang.OverviewArticle,
) beopmang.Article {
	fallback := beopmang.Article{
		LawID:    overview.LawID,
		LawName:  overview.LawName,
		Label:    topArticle.Label,
		FullText: topArticle.Snippet,
	}

	articleNumber := extractArticleNumberFromText(topArticle.Label)
	if articleNumber == "" {
		return fallback
	}

	selected, err := p.fetchArticleByNumber(ctx, target, articleNumber)
	if err != nil {
		if p.logger != nil {
			p.logger.Warn("law_overview_selective_get_failed",
				slog.String("law_id", target.LawID),
				slog.String("article", articleNumber),
				slog.Any("error", err))
		}

		return fallback
	}

	if len(selected) == 0 {
		return fallback
	}

	return selected[0]
}
