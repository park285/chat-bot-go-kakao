package analytics

import (
	"math"
	"testing"
	"time"
)

func TestEstimatePreservesCacheAndReasoningSubsets(t *testing.T) {
	observation := Observation{Provider: "vertex", Model: "gemini-3.8-flash", Region: "global", Operation: "generation", StartedAt: time.Date(2026, time.September, 14, 0, 0, 0, 0, time.UTC), Outcome: "succeeded", Usage: Usage{Reported: true, Input: 1000, CachedInput: 200, Output: 100, ReasoningOutput: 70}}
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

func TestEstimateDoesNotInventMissingOrAdditionalCosts(t *testing.T) {
	base := Observation{Provider: "vertex", Model: "gemini-3.8-flash", Region: "global", Operation: "generation", StartedAt: time.Date(2026, time.September, 14, 0, 0, 0, 0, time.UTC), Outcome: "succeeded", Usage: Usage{Reported: true, Input: 100}}

	for _, mutate := range []func(*Observation){
		func(o *Observation) { o.Provider = "cliproxy" },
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
