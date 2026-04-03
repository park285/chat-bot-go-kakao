package lawbot_test

import (
	"context"
	"errors"
	"log/slog"
	"testing"

	"github.com/stretchr/testify/assert"
	"github.com/stretchr/testify/require"

	"github.com/kapu/chat-bot-go-kakao/internal/beopmang"
	"github.com/kapu/chat-bot-go-kakao/internal/lawbot"
)

type buildContextTestCase struct {
	name string

	query string

	searchResults        []beopmang.SearchResult
	searchResultsByQuery map[string][]beopmang.SearchResult
	searchErr            error

	getLawResults [][]beopmang.Article
	getLawErrs    []error

	searchCasesResults []beopmang.CaseSearchResult
	searchCasesErr     error
	getCaseResults     map[string]*beopmang.CaseDetail
	getCaseErrs        map[string]error

	maxArticles int
	maxCases    int

	wantContext     string
	wantEmpty       bool
	wantErrContains string

	wantSearchCalls      int
	wantGetLawCalls      int
	wantSearchCasesCalls int
	wantGetCaseCalls     int
	wantSearchQueries    []string

	wantGetLawOpts      []beopmang.GetLawOptions
	wantSearchCasesOpts *beopmang.SearchCasesOptions
	wantExclude         []string
}

func TestParseCommand(t *testing.T) {
	t.Parallel()

	tests := []struct {
		name      string
		raw       string
		wantQuery string
		wantOK    bool
	}{
		{name: "valid command", raw: "!법령 민법 제750조", wantQuery: "민법 제750조", wantOK: true},
		{name: "no space after prefix", raw: "!법령민법", wantQuery: "", wantOK: false},
		{name: "empty query", raw: "!법령    ", wantQuery: "", wantOK: false},
		{name: "other command prefix", raw: "!팩토리오 iron plate", wantQuery: "", wantOK: false},
		{name: "prefix only", raw: "!법령 ", wantQuery: "", wantOK: false},
	}

	for _, tt := range tests {
		t.Run(tt.name, func(t *testing.T) {
			t.Parallel()

			gotQuery, gotOK := lawbot.ParseCommand(tt.raw)
			assert.Equal(t, tt.wantQuery, gotQuery)
			assert.Equal(t, tt.wantOK, gotOK)
		})
	}
}

func TestProviderBuildContext(t *testing.T) {
	t.Parallel()

	for _, tt := range buildContextTestCases() {
		t.Run(tt.name, func(t *testing.T) {
			t.Parallel()
			runBuildContextTest(t, &tt)
		})
	}
}

func buildContextTestCases() []buildContextTestCase {
	return append(append(buildContextNormalCases(), buildContextErrorCases()...), buildContextEdgeCases()...)
}

