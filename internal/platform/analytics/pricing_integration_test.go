package analytics

import (
	jsonv2 "encoding/json/v2"
	"math"
	"math/big"
	"testing"
	"time"

	"github.com/park285/shared-go/postgres/pgxdb"

	"github.com/kapu/chat-bot-go-kakao/internal/storage/dbmigrate"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/dbtest"
)

func TestOpenAICostAggregationPreservesHistoricalObservationsIntegration(t *testing.T) {
	pool := dbtest.NewTempDB(t, dbtest.RequireDSN(t), t.Name())
	if err := dbmigrate.Apply(t.Context(), pool, pool.Config().ConnConfig.User); err != nil {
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

func TestBillingReceiptPersistenceAndHistoricalTerraRecalculationIntegration(t *testing.T) {
	pool := dbtest.NewTempDB(t, dbtest.RequireDSN(t), t.Name())
	if err := dbmigrate.Apply(t.Context(), pool, pool.Config().ConnConfig.User); err != nil {
		t.Fatal(err)
	}

	now := time.Date(2026, time.September, 30, 12, 0, 0, 0, time.UTC)
	repo := NewRepository(pool, nil)

	repo.now = func() time.Time { return now }

	terra := Start(testOpenAIProvider, testTerraModel, "", testGenerationOperation)

	terra.StartedAt = now.Add(-15 * 24 * time.Hour)
	terra.Outcome = testSucceededOutcome
	terra.Usage = Usage{Reported: true, Input: 1000, CachedInput: 200, CacheWrite: 300, Output: 100}
	repo.persist(t.Context(), terra)

	if _, err := pool.Exec(t.Context(), "UPDATE admin_ai_observations SET estimated_cost_nanousd = NULL, cost_complete = false, price_version = 'unpriced' WHERE id = $1", terra.ID); err != nil {
		t.Fatal(err)
	}

	sol := Start(testOpenAIProvider, testSolModel, "", testGenerationOperation)

	sol.StartedAt = now.Add(-time.Hour)
	sol.Outcome = testSucceededOutcome
	sol.Usage = terra.Usage
	sol.SearchRequests = 4
	sol.Billing = Billing{ServiceTier: testPriorityTier, BillableSearchRequests: new(int64(2))}
	repo.persist(t.Context(), sol)

	var tier string

	var searches, cost int64

	if err := pool.QueryRow(t.Context(), "SELECT billing->>'service_tier', (billing->>'billable_search_requests')::bigint, estimated_cost_nanousd FROM admin_ai_observations WHERE id = $1", sol.ID).Scan(&tier, &searches, &cost); err != nil || tier != testPriorityTier || searches != 2 || cost != 25540000 {
		t.Fatalf("stored billing = %s, %d, %d, %v", tier, searches, cost, err)
	}

	value, err := repo.Read(t.Context(), "30d")
	if err != nil || value.Calls.EstimatedCostUSD == nil || value.Calls.CostComplete != 2 {
		t.Fatalf("billing snapshot = %+v, %v", value.Calls, err)
	}

	amount, ok := new(big.Rat).SetString(*value.Calls.EstimatedCostUSD)
	if !ok || amount.Cmp(big.NewRat(2853, 100000)) != 0 {
		t.Fatalf("billing sum = %s, want 0.02853", *value.Calls.EstimatedCostUSD)
	}

	var unchanged bool

	if err := pool.QueryRow(t.Context(), "SELECT estimated_cost_nanousd IS NULL FROM admin_ai_observations WHERE id = $1", terra.ID).Scan(&unchanged); err != nil || !unchanged {
		t.Fatalf("historical row mutated: %v, %v", unchanged, err)
	}
}

func seedOpenAIPricingObservations(t *testing.T, repo *Repository, now time.Time) {
	t.Helper()

	for _, tc := range []struct {
		model      string
		provider   Provider
		operation  string
		usage      Usage
		search     int64
		historical bool
	}{
		{testLunaModel, testOpenAIProvider, testGenerationOperation, Usage{Reported: true, Input: 1000, CachedInput: 200, CacheWrite: 300, Output: 100, ReasoningOutput: 70}, 0, true},
		{testLunaModel, testOpenAIProvider, testGenerationOperation, Usage{Reported: true, Input: 272001, CachedInput: 200, Output: 100}, 2, true},
		{testSolModel, testOpenAIProvider, testGenerationOperation, Usage{Reported: true, Input: 1000, CachedInput: 200, Output: 100}, 0, false},
		{testSolModel, testOpenAIProvider, testGenerationOperation, Usage{Reported: true, Input: 272001, CachedInput: 200, Output: 100}, 1, true},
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

func TestHistoricalPricingWindowsDoNotDuplicateObservationsIntegration(t *testing.T) {
	pool := dbtest.NewTempDB(t, dbtest.RequireDSN(t), t.Name())
	if err := dbmigrate.Apply(t.Context(), pool, pool.Config().ConnConfig.User); err != nil {
		t.Fatal(err)
	}

	first := time.Date(2026, time.September, 1, 0, 0, 0, 0, time.UTC)
	next := first.Add(24 * time.Hour)
	repo := NewRepository(pool, nil)

	seedHistoricalPricingWindows(t, repo, first, next)

	prices, err := jsonv2.Marshal([]tokenPrice{
		{Model: testLunaModel, Since: next, Input: 20, LongContextAbove: math.MaxInt64, Version: "new"},
		{Model: testSolModel, Since: first, Input: 30, LongContextAbove: math.MaxInt64, Version: "other"},
		{Model: testLunaModel, Since: first, Input: 10, LongContextAbove: math.MaxInt64, Version: "old"},
	})
	if err != nil {
		t.Fatal(err)
	}

	var raw []byte

	if err := pgxdb.QueryRow(t.Context(), pool, readSQL, first.Add(-time.Hour), next.Add(2*time.Hour), int64(3600), string(prices)).Scan(&raw); err != nil {
		t.Fatal(err)
	}

	var snapshot Snapshot

	if err := jsonv2.Unmarshal(raw, &snapshot); err != nil {
		t.Fatal(err)
	}

	if snapshot.Calls.Count != 8 || snapshot.Calls.CostComplete != 5 || snapshot.Calls.EstimatedCostUSD == nil {
		t.Fatalf("calls = %+v", snapshot.Calls)
	}

	amount, ok := new(big.Rat).SetString(*snapshot.Calls.EstimatedCostUSD)
	if !ok || amount.Cmp(big.NewRat(90000123, 1000000000)) != 0 {
		t.Fatalf("cost = %s, want 0.090000123", *snapshot.Calls.EstimatedCostUSD)
	}

	assertPricingCardinality(t, &snapshot)

	var unpriced, saved int

	if err := pool.QueryRow(t.Context(), `SELECT count(*) FILTER (WHERE price_version='unpriced' AND estimated_cost_nanousd IS NULL), count(*) FILTER (WHERE price_version='saved-version' AND estimated_cost_nanousd=123) FROM admin_ai_observations`).Scan(&unpriced, &saved); err != nil || unpriced != 7 || saved != 1 {
		t.Fatalf("stored prices changed: unpriced=%d saved=%d error=%v", unpriced, saved, err)
	}
}

func seedHistoricalPricingWindows(t *testing.T, repo *Repository, first, next time.Time) {
	t.Helper()

	pool := repo.pool

	for _, tc := range []struct {
		at     time.Time
		model  string
		input  int64
		search int64
		saved  bool
	}{
		{first.Add(-time.Microsecond), testLunaModel, 1000000, 0, false},
		{first, testLunaModel, 1000000, 0, false},
		{next.Add(-time.Microsecond), testLunaModel, 1000000, 0, false},
		{next, testLunaModel, 1000000, 0, false},
		{next.Add(time.Hour), testLunaModel, 1000000, 1, false},
		{next, testSolModel, 1000000, 0, false},
		{next, testLunaModel, 1000000, 0, true},
		{next, testLunaModel, math.MaxInt64/20 + 1, 0, false},
	} {
		o := Start(testOpenAIProvider, tc.model, "", testGenerationOperation)

		o.StartedAt, o.Outcome = tc.at, testSucceededOutcome
		o.Usage = Usage{Reported: true, Input: tc.input}
		o.SearchRequests = tc.search
		repo.persist(t.Context(), o)

		var cost *int64

		version := "unpriced"

		if tc.saved {
			cost, version = new(int64(123)), "saved-version"
		}

		if _, err := pool.Exec(t.Context(), "UPDATE admin_ai_observations SET estimated_cost_nanousd=$2, cost_complete=$3, price_version=$4 WHERE id=$1", o.ID, cost, tc.saved, version); err != nil {
			t.Fatal(err)
		}
	}
}

func assertPricingCardinality(t *testing.T, snapshot *Snapshot) {
	t.Helper()

	var seriesCount, groupCount int64

	for i := range snapshot.Series {
		seriesCount += snapshot.Series[i].Metrics.Count
	}

	for i := range snapshot.Groups {
		groupCount += snapshot.Groups[i].Metrics.Count
	}

	if seriesCount != snapshot.Calls.Count || groupCount != snapshot.Calls.Count {
		t.Fatalf("summary/series/groups counts = %d/%d/%d", snapshot.Calls.Count, seriesCount, groupCount)
	}
}
