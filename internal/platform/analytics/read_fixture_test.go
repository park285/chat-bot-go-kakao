package analytics

import (
	"fmt"
	"math"
	"time"
)

type fixtureObservation struct {
	id           string
	provider     string
	model        string
	operation    string
	startedAt    int64
	durationMS   int64
	outcome      string
	reported     bool
	input        int64
	output       int64
	cachedInput  int64
	cacheWrite   int64
	reasoning    int64
	cost         *int64
	complete     bool
	priceVersion string
	search       int64
}

type readFixtureCase struct {
	name          string
	from          int64
	to            int64
	bucketSeconds int64
}

const (
	fixtureMinute = int64(time.Minute / time.Millisecond)
	fixtureHour   = 60 * fixtureMinute
	fixtureDay    = 24 * fixtureHour
)

var readFixtureBase = time.Date(2026, time.October, 1, 0, 0, 0, 0, time.UTC).UnixMilli()

func readFixturePrices() []tokenPrice {
	base := time.UnixMilli(readFixtureBase).UTC()

	return []tokenPrice{
		{Model: "gpt-6-luna", Since: base.Add(-10 * 24 * time.Hour), Input: 100, CachedInput: 10, CacheWrite: 125, Output: 501, LongContextAbove: 272000, Version: "luna-v1"},
		{Model: "gpt-6-luna", Since: base.Add(12 * time.Hour), Input: 300, CachedInput: 30, CacheWrite: 375, Output: 1501, LongContextAbove: 272000, Version: "luna-v2"},
		{Model: "gpt-6.1-sol", Since: base.Add(-24 * time.Hour), Input: 2000, CachedInput: 100, CacheWrite: 2500, Output: 10001, LongContextAbove: 272000, Version: "sol-v1"},
	}
}

func readFixtureCases() []readFixtureCase {
	return []readFixtureCase{
		{name: "day_5m", from: readFixtureBase, to: readFixtureBase + fixtureDay, bucketSeconds: 300},
		{name: "day_6h", from: readFixtureBase, to: readFixtureBase + fixtureDay, bucketSeconds: 21600},
		{name: "empty", from: readFixtureBase + 30*fixtureDay, to: readFixtureBase + 31*fixtureDay, bucketSeconds: 300},
		{name: "luna_boundary", from: readFixtureBase + 11*fixtureHour, to: readFixtureBase + 13*fixtureHour, bucketSeconds: 3600},
	}
}

type fixtureRows []fixtureObservation

func (rows *fixtureRows) add(o fixtureObservation) {
	o.id = fmt.Sprintf("00000000-0000-4000-8000-%012d", len(*rows))
	if o.outcome == "" {
		o.outcome = testSucceededOutcome
	}

	if o.priceVersion == "" {
		o.priceVersion = "unpriced"
	}

	*rows = append(*rows, o)
}

var fixtureOutcomes = []string{testSucceededOutcome, testSucceededOutcome, "failed", testSucceededOutcome, "canceled", testSucceededOutcome, "unknown"}

func readFixtureObservations() []fixtureObservation {
	rows := make(fixtureRows, 0, 64)

	rows.addVertex()
	rows.addOpenAI()
	rows.addRequests()
	rows.addSavedCosts()
	rows.addAverageAndOutsideWindow()

	return rows
}

func (rows *fixtureRows) addVertex() {
	for i := range 25 {
		o := fixtureObservation{
			provider: string(ProviderVertex), model: "gemini-3.8-flash", operation: testGenerationOperation,
			startedAt: readFixtureBase + int64(i)*7*fixtureMinute + 13000, durationMS: int64((i*37)%101 + 1),
			outcome: fixtureOutcomes[i%len(fixtureOutcomes)], priceVersion: "vertex-standard",
		}

		if i%5 != 0 {
			o.reported = true
			o.input, o.cachedInput, o.output, o.reasoning = int64(1000+i*17), int64(i*3), int64(100+i), int64(i)
		}

		if i%3 == 0 {
			o.cost, o.complete = new(int64(i*1000+7)), true
		}

		rows.add(o)
	}
}

func fixtureOpenAI(model, operation string, at, input, cached, write, output, search int64) fixtureObservation {
	return fixtureObservation{
		provider: string(ProviderOpenAI), model: model, operation: operation, startedAt: at, durationMS: 250, reported: true,
		input: input, cachedInput: cached, cacheWrite: write, output: output, search: search,
	}
}