//nolint:funlen,maintidx // 법령 조회 시나리오를 한 표로 유지해 실패 지점을 바로 읽을 수 있게 한다.
func buildContextNormalCases() []buildContextTestCase {
	caseDetail := &beopmang.CaseDetail{PrecID: "case-1", CaseNo: "2025다212444", Court: "대법원", DecisionDate: "2025-10-30", CaseName: "손해배상(기)", Summary: "판결 요약", Reasoning: "판결 이유"}

	return []buildContextTestCase{
		{
			name:  "multi law context merges top search results",
			query: "군무원과 공무원 범주 구분",
			searchResults: []beopmang.SearchResult{
				{LawID: "001", LawName: "군무원인사법"},
				{LawID: "002", LawName: "국가공무원법"},
			},
			getLawResults: [][]beopmang.Article{
				{{LawID: "001", LawName: "군무원인사법", Label: "군무원 정의", FullText: "군무원은 국군에 소속된 특정직공무원으로 본다."}},
				{{LawID: "002", LawName: "국가공무원법", Label: "공무원 구분", FullText: "공무원은 경력직공무원과 특수경력직공무원으로 구분한다."}},
			},
			getLawErrs:           []error{nil, nil},
			maxArticles:          30,
			maxCases:             3,
			wantContext:          `law="국가공무원법"`,
			wantSearchCalls:      1,
			wantGetLawCalls:      2,
			wantSearchCasesCalls: 1,
			wantGetLawOpts: []beopmang.GetLawOptions{
				{LawID: "001"},
				{LawID: "002"},
			},
			wantSearchCasesOpts: &beopmang.SearchCasesOptions{Query: "군무원과 공무원 범주 구분", LawID: "001", Article: ""},
		},
		newBuildContextCase(&buildContextCaseConfig{
			name:                "normal context with article number and cases",
			query:               "민법 제750조",
			article:             beopmang.Article{LawID: "001234", LawName: "민법", Label: "제750조", FullText: "제750조(불법행위의 내용) 고의 또는 과실로..."},
			lawOpt:              beopmang.GetLawOptions{LawID: "001234", Article: "750"},
			caseSearchQuery:     "민법 제750조",
			caseSearchArticle:   "750",
			wantContext:         "<legal_materials>",
			caseDetail:          caseDetail,
			searchResultLawID:   "001234",
			searchResultLawName: "민법",
		}),
		// grep 결과는 제목만 포함 → resolveGrepArticles가 전문을 재조회한다.
		{
			name:          "normal context with grep resolve",
			query:         "민법 불법행위",
			searchResults: []beopmang.SearchResult{{LawID: "001234", LawName: "민법"}},
			getLawResults: [][]beopmang.Article{
				{{Label: "제750조", FullText: "제750조(불법행위의 내용)"}},
				{{LawID: "001234", LawName: "민법", Label: "제750조", FullText: "제750조(불법행위의 내용) 고의 또는 과실로..."}},
			},
			getLawErrs:           []error{nil, nil},
			searchCasesResults:   []beopmang.CaseSearchResult{{PrecID: caseDetail.PrecID, CaseNo: caseDetail.CaseNo}},
			getCaseResults:       map[string]*beopmang.CaseDetail{caseDetail.PrecID: caseDetail},
			maxArticles:          30,
			maxCases:             3,
			wantContext:          "고의 또는 과실로",
			wantSearchCalls:      1,
			wantGetLawCalls:      2,
			wantSearchCasesCalls: 1,
			wantGetCaseCalls:     1,
			wantGetLawOpts: []beopmang.GetLawOptions{
				{LawID: "001234", Grep: "불법행위"},
				{LawID: "001234", Article: "750"},
			},
			wantSearchCasesOpts: &beopmang.SearchCasesOptions{Query: "민법 불법행위", LawID: "001234", Article: ""},
		},
		{
			name:  "resolver expands to multiple laws and builds grouped context",
			query: "군무원과 공무원 범주 구분",
			searchResultsByQuery: map[string][]beopmang.SearchResult{
				"국가공무원법": {{LawID: "law-public", LawName: "국가공무원법"}},
				"군무원인사법": {{LawID: "law-military", LawName: "군무원인사법"}},
			},
			getLawResults: [][]beopmang.Article{
				{{LawID: "law-public", LawName: "국가공무원법", Label: "제3조", FullText: "제3조 공무원의 구분"}},
				{{LawID: "law-military", LawName: "군무원인사법", Label: "제2조", FullText: "제2조 군무원의 정의"}},
			},
			getLawErrs:           []error{nil, nil},
			searchCasesResults:   []beopmang.CaseSearchResult{{PrecID: caseDetail.PrecID, CaseNo: caseDetail.CaseNo}},
			getCaseResults:       map[string]*beopmang.CaseDetail{caseDetail.PrecID: caseDetail},
			maxArticles:          30,
			maxCases:             3,
			wantContext:          "군무원의 정의",
			wantSearchCalls:      3,
			wantGetLawCalls:      2,
			wantSearchCasesCalls: 1,
			wantGetCaseCalls:     1,
			wantSearchQueries:    []string{"군무원과 공무원 범주 구분", "국가공무원법", "군무원인사법"},
			wantGetLawOpts: []beopmang.GetLawOptions{
				{LawID: "law-public"},
				{LawID: "law-military"},
			},
			wantSearchCasesOpts: &beopmang.SearchCasesOptions{Query: "군무원과 공무원 범주 구분", LawID: "law-public", Article: ""},
		},
	}
}

