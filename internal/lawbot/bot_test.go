package lawbot_test

import (
	"context"
	"errors"
	"log/slog"
	"strconv"
	"strings"
	"sync"
	"testing"

	"github.com/stretchr/testify/assert"
	"github.com/stretchr/testify/require"

	"github.com/kapu/chat-bot-go-kakao/internal/beopmang"
	"github.com/kapu/chat-bot-go-kakao/internal/lawbot"
)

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
		{name: "other command prefix", raw: "!명령 iron plate", wantQuery: "", wantOK: false},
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

func TestProviderBuildContext_PrimaryRelatedPolicy(t *testing.T) {
	t.Parallel()

	law := &mockLawClient{
		searchResultsByQuery: map[string][]beopmang.SearchResult{
			"근로기준법":       {{LawID: "law-primary", LawName: "근로기준법"}},
			"노동위원회법":      {{LawID: "law-related-1", LawName: "노동위원회법"}},
			"근로자퇴직급여 보장법": {{LawID: "law-related-2", LawName: "근로자퇴직급여 보장법"}},
		},
		getLawResultsByKey: map[string][]beopmang.Article{
			"law-primary|근로기준법||부당해고 해고 서면통지 구제신청|1":         {{LawID: "law-primary", LawName: "근로기준법", Label: "제27조", FullText: "제27조"}},
			"law-primary|근로기준법|27||0":                        {{LawID: "law-primary", LawName: "근로기준법", Label: "제27조", FullText: "해고는 서면으로 통지해야 한다."}},
			"law-related-1|노동위원회법||부당해고 해고 서면통지 구제신청|1":      {{LawID: "law-related-1", LawName: "노동위원회법", Label: "제1조", FullText: "제1조"}},
			"law-related-1|노동위원회법|1||0":                      {{LawID: "law-related-1", LawName: "노동위원회법", Label: "제1조", FullText: "노동위원회의 설치를 규정한다."}},
			"law-related-2|근로자퇴직급여 보장법||부당해고 해고 서면통지 구제신청|1": {{LawID: "law-related-2", LawName: "근로자퇴직급여 보장법", Label: "제4조", FullText: "제4조"}},
			"law-related-2|근로자퇴직급여 보장법|4||0":                 {{LawID: "law-related-2", LawName: "근로자퇴직급여 보장법", Label: "제4조", FullText: "퇴직급여 제도를 규정한다."}},
		},
		searchCasesResults: []beopmang.CaseSearchResult{{PrecID: "case-1", CaseNo: "2024두12345", CaseName: "부당해고", Summary: "서면통지 판시", DecisionDate: "2024-05-01"}},
	}

	provider := lawbot.NewProvider(law, 30, 3, slog.Default())

	plan := lawbot.RetrievalPlan{
		Mode:          lawbot.RetrievalModeLawGrep,
		Primary:       "근로기준법",
		Related:       []string{"노동위원회법", "근로자퇴직급여 보장법", "민사집행법"},
		Search:        "부당해고 해고 서면통지 구제신청",
		CaseMode:      lawbot.CaseModeSummary,
		OriginalQuery: "해고를 문자로 통보받았는데 부당해고인가요",
	}

	got, err := provider.BuildContext(t.Context(), &plan)
	require.NoError(t, err)

	assert.Contains(t, got, "<primary_statutes>")
	assert.Contains(t, got, `law="근로기준법"`)
	assert.Contains(t, got, "<related_statutes>")
	assert.Contains(t, got, `law="노동위원회법"`)
	assert.Contains(t, got, `law="근로자퇴직급여 보장법"`)
	assert.NotContains(t, got, "민사집행법")
	assert.Contains(t, got, "<case_summaries>")
	assert.NotContains(t, got, "<case_details>")

	require.Len(t, law.gotOpts, 6)
	assert.ElementsMatch(t, []beopmang.GetLawOptions{
		{LawID: "law-primary", Name: "근로기준법", Grep: "부당해고 해고 서면통지 구제신청", Depth: 1},
		{LawID: "law-primary", Name: "근로기준법", Article: "27", Depth: 0},
		{LawID: "law-related-1", Name: "노동위원회법", Grep: "부당해고 해고 서면통지 구제신청", Depth: 1},
		{LawID: "law-related-1", Name: "노동위원회법", Article: "1", Depth: 0},
		{LawID: "law-related-2", Name: "근로자퇴직급여 보장법", Grep: "부당해고 해고 서면통지 구제신청", Depth: 1},
		{LawID: "law-related-2", Name: "근로자퇴직급여 보장법", Article: "4", Depth: 0},
	}, law.gotOpts)

	require.NotNil(t, law.gotSearchCasesOpts)
	assert.Equal(t, beopmang.SearchCasesOptions{Query: "부당해고 해고 서면통지 구제신청", LawID: "law-primary", Mode: "semantic"}, *law.gotSearchCasesOpts)
	assert.Equal(t, 0, law.getCaseCalls)
	assert.Equal(t, []string{"근로기준법", "노동위원회법", "근로자퇴직급여 보장법"}, law.gotQueries)
}

