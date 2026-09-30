package analytics

import (
	"math"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/storage/dbmigrate"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/dbtest"
)

func TestOpenAICostAggregationPreservesHistoricalObservationsIntegration(t *testing.T) {
	pool := dbtest.NewTempDB(t, dbtest.RequireDSN(t), t.Name())
	if err := dbmigrate.Apply(t.Context(), pool); err != nil {
		t.Fatal(err)
	}

	now := time.Date(2026, time.September, 30, 12, 0, 0, 0, time.UTC)
	repo := NewRepository(pool, nil)

	repo.now = func() time.Time { return now }

	seedOpenAIPricingObservations(t, repo, now)

	value, err := repo.Read(t.Context(), "24h")
	if err != nil {
		t.Fatal(err)
	}

	// 확인된 네 호출의 토큰 비용만 합산하고 검색이 있는 두 건은 부분 비용을 유지합니다.
	if value.Calls.Count != 9 || value.Calls.CostComplete != 2 || value.Calls.EstimatedCostUSD == nil || *value.Calls.EstimatedCostUSD != "1.1459427000000000" || value.Calls.SearchRequests != 3 {
		t.Fatalf("calls = %+v", value.Calls)
	}

	if len(value.Series) != 1 || value.Series[0].Metrics.EstimatedCostUSD == nil || *value.Series[0].Metrics.EstimatedCostUSD != *value.Calls.EstimatedCostUSD {
		t.Fatalf("series = %+v", value.Series)
	}

	var historicalUnpriced int

	if err := pool.QueryRow(t.Context(), "SELECT count(*) FROM admin_ai_observations WHERE estimated_cost_nanousd IS NULL AND price_version = 'unpriced'").Scan(&historicalUnpriced); err != nil || historicalUnpriced != 8 {
		t.Fatalf("historical rows changed: count=%d error=%v", historicalUnpriced, err)
	}
}

func seedOpenAIPricingObservations(t *testing.T, repo *Repository, now time.Time) {
	t.Helper()

	for _, tc := range []struct {
		model, provider, operation string
		usage                      Usage
		search                     int64
		historical                 bool
	}{
		{testLunaModel, testOpenAIProvider, testGenerationOperation, Usage{Reported: true, Input: 1000, CachedInput: 200, CacheWrite: 300, Output: 100, ReasoningOutput: 70}, 0, true},
		{testLunaModel, testOpenAIProvider, "generation_stream", Usage{Reported: true, Input: 272001, CachedInput: 200, Output: 100}, 2, true},
		{testSolModel, testOpenAIProvider, testGenerationOperation, Usage{Reported: true, Input: 1000, CachedInput: 200, Output: 100}, 0, false},
		{testSolModel, testOpenAIProvider, "generation_stream", Usage{Reported: true, Input: 272001, CachedInput: 200, Output: 100}, 1, true},
		{testLunaModel, testOpenAIProvider, testGenerationOperation, Usage{}, 0, true},
		{testLunaModel, "openai_compatible", testGenerationOperation, Usage{Reported: true, Input: 1000}, 0, true},
		{testLunaModel, testOpenAIProvider, "image_generation", Usage{Reported: true, Input: 1000}, 0, true},
		{testLunaModel, testOpenAIProvider, testGenerationOperation, Usage{Reported: true, Input: 1000, CacheWrite: 1001}, 0, true},
		{testLunaModel, testOpenAIProvider, testGenerationOperation, Usage{Reported: true, Input: math.MaxInt64/200 + 1}, 0, true},
	} {
		observation := Start(tc.provider, tc.model, "", tc.operation)

		observation.StartedAt = now.Add(-time.Hour)
		observation.Outcome = testSucceededOutcome
		observation.Usage = tc.usage
		observation.SearchRequests = tc.search
		observation.AdditionalCostUnknown = tc.operation == "image_generation"
		repo.persist(t.Context(), observation)

		if tc.historical {
			if _, err := repo.pool.Exec(t.Context(), "UPDATE admin_ai_observations SET estimated_cost_nanousd = NULL, cost_complete = false, price_version = 'unpriced' WHERE id = $1", observation.ID); err != nil {
				t.Fatal(err)
			}
		}
	}
}
