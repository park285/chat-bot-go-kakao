package analytics

import (
	"math"
	"testing"
	"time"
)

const (
	testOpenAIProvider      = "openai"
	testLunaModel           = "gpt-6-luna"
	testTerraModel          = "gpt-5.6-terra"
	testSolModel            = "gpt-6.1-sol"
	testGenerationOperation = "generation"
	testSucceededOutcome    = "succeeded"
	testGlobalRegion        = "global"
)

const (
	testArgonModel   = "gemini-4-argon"
	testPriorityTier = "priority"
)

func TestEstimatePreservesCacheAndReasoningSubsets(t *testing.T) {
	observation := Observation{Provider: "vertex", Model: "gemini-3.8-flash", Region: testGlobalRegion, Operation: testGenerationOperation, StartedAt: time.Date(2026, time.September, 14, 0, 0, 0, 0, time.UTC), Outcome: testSucceededOutcome, Usage: Usage{Reported: true, Input: 1000, CachedInput: 200, Output: 100, ReasoningOutput: 70}}
	cost, complete, version := Estimate(observation)

	if cost == nil || *cost != 990000 || !complete || version != "vertex-global-2026-09-13" {
		t.Fatalf("estimate = %v, %v, %s", cost, complete, version)
	}

	observation.StartedAt = time.Date(2027, time.January, 1, 0, 0, 0, 0, time.UTC)
	cost, complete, version = Estimate(observation)

	if cost == nil || *cost != 1980000 || !complete || version != "vertex-global-2027-01-01" {
		t.Fatalf("new price = %v, %v, %s", cost, complete, version)
	}
}

func TestEstimateArgonStandardTokens(t *testing.T) {
	for _, tc := range []struct {
		name      string
		provider  Provider
		region    string
		startedAt time.Time
		want      int64
		version   string
	}{
		{"gemini api introductory", "gemini_api", "", time.Date(2026, time.November, 30, 23, 59, 59, 0, time.UTC), 2620000, "gemini-standard-2026-10-20"},
		{"gemini api standard", "gemini_api", "", time.Date(2026, time.December, 1, 0, 0, 0, 0, time.UTC), 5240000, "gemini-standard-2026-12-01"},
		{"vertex global standard", "vertex", testGlobalRegion, time.Date(2026, time.December, 1, 0, 0, 0, 0, time.UTC), 5240000, "gemini-standard-2026-12-01"},
	} {
		t.Run(tc.name, func(t *testing.T) {
			observation := Observation{Provider: tc.provider, Model: testArgonModel, Region: tc.region, Operation: testGenerationOperation, StartedAt: tc.startedAt, Outcome: testSucceededOutcome, Usage: Usage{Reported: true, Input: 1000, CachedInput: 200, Output: 100, ReasoningOutput: 70}}
			cost, complete, version := Estimate(observation)

			if cost == nil || *cost != tc.want || !complete || version != tc.version {
				t.Fatalf("estimate = %v, %v, %s; want %d, true, %s", cost, complete, version, tc.want, tc.version)
			}
		})
	}

	for _, observation := range []Observation{
		{Provider: "gemini_api", Model: testArgonModel, StartedAt: time.Date(2026, time.October, 19, 0, 0, 0, 0, time.UTC)},
		{Provider: "vertex", Model: testArgonModel, Region: "us-central1", StartedAt: time.Date(2026, time.October, 21, 0, 0, 0, 0, time.UTC)},
	} {
		observation.Operation, observation.Outcome, observation.Usage = testGenerationOperation, testSucceededOutcome, Usage{Reported: true, Input: 100}

		if cost, complete, version := Estimate(observation); cost != nil || complete || version != "unpriced" {
			t.Fatalf("unconfirmed argon price = %v, %v, %s", cost, complete, version)
		}
	}
}

