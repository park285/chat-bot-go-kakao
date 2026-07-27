package lawbot_test

import (
	"context"
	"errors"
	"log/slog"
	"strconv"
	"strings"
	"testing"

	"github.com/stretchr/testify/require"

	"github.com/kapu/chat-bot-go-kakao/internal/integrations/beopmang"
	"github.com/kapu/chat-bot-go-kakao/internal/law/lawbot"
)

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