type buildContextCaseConfig struct {
	name                string
	query               string
	article             beopmang.Article
	lawOpt              beopmang.GetLawOptions
	caseSearchQuery     string
	caseSearchArticle   string
	wantContext         string
	caseDetail          *beopmang.CaseDetail
	searchResultLawID   string
	searchResultLawName string
}

func newBuildContextCase(cfg *buildContextCaseConfig) buildContextTestCase {
	return buildContextTestCase{
		name:                 cfg.name,
		query:                cfg.query,
		searchResults:        []beopmang.SearchResult{{LawID: cfg.searchResultLawID, LawName: cfg.searchResultLawName}},
		getLawResults:        [][]beopmang.Article{{cfg.article}},
		getLawErrs:           []error{nil},
		searchCasesResults:   []beopmang.CaseSearchResult{{PrecID: cfg.caseDetail.PrecID, CaseNo: cfg.caseDetail.CaseNo}},
		getCaseResults:       map[string]*beopmang.CaseDetail{cfg.caseDetail.PrecID: cfg.caseDetail},
		maxArticles:          30,
		maxCases:             3,
		wantContext:          cfg.wantContext,
		wantSearchCalls:      1,
		wantGetLawCalls:      1,
		wantSearchCasesCalls: 1,
		wantGetCaseCalls:     1,
		wantGetLawOpts:       []beopmang.GetLawOptions{cfg.lawOpt},
		wantSearchCasesOpts:  &beopmang.SearchCasesOptions{Query: cfg.caseSearchQuery, LawID: cfg.searchResultLawID, Article: cfg.caseSearchArticle},
	}
}

//nolint:funlen // 오류 경로를 한 표로 유지해 기대 동작 비교를 단순화한다.
func buildContextErrorCases() []buildContextTestCase {
	return []buildContextTestCase{
		{
			name:            "no search results",
			query:           "존재하지않는법률",
			maxArticles:     30,
			maxCases:        3,
			wantEmpty:       true,
			wantSearchCalls: 1,
		},
		{
			name:            "search error",
			query:           "민법",
			searchErr:       errors.New("network error"),
			maxArticles:     30,
			maxCases:        3,
			wantEmpty:       true,
			wantErrContains: "search law",
			wantSearchCalls: 1,
		},
		{
			name:            "get law error",
			query:           "민법 제750조",
			searchResults:   []beopmang.SearchResult{{LawID: "001234", LawName: "민법"}},
			getLawErrs:      []error{errors.New("api error")},
			maxArticles:     30,
			maxCases:        3,
			wantEmpty:       true,
			wantErrContains: "get law articles",
			wantSearchCalls: 1,
			wantGetLawCalls: 1,
		},
		{
			name:  "all law materials empty returns empty context",
			query: "군무원인사법",
			searchResults: []beopmang.SearchResult{
				{LawID: "001", LawName: "군무원인사법"},
				{LawID: "002", LawName: "국가공무원법"},
			},
			getLawResults:        [][]beopmang.Article{{}, {}},
			getLawErrs:           []error{nil, nil},
			maxArticles:          30,
			maxCases:             3,
			wantEmpty:            true,
			wantSearchCalls:      1,
			wantGetLawCalls:      2,
			wantSearchCasesCalls: 0,
		},
		{
			name:                 "case search error returns articles only",
			query:                "민법 제750조",
			searchResults:        []beopmang.SearchResult{{LawID: "001234", LawName: "민법"}},
			getLawResults:        [][]beopmang.Article{{{LawID: "001234", LawName: "민법", Label: "제750조", FullText: "제750조 내용"}}},
			getLawErrs:           []error{nil},
			searchCasesErr:       errors.New("case api error"),
			maxArticles:          30,
			maxCases:             3,
			wantContext:          "제750조 내용",
			wantSearchCalls:      1,
			wantGetLawCalls:      1,
			wantSearchCasesCalls: 1,
			wantExclude:          []string{"<cases>"},
			wantSearchCasesOpts:  &beopmang.SearchCasesOptions{Query: "민법 제750조", LawID: "001234", Article: "750"},
		},
	}
}

