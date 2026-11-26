package analytics

import (
	"math"
	"time"
)

type tokenPrice struct {
	Model            string    `json:"model"`
	Since            time.Time `json:"since"`
	Input            int64     `json:"input"`
	CachedInput      int64     `json:"cached_input"`
	CacheWrite       int64     `json:"cache_write"`
	Output           int64     `json:"output"`
	LongContextAbove int64     `json:"long_context_above"`
	Version          string    `json:"version"`
}

var openAIPrices = []tokenPrice{
	{Model: "gpt-5.6-terra", Since: time.Date(2026, time.July, 30, 0, 0, 0, 0, time.UTC), Input: 2000, CachedInput: 200, CacheWrite: 2500, Output: 12000, LongContextAbove: 272000, Version: "openai-standard-2026-07-30"},
	{Model: "gpt-6-luna", Since: time.Date(2026, time.September, 22, 0, 0, 0, 0, time.UTC), Input: 100, CachedInput: 10, CacheWrite: 125, Output: 500, LongContextAbove: 272000, Version: "openai-standard-2026-09-22"},
	{Model: "gpt-6.1-sol", Since: time.Date(2026, time.September, 30, 0, 0, 0, 0, time.UTC), Input: 2000, CachedInput: 100, CacheWrite: 2500, Output: 10000, LongContextAbove: 272000, Version: "openai-standard-2026-09-30"},
}

var geminiStandardPrices = []tokenPrice{
	{Model: "gemini-4-argon", Since: time.Date(2026, time.October, 20, 0, 0, 0, 0, time.UTC), Input: 2000, CachedInput: 100, Output: 10000, Version: "gemini-standard-2026-10-20"},
	{Model: "gemini-4-argon", Since: time.Date(2026, time.December, 1, 0, 0, 0, 0, time.UTC), Input: 4000, CachedInput: 200, Output: 20000, Version: "gemini-standard-2026-12-01"},
	{Model: "gemini-4-neon", Since: time.Date(2026, time.November, 18, 0, 0, 0, 0, time.UTC), Input: 3000, CachedInput: 150, Output: 15000, Version: "gemini-standard-2026-11-18"},
}

var geminiAPICarbonPrices = []tokenPrice{
	{Model: "gemini-4-carbon", Since: time.Date(2026, time.November, 10, 0, 0, 0, 0, time.UTC), Input: 2000, CachedInput: 100, Output: 10000, Version: "gemini-standard-2026-11-10"},
	{Model: "gemini-4-carbon", Since: time.Date(2026, time.December, 1, 0, 0, 0, 0, time.UTC), Input: 4000, CachedInput: 200, Output: 20000, Version: "gemini-standard-2026-12-01"},
}

func Estimate(observation Observation) (nanodollars *int64, complete bool, version string) {
	if !valid(observation) || !observation.Usage.Reported {
		return nil, false, "unpriced"
	}

	if observation.Billing.Image != nil {
		return observation.estimateDirectImageCost()
	}

	input, cached, write, output, version := tokenRates(observation)

	u := observation.Usage

	if input == 0 {
		return nil, false, version
	}

	if (write == 0 && u.CacheWrite != 0) || u.CacheWrite > u.Input-u.CachedInput {
		return nil, false, "unpriced"
	}

	var cost int64

	for _, part := range []struct{ quantity, rate int64 }{{u.Input - u.CachedInput - u.CacheWrite, input}, {u.CachedInput, cached}, {u.CacheWrite, write}, {u.Output, output}} {
		if part.quantity == 0 {
			continue
		}

		if part.quantity > (math.MaxInt64-cost)/part.rate {
			return nil, false, "overflow"
		}

		cost += part.quantity * part.rate
	}

	if observation.Provider == ProviderOpenAI {
		return observation.estimateOpenAIBilling(cost, version)
	}

	return &cost, observation.SearchRequests == 0 && !observation.AdditionalCostUnknown, version
}

