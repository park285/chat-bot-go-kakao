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

// openAIPrices는 조회 시 기존 unpriced 관측에도 사용하는 Standard 토큰 단가이며, Terra는 단가 인하 이후 가격입니다.
// 출처: https://developers.openai.com/api/docs/models (gpt-6-luna·gpt-6.1-sol·gpt-5.6-terra), https://developers.openai.com/api/docs/changelog
var openAIPrices = []tokenPrice{
	{Model: "gpt-5.6-terra", Since: time.Date(2026, time.July, 30, 0, 0, 0, 0, time.UTC), Input: 2000, CachedInput: 200, CacheWrite: 2500, Output: 12000, LongContextAbove: 272000, Version: "openai-standard-2026-07-30"},
	{Model: "gpt-6-luna", Since: time.Date(2026, time.September, 22, 0, 0, 0, 0, time.UTC), Input: 100, CachedInput: 10, CacheWrite: 125, Output: 500, LongContextAbove: 272000, Version: "openai-standard-2026-09-22"},
	{Model: "gpt-6.1-sol", Since: time.Date(2026, time.September, 30, 0, 0, 0, 0, time.UTC), Input: 2000, CachedInput: 100, CacheWrite: 2500, Output: 10000, LongContextAbove: 272000, Version: "openai-standard-2026-09-30"},
}

// 두 경로의 단가가 같고 prompt 크기별 구간이 없으며, 2026-12-01부터 입력·캐시·출력이 두 배가 됩니다. 출력에는 thinking이 포함됩니다.
// https://ai.google.dev/gemini-api/docs/pricing
var argonPrices = []tokenPrice{
	{Model: "gemini-4-argon", Since: time.Date(2026, time.October, 20, 0, 0, 0, 0, time.UTC), Input: 2000, CachedInput: 100, Output: 10000, Version: "gemini-standard-2026-10-20"},
	{Model: "gemini-4-argon", Since: time.Date(2026, time.December, 1, 0, 0, 0, 0, time.UTC), Input: 4000, CachedInput: 200, Output: 20000, Version: "gemini-standard-2026-12-01"},
}

// Carbon 단가는 Gemini API 가격표에서만 확인됐고 Argon과 같습니다. Vertex 가격표에는 Carbon이 없어 Vertex 관측은 unpriced로 둡니다.
// https://aistudio.google.com/docs/pricing
var geminiAPICarbonPrices = []tokenPrice{
	{Model: "gemini-4-carbon", Since: time.Date(2026, time.November, 10, 0, 0, 0, 0, time.UTC), Input: 2000, CachedInput: 100, Output: 10000, Version: "gemini-standard-2026-11-10"},
	{Model: "gemini-4-carbon", Since: time.Date(2026, time.December, 1, 0, 0, 0, 0, time.UTC), Input: 4000, CachedInput: 200, Output: 20000, Version: "gemini-standard-2026-12-01"},
}

// Estimate는 확인된 공식 가격표의 토큰·검색 비용을 nanodollar로 계산합니다.
// Vertex: https://cloud.google.com/vertex-ai/generative-ai/pricing.
// 검색·이미지 추가 요금과 공급자 미확인은 비용 0으로 취급하지 않습니다.
func Estimate(observation Observation) (nanodollars *int64, complete bool, version string) {
	if !valid(observation) || !observation.Usage.Reported {
		return nil, false, "unpriced"
	}

	if observation.Billing.Image != nil {
		return observation.estimateDirectImageCost()
	}

	input, cached, write, output, version := tokenRates(observation)

	u := observation.Usage

	if input == 0 || (write == 0 && u.CacheWrite != 0) || u.CacheWrite > u.Input-u.CachedInput {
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

	// 저장 단위인 nanodollar보다 작은 절반 단위는 반올림합니다.
	cost = cost/divisor + cost%divisor

	complete := observation.SearchRequests == 0 && !observation.AdditionalCostUnknown

	if billable := observation.Billing.BillableSearchRequests; billable != nil {
		// web_search의 search 동작만 $10/1,000회이며 페이지 열기·본문 찾기는 제외합니다.
		// https://developers.openai.com/api/docs/guides/tools-web-search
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
		return price.Input, price.CachedInput, price.CacheWrite, price.Output, price.Version
	}

	if observation.Provider != ProviderVertex || observation.Region != "global" || observation.Model != "gemini-3.8-flash" || observation.StartedAt.Before(time.Date(2026, time.September, 13, 0, 0, 0, 0, time.UTC)) {
		return 0, 0, 0, 0, "unpriced"
	}

	if !observation.StartedAt.Before(time.Date(2027, time.January, 1, 0, 0, 0, 0, time.UTC)) {
		return 1500, 150, 0, 7500, "vertex-global-2027-01-01"
	}

	return 750, 75, 0, 3750, "vertex-global-2026-09-13"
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

	return latestTokenPrice(argonPrices, observation.Model, observation.StartedAt)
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