func buildContextEdgeCases() []buildContextTestCase {
	cases := buildContextRetryAndTruncationCases()

	return append(cases, buildContextCaseDetailCases()...)
}

func buildContextRetryAndTruncationCases() []buildContextTestCase {
	return []buildContextTestCase{
		{
			name:          "empty grep retries individual words",
			query:         "민법 불법 행위",
			searchResults: []beopmang.SearchResult{{LawID: "001234", LawName: "민법"}},
			getLawResults: [][]beopmang.Article{
				{},
				{},
				{{Label: "제750조", FullText: "제750조(불법행위)"}},
				{{LawID: "001234", LawName: "민법", Label: "제750조", FullText: "제750조 불법행위의 내용 전문"}},
			},
			getLawErrs:           []error{nil, nil, nil, nil},
			maxArticles:          30,
			maxCases:             3,
			wantContext:          "불법행위의 내용 전문",
			wantSearchCalls:      1,
			wantGetLawCalls:      4,
			wantSearchCasesCalls: 1,
			wantGetLawOpts: []beopmang.GetLawOptions{
				{LawID: "001234", Grep: "불법 행위"},
				{LawID: "001234", Grep: "불법"},
				{LawID: "001234", Grep: "행위"},
				{LawID: "001234", Article: "750"},
			},
			wantSearchCasesOpts: &beopmang.SearchCasesOptions{Query: "민법 불법 행위", LawID: "001234", Article: ""},
		},
		{
			name:          "article truncation at maxArticles",
			query:         "민법",
			searchResults: []beopmang.SearchResult{{LawID: "001234", LawName: "민법"}},
			getLawResults: [][]beopmang.Article{
				{{Label: "제1조", FullText: "제1조"}, {Label: "제2조", FullText: "제2조"}, {Label: "제3조", FullText: "제3조"}, {Label: "제4조", FullText: "제4조"}},
				{{Label: "제1조", FullText: "제1조 내용"}},
				{{Label: "제2조", FullText: "제2조 내용"}},
				{{Label: "제3조", FullText: "제3조 내용"}},
				{{Label: "제4조", FullText: "제4조 내용"}},
			},
			getLawErrs:           []error{nil, nil, nil, nil, nil},
			maxArticles:          2,
			maxCases:             3,
			wantContext:          "제2조 내용",
			wantSearchCalls:      1,
			wantGetLawCalls:      5,
			wantSearchCasesCalls: 1,
			wantExclude:          []string{"제3조 내용", "제4조 내용"},
			wantSearchCasesOpts:  &beopmang.SearchCasesOptions{Query: "민법", LawID: "001234", Article: ""},
		},
	}
}

