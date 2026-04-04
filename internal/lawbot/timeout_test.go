package lawbot_test

import (
	"context"
	"fmt"
	"log/slog"
	"strings"
	"sync"
	"sync/atomic"
	"testing"
	"time"

	"github.com/stretchr/testify/assert"
	"github.com/stretchr/testify/require"

	"github.com/kapu/chat-bot-go-kakao/internal/beopmang"
	"github.com/kapu/chat-bot-go-kakao/internal/lawbot"
)

// CancelAfterGetLaw/CancelAfterGetCase 번째 호출 후 context를 취소한다.
type contextAwareLawClient struct {
	mu                   sync.Mutex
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
	m.mu.Lock()
	idx := m.getLawCalls
	m.getLawCalls++

	cancel := m.cancel
	cancelAfterGetLaw := m.cancelAfterGetLaw
	results := m.getLawResults
	currentCalls := m.getLawCalls

	m.mu.Unlock()

	if err := ctx.Err(); err != nil {
		return nil, fmt.Errorf("get law: %w", err)
	}

	if cancel != nil && cancelAfterGetLaw > 0 && currentCalls >= cancelAfterGetLaw {
		cancel()
	}

	if idx < len(results) {
		return results[idx], nil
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
	m.mu.Lock()
	m.getCaseCalls++

	cancel := m.cancel
	cancelAfterGetCase := m.cancelAfterGetCase
	currentCalls := m.getCaseCalls
	detail := m.getCaseResults[caseID]

	m.mu.Unlock()

	if err := ctx.Err(); err != nil {
		return nil, fmt.Errorf("get case: %w", err)
	}

	if cancel != nil && cancelAfterGetCase > 0 && currentCalls >= cancelAfterGetCase {
		cancel()
	}

	if detail != nil {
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

type delayedConcurrentLawClient struct {
	searchResultsByQuery map[string][]beopmang.SearchResult
	getLawDelay          time.Duration
	searchCasesDelay     time.Duration
	getLawResults        map[string][]beopmang.Article
	searchCasesResults   []beopmang.CaseSearchResult
	getLawCalls          atomic.Int32
	searchCasesCalls     atomic.Int32
}

func (m *delayedConcurrentLawClient) Search(ctx context.Context, query string) ([]beopmang.SearchResult, error) {
	if err := ctx.Err(); err != nil {
		return nil, fmt.Errorf("search: %w", err)
	}

	return m.searchResultsByQuery[query], nil
}

func (m *delayedConcurrentLawClient) GetLaw(ctx context.Context, opts beopmang.GetLawOptions) ([]beopmang.Article, error) {
	m.getLawCalls.Add(1)

	select {
	case <-ctx.Done():
		return nil, fmt.Errorf("get law: %w", ctx.Err())
	case <-time.After(m.getLawDelay):
	}

	return m.getLawResults[m.getLawKey(opts)], nil
}

func (m *delayedConcurrentLawClient) SearchCases(ctx context.Context, _ beopmang.SearchCasesOptions) ([]beopmang.CaseSearchResult, error) {
	m.searchCasesCalls.Add(1)

	select {
	case <-ctx.Done():
		return nil, fmt.Errorf("search cases: %w", ctx.Err())
	case <-time.After(m.searchCasesDelay):
	}

	return m.searchCasesResults, nil
}

func (m *delayedConcurrentLawClient) GetCase(context.Context, string) (*beopmang.CaseDetail, error) {
	//nolint:nilnil // 테스트 더블에서 결과 부재를 nil 포인터로 표현한다.
	return nil, nil
}

func (m *delayedConcurrentLawClient) Overview(context.Context, beopmang.OverviewOptions) (*beopmang.OverviewResult, error) {
	//nolint:nilnil // 테스트 더블에서 결과 부재를 nil 포인터로 표현한다.
	return nil, nil
}

func (m *delayedConcurrentLawClient) getLawKey(opts beopmang.GetLawOptions) string {
	parts := []string{opts.LawID, opts.Name, opts.Article, opts.Grep, fmt.Sprintf("%d", opts.Depth)}

	return strings.Join(parts, "|")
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
	assert.GreaterOrEqual(t, law.getLawCalls, 1)
	assert.LessOrEqual(t, law.getLawCalls, 3)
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

func TestBuildContext_ParallelizesRelatedStatutesAndCases(t *testing.T) {
	t.Parallel()

	ctx, cancel := context.WithTimeout(t.Context(), 180*time.Millisecond)
	defer cancel()

	law := &delayedConcurrentLawClient{
		searchResultsByQuery: map[string][]beopmang.SearchResult{
			"근로기준법":       {{LawID: "law-primary", LawName: "근로기준법"}},
			"노동위원회법":      {{LawID: "law-related-1", LawName: "노동위원회법"}},
			"근로자퇴직급여 보장법": {{LawID: "law-related-2", LawName: "근로자퇴직급여 보장법"}},
		},
		getLawDelay:      100 * time.Millisecond,
		searchCasesDelay: 100 * time.Millisecond,
		getLawResults: map[string][]beopmang.Article{
			"law-primary|근로기준법||부당해고 서면통지|1":         {{LawID: "law-primary", LawName: "근로기준법", Label: "서면통지", FullText: "근로기준법 관련 내용"}},
			"law-related-1|노동위원회법||부당해고 서면통지|1":      {{LawID: "law-related-1", LawName: "노동위원회법", Label: "구제신청", FullText: "노동위원회법 관련 내용"}},
			"law-related-2|근로자퇴직급여 보장법||부당해고 서면통지|1": {{LawID: "law-related-2", LawName: "근로자퇴직급여 보장법", Label: "퇴직급여", FullText: "근로자퇴직급여 보장법 관련 내용"}},
		},
		searchCasesResults: []beopmang.CaseSearchResult{{PrecID: "case-1", CaseNo: "2024두12345", CaseName: "부당해고", Summary: "판례 요약", DecisionDate: "2024-05-01"}},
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
	assert.Contains(t, got, `law="근로기준법"`)
	assert.Contains(t, got, `law="노동위원회법"`)
	assert.Contains(t, got, `law="근로자퇴직급여 보장법"`)
	assert.Contains(t, got, "판례 요약")
	assert.Equal(t, int32(3), law.getLawCalls.Load())
	assert.Equal(t, int32(1), law.searchCasesCalls.Load())
}

func TestBuildContext_CaseSearchTimeoutBecomesVisibleWhenNothingElseSucceeds(t *testing.T) {
	t.Parallel()

	ctx, cancel := context.WithTimeout(t.Context(), 40*time.Millisecond)
	defer cancel()

	law := &delayedConcurrentLawClient{
		searchResultsByQuery: map[string][]beopmang.SearchResult{
			"민법": {{LawID: "law-primary", LawName: "민법"}},
		},
		getLawDelay:      10 * time.Millisecond,
		searchCasesDelay: 80 * time.Millisecond,
	}

	provider := lawbot.NewProvider(law, 30, 3, slog.Default())

	_, err := provider.BuildContext(ctx, lawbot.RetrievalPlan{
		Mode:          lawbot.RetrievalModeLawGrep,
		Primary:       "민법",
		Search:        "불법행위",
		CaseMode:      lawbot.CaseModeSummary,
		OriginalQuery: "불법행위 판례를 알려줘",
	})
	require.Error(t, err)
	require.ErrorIs(t, err, context.DeadlineExceeded)
	assert.Equal(t, int32(1), law.searchCasesCalls.Load())
}
