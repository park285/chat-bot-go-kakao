package lawbot_test

import (
	"context"
	"fmt"
	"log/slog"
	"testing"

	"github.com/stretchr/testify/assert"
	"github.com/stretchr/testify/require"

	"github.com/kapu/chat-bot-go-kakao/internal/beopmang"
	"github.com/kapu/chat-bot-go-kakao/internal/lawbot"
)

// CancelAfterGetLaw/CancelAfterGetCase 번째 호출 후 context를 취소한다.
type contextAwareLawClient struct {
	searchResultsByQuery map[string][]beopmang.SearchResult
	getLawResults        [][]beopmang.Article
	searchCasesResults   []beopmang.CaseSearchResult
	getCaseResults       map[string]*beopmang.CaseDetail

	getLawCalls  int
	getCaseCalls int

	cancelAfterGetLaw  int
	cancelAfterGetCase int
	cancel             context.CancelFunc
}

func (m *contextAwareLawClient) Search(ctx context.Context, query string) ([]beopmang.SearchResult, error) {
	if err := ctx.Err(); err != nil {
		return nil, fmt.Errorf("search: %w", err)
	}

	if results, ok := m.searchResultsByQuery[query]; ok {
		return results, nil
	}

	return nil, nil
}

func (m *contextAwareLawClient) GetLaw(ctx context.Context, _ beopmang.GetLawOptions) ([]beopmang.Article, error) {
	idx := m.getLawCalls
	m.getLawCalls++

	if err := ctx.Err(); err != nil {
		return nil, fmt.Errorf("get law: %w", err)
	}

	if m.cancel != nil && m.cancelAfterGetLaw > 0 && m.getLawCalls >= m.cancelAfterGetLaw {
		m.cancel()
	}

	if idx < len(m.getLawResults) {
		return m.getLawResults[idx], nil
	}

	return nil, nil
}

func (m *contextAwareLawClient) SearchCases(ctx context.Context, _ beopmang.SearchCasesOptions) ([]beopmang.CaseSearchResult, error) {
	if err := ctx.Err(); err != nil {
		return nil, fmt.Errorf("search cases: %w", err)
	}

	return m.searchCasesResults, nil
}

func (m *contextAwareLawClient) GetCase(ctx context.Context, caseID string) (*beopmang.CaseDetail, error) {
	m.getCaseCalls++

	if err := ctx.Err(); err != nil {
		return nil, fmt.Errorf("get case: %w", err)
	}

	if m.cancel != nil && m.cancelAfterGetCase > 0 && m.getCaseCalls >= m.cancelAfterGetCase {
		m.cancel()
	}

	if detail, ok := m.getCaseResults[caseID]; ok {
		return detail, nil
	}

	//nolint:nilnil // 테스트 더블에서 결과 부재를 nil 포인터로 표현한다.
	return nil, nil
}

func (m *contextAwareLawClient) Overview(ctx context.Context, _ beopmang.OverviewOptions) (*beopmang.OverviewResult, error) {
	if err := ctx.Err(); err != nil {
		return nil, fmt.Errorf("overview: %w", err)
	}

	//nolint:nilnil // 테스트 더블에서 결과 부재를 nil 포인터로 표현한다.
	return nil, nil
}

func TestBuildContext_CancelledContextStopsRelatedCollection(t *testing.T) {
	t.Parallel()

	ctx, cancel := context.WithCancel(t.Context())

	law := &contextAwareLawClient{
		searchResultsByQuery: map[string][]beopmang.SearchResult{
			"근로기준법":       {{LawID: "law-1", LawName: "근로기준법"}},
			"노동위원회법":      {{LawID: "law-2", LawName: "노동위원회법"}},
			"근로자퇴직급여 보장법": {{LawID: "law-3", LawName: "근로자퇴직급여 보장법"}},
		},
		getLawResults: [][]beopmang.Article{
			{{LawID: "law-1", Label: "제27조", FullText: "해고는 서면 통지해야 한다."}},
		},
		cancelAfterGetLaw: 1,
		cancel:            cancel,
	}

	provider := lawbot.NewProvider(law, 30, 3, slog.Default())

	got, err := provider.BuildContext(ctx, lawbot.RetrievalPlan{
		Mode:          lawbot.RetrievalModeLawGrep,
		Primary:       "근로기준법",
		Related:       []string{"노동위원회법", "근로자퇴직급여 보장법"},
		Search:        "부당해고 서면통지",
		CaseMode:      lawbot.CaseModeSummary,
		OriginalQuery: "부당해고 서면통지",
	})
	require.NoError(t, err)
	assert.Contains(t, got, "해고는 서면 통지해야 한다.")
	assert.Equal(t, 1, law.getLawCalls)
}

func TestBuildContext_CancelledContextStopsCaseDetailFanout(t *testing.T) {
	t.Parallel()

	ctx, cancel := context.WithCancel(t.Context())

	law := &contextAwareLawClient{
		searchResultsByQuery: map[string][]beopmang.SearchResult{
			"민법": {{LawID: "law-1", LawName: "민법"}},
		},
		getLawResults: [][]beopmang.Article{
			{{LawID: "law-1", Label: "제750조", FullText: "제750조 내용"}},
		},
		searchCasesResults: []beopmang.CaseSearchResult{
			{PrecID: "case-1", CaseNo: "2025다1"},
			{PrecID: "case-2", CaseNo: "2025다2"},
		},
		getCaseResults: map[string]*beopmang.CaseDetail{
			"case-1": {PrecID: "case-1", CaseNo: "2025다1", Court: "대법원", CaseName: "A", Summary: "A", Reasoning: "A"},
		},
		cancelAfterGetCase: 1,
		cancel:             cancel,
	}

	provider := lawbot.NewProvider(law, 30, 3, slog.Default())

	got, err := provider.BuildContext(ctx, lawbot.RetrievalPlan{
		Mode:          lawbot.RetrievalModeLawGrep,
		Primary:       "민법",
		Search:        "불법행위",
		CaseMode:      lawbot.CaseModeDetail,
		OriginalQuery: "불법행위 책임 범위를 판례로 설명해 주세요",
	})
	require.NoError(t, err)
	assert.NotEmpty(t, got)
	assert.Equal(t, 1, law.getCaseCalls)
}