func buildContextCaseDetailCases() []buildContextTestCase {
	return []buildContextTestCase{
		{
			name:               "case truncation at maxCases",
			query:              "민법 제750조",
			searchResults:      []beopmang.SearchResult{{LawID: "001234", LawName: "민법"}},
			getLawResults:      [][]beopmang.Article{{{Label: "제750조", FullText: "제750조 내용"}}},
			getLawErrs:         []error{nil},
			searchCasesResults: []beopmang.CaseSearchResult{{PrecID: "case-1"}, {PrecID: "case-2"}, {PrecID: "case-3"}},
			getCaseResults: map[string]*beopmang.CaseDetail{
				"case-1": {PrecID: "case-1", CaseNo: "2025다1", Court: "대법원", DecisionDate: "2025-01-01", CaseName: "A", Summary: "A 요약", Reasoning: "A 이유"},
				"case-2": {PrecID: "case-2", CaseNo: "2025다2", Court: "대법원", DecisionDate: "2025-01-02", CaseName: "B", Summary: "B 요약", Reasoning: "B 이유"},
				"case-3": {PrecID: "case-3", CaseNo: "2025다3", Court: "대법원", DecisionDate: "2025-01-03", CaseName: "C", Summary: "C 요약", Reasoning: "C 이유"},
			},
			maxArticles:          30,
			maxCases:             2,
			wantContext:          "2025다2",
			wantSearchCalls:      1,
			wantGetLawCalls:      1,
			wantSearchCasesCalls: 1,
			wantGetCaseCalls:     2,
			wantExclude:          []string{"2025다3"},
			wantSearchCasesOpts:  &beopmang.SearchCasesOptions{Query: "민법 제750조", LawID: "001234", Article: "750"},
		},
		{
			name:               "get case error skips failed details",
			query:              "민법 제750조",
			searchResults:      []beopmang.SearchResult{{LawID: "001234", LawName: "민법"}},
			getLawResults:      [][]beopmang.Article{{{LawID: "001234", LawName: "민법", Label: "제750조", FullText: "제750조 내용"}}},
			getLawErrs:         []error{nil},
			searchCasesResults: []beopmang.CaseSearchResult{{PrecID: "case-1", CaseNo: "2025다111111"}, {PrecID: "case-2", CaseNo: "2025다222222"}},
			getCaseResults: map[string]*beopmang.CaseDetail{
				"case-2": {PrecID: "case-2", CaseNo: "2025다222222", Court: "대법원", DecisionDate: "2025-10-30", CaseName: "손해배상", Summary: "성공 케이스", Reasoning: "성공 이유"},
			},
			getCaseErrs:          map[string]error{"case-1": errors.New("case detail error")},
			maxArticles:          30,
			maxCases:             3,
			wantContext:          "2025다222222",
			wantSearchCalls:      1,
			wantGetLawCalls:      1,
			wantSearchCasesCalls: 1,
			wantGetCaseCalls:     2,
			wantExclude:          []string{"2025다111111"},
			wantSearchCasesOpts:  &beopmang.SearchCasesOptions{Query: "민법 제750조", LawID: "001234", Article: "750"},
		},
	}
}

func runBuildContextTest(t *testing.T, tt *buildContextTestCase) {
	t.Helper()

	law := &mockLawClient{
		searchResults:        tt.searchResults,
		searchResultsByQuery: tt.searchResultsByQuery,
		searchErr:            tt.searchErr,
		getLawResults:        tt.getLawResults,
		getLawErrs:           tt.getLawErrs,
		searchCasesResults:   tt.searchCasesResults,
		searchCasesErr:       tt.searchCasesErr,
		getCaseResults:       tt.getCaseResults,
		getCaseErrs:          tt.getCaseErrs,
	}

	provider := lawbot.NewProvider(law, tt.maxArticles, tt.maxCases, slog.Default())

	if len(tt.searchResultsByQuery) > 0 {
		provider.SetResolver(stubLawNameResolver{results: []string{"국가공무원법", "군무원인사법"}})
	}

	gotContext, err := provider.BuildContext(t.Context(), tt.query)

	assertBuildContextError(t, err, tt.wantErrContains)
	assertBuildContextResult(t, gotContext, tt)
	assert.Equal(t, tt.wantSearchCalls, law.searchCalls)
	assert.Equal(t, tt.wantGetLawCalls, law.getLawCalls)
	assert.Equal(t, tt.wantSearchCasesCalls, law.searchCasesCalls)
	assert.Equal(t, tt.wantGetCaseCalls, law.getCaseCalls)
	assertSearchQueries(t, tt.wantSearchQueries, law.gotQueries)
	assertGetLawOptions(t, tt.wantGetLawOpts, law.gotOpts)
	assertSearchCasesOptions(t, tt.wantSearchCasesOpts, law.gotSearchCasesOpts)
}