func TestEstimateGemini4ObservedServiceTier(t *testing.T) {
	usage := Usage{Reported: true, Input: 1000, CachedInput: 200, Output: 100, ReasoningOutput: 70}

	for _, tc := range []struct {
		model     string
		tier      string
		startedAt time.Time
		cost      int64
		version   string
	}{
		{testArgonModel, "standard", time.Date(2026, time.November, 26, 0, 0, 0, 0, time.UTC), 2620000, "gemini-standard-2026-10-20"},
		{testArgonModel, testPriorityTier, time.Date(2026, time.November, 26, 0, 0, 0, 0, time.UTC), 4716000, "gemini-standard-2026-10-20-priority"},
		{testArgonModel, testPriorityTier, time.Date(2026, time.December, 1, 0, 0, 0, 0, time.UTC), 9432000, "gemini-standard-2026-12-01-priority"},
		{"gemini-4-neon", testPriorityTier, time.Date(2026, time.November, 26, 0, 0, 0, 0, time.UTC), 7074000, "gemini-standard-2026-11-18-priority"},
	} {
		observation := Observation{Provider: ProviderVertex, Model: tc.model, Region: testGlobalRegion, Operation: testGenerationOperation, StartedAt: tc.startedAt, Outcome: testSucceededOutcome, Usage: usage, Billing: Billing{ServiceTier: tc.tier}}

		if cost, complete, version := Estimate(observation); cost == nil || *cost != tc.cost || !complete || version != tc.version {
			t.Fatalf("%s %s %s price = %v, %v, %s; want %d, true, %s", tc.model, tc.tier, tc.startedAt, cost, complete, version, tc.cost, tc.version)
		}
	}

	for _, tier := range []string{"flex", "provisioned", "on_demand_future"} {
		observation := Observation{Provider: ProviderVertex, Model: testArgonModel, Region: testGlobalRegion, Operation: testGenerationOperation, StartedAt: time.Date(2026, time.November, 26, 0, 0, 0, 0, time.UTC), Outcome: testSucceededOutcome, Usage: usage, Billing: Billing{ServiceTier: tier}}

		if cost, complete, version := Estimate(observation); cost != nil || complete || version != "unpriced-tier" {
			t.Fatalf("%s price = %v, %v, %s; want unpriced-tier", tier, cost, complete, version)
		}
	}
}

func TestEstimateNeonStandardTokens(t *testing.T) {
	usage := Usage{Reported: true, Input: 1000, CachedInput: 200, Output: 100, ReasoningOutput: 70}

	for _, tc := range []struct {
		provider  Provider
		region    string
		startedAt time.Time
		priced    bool
	}{
		{ProviderGeminiAPI, "", time.Date(2026, time.November, 18, 0, 0, 0, 0, time.UTC), true},
		{ProviderGeminiAPI, "", time.Date(2026, time.December, 1, 0, 0, 0, 0, time.UTC), true},
		{ProviderVertex, testGlobalRegion, time.Date(2026, time.December, 1, 0, 0, 0, 0, time.UTC), true},
		{ProviderGeminiAPI, "", time.Date(2026, time.November, 17, 23, 59, 59, 0, time.UTC), false},
		{ProviderVertex, "us-central1", time.Date(2026, time.November, 19, 0, 0, 0, 0, time.UTC), false},
	} {
		observation := Observation{Provider: tc.provider, Model: "gemini-4-neon", Region: tc.region, Operation: testGenerationOperation, StartedAt: tc.startedAt, Outcome: testSucceededOutcome, Usage: usage}
		cost, complete, version := Estimate(observation)

		if !tc.priced {
			if cost != nil || complete || version != "unpriced" {
				t.Fatalf("%s %s neon price = %v, %v, %s; want unpriced", tc.provider, tc.startedAt, cost, complete, version)
			}

			continue
		}

		if cost == nil || *cost != 3930000 || !complete || version != "gemini-standard-2026-11-18" {
			t.Fatalf("%s %s neon price = %v, %v, %s; want 3930000, true, gemini-standard-2026-11-18", tc.provider, tc.startedAt, cost, complete, version)
		}
	}
}

