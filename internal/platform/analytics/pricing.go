package analytics

import (
	"math"
	"time"
)

// Estimate는 확인된 Vertex global 가격표의 token 비용만 nanodollar로 계산합니다.
// https://cloud.google.com/vertex-ai/generative-ai/pricing (2026-09-13 확인).
// 검색·이미지 추가 요금과 공급자 미확인은 비용 0으로 취급하지 않습니다.
func Estimate(observation Observation) (nanodollars *int64, complete bool, version string) {
	if !valid(observation) || !observation.Usage.Reported || observation.Provider != "vertex" || observation.Region != "global" || observation.Model != "gemini-3.8-flash" || observation.Usage.CacheWrite != 0 {
		return nil, false, "unpriced"
	}

	start := time.Date(2026, time.September, 13, 0, 0, 0, 0, time.UTC)
	change := time.Date(2027, time.January, 1, 0, 0, 0, 0, time.UTC)

	if observation.StartedAt.Before(start) {
		return nil, false, "unpriced"
	}

	input, cached, output := int64(750), int64(75), int64(3750)

	version = "vertex-global-2026-09-13"

	if !observation.StartedAt.Before(change) {
		input, cached, output = 1500, 150, 7500
		version = "vertex-global-2027-01-01"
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
