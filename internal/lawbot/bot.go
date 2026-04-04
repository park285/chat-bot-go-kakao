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

// articleNumberPattern은 "제750조" 같은 조문 번호 패턴을 매칭한다.
var articleNumberPattern = regexp.MustCompile(`제(\d+)조`)

var caseDetailIntentPattern = regexp.MustCompile(`해석|판단|책임|예외|위법|적법|과실|배상|성립|효력`)

// errNoLawResults는 법령 검색 결과가 없음을 나타내는 내부 신호이다.
var errNoLawResults = errors.New("no law search results")

// RetrievalMode는 법령 자료 수집 경로를 나타낸다.
type RetrievalMode string

const (
	RetrievalModeFollowUp    RetrievalMode = "FOLLOWUP"
	RetrievalModeArticle     RetrievalMode = "ARTICLE"
	RetrievalModeLawGrep     RetrievalMode = "LAW_GREP"
	RetrievalModeLawOverview RetrievalMode = "LAW_OVERVIEW"
)

// CaseMode는 판례 수집 강도를 나타낸다.
type CaseMode string

const (
	CaseModeNone    CaseMode = "NONE"
	CaseModeSummary CaseMode = "SUMMARY"
	CaseModeDetail  CaseMode = "DETAIL"
)

// RetrievalPlan은 법령 라우팅 결과를 lawbot 수집 단계로 전달하는 계획이다.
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

// LawNameResolver는 질의를 관련 법령명 후보 목록으로 확장한다.
type LawNameResolver interface {
	Resolve(query string) []string
}

// Provider는 법망 API를 통해 법령 컨텍스트를 조회하고 조립한다.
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

type collectedMaterials struct {
	primary       []statuteContext
	related       []statuteContext
	caseSummaries []beopmang.CaseSearchResult
	caseDetails   []beopmang.CaseDetail
}

// NewProvider는 법령 컨텍스트 프로바이더를 생성한다.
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

// SetResolver는 질의 확장에 사용할 법령명 resolver를 설정한다.
func (p *Provider) SetResolver(resolver LawNameResolver) {
	if p == nil {
		return
	}

	p.resolver = resolver
}

// ParseCommand는 법령 명령 접두사를 검사해 질의를 추출한다.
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

// ParseRetrievalMode는 라우팅 문자열을 내부 모드로 변환한다.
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

// ParseCaseMode는 라우팅 문자열을 내부 판례 모드로 변환한다.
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

// InferCaseMode는 질의 의도에 따라 판례 요약/상세 모드를 추론한다.
func InferCaseMode(query string) CaseMode {
	if caseDetailIntentPattern.MatchString(strings.TrimSpace(query)) {
		return CaseModeDetail
	}

	return CaseModeSummary
}

// DefaultRetrievalPlan은 파싱 실패 시 사용할 보수적 기본 계획을 만든다.
func DefaultRetrievalPlan(query string) RetrievalPlan {
	return NormalizeRetrievalPlan(RetrievalPlan{Search: query, OriginalQuery: query})
}

// NormalizeRetrievalPlan은 누락된 필드를 채우고 상한을 적용한다.
//
//nolint:gocognit,gocritic,wsl_v5 // 계획 정규화 로직을 한곳에 모은다.
func NormalizeRetrievalPlan(plan RetrievalPlan) RetrievalPlan {
	plan.OriginalQuery = strings.TrimSpace(plan.OriginalQuery)
	plan.Primary = strings.TrimSpace(plan.Primary)
	plan.Search = strings.TrimSpace(plan.Search)

	if plan.OriginalQuery == "" {
		plan.OriginalQuery = plan.Search
	}

	if plan.Search == "" {
		plan.Search = plan.OriginalQuery
	}

	if plan.Mode == "" {
		if articleNumber := extractArticleNumberFromText(plan.Search); articleNumber != "" {
			plan.Mode = RetrievalModeArticle
		} else {
			plan.Mode = RetrievalModeLawGrep
		}
	}

	if plan.Mode == RetrievalModeFollowUp {
		plan.Related = nil
		plan.Primary = ""
		plan.Search = ""
		plan.CaseMode = CaseModeNone

		return plan
	}

	related := make([]string, 0, min(len(plan.Related), maxRelatedLaws))
	seen := make(map[string]struct{}, len(plan.Related)+1)
	if plan.Primary != "" {
		seen[plan.Primary] = struct{}{}
	}

	for _, relatedName := range plan.Related {
		trimmed := strings.TrimSpace(relatedName)
		if trimmed == "" {
			continue
		}

		if _, exists := seen[trimmed]; exists {
			continue
		}

		seen[trimmed] = struct{}{}
		related = append(related, trimmed)

		if len(related) == maxRelatedLaws {
			break
		}
	}

	plan.Related = related

	if plan.CaseMode == "" {
		plan.CaseMode = InferCaseMode(plan.OriginalQuery)
	}

	return plan
}