func TestProviderBuildContext_PrimaryOnlyFetchesCaseDetail(t *testing.T) {
	t.Parallel()

	law := &mockLawClient{
		searchResultsByQuery: map[string][]beopmang.SearchResult{
			"민법": {{LawID: "law-civil", LawName: "민법"}},
		},
		getLawResults: [][]beopmang.Article{{
			{LawID: "law-civil", LawName: "민법", Label: "제750조", FullText: "고의 또는 과실로 인한 손해배상 책임"},
		}},
		searchCasesResults: []beopmang.CaseSearchResult{
			{PrecID: "case-1", CaseNo: "2024다11111", CaseName: "손해배상", Summary: "불법행위 책임", DecisionDate: "2024-01-01"},
			{PrecID: "case-2", CaseNo: "2024다22222", CaseName: "손해배상", Summary: "인과관계", DecisionDate: "2024-02-01"},
		},
		getCaseResults: map[string]*beopmang.CaseDetail{
			"case-1": {PrecID: "case-1", CaseNo: "2024다11111", Court: "대법원", DecisionDate: "2024-01-01", CaseName: "손해배상", Summary: "불법행위 책임", Reasoning: "위법성과 손해를 판단했다."},
			"case-2": {PrecID: "case-2", CaseNo: "2024다22222", Court: "대법원", DecisionDate: "2024-02-01", CaseName: "손해배상", Summary: "인과관계", Reasoning: "상세 사정 판단."},
		},
	}

	provider := lawbot.NewProvider(law, 30, 3, slog.Default())

	got, err := provider.BuildContext(t.Context(), &lawbot.RetrievalPlan{
		Mode:          lawbot.RetrievalModeArticle,
		Primary:       "민법",
		Search:        "민법 제750조",
		CaseMode:      lawbot.CaseModeDetail,
		OriginalQuery: "민법 제750조 책임 범위를 판례로 설명해 주세요",
	})
	require.NoError(t, err)

	assert.Contains(t, got, "<case_summaries>")
	assert.Contains(t, got, "<case_details>")
	require.Len(t, law.gotOpts, 1)
	assert.Equal(t, beopmang.GetLawOptions{LawID: "law-civil", Name: "민법", Article: "750", Depth: 0}, law.gotOpts[0])
	require.NotNil(t, law.gotSearchCasesOpts)
	assert.Equal(t, beopmang.SearchCasesOptions{Query: "민법 제750조", LawID: "law-civil", Article: "750", Mode: "semantic"}, *law.gotSearchCasesOpts)
	assert.Equal(t, 1, law.getCaseCalls)
	assert.Equal(t, []string{"민법"}, law.gotQueries)
}

