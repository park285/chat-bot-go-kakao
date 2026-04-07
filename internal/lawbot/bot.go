package lawbot

import (
	"context"
	"errors"
	"fmt"
	"log/slog"
	"regexp"
	"sort"
	"strings"
	"sync"

	"github.com/kapu/chat-bot-go-kakao/internal/beopmang"
)

const (
	commandPrefix                = "!법령 "
	maxContextLaws               = 3
	maxRelatedLaws               = 2
	maxSelectiveOverviewArticles = 3
	maxCaseDetailResults         = 1
)

var articleNumberPattern = regexp.MustCompile(`제(\d+)조`)

var caseDetailIntentPattern = regexp.MustCompile(`해석|판단|책임|예외|위법|적법|과실|배상|성립|효력`)

var errNoLawResults = errors.New("no law search results")

type RetrievalMode string

const (
	RetrievalModeFollowUp    RetrievalMode = "FOLLOWUP"
	RetrievalModeArticle     RetrievalMode = "ARTICLE"
	RetrievalModeLawGrep     RetrievalMode = "LAW_GREP"
	RetrievalModeLawOverview RetrievalMode = "LAW_OVERVIEW"
)

type CaseMode string

const (
	CaseModeNone    CaseMode = "NONE"
	CaseModeSummary CaseMode = "SUMMARY"
	CaseModeDetail  CaseMode = "DETAIL"
)

type RetrievalPlan struct {
	Mode          RetrievalMode
	Primary       string
	Related       []string
	Search        string
	CaseMode      CaseMode
	OriginalQuery string
}

type lawSearchClient interface {
	Search(ctx context.Context, query string) ([]beopmang.SearchResult, error)
	GetLaw(ctx context.Context, opts beopmang.GetLawOptions) ([]beopmang.Article, error)
	SearchCases(ctx context.Context, opts beopmang.SearchCasesOptions) ([]beopmang.CaseSearchResult, error)
	GetCase(ctx context.Context, caseID string) (*beopmang.CaseDetail, error)
	Overview(ctx context.Context, opts beopmang.OverviewOptions) (*beopmang.OverviewResult, error)
}

type LawNameResolver interface {
	Resolve(query string) []string
}

type Provider struct {
	law         lawSearchClient
	resolver    LawNameResolver
	maxArticles int
	maxCases    int
	logger      *slog.Logger
}

type resolvedTargets struct {
	primary *beopmang.SearchResult
	related []beopmang.SearchResult
}

type targetCollector struct {
	targets      resolvedTargets
	seenLawIDs   map[string]struct{}
	seenFamilies map[string]struct{}
}

type collectedMaterials struct {
	primary       []statuteContext
	related       []statuteContext
	caseSummaries []beopmang.CaseSearchResult
	caseDetails   []beopmang.CaseDetail
}

func NewProvider(law lawSearchClient, maxArticles, maxCases int, logger *slog.Logger) *Provider {
	if maxArticles <= 0 {
		maxArticles = 30
	}

	if maxCases <= 0 {
		maxCases = 3
	}

	return &Provider{
		law:         law,
		maxArticles: maxArticles,
		maxCases:    maxCases,
		logger:      logger,
	}
}

func (p *Provider) SetResolver(resolver LawNameResolver) {
	if p == nil {
		return
	}

	p.resolver = resolver
}

func ParseCommand(raw string) (string, bool) {
	if !strings.HasPrefix(raw, commandPrefix) {
		return "", false
	}

	query := strings.TrimSpace(strings.TrimPrefix(raw, commandPrefix))
	if query == "" {
		return "", false
	}

	return query, true
}

func ParseRetrievalMode(raw string) RetrievalMode {
	switch strings.ToUpper(strings.TrimSpace(raw)) {
	case string(RetrievalModeFollowUp):
		return RetrievalModeFollowUp
	case string(RetrievalModeArticle):
		return RetrievalModeArticle
	case string(RetrievalModeLawOverview):
		return RetrievalModeLawOverview
	case string(RetrievalModeLawGrep):
		return RetrievalModeLawGrep
	default:
		return ""
	}
}

func ParseCaseMode(raw string) CaseMode {
	switch strings.ToUpper(strings.TrimSpace(raw)) {
	case string(CaseModeNone):
		return CaseModeNone
	case string(CaseModeDetail):
		return CaseModeDetail
	case string(CaseModeSummary):
		return CaseModeSummary
	default:
		return ""
	}
}