func TestEstimateCarbonPricesOnlyGeminiAPI(t *testing.T) {
	usage := Usage{Reported: true, Input: 1000, CachedInput: 200, Output: 100, ReasoningOutput: 70}
	_, _, unpriced := Estimate(Observation{})

	for _, tc := range []struct {
		provider  Provider
		region    string
		startedAt time.Time
		want      int64
		version   string
	}{
		{ProviderGeminiAPI, "", time.Date(2026, time.November, 10, 0, 0, 0, 0, time.UTC), 2620000, "gemini-standard-2026-11-10"},
		{ProviderGeminiAPI, "", time.Date(2026, time.December, 1, 0, 0, 0, 0, time.UTC), 5240000, "gemini-standard-2026-12-01"},
		{ProviderGeminiAPI, "", time.Date(2026, time.November, 9, 23, 59, 59, 0, time.UTC), 0, ""},
		{ProviderVertex, testGlobalRegion, time.Date(2026, time.November, 11, 0, 0, 0, 0, time.UTC), 0, ""},
	} {
		observation := Observation{Provider: tc.provider, Model: "gemini-4-carbon", Region: tc.region, Operation: testGenerationOperation, StartedAt: tc.startedAt, Outcome: testSucceededOutcome, Usage: usage}
		cost, complete, version := Estimate(observation)

		if tc.want == 0 {
			if cost != nil || complete || version != unpriced {
				t.Fatalf("%s %s carbon price = %v, %v, %s; want unpriced", tc.provider, tc.startedAt, cost, complete, version)
			}

			continue
		}

		if cost == nil || *cost != tc.want || !complete || version != tc.version {
			t.Fatalf("%s %s carbon price = %v, %v, %s; want %d, true, %s", tc.provider, tc.startedAt, cost, complete, version, tc.want, tc.version)
		}
	}
}

func TestEstimateDoesNotInventMissingOrAdditionalCosts(t *testing.T) {
	base := Observation{Provider: "vertex", Model: "gemini-3.8-flash", Region: testGlobalRegion, Operation: testGenerationOperation, StartedAt: time.Date(2026, time.September, 14, 0, 0, 0, 0, time.UTC), Outcome: testSucceededOutcome, Usage: Usage{Reported: true, Input: 100}}

	for _, mutate := range []func(*Observation){
		func(o *Observation) { o.Provider = "openaicompat" },
		func(o *Observation) { o.Model = "unpriced-model" },
		func(o *Observation) { o.Usage.Reported = false },
		func(o *Observation) { o.Usage.CachedInput = 101 },
		func(o *Observation) { o.Usage.Input = math.MaxInt64 },
	} {
		observation := base
		mutate(&observation)

		if cost, complete, _ := Estimate(observation); cost != nil || complete {
			t.Fatalf("unpriced estimate = %v, %v", cost, complete)
		}
	}

	base.SearchRequests = 1
	if cost, complete, _ := Estimate(base); cost == nil || complete {
		t.Fatal("search must retain known token subtotal and unknown additional cost")
	}
}