func TestProviderBuildContext_OverviewSelectiveGet(t *testing.T) {
	t.Parallel()

	law := &mockLawClient{
		searchResultsByQuery: map[string][]beopmang.SearchResult{
			"행정절차법": {{LawID: "law-admin", LawName: "행정절차법"}},
		},
		overviewResult: &beopmang.OverviewResult{
			LawID:   "law-admin",
			LawName: "행정절차법",
			TopArticles: []beopmang.OverviewArticle{
				{Label: "제21조", Snippet: "처분의 사전통지"},
				{Label: "제22조", Snippet: "의견청취"},
			},
		},
		getLawResults: [][]beopmang.Article{
			{{LawID: "law-admin", LawName: "행정절차법", Label: "제21조", FullText: "제21조 사전통지"}},
			{{LawID: "law-admin", LawName: "행정절차법", Label: "제22조", FullText: "제22조 의견청취"}},
		},
	}

	provider := lawbot.NewProvider(law, 30, 3, slog.Default())

	got, err := provider.BuildContext(t.Context(), &lawbot.RetrievalPlan{
		Mode:          lawbot.RetrievalModeLawOverview,
		Primary:       "행정절차법",
		Search:        "처분 취소 전에 어떤 절차가 필요한가",
		CaseMode:      lawbot.CaseModeSummary,
		OriginalQuery: "처분 취소 전에 어떤 절차가 필요한가",
	})
	require.NoError(t, err)

	assert.Contains(t, got, "제21조 사전통지")
	assert.Contains(t, got, "제22조 의견청취")
	assert.Equal(t, 1, law.overviewCalls)
	require.Len(t, law.gotOpts, 2)
	assert.Equal(t, beopmang.GetLawOptions{LawID: "law-admin", Name: "행정절차법", Article: "21", Depth: 0}, law.gotOpts[0])
	assert.Equal(t, beopmang.GetLawOptions{LawID: "law-admin", Name: "행정절차법", Article: "22", Depth: 0}, law.gotOpts[1])
}

func TestProviderBuildContext_GrepRetriesByWordAndRefetchesFullArticle(t *testing.T) {
	t.Parallel()

	law := &mockLawClient{
		searchResultsByQuery: map[string][]beopmang.SearchResult{
			"근로기준법": {{LawID: "law-primary", LawName: "근로기준법"}},
		},
		getLawResults: [][]beopmang.Article{
			nil,
			nil,
			{{LawID: "law-primary", LawName: "근로기준법", Label: "제27조", FullText: "제27조"}},
			{{LawID: "law-primary", LawName: "근로기준법", Label: "제27조", FullText: "해고는 서면 통지해야 한다."}},
		},
	}

	provider := lawbot.NewProvider(law, 30, 3, slog.Default())

	got, err := provider.BuildContext(t.Context(), &lawbot.RetrievalPlan{
		Mode:          lawbot.RetrievalModeLawGrep,
		Primary:       "근로기준법",
		Search:        "근로기준법 부당해고 서면통지",
		CaseMode:      lawbot.CaseModeNone,
		OriginalQuery: "근로기준법 부당해고 서면통지",
	})
	require.NoError(t, err)

	assert.Contains(t, got, "해고는 서면 통지해야 한다.")
	require.Len(t, law.gotOpts, 4)
	assert.Equal(t, beopmang.GetLawOptions{LawID: "law-primary", Name: "근로기준법", Grep: "부당해고 서면통지", Depth: 1}, law.gotOpts[0])
	assert.Equal(t, beopmang.GetLawOptions{LawID: "law-primary", Name: "근로기준법", Grep: "부당해고", Depth: 1}, law.gotOpts[1])
	assert.Equal(t, beopmang.GetLawOptions{LawID: "law-primary", Name: "근로기준법", Grep: "서면통지", Depth: 1}, law.gotOpts[2])
	assert.Equal(t, beopmang.GetLawOptions{LawID: "law-primary", Name: "근로기준법", Article: "27", Depth: 0}, law.gotOpts[3])
	assert.Equal(t, []string{"근로기준법"}, law.gotQueries)
}

func TestProviderBuildContext_GrepRetryStopsOnContextError(t *testing.T) {
	t.Parallel()

	law := &mockLawClient{
		searchResultsByQuery: map[string][]beopmang.SearchResult{
			"근로기준법": {{LawID: "law-primary", LawName: "근로기준법"}},
		},
		getLawResults: [][]beopmang.Article{
			nil,
		},
		getLawErrs: []error{
			nil,
			context.DeadlineExceeded,
		},
	}

	provider := lawbot.NewProvider(law, 30, 3, slog.Default())

	_, err := provider.BuildContext(t.Context(), &lawbot.RetrievalPlan{
		Mode:          lawbot.RetrievalModeLawGrep,
		Primary:       "근로기준법",
		Search:        "근로기준법 부당해고 서면통지",
		CaseMode:      lawbot.CaseModeNone,
		OriginalQuery: "근로기준법 부당해고 서면통지",
	})
	require.Error(t, err)
	require.ErrorIs(t, err, context.DeadlineExceeded)
	require.Len(t, law.gotOpts, 2)
	assert.Equal(t, beopmang.GetLawOptions{LawID: "law-primary", Name: "근로기준법", Grep: "부당해고 서면통지", Depth: 1}, law.gotOpts[0])
	assert.Equal(t, beopmang.GetLawOptions{LawID: "law-primary", Name: "근로기준법", Grep: "부당해고", Depth: 1}, law.gotOpts[1])
	assert.Equal(t, []string{"근로기준법"}, law.gotQueries)
}