func InferCaseMode(query string) CaseMode {
	if caseDetailIntentPattern.MatchString(strings.TrimSpace(query)) {
		return CaseModeDetail
	}

	return CaseModeSummary
}

func DefaultRetrievalPlan(query string) RetrievalPlan {
	plan := RetrievalPlan{Search: query, OriginalQuery: query}

	return NormalizeRetrievalPlan(&plan)
}

func NormalizeRetrievalPlan(plan *RetrievalPlan) RetrievalPlan {
	trimRetrievalPlan(plan)
	fillRetrievalPlanQueries(plan)
	fillRetrievalPlanMode(plan)

	if plan.Mode == RetrievalModeFollowUp {
		return newFollowUpRetrievalPlan(plan)
	}

	plan.Related = normalizeRelatedLawNames(plan.Primary, plan.Related)
	fillRetrievalPlanCaseMode(plan)

	return *plan
}

func (p *Provider) BuildContext(ctx context.Context, plan *RetrievalPlan) (string, error) {
	normalizedPlan := NormalizeRetrievalPlan(plan)
	if normalizedPlan.Mode == RetrievalModeFollowUp {
		return "", nil
	}

	targets, err := p.resolveTargets(ctx, &normalizedPlan)
	if err != nil {
		if errors.Is(err, errNoLawResults) {
			return "", nil
		}

		return "", fmt.Errorf("resolve law targets: %w", err)
	}

	materials, err := p.collectMaterials(ctx, &normalizedPlan, targets)
	if err != nil {
		return "", fmt.Errorf("collect law context: %w", err)
	}

	if len(materials.primary) == 0 && len(materials.related) == 0 && len(materials.caseSummaries) == 0 && len(materials.caseDetails) == 0 {
		return "", nil
	}

	return BuildLegalContexts(materials.primary, materials.related, materials.caseSummaries, materials.caseDetails), nil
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
		wg.Go(func() {
			results.primary, results.primaryErr = p.fetchPrimaryArticles(ctx, plan, targets.primary)
		})
	}

	for idx := range targets.related {
		wg.Go(func() {
			results.related[idx], results.relatedErrs[idx] = p.fetchRelatedArticles(ctx, plan, &targets.related[idx])
		})
	}

	if targets.primary != nil && plan.CaseMode != CaseModeNone {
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

func (p *Provider) fetchArticleByNumber(
	ctx context.Context,
	target *beopmang.SearchResult,
	articleNumber string,
) ([]beopmang.Article, error) {
	articles, err := p.law.GetLaw(ctx, beopmang.GetLawOptions{
		LawID:   target.LawID,
		Name:    target.LawName,
		Article: articleNumber,
		Depth:   0,
	})
	if err != nil {
		return nil, fmt.Errorf("get law articles: %w", err)
	}

	if len(articles) > p.maxArticles {
		articles = articles[:p.maxArticles]
	}

	return articles, nil
}

func (p *Provider) fetchGrepArticles(
	ctx context.Context,
	searchQuery string,
	target *beopmang.SearchResult,
) ([]beopmang.Article, error) {
	grep := strings.TrimSpace(p.extractKeywords(searchQuery, target.LawName))
	if grep == "" {
		grep = strings.TrimSpace(searchQuery)
	}

	articles, err := p.fetchArticlesByGrepPhrase(ctx, target, grep)
	if err != nil {
		return nil, fmt.Errorf("fetch grep articles: %w", err)
	}

	if len(articles) == 0 {
		articles, err = p.retryGrepArticlesByWord(ctx, target, grep)
		if err != nil {
			return nil, fmt.Errorf("retry grep articles by word: %w", err)
		}
	}

	if len(articles) > p.maxArticles {
		articles = articles[:p.maxArticles]
	}

	return articles, nil
}

func (p *Provider) fetchArticlesByGrepPhrase(
	ctx context.Context,
	target *beopmang.SearchResult,
	grep string,
) ([]beopmang.Article, error) {
	articles, err := p.law.GetLaw(ctx, beopmang.GetLawOptions{
		LawID: target.LawID,
		Name:  target.LawName,
		Grep:  grep,
		Depth: 1,
	})
	if err != nil {
		return nil, fmt.Errorf("get law articles: %w", err)
	}

	if len(articles) == 0 {
		return nil, nil
	}

	return p.resolveGrepArticles(ctx, target, articles), nil
}

func (p *Provider) resolveGrepArticles(
	ctx context.Context,
	target *beopmang.SearchResult,
	grepResults []beopmang.Article,
) []beopmang.Article {
	resolved := make([]beopmang.Article, 0, min(len(grepResults), p.maxArticles))
	seen := make(map[string]struct{}, len(grepResults))

	for idx := range grepResults {
		if len(resolved) >= p.maxArticles {
			break
		}

		if appendRemainingGrepArticles(ctx, &resolved, grepResults[idx:]) {
			break
		}

		resolvedArticle, ok := p.resolveSingleGrepArticle(ctx, target, &grepResults[idx], seen)
		if !ok {
			continue
		}

		resolved = append(resolved, resolvedArticle)
	}

	return resolved
}

func (p *Provider) retryGrepArticlesByWord(
	ctx context.Context,
	target *beopmang.SearchResult,
	grepPhrase string,
) ([]beopmang.Article, error) {
	words := strings.Fields(grepPhrase)
	if len(words) <= 1 {
		return nil, nil
	}

	for _, word := range words {
		if ctx.Err() != nil {
			return nil, fmt.Errorf("grep retry canceled: %w", ctx.Err())
		}

		articles, err := p.fetchArticlesByGrepPhrase(ctx, target, word)
		if err != nil {
			if isContextError(err) {
				return nil, fmt.Errorf("fetch grep articles by word %q: %w", word, err)
			}

			if p.logger != nil {
				p.logger.Warn("law_grep_retry_failed",
					slog.String("law_id", target.LawID),
					slog.String("law_name", target.LawName),
					slog.String("word", word),
					slog.Any("error", err))
			}

			continue
		}

		if len(articles) > 0 {
			return articles, nil
		}
	}

	return nil, nil
}

func (p *Provider) fetchOverviewArticles(
	ctx context.Context,
	searchQuery string,
	target *beopmang.SearchResult,
) ([]beopmang.Article, error) {
	overview, overviewErr := p.law.Overview(ctx, beopmang.OverviewOptions{
		LawID: target.LawID,
		Name:  target.LawName,
		Query: searchQuery,
	})
	if overviewErr != nil {
		return nil, fmt.Errorf("overview law: %w", overviewErr)
	}

	if overview == nil || len(overview.TopArticles) == 0 {
		return nil, nil
	}

	limit := min(len(overview.TopArticles), min(maxSelectiveOverviewArticles, p.maxArticles))
	articles := make([]beopmang.Article, 0, limit)

	for idx := range limit {
		if ctx.Err() != nil {
			break
		}

		articles = append(articles, p.selectOverviewArticle(ctx, target, overview, overview.TopArticles[idx]))
	}

	if ctxErr := ctx.Err(); ctxErr != nil && len(articles) == 0 {
		return nil, fmt.Errorf("overview selection canceled: %w", ctxErr)
	}

	return articles, nil
}

func (p *Provider) fetchCases(
	ctx context.Context,
	plan *RetrievalPlan,
	primary *beopmang.SearchResult,
) ([]beopmang.CaseSearchResult, []beopmang.CaseDetail, error) {
	articleNumber := p.extractArticleNumber(plan.Search)
	if articleNumber == "" {
		articleNumber = p.extractArticleNumber(plan.OriginalQuery)
	}

	caseResults, err := p.law.SearchCases(ctx, beopmang.SearchCasesOptions{
		Query:   firstNonEmpty(plan.Search, plan.OriginalQuery),
		LawID:   primary.LawID,
		Article: articleNumber,
		Mode:    "semantic",
	})
	if err != nil {
		if p.logger != nil {
			p.logger.Warn("law_case_search_failed", slog.Any("error", err))
		}

		return nil, nil, fmt.Errorf("search cases: %w", err)
	}

	if len(caseResults) > p.maxCases {
		caseResults = caseResults[:p.maxCases]
	}

	if plan.CaseMode != CaseModeDetail || len(caseResults) == 0 {
		return caseResults, nil, nil
	}

	details, detailErr := p.fetchCaseDetails(ctx, caseResults)
	if detailErr != nil {
		return caseResults, details, fmt.Errorf("fetch case details: %w", detailErr)
	}

	return caseResults, details, nil
}

func (p *Provider) fetchCaseDetails(ctx context.Context, caseResults []beopmang.CaseSearchResult) ([]beopmang.CaseDetail, error) {
	details := make([]beopmang.CaseDetail, 0, maxCaseDetailResults)

	var firstErr error

	for idx := range caseResults[:min(len(caseResults), maxCaseDetailResults)] {
		if ctx.Err() != nil {
			break
		}

		detail, getErr := p.law.GetCase(ctx, caseResults[idx].PrecID)
		if getErr != nil {
			if firstErr == nil {
				firstErr = fmt.Errorf("get case %q: %w", caseResults[idx].PrecID, getErr)
			}

			if p.logger != nil {
				p.logger.Warn("law_case_detail_failed", slog.String("case_id", caseResults[idx].PrecID), slog.Any("error", getErr))
			}

			continue
		}

		if detail == nil {
			continue
		}

		details = append(details, *detail)
	}

	return details, firstErr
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

func (p *Provider) filterAndCap(results []beopmang.SearchResult) []beopmang.SearchResult {
	filtered := make([]beopmang.SearchResult, 0, min(len(results), maxContextLaws))
	seen := make(map[string]struct{}, len(results))

	for _, result := range results {
		if strings.TrimSpace(result.LawID) == "" {
			continue
		}

		if _, exists := seen[result.LawID]; exists {
			continue
		}

		seen[result.LawID] = struct{}{}
		filtered = append(filtered, result)

		if len(filtered) == maxContextLaws {
			break
		}
	}

	return filtered
}

func lawFamilyKey(name string) string {
	for _, suffix := range []string{" 시행규칙", " 시행령"} {
		if base, ok := strings.CutSuffix(name, suffix); ok {
			return base
		}
	}

	return name
}

func lawTypePriority(t string) int {
	switch t {
	case "법률":
		return 0
	case "":
		return 1
	case "대통령령":
		return 2
	default:
		return 3
	}
}

func deduplicateByLawFamily(results []beopmang.SearchResult) []beopmang.SearchResult {
	type entry struct {
		idx    int
		result beopmang.SearchResult
	}

	best := make(map[string]entry, len(results))

	for i, result := range results {
		key := lawFamilyKey(result.LawName)
		existing, ok := best[key]

		if !ok {
			best[key] = entry{idx: i, result: result}

			continue
		}

		if lawTypePriority(result.LawType) < lawTypePriority(existing.result.LawType) {
			best[key] = entry{idx: existing.idx, result: result}
		}
	}

	sorted := make([]entry, 0, len(best))
	for _, entryValue := range best {
		sorted = append(sorted, entryValue)
	}

	sort.Slice(sorted, func(i, j int) bool {
		return sorted[i].idx < sorted[j].idx
	})

	deduped := make([]beopmang.SearchResult, 0, len(sorted))
	for _, entryValue := range sorted {
		deduped = append(deduped, entryValue.result)
	}

	return deduped
}

func (p *Provider) extractArticleNumber(query string) string {
	return extractArticleNumberFromText(query)
}

func (p *Provider) extractKeywords(query, lawName string) string {
	keyWords := strings.TrimSpace(strings.ReplaceAll(query, lawName, ""))
	if keyWords == "" {
		return query
	}

	return keyWords
}

func (p *Provider) logStatuteFetchFailure(msg string, target *beopmang.SearchResult, err error) {
	if p.logger == nil {
		return
	}

	p.logger.Warn(msg,
		slog.String("law_id", target.LawID),
		slog.String("law_name", target.LawName),
		slog.Any("error", err))
}

func extractArticleNumberFromText(text string) string {
	matches := articleNumberPattern.FindStringSubmatch(text)
	if len(matches) < 2 {
		return ""
	}

	return matches[1]
}

func firstNonEmpty(values ...string) string {
	for _, value := range values {
		if strings.TrimSpace(value) != "" {
			return value
		}
	}

	return ""
}

func firstNonNilError(errs ...error) error {
	for _, err := range errs {
		if err != nil {
			return err
		}
	}

	return nil
}

func isContextError(err error) bool {
	return errors.Is(err, context.Canceled) || errors.Is(err, context.DeadlineExceeded)
}