// BuildContext는 계획에 해당하는 법령 조문과 판례를 조회하여 XML 컨텍스트를 반환한다.
// 검색 결과가 없으면 빈 문자열과 nil을 반환한다.
//
//nolint:gocritic // 계획 객체를 값으로 넘겨 호출부를 단순하게 유지한다.
func (p *Provider) BuildContext(ctx context.Context, plan RetrievalPlan) (string, error) {
	plan = NormalizeRetrievalPlan(plan)
	if plan.Mode == RetrievalModeFollowUp {
		return "", nil
	}

	targets, err := p.resolveTargets(ctx, plan)
	if err != nil {
		if errors.Is(err, errNoLawResults) {
			return "", nil
		}

		return "", fmt.Errorf("resolve law targets: %w", err)
	}

	materials, err := p.collectMaterials(ctx, &plan, targets)
	if err != nil {
		return "", fmt.Errorf("collect law context: %w", err)
	}

	if len(materials.primary) == 0 && len(materials.related) == 0 && len(materials.caseSummaries) == 0 && len(materials.caseDetails) == 0 {
		return "", nil
	}

	return BuildLegalContexts(materials.primary, materials.related, materials.caseSummaries, materials.caseDetails), nil
}

//nolint:funlen,gocognit,gocritic,gocyclo,maintidx,nestif,wsl_v5 // PRIMARY/RELATED 보강 규칙을 한 흐름으로 유지한다.
func (p *Provider) resolveTargets(ctx context.Context, plan RetrievalPlan) (resolvedTargets, error) {
	targets := resolvedTargets{related: make([]beopmang.SearchResult, 0, maxRelatedLaws)}
	seenLawIDs := make(map[string]struct{}, maxContextLaws)
	seenFamilies := make(map[string]struct{}, maxContextLaws)

	var firstErr error

	add := func(result beopmang.SearchResult) bool {
		if strings.TrimSpace(result.LawID) == "" {
			return false
		}

		familyKey := lawFamilyKey(result.LawName)
		if _, exists := seenLawIDs[result.LawID]; exists {
			return false
		}

		if _, exists := seenFamilies[familyKey]; exists {
			return false
		}

		seenLawIDs[result.LawID] = struct{}{}
		seenFamilies[familyKey] = struct{}{}

		if targets.primary == nil {
			copied := result
			targets.primary = &copied

			return true
		}

		if len(targets.related) < maxRelatedLaws {
			targets.related = append(targets.related, result)

			return true
		}

		return false
	}

	for _, name := range append([]string{plan.Primary}, plan.Related...) {
		if ctx.Err() != nil {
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

		if add(result) && len(targets.related) == maxRelatedLaws {
			break
		}
	}

	needsSupplement := targets.primary == nil || plan.Primary == ""
	if !needsSupplement && len(plan.Related) > 0 {
		needsSupplement = len(targets.related) < min(len(plan.Related), maxRelatedLaws)
	}

	if needsSupplement && strings.TrimSpace(plan.Search) != "" && ctx.Err() == nil {
		results, err := p.searchTopLaws(ctx, plan.Search)
		if err != nil && !errors.Is(err, errNoLawResults) {
			if firstErr == nil {
				firstErr = err
			}
		} else {
			for _, result := range results {
				if !add(result) {
					continue
				}

				if targets.primary != nil && len(targets.related) == maxRelatedLaws {
					break
				}
			}
		}
	}

	if targets.primary == nil {
		if firstErr != nil {
			return resolvedTargets{}, firstErr
		}

		return resolvedTargets{}, errNoLawResults
	}

	return targets, nil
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
			p.logStatuteFetchFailure("law_primary_fetch_failed", *targets.primary, results.primaryErr)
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
	// 각 goroutine은 materialFetchResults의 별개 필드만 쓴다.
	// primary → primary/primaryErr, case → caseSummaries/caseDetails/caseErr,
	// related[i] → related[i]/relatedErrs[i]. wg.Wait() 이후에만 읽는다.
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
			results.primary, results.primaryErr = p.fetchPrimaryArticles(ctx, *plan, targets.primary)
		})
	}

	for idx := range targets.related {
		wg.Go(func() {
			results.related[idx], results.relatedErrs[idx] = p.fetchRelatedArticles(ctx, *plan, &targets.related[idx])
		})
	}

	if targets.primary != nil && plan.CaseMode != CaseModeNone {
		wg.Go(func() {
			results.caseSummaries, results.caseDetails, results.caseErr = p.fetchCases(ctx, *plan, targets.primary)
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
			p.logStatuteFetchFailure("law_related_fetch_failed", *target, errList[idx])

			continue
		}

		if len(results[idx]) == 0 {
			continue
		}

		related = append(related, statuteContext{lawName: target.LawName, articles: results[idx]})
	}

	return related
}