func (observation Observation) estimateOpenAIBilling(cost int64, version string) (*int64, bool, string) {
	multiplier, divisor := int64(1), int64(1)

	switch observation.Billing.ServiceTier {
	case "", "default", "standard":
	case "priority", "fast":
		multiplier = 2

		version += "-" + observation.Billing.ServiceTier
	case "flex", "batch":
		divisor = 2

		version += "-" + observation.Billing.ServiceTier
	default:
		return nil, false, "unpriced-tier"
	}

	if cost > math.MaxInt64/multiplier {
		return nil, false, "overflow"
	}

	cost *= multiplier

	cost = cost/divisor + cost%divisor

	complete := observation.SearchRequests == 0 && !observation.AdditionalCostUnknown

	if billable := observation.Billing.BillableSearchRequests; billable != nil {
		const searchNanodollars = int64(10000000)

		if *billable > (math.MaxInt64-cost)/searchNanodollars {
			return nil, false, "overflow"
		}

		cost += *billable * searchNanodollars

		complete = !observation.AdditionalCostUnknown

		version += "-search-v1"
	}

	return &cost, complete, version
}

func tokenRates(observation Observation) (input, cached, write, output int64, version string) {
	if observation.Provider == ProviderOpenAI && observation.Region == "" {
		if price := latestTokenPrice(openAIPrices, observation.Model, observation.StartedAt); price != nil {
			input, cached, write, output = price.Input, price.CachedInput, price.CacheWrite, price.Output
			if observation.Usage.Input > price.LongContextAbove {
				input *= 2
				cached *= 2
				write *= 2

				output = output * 3 / 2
			}

			return input, cached, write, output, price.Version
		}
	}

	if price := gemini4TokenPrice(observation); price != nil {
		return gemini4TierRates(price, observation.Billing.ServiceTier)
	}

	if observation.Provider != ProviderVertex || observation.Region != "global" || observation.Model != "gemini-3.8-flash" || observation.StartedAt.Before(time.Date(2026, time.September, 13, 0, 0, 0, 0, time.UTC)) {
		return 0, 0, 0, 0, "unpriced"
	}

	if tier := observation.Billing.ServiceTier; tier != "" && tier != "standard" {
		return 0, 0, 0, 0, "unpriced-tier"
	}

	if !observation.StartedAt.Before(time.Date(2027, time.January, 1, 0, 0, 0, 0, time.UTC)) {
		return 1500, 150, 0, 7500, "vertex-global-2027-01-01"
	}

	return 750, 75, 0, 3750, "vertex-global-2026-09-13"
}

func gemini4TierRates(price *tokenPrice, tier string) (input, cached, write, output int64, version string) {
	switch tier {
	case "", "standard":
		return price.Input, price.CachedInput, price.CacheWrite, price.Output, price.Version
	case "priority":
		return price.Input * 9 / 5, price.CachedInput * 9 / 5, price.CacheWrite * 9 / 5, price.Output * 9 / 5, price.Version + "-priority"
	default:
		return 0, 0, 0, 0, "unpriced-tier"
	}
}

func gemini4TokenPrice(observation Observation) *tokenPrice {
	switch {
	case observation.Provider == ProviderGeminiAPI && observation.Region == "":
		if price := latestTokenPrice(geminiAPICarbonPrices, observation.Model, observation.StartedAt); price != nil {
			return price
		}
	case observation.Provider != ProviderVertex || observation.Region != "global":
		return nil
	}

	return latestTokenPrice(geminiStandardPrices, observation.Model, observation.StartedAt)
}

func latestTokenPrice(prices []tokenPrice, model string, startedAt time.Time) *tokenPrice {
	var latest *tokenPrice

	for i := range prices {
		price := &prices[i]
		if price.Model == model && !startedAt.Before(price.Since) && (latest == nil || price.Since.After(latest.Since)) {
			latest = price
		}
	}

	return latest
}