func (rows *fixtureRows) addOpenAI() {
	rows.add(fixtureOpenAI("gpt-6-luna", testGenerationOperation, readFixtureBase+fixtureHour, 1000, 200, 300, 100, 0))
	rows.add(fixtureOpenAI("gpt-6-luna", testGenerationOperation, readFixtureBase+12*fixtureHour-1, 1000, 200, 300, 100, 0))
	rows.add(fixtureOpenAI("gpt-6-luna", testGenerationOperation, readFixtureBase+12*fixtureHour, 1000, 200, 300, 100, 0))
	rows.add(fixtureOpenAI("gpt-6-luna", "grounding", readFixtureBase+2*fixtureHour, 272001, 0, 0, 1, 0))
	rows.add(fixtureOpenAI("gpt-6-luna", "context_memory", readFixtureBase+3*fixtureHour, 272003, 1, 0, 3, 2))
	rows.add(fixtureOpenAI("gpt-6.1-sol", testGenerationOperation, readFixtureBase+4*fixtureHour, 272001, 200, 0, 1, 0))
	rows.add(fixtureOpenAI("gpt-6.1-sol", testGenerationOperation, readFixtureBase+5*fixtureHour, 1000, 200, 801, 100, 0))
	rows.add(fixtureOpenAI("gpt-6-luna", "image_generation", readFixtureBase+6*fixtureHour, 1000, 0, 0, 0, 0))
	rows.add(fixtureOpenAI("gpt-6-luna", testGenerationOperation, readFixtureBase+7*fixtureHour, math.MaxInt64/100+1, 0, 0, 0, 0))
	rows.add(fixtureOpenAI("gpt-unknown", testGenerationOperation, readFixtureBase+8*fixtureHour, 1000, 0, 0, 10, 0))

	unreported := fixtureOpenAI("gpt-6-luna", testGenerationOperation, readFixtureBase+9*fixtureHour, 0, 0, 0, 0, 0)

	unreported.reported = false
	rows.add(unreported)

	savedVersion := fixtureOpenAI("gpt-6-luna", testGenerationOperation, readFixtureBase+10*fixtureHour, 1000, 0, 0, 10, 0)

	savedVersion.priceVersion = "saved"
	rows.add(savedVersion)

	savedCost := fixtureOpenAI("gpt-6.1-sol", testGenerationOperation, readFixtureBase+10*fixtureHour+fixtureMinute, 1000, 0, 0, 10, 0)

	savedCost.cost, savedCost.complete, savedCost.priceVersion = new(int64(123)), true, "saved"
	rows.add(savedCost)
}

func (rows *fixtureRows) addRequests() {
	for i := range 7 {
		rows.add(fixtureObservation{
			provider: string(ProviderChatbot), model: "webhook", operation: "request",
			startedAt: readFixtureBase + int64(i)*3*fixtureHour + 59000, durationMS: int64(1000 + i*333),
			outcome: fixtureOutcomes[(i+2)%len(fixtureOutcomes)],
		})
	}
}

func (rows *fixtureRows) addSavedCosts() {
	for i, model := range []string{"Zeta-1", "alpha", "beta.1", "beta-2", "beta_3", "B"} {
		rows.add(fixtureObservation{
			provider: string(ProviderAnthropic), model: model, operation: testGenerationOperation,
			startedAt: readFixtureBase + 20*fixtureHour + int64(i)*fixtureMinute, durationMS: int64(10 * i),
			reported: true, input: 10, output: 1, cost: new(int64(i)), complete: true, priceVersion: "saved",
		})
	}

	for i, amount := range []int64{12345678901234, 1000000000, 999999999, 10000000000} {
		rows.add(fixtureObservation{
			provider: string(ProviderDeepSeek), model: fmt.Sprintf("cost-%d", i), operation: testGenerationOperation,
			startedAt: readFixtureBase + 21*fixtureHour, durationMS: 5, reported: true, input: 1,
			cost: new(amount), complete: true, priceVersion: "saved",
		})
	}
}

func (rows *fixtureRows) addAverageAndOutsideWindow() {
	for i, duration := range []int64{1, 2, 2, 2, 2, 2, 3, 3} {
		rows.add(fixtureObservation{
			provider: string(ProviderAnthropicCompatible), model: "avg-half", operation: testGenerationOperation,
			startedAt: readFixtureBase + 22*fixtureHour + int64(i)*fixtureMinute, durationMS: duration, priceVersion: "anthropic-standard",
		})
	}

	for _, at := range []int64{readFixtureBase - 1, readFixtureBase + fixtureDay, readFixtureBase - 40*fixtureDay} {
		rows.add(fixtureObservation{provider: string(ProviderVertex), model: "outside", operation: testGenerationOperation, startedAt: at, durationMS: 7})
	}
}