func TestEstimateOpenAIStandardTokens(t *testing.T) {
	for _, tc := range []struct {
		name, model string
		input       int64
		cached      int64
		output      int64
		want        int64
		version     string
	}{
		{"luna cached and reasoning subsets", testLunaModel, 1000, 200, 100, 132000, "openai-standard-2026-09-22"},
		{"sol cached and reasoning subsets", testSolModel, 1000, 200, 100, 2620000, "openai-standard-2026-09-30"},
		{"luna context boundary", testLunaModel, 272000, 200, 100, 27232000, "openai-standard-2026-09-22"},
		{"luna long context", testLunaModel, 272001, 200, 100, 54439200, "openai-standard-2026-09-22"},
		{"sol long context", testSolModel, 272001, 200, 100, 1088744000, "openai-standard-2026-09-30"},
		{"all cached input", testSolModel, 1000, 1000, 0, 100000, "openai-standard-2026-09-30"},
		{"reported zero usage", testSolModel, 0, 0, 0, 0, "openai-standard-2026-09-30"},
	} {
		t.Run(tc.name, func(t *testing.T) {
			observation := Observation{Provider: testOpenAIProvider, Model: tc.model, Operation: testGenerationOperation, StartedAt: time.Date(2026, time.September, 30, 0, 0, 0, 0, time.UTC), Outcome: testSucceededOutcome, Usage: Usage{Reported: true, Input: tc.input, CachedInput: tc.cached, Output: tc.output, ReasoningOutput: tc.output}}
			cost, complete, version := Estimate(observation)

			if cost == nil || *cost != tc.want || !complete || version != tc.version {
				t.Fatalf("estimate = %v, %v, %s; want %d, true, %s", cost, complete, version, tc.want, tc.version)
			}
		})
	}
}

func TestEstimateOpenAIPreservesUnknownCosts(t *testing.T) {
	base := Observation{Provider: testOpenAIProvider, Model: testSolModel, Operation: testGenerationOperation, StartedAt: time.Date(2026, time.September, 30, 0, 0, 0, 0, time.UTC), Outcome: testSucceededOutcome, Usage: Usage{Reported: true, Input: 1000}}

	for _, tc := range []struct {
		name   string
		mutate func(*Observation)
	}{
		{"unknown upstream", func(o *Observation) { o.Provider = "openai_compatible" }},
		{"unknown model", func(o *Observation) { o.Model = "gpt-6.1-sol-unknown" }},
		{"regional pricing", func(o *Observation) { o.Region = "eu" }},
		{"before verified pricing", func(o *Observation) { o.StartedAt = o.StartedAt.Add(-time.Second) }},
		{"missing usage", func(o *Observation) { o.Usage.Reported = false }},
		{"invalid cache write subset", func(o *Observation) { o.Usage.CacheWrite = 1001 }},
		{"invalid cached subset", func(o *Observation) { o.Usage.CachedInput = 1001 }},
		{"overflow", func(o *Observation) { o.Usage.Input = math.MaxInt64 }},
	} {
		t.Run(tc.name, func(t *testing.T) {
			observation := base
			tc.mutate(&observation)

			if cost, complete, _ := Estimate(observation); cost != nil || complete {
				t.Fatalf("unknown estimate = %v, %v", cost, complete)
			}
		})
	}

	for _, withSearch := range []bool{false, true} {
		observation := base

		observation.AdditionalCostUnknown = true

		if withSearch {
			observation.SearchRequests = 2
		}

		if cost, complete, _ := Estimate(observation); cost == nil || *cost != 2000000 || complete {
			t.Fatalf("partial estimate = %v, %v", cost, complete)
		}
	}
}

func TestEstimateOpenAICacheWriteInputRates(t *testing.T) {
	for _, tc := range []struct {
		name, model string
		input       int64
		cached      int64
		write       int64
		output      int64
		want        int64
	}{
		{"luna mixed cache", testLunaModel, 1000, 200, 300, 100, 139500},
		{"sol mixed cache", testSolModel, 1000, 200, 300, 100, 2770000},
		{"terra historical mixed cache", testTerraModel, 1000, 200, 300, 100, 2990000},
		{"luna long context writes", testLunaModel, 272001, 200, 300, 100, 54454200},
		{"sol long context writes", testSolModel, 272001, 200, 300, 100, 1089044000},
		{"all cache writes", testSolModel, 1000, 0, 1000, 0, 2500000},
		{"recent stream with cache writes", testLunaModel, 75897, 0, 6166, 8277, 11882350},
	} {
		t.Run(tc.name, func(t *testing.T) {
			observation := Observation{Provider: testOpenAIProvider, Model: tc.model, Operation: testGenerationOperation, StartedAt: time.Date(2026, time.September, 30, 0, 0, 0, 0, time.UTC), Outcome: testSucceededOutcome, Usage: Usage{Reported: true, Input: tc.input, CachedInput: tc.cached, CacheWrite: tc.write, Output: tc.output, ReasoningOutput: tc.output}}
			cost, complete, _ := Estimate(observation)

			if cost == nil || *cost != tc.want || !complete {
				t.Fatalf("estimate = %v, %v; want %d, true", cost, complete, tc.want)
			}
		})
	}
}