func TestProviderBuildContext_GrepResolveRespectsMaxArticlesBudget(t *testing.T) {
	t.Parallel()

	law := &mockLawClient{
		searchResultsByQuery: map[string][]beopmang.SearchResult{
			"근로기준법": {{LawID: "law-primary", LawName: "근로기준법"}},
		},
		getLawResults: [][]beopmang.Article{
			{
				{LawID: "law-primary", LawName: "근로기준법", Label: "제1조", FullText: "제1조"},
				{LawID: "law-primary", LawName: "근로기준법", Label: "제2조", FullText: "제2조"},
				{LawID: "law-primary", LawName: "근로기준법", Label: "제3조", FullText: "제3조"},
			},
			{{LawID: "law-primary", LawName: "근로기준법", Label: "제1조", FullText: "제1조 본문"}},
			{{LawID: "law-primary", LawName: "근로기준법", Label: "제2조", FullText: "제2조 본문"}},
		},
	}

	provider := lawbot.NewProvider(law, 2, 3, slog.Default())

	got, err := provider.BuildContext(t.Context(), &lawbot.RetrievalPlan{
		Mode:          lawbot.RetrievalModeLawGrep,
		Primary:       "근로기준법",
		Search:        "근로기준법 신고 의무",
		CaseMode:      lawbot.CaseModeNone,
		OriginalQuery: "근로기준법 신고 의무",
	})
	require.NoError(t, err)
	assert.Contains(t, got, "제1조 본문")
	assert.Contains(t, got, "제2조 본문")
	assert.NotContains(t, got, "제3조")
	require.Len(t, law.gotOpts, 3)
	assert.Equal(t, beopmang.GetLawOptions{LawID: "law-primary", Name: "근로기준법", Grep: "신고 의무", Depth: 1}, law.gotOpts[0])
	assert.Equal(t, beopmang.GetLawOptions{LawID: "law-primary", Name: "근로기준법", Article: "1", Depth: 0}, law.gotOpts[1])
	assert.Equal(t, beopmang.GetLawOptions{LawID: "law-primary", Name: "근로기준법", Article: "2", Depth: 0}, law.gotOpts[2])
}

func TestProviderBuildContext_MergesRawSearchAndResolverResults(t *testing.T) {
	t.Parallel()

	law := &mockLawClient{
		searchResultsByQuery: map[string][]beopmang.SearchResult{
			"불법행위":  {{LawID: "law-civil", LawName: "민법"}},
			"국가배상법": {{LawID: "law-state", LawName: "국가배상법"}},
		},
		getLawResults: [][]beopmang.Article{
			{{LawID: "law-civil", LawName: "민법", Label: "제750조", FullText: "제750조"}},
			{{LawID: "law-civil", LawName: "민법", Label: "제750조", FullText: "민법 불법행위 책임"}},
			{{LawID: "law-state", LawName: "국가배상법", Label: "제2조", FullText: "제2조"}},
			{{LawID: "law-state", LawName: "국가배상법", Label: "제2조", FullText: "국가배상 요건"}},
		},
	}

	provider := lawbot.NewProvider(law, 30, 3, slog.Default())
	provider.SetResolver(staticResolver{resolved: []string{"국가배상법"}})

	plan := lawbot.DefaultRetrievalPlan("불법행위")

	got, err := provider.BuildContext(t.Context(), &plan)
	require.NoError(t, err)

	assert.Contains(t, got, `law="민법"`)
	assert.Contains(t, got, `law="국가배상법"`)
	assert.Equal(t, []string{"불법행위", "국가배상법"}, law.gotQueries)
}

func TestProviderBuildContext_NoResultsReturnsEmpty(t *testing.T) {
	t.Parallel()

	provider := lawbot.NewProvider(&mockLawClient{}, 30, 3, slog.Default())

	plan := lawbot.DefaultRetrievalPlan("존재하지 않는 법령")

	got, err := provider.BuildContext(t.Context(), &plan)
	require.NoError(t, err)
	assert.Empty(t, got)
}