//nolint:gocritic,wrapcheck // 하위 수집기에서 이미 오류 의미를 정리한다.
func (p *Provider) fetchPrimaryArticles(
	ctx context.Context,
	plan RetrievalPlan,
	target *beopmang.SearchResult,
) ([]beopmang.Article, error) {
	switch plan.Mode {
	case RetrievalModeArticle:
		articleNumber := p.extractArticleNumber(plan.Search)
		if articleNumber == "" {
			articleNumber = p.extractArticleNumber(plan.OriginalQuery)
		}

		if articleNumber == "" {
			return p.fetchGrepArticles(ctx, plan.Search, target)
		}

		return p.fetchArticleByNumber(ctx, target, articleNumber)
	case RetrievalModeLawOverview:
		return p.fetchOverviewArticles(ctx, plan.Search, target)
	default:
		return p.fetchGrepArticles(ctx, plan.Search, target)
	}
}

//nolint:gocritic,wrapcheck // 하위 수집기에서 이미 오류 의미를 정리한다.
func (p *Provider) fetchRelatedArticles(
	ctx context.Context,
	plan RetrievalPlan,
	target *beopmang.SearchResult,
) ([]beopmang.Article, error) {
	if plan.Mode == RetrievalModeLawOverview {
		return p.fetchOverviewArticles(ctx, plan.Search, target)
	}

	return p.fetchGrepArticles(ctx, plan.Search, target)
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

//nolint:gocognit // grep 결과 재조회와 폴백 정책을 한곳에 유지한다.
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

		if ctx.Err() != nil {
			resolved = append(resolved, grepResults[idx:]...)

			break
		}

		grepResult := grepResults[idx]

		articleNumber := p.extractArticleNumber(grepResult.Label)
		if articleNumber == "" {
			resolved = append(resolved, grepResult)

			continue
		}

		if _, exists := seen[articleNumber]; exists {
			continue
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

			resolved = append(resolved, grepResult)

			continue
		}

		if len(fullArticles) == 0 {
			resolved = append(resolved, grepResult)

			continue
		}

		resolved = append(resolved, fullArticles[0])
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

//nolint:gocognit,nilerr,funlen // overview selective get 흐름을 한곳에 유지한다.
func (p *Provider) fetchOverviewArticles(
	ctx context.Context,
	searchQuery string,
	target *beopmang.SearchResult,
) ([]beopmang.Article, error) {
	overview, err := p.law.Overview(ctx, beopmang.OverviewOptions{
		LawID: target.LawID,
		Name:  target.LawName,
		Query: searchQuery,
	})
	if err != nil {
		return nil, fmt.Errorf("overview law: %w", err)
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

		topArticle := overview.TopArticles[idx]

		articleNumber := extractArticleNumberFromText(topArticle.Label)
		if articleNumber == "" {
			articles = append(articles, beopmang.Article{
				LawID:    overview.LawID,
				LawName:  overview.LawName,
				Label:    topArticle.Label,
				FullText: topArticle.Snippet,
			})

			continue
		}

		selected, getErr := p.fetchArticleByNumber(ctx, target, articleNumber)
		if getErr != nil {
			if p.logger != nil {
				p.logger.Warn("law_overview_selective_get_failed",
					slog.String("law_id", target.LawID),
					slog.String("article", articleNumber),
					slog.Any("error", getErr))
			}

			articles = append(articles, beopmang.Article{
				LawID:    overview.LawID,
				LawName:  overview.LawName,
				Label:    topArticle.Label,
				FullText: topArticle.Snippet,
			})

			continue
		}

		if len(selected) == 0 {
			articles = append(articles, beopmang.Article{
				LawID:    overview.LawID,
				LawName:  overview.LawName,
				Label:    topArticle.Label,
				FullText: topArticle.Snippet,
			})

			continue
		}

		articles = append(articles, selected[0])
	}

	return articles, nil
}

//nolint:gocritic // 판례 summary/detail 정책을 한곳에 유지한다.
func (p *Provider) fetchCases(
	ctx context.Context,
	plan RetrievalPlan,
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

// fetchCaseDetails는 검색된 판례 목록에서 상세 정보를 가져온다.
//
//nolint:intrange // min() 반환값 기반 루프라 integer range 변환이 부적합하다.
func (p *Provider) fetchCaseDetails(ctx context.Context, caseResults []beopmang.CaseSearchResult) ([]beopmang.CaseDetail, error) {
	details := make([]beopmang.CaseDetail, 0, maxCaseDetailResults)

	var firstErr error

	for idx := 0; idx < min(len(caseResults), maxCaseDetailResults); idx++ {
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

// resolveByName은 resolver가 있을 때 개별 법령명으로 검색한 결과를 수집한다.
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

// filterAndCap은 빈 LawID를 제거하고 LawID 중복을 제거한 뒤 maxContextLaws로 절단한다.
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

// lawFamilyKey는 법령명에서 " 시행령", " 시행규칙" 접미사를 제거해 본법명을 반환한다.
func lawFamilyKey(name string) string {
	for _, suffix := range []string{" 시행규칙", " 시행령"} {
		if base, ok := strings.CutSuffix(name, suffix); ok {
			return base
		}
	}

	return name
}

// lawTypePriority는 법령 유형의 우선순위를 반환한다. 낮을수록 높은 우선순위이다.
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

// deduplicateByLawFamily는 동일 법 계열에서 가장 높은 우선순위의 대표 법령만 남긴다.
// 원래 등장 순서를 보존한다.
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

// extractArticleNumber는 질의에서 조문 번호를 추출한다.
func (p *Provider) extractArticleNumber(query string) string {
	return extractArticleNumberFromText(query)
}

// extractKeywords는 법령명을 제거하고 남은 검색 키워드를 반환한다.
func (p *Provider) extractKeywords(query, lawName string) string {
	keyWords := strings.TrimSpace(strings.ReplaceAll(query, lawName, ""))
	if keyWords == "" {
		return query
	}

	return keyWords
}

//nolint:gocritic // 로그 호출용 보조 함수는 값 전달로 충분하다.
func (p *Provider) logStatuteFetchFailure(msg string, target beopmang.SearchResult, err error) {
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
