package lawbot

import (
	"context"
	"errors"
	"fmt"
	"log/slog"
	"regexp"
	"strings"

	"github.com/kapu/chat-bot-go-kakao/internal/beopmang"
)

const (
	commandPrefix  = "!법령 "
	maxContextLaws = 3
)

// articleNumberPattern은 "제750조" 같은 조문 번호 패턴을 매칭한다.
var articleNumberPattern = regexp.MustCompile(`제(\d+)조`)

// errNoLawResults는 법령 검색 결과가 없음을 나타내는 내부 신호이다.
var errNoLawResults = errors.New("no law search results")

// lawSearchClient는 법망 API 검색/조회 기능을 추상화한다.
type lawSearchClient interface {
	Search(ctx context.Context, query string) ([]beopmang.SearchResult, error)
	GetLaw(ctx context.Context, opts beopmang.GetLawOptions) ([]beopmang.Article, error)
	SearchCases(ctx context.Context, opts beopmang.SearchCasesOptions) ([]beopmang.CaseSearchResult, error)
	GetCase(ctx context.Context, caseID string) (*beopmang.CaseDetail, error)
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

// BuildContext는 질의에 해당하는 법령 조문과 판례를 조회하여 XML 컨텍스트를 반환한다.
// 검색 결과가 없으면 빈 문자열과 nil을 반환한다.
func (p *Provider) BuildContext(ctx context.Context, query string) (string, error) {
	results, err := p.searchTopLaws(ctx, query)
	if err != nil {
		if errors.Is(err, errNoLawResults) {
			return "", nil
		}

		return "", fmt.Errorf("build law context: %w", err)
	}

	statutes, caseDetails, err := p.collectStatutesAndCases(ctx, query, results)
	if err != nil {
		return "", fmt.Errorf("collect law context: %w", err)
	}

	if len(statutes) == 0 && len(caseDetails) == 0 {
		return "", nil
	}

	return BuildLegalContexts(caseDetails, statutes...), nil
}

//nolint:gocognit,wsl_v5 // 다법령 컨텍스트 수집 흐름을 한곳에 유지해 조회 순서를 보존한다.
func (p *Provider) collectStatutesAndCases(
	ctx context.Context,
	query string,
	results []beopmang.SearchResult,
) ([]statuteContext, []beopmang.CaseDetail, error) {
	statutes := make([]statuteContext, 0, len(results))

	var firstFetchErr error
	var caseTarget *beopmang.SearchResult

	for idx := range results {
		result := &results[idx]

		articles, fetchErr := p.fetchArticles(ctx, query, result)
		if fetchErr != nil {
			if firstFetchErr == nil {
				firstFetchErr = fetchErr
			}

			if p.logger != nil {
				p.logger.Warn("law_article_fetch_failed",
					slog.String("law_id", result.LawID),
					slog.String("law_name", result.LawName),
					slog.Any("error", fetchErr))
			}

			continue
		}

		if len(articles) == 0 {
			continue
		}

		statutes = append(statutes, statuteContext{
			lawName:  result.LawName,
			articles: articles,
		})

		if caseTarget == nil {
			caseTarget = result
		}
	}

	if len(statutes) == 0 {
		if firstFetchErr != nil {
			return nil, nil, fmt.Errorf("build law context: %w", firstFetchErr)
		}

		return nil, nil, nil
	}

	var caseDetails []beopmang.CaseDetail
	if caseTarget != nil {
		caseDetails = p.fetchCases(ctx, query, caseTarget)
	}

	return statutes, caseDetails, nil
}

func (p *Provider) searchTopLaws(ctx context.Context, query string) ([]beopmang.SearchResult, error) {
	results, err := p.law.Search(ctx, query)
	if err != nil {
		return nil, fmt.Errorf("search law: %w", err)
	}

	results = p.expandLawResults(ctx, query, results)
	if len(results) == 0 {
		return nil, errNoLawResults
	}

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

	if len(filtered) == 0 {
		return nil, errNoLawResults
	}

	return filtered, nil
}

func (p *Provider) expandLawResults(ctx context.Context, query string, results []beopmang.SearchResult) []beopmang.SearchResult {
	if p.resolver == nil || len(results) >= maxContextLaws {
		return results
	}

	expanded := append([]beopmang.SearchResult(nil), results...)

	for _, lawName := range p.resolver.Resolve(query) {
		matches, err := p.law.Search(ctx, lawName)
		if err != nil {
			if p.logger != nil {
				p.logger.Warn("law_index_expansion_failed",
					slog.String("law_name", lawName),
					slog.Any("error", err))
			}

			continue
		}

		expanded = append(expanded, matches...)
		if len(expanded) >= maxContextLaws {
			break
		}
	}

	return expanded
}

func (p *Provider) fetchArticles(ctx context.Context, query string, topResult *beopmang.SearchResult) ([]beopmang.Article, error) {
	opts, usedGrep := p.buildGetLawOptions(query, topResult)

	articles, err := p.law.GetLaw(ctx, opts)
	if err != nil {
		return nil, fmt.Errorf("get law articles: %w", err)
	}

	// grep 결과는 제목만 포함하므로, 조문 번호로 전문을 재조회한다.
	if usedGrep && len(articles) > 0 {
		articles = p.resolveGrepArticles(ctx, topResult.LawID, articles)
	}

	// grep이 빈 결과면 개별 키워드로 재시도한다.
	if len(articles) == 0 && usedGrep {
		articles = p.retryGrepByWord(ctx, topResult, opts.Grep)
	}

	if len(articles) > p.maxArticles {
		articles = articles[:p.maxArticles]
	}

	return articles, nil
}

// resolveGrepArticles는 grep으로 찾은 조문의 전문을 article 파라미터로 재조회한다.
func (p *Provider) resolveGrepArticles(ctx context.Context, lawID string, grepResults []beopmang.Article) []beopmang.Article {
	resolved := make([]beopmang.Article, 0, len(grepResults))

	for _, gr := range grepResults {
		articleNum := p.extractArticleNumber(gr.Label)
		if articleNum == "" {
			resolved = append(resolved, gr)
			continue
		}

		full, err := p.law.GetLaw(ctx, beopmang.GetLawOptions{
			LawID:   lawID,
			Article: articleNum,
		})
		if err != nil {
			if p.logger != nil {
				p.logger.Warn("law_article_resolve_failed",
					slog.String("label", gr.Label), slog.Any("error", err))
			}

			resolved = append(resolved, gr)

			continue
		}

		resolved = append(resolved, full...)
	}

	return resolved
}

// retryGrepByWord는 복합 키워드 grep이 0건일 때 개별 단어로 재시도한다.
func (p *Provider) retryGrepByWord(ctx context.Context, topResult *beopmang.SearchResult, grepPhrase string) []beopmang.Article {
	words := strings.Fields(grepPhrase)
	if len(words) <= 1 {
		return nil
	}

	for _, word := range words {
		articles, err := p.law.GetLaw(ctx, beopmang.GetLawOptions{
			LawID: topResult.LawID,
			Grep:  word,
		})
		if err != nil {
			continue
		}

		if len(articles) > 0 {
			return p.resolveGrepArticles(ctx, topResult.LawID, articles)
		}
	}

	return nil
}

func (p *Provider) buildGetLawOptions(query string, topResult *beopmang.SearchResult) (beopmang.GetLawOptions, bool) {
	opts := beopmang.GetLawOptions{LawID: topResult.LawID}
	articleNum := p.extractArticleNumber(query)

	if articleNum != "" {
		opts.Article = articleNum
		return opts, false
	}

	if !strings.Contains(query, topResult.LawName) {
		return opts, false
	}

	opts.Grep = p.extractKeywords(query, topResult.LawName)

	return opts, true
}

func (p *Provider) fetchCases(ctx context.Context, query string, topResult *beopmang.SearchResult) []beopmang.CaseDetail {
	articleNum := p.extractArticleNumber(query)

	caseResults, err := p.law.SearchCases(ctx, beopmang.SearchCasesOptions{
		Query:   query,
		LawID:   topResult.LawID,
		Article: articleNum,
	})
	if err != nil {
		if p.logger != nil {
			p.logger.Warn("law_case_search_failed", slog.Any("error", err))
		}

		return nil
	}

	return p.fetchCaseDetails(ctx, caseResults)
}

// fetchCaseDetails는 검색된 판례 목록에서 상위 N건의 상세 정보를 조회한다.
func (p *Provider) fetchCaseDetails(ctx context.Context, results []beopmang.CaseSearchResult) []beopmang.CaseDetail {
	if len(results) > p.maxCases {
		results = results[:p.maxCases]
	}

	details := make([]beopmang.CaseDetail, 0, len(results))
	for idx := range results {
		detail, err := p.law.GetCase(ctx, results[idx].PrecID)
		if err != nil {
			if p.logger != nil {
				p.logger.Warn("law_case_detail_failed", slog.String("case_id", results[idx].PrecID), slog.Any("error", err))
			}

			continue
		}

		if detail == nil {
			continue
		}

		details = append(details, *detail)
	}

	return details
}

// extractArticleNumber는 "제750조" 같은 패턴에서 조문 번호를 추출한다.
func (p *Provider) extractArticleNumber(query string) string {
	matches := articleNumberPattern.FindStringSubmatch(query)
	if len(matches) < 2 {
		return ""
	}

	return matches[1]
}

// extractKeywords는 법령명을 제거하고 남은 검색 키워드를 반환한다.
func (p *Provider) extractKeywords(query, lawName string) string {
	keywords := strings.TrimSpace(strings.ReplaceAll(query, lawName, ""))
	if keywords == "" {
		return query
	}

	return keywords
}