func TestEstimateUsesBillableSearchActionsAndActualTier(t *testing.T) {
	base := Observation{Provider: testOpenAIProvider, Model: testSolModel, Operation: testGenerationOperation, StartedAt: time.Date(2026, time.September, 30, 0, 0, 0, 0, time.UTC), Outcome: testSucceededOutcome, Usage: Usage{Reported: true, Input: 1000, CachedInput: 200, CacheWrite: 300, Output: 100}, SearchRequests: 4}

	for _, tc := range []struct {
		name, tier string
		billable   *int64
		unknown    bool
		want       int64
		complete   bool
	}{
		{"two searches and two page operations", "default", new(int64(2)), false, 22770000, true},
		{"page operations only", "default", new(int64(0)), false, 2770000, true},
		{"fast token rates retain fixed search fee", testPriorityTier, new(int64(2)), false, 25540000, true},
		{"flex token rates retain fixed search fee", "flex", new(int64(2)), false, 21385000, true},
		{"historical action types unknown", "", nil, false, 2770000, false},
		{"another tool remains unknown", "default", new(int64(2)), true, 22770000, false},
	} {
		t.Run(tc.name, func(t *testing.T) {
			observation := base

			observation.Billing = Billing{ServiceTier: tc.tier, BillableSearchRequests: tc.billable}
			observation.AdditionalCostUnknown = tc.unknown

			cost, complete, _ := Estimate(observation)
			if cost == nil || *cost != tc.want || complete != tc.complete {
				t.Fatalf("estimate = %v, %v; want %d, %v", cost, complete, tc.want, tc.complete)
			}
		})
	}
}

func TestWindowBounds(t *testing.T) {
	now := time.Date(2026, time.September, 14, 12, 34, 56, 0, time.UTC)

	for _, value := range []string{"24h", "7d", "30d"} {
		from, bucket, err := Window(value, now)
		if err != nil || from.After(now) || now.Sub(from)/bucket > 288 {
			t.Fatalf("invalid window %s", value)
		}
	}

	if _, _, err := Window("all", now); err == nil {
		t.Fatal("unbounded period accepted")
	}
}

func TestLatestTokenPriceUsesEffectiveWindowRegardlessOfOrder(t *testing.T) {
	first := time.Date(2026, time.September, 1, 0, 0, 0, 0, time.UTC)
	next := first.Add(24 * time.Hour)
	prices := []tokenPrice{
		{Model: testLunaModel, Since: next, Version: "new"},
		{Model: testSolModel, Since: next, Version: "other"},
		{Model: testLunaModel, Since: first, Version: "old"},
	}

	for _, tc := range []struct {
		at   time.Time
		want string
	}{
		{first.Add(-time.Nanosecond), ""},
		{first, "old"},
		{next.Add(-time.Nanosecond), "old"},
		{next, "new"},
		{next.Add(time.Hour), "new"},
	} {
		price := latestTokenPrice(prices, testLunaModel, tc.at)
		if tc.want == "" {
			if price != nil {
				t.Fatal("price applied before first effective date")
			}
		} else if price == nil || price.Version != tc.want {
			t.Fatalf("price at %s = %+v, want %s", tc.at, price, tc.want)
		}
	}

	if price := latestTokenPrice(prices, "unknown", next); price != nil {
		t.Fatal("another model's price selected")
	}
}
