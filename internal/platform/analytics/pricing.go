package analytics

import (
	"math"
	"time"
)

// openAIPrices는 조회 시 기존 unpriced 관측에도 사용하는 Standard 토큰 단가입니다.
// https://developers.openai.com/api/docs/models/gpt-6-luna
// https://developers.openai.com/api/docs/models/gpt-6.1-sol (2026-09-30 확인).
var openAIPrices = []struct {
	Model            string    `json:"model"`
	Since            time.Time `json:"since"`
	Input            int64     `json:"input"`
	CachedInput      int64     `json:"cached_input"`
	Output           int64     `json:"output"`
	LongContextAbove int64     `json:"long_context_above"`
	Version          string    `json:"version"`
}{
	{Model: "gpt-6-luna", Since: time.Date(2026, time.September, 22, 0, 0, 0, 0, time.UTC), Input: 100, CachedInput: 10, Output: 500, LongContextAbove: 272000, Version: "openai-standard-2026-09-22"},
	{Model: "gpt-6.1-sol", Since: time.Date(2026, time.September, 30, 0, 0, 0, 0, time.UTC), Input: 2000, CachedInput: 100, Output: 10000, LongContextAbove: 272000, Version: "openai-standard-2026-09-30"},
}

// Estimate는 확인된 공식 가격표의 token 비용만 nanodollar로 계산합니다.
// Vertex: https://cloud.google.com/vertex-ai/generative-ai/pricing (2026-09-13 확인).
// 검색·이미지 추가 요금과 공급자 미확인은 비용 0으로 취급하지 않습니다.
func Estimate(observation Observation) (nanodollars *int64, complete bool, version string) {
	if !valid(observation) || !observation.Usage.Reported || observation.Usage.CacheWrite != 0 {
		return nil, false, "unpriced"
	}

	input, cached, output, version := tokenRates(observation)

	if input == 0 {
		return nil, false, "unpriced"
	}

	u := observation.Usage

	var cost int64

	for _, part := range []struct{ quantity, rate int64 }{{u.Input - u.CachedInput, input}, {u.CachedInput, cached}, {u.Output, output}} {
		if part.quantity > (math.MaxInt64-cost)/part.rate {
			return nil, false, "overflow"
		}

		cost += part.quantity * part.rate
	}

	return &cost, observation.SearchRequests == 0 && !observation.AdditionalCostUnknown, version
}

func tokenRates(observation Observation) (input, cached, output int64, version string) {
	if observation.Provider == "openai" && observation.Region == "" {
		for _, price := range openAIPrices {
			if observation.Model != price.Model || observation.StartedAt.Before(price.Since) {
				continue
			}

			input, cached, output = price.Input, price.CachedInput, price.Output
			if observation.Usage.Input > price.LongContextAbove {
				input *= 2
				cached *= 2

				output = output * 3 / 2
			}

			return input, cached, output, price.Version
		}
	}

	if observation.Provider != "vertex" || observation.Region != "global" || observation.Model != "gemini-3.8-flash" || observation.StartedAt.Before(time.Date(2026, time.September, 13, 0, 0, 0, 0, time.UTC)) {
		return 0, 0, 0, "unpriced"
	}

	if !observation.StartedAt.Before(time.Date(2027, time.January, 1, 0, 0, 0, 0, time.UTC)) {
		return 1500, 150, 7500, "vertex-global-2027-01-01"
	}

	return 750, 75, 3750, "vertex-global-2026-09-13"
}