type mockLawClient struct {
	mu sync.Mutex

	searchResults        []beopmang.SearchResult
	searchResultsByQuery map[string][]beopmang.SearchResult
	searchErr            error
	gotQueries           []string

	getLawResults      [][]beopmang.Article
	getLawErrs         []error
	getLawResultsByKey map[string][]beopmang.Article
	getLawErrsByKey    map[string]error
	gotOpts            []beopmang.GetLawOptions

	overviewResult *beopmang.OverviewResult
	overviewErr    error
	overviewCalls  int

	searchCasesResults []beopmang.CaseSearchResult
	searchCasesErr     error
	gotSearchCasesOpts *beopmang.SearchCasesOptions

	getCaseResults map[string]*beopmang.CaseDetail
	getCaseErrs    map[string]error
	getCaseCalls   int
}

type staticResolver struct {
	resolved []string
}

func (r staticResolver) Resolve(string) []string {
	return append([]string(nil), r.resolved...)
}

func (m *mockLawClient) Search(_ context.Context, query string) ([]beopmang.SearchResult, error) {
	m.mu.Lock()
	m.gotQueries = append(m.gotQueries, query)

	searchErr := m.searchErr
	resultsByQuery, ok := m.searchResultsByQuery[query]
	searchResults := m.searchResults

	m.mu.Unlock()

	if searchErr != nil {
		return nil, searchErr
	}

	if ok {
		return resultsByQuery, nil
	}

	return searchResults, nil
}

func (m *mockLawClient) GetLaw(_ context.Context, opts beopmang.GetLawOptions) ([]beopmang.Article, error) {
	m.mu.Lock()
	idx := len(m.gotOpts)

	m.gotOpts = append(m.gotOpts, opts)
	if err, ok := m.getLawErrsByKey[m.getLawKey(opts)]; ok && err != nil {
		m.mu.Unlock()

		return nil, err
	}

	if results, ok := m.getLawResultsByKey[m.getLawKey(opts)]; ok {
		m.mu.Unlock()

		return results, nil
	}

	var err error

	if idx < len(m.getLawErrs) {
		err = m.getLawErrs[idx]
	}

	var results []beopmang.Article

	if idx < len(m.getLawResults) {
		results = m.getLawResults[idx]
	}

	m.mu.Unlock()

	if err != nil {
		return nil, err
	}

	return results, nil
}

func (m *mockLawClient) SearchCases(_ context.Context, opts beopmang.SearchCasesOptions) ([]beopmang.CaseSearchResult, error) {
	copied := opts

	m.mu.Lock()
	m.gotSearchCasesOpts = &copied

	searchCasesErr := m.searchCasesErr
	searchCasesResults := m.searchCasesResults

	m.mu.Unlock()

	if searchCasesErr != nil {
		return nil, searchCasesErr
	}

	return searchCasesResults, nil
}

func (m *mockLawClient) GetCase(_ context.Context, caseID string) (*beopmang.CaseDetail, error) {
	m.mu.Lock()
	m.getCaseCalls++

	err := m.getCaseErrs[caseID]
	detail := m.getCaseResults[caseID]

	m.mu.Unlock()

	if err != nil {
		return nil, err
	}

	if detail != nil {
		return detail, nil
	}

	//nolint:nilnil // 테스트 더블에서 결과 부재를 nil 포인터로 표현한다.
	return nil, nil
}

func (m *mockLawClient) Overview(_ context.Context, _ beopmang.OverviewOptions) (*beopmang.OverviewResult, error) {
	m.mu.Lock()
	m.overviewCalls++

	overviewErr := m.overviewErr
	overviewResult := m.overviewResult

	m.mu.Unlock()

	if overviewErr != nil {
		return nil, overviewErr
	}

	return overviewResult, nil
}

func (m *mockLawClient) getLawKey(opts beopmang.GetLawOptions) string {
	return strings.Join([]string{opts.LawID, opts.Name, opts.Article, opts.Grep, strconv.Itoa(opts.Depth)}, "|")
}

func TestProviderBuildContext_SearchError(t *testing.T) {
	t.Parallel()

	provider := lawbot.NewProvider(&mockLawClient{searchErr: errors.New("network")}, 30, 3, slog.Default())

	plan := lawbot.DefaultRetrievalPlan("민법")

	_, err := provider.BuildContext(t.Context(), &plan)
	require.ErrorContains(t, err, "resolve law targets")
}