func assertBuildContextError(t *testing.T, err error, wantErrContains string) {
	t.Helper()

	if wantErrContains == "" {
		require.NoError(t, err)

		return
	}

	require.ErrorContains(t, err, wantErrContains)
}

func assertBuildContextResult(t *testing.T, gotContext string, tt *buildContextTestCase) {
	t.Helper()

	if tt.wantEmpty {
		assert.Empty(t, gotContext)

		return
	}

	assert.NotEmpty(t, gotContext)
	assert.Contains(t, gotContext, tt.wantContext)

	for _, fragment := range tt.wantExclude {
		assert.NotContains(t, gotContext, fragment)
	}
}

func assertGetLawOptions(t *testing.T, want, got []beopmang.GetLawOptions) {
	t.Helper()

	if len(want) == 0 {
		return
	}

	assert.Equal(t, want, got)
}

func assertSearchQueries(t *testing.T, want, got []string) {
	t.Helper()

	if len(want) == 0 {
		return
	}

	assert.Equal(t, want, got)
}

func assertSearchCasesOptions(
	t *testing.T,
	want *beopmang.SearchCasesOptions,
	got *beopmang.SearchCasesOptions,
) {
	t.Helper()

	if want == nil {
		return
	}

	require.NotNil(t, got)
	assert.Equal(t, *want, *got)
}

type mockLawClient struct {
	searchResults        []beopmang.SearchResult
	searchResultsByQuery map[string][]beopmang.SearchResult
	searchErr            error
	searchCalls          int
	gotQueries           []string

	getLawResults [][]beopmang.Article
	getLawErrs    []error
	getLawCalls   int
	gotOpts       []beopmang.GetLawOptions

	searchCasesResults []beopmang.CaseSearchResult
	searchCasesErr     error
	searchCasesCalls   int
	gotSearchCasesOpts *beopmang.SearchCasesOptions

	getCaseResults map[string]*beopmang.CaseDetail
	getCaseErrs    map[string]error
	getCaseCalls   int
}

func (m *mockLawClient) Search(_ context.Context, query string) ([]beopmang.SearchResult, error) {
	m.searchCalls++

	m.gotQueries = append(m.gotQueries, query)

	if m.searchErr != nil {
		return nil, m.searchErr
	}

	if results, ok := m.searchResultsByQuery[query]; ok {
		return results, nil
	}

	return m.searchResults, nil
}

func (m *mockLawClient) GetLaw(_ context.Context, opts beopmang.GetLawOptions) ([]beopmang.Article, error) {
	idx := m.getLawCalls
	m.getLawCalls++

	m.gotOpts = append(m.gotOpts, opts)

	if idx < len(m.getLawErrs) && m.getLawErrs[idx] != nil {
		return nil, m.getLawErrs[idx]
	}

	if idx < len(m.getLawResults) {
		return m.getLawResults[idx], nil
	}

	return nil, nil
}

func (m *mockLawClient) SearchCases(_ context.Context, opts beopmang.SearchCasesOptions) ([]beopmang.CaseSearchResult, error) {
	m.searchCasesCalls++

	copied := opts

	m.gotSearchCasesOpts = &copied

	if m.searchCasesErr != nil {
		return nil, m.searchCasesErr
	}

	return m.searchCasesResults, nil
}

func (m *mockLawClient) GetCase(_ context.Context, caseID string) (*beopmang.CaseDetail, error) {
	m.getCaseCalls++

	if err, ok := m.getCaseErrs[caseID]; ok && err != nil {
		return nil, err
	}

	if detail, ok := m.getCaseResults[caseID]; ok {
		return detail, nil
	}

	//nolint:nilnil // 테스트 더블에서 결과 부재를 nil 포인터로 표현한다.
	return nil, nil
}

type stubLawNameResolver struct {
	results []string
}

func (s stubLawNameResolver) Resolve(_ string) []string {
	return append([]string(nil), s.results...)
}
