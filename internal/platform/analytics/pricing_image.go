package analytics

import (
	"math"
	"time"
)

// 직접 Images API는 보고한 text/image 입력을 구분하고 캐시 할인을 적용하지 않습니다.
// https://developers.openai.com/api/docs/models/gpt-image-2.5-flare
// https://developers.openai.com/api/docs/guides/image-generation (2026-09-30 확인).
func (observation Observation) estimateDirectImageCost() (*int64, bool, string) {
	if observation.Provider != ProviderOpenAI || observation.Region != "" || observation.StartedAt.Before(time.Date(2026, time.September, 30, 0, 0, 0, 0, time.UTC)) {
		return nil, false, "unpriced-image"
	}

	switch observation.Model {
	case "gpt-image-2", "gpt-image-2.5-flare", "gpt-image-2.5-sunburst", "gpt-image-2.5-flare-2026-09-08", "gpt-image-2.5-sunburst-2026-09-08":
	default:
		return nil, false, "unpriced-image"
	}

	if tier := observation.Billing.ServiceTier; tier != "" && tier != "default" && tier != "standard" {
		return nil, false, "unpriced-image-tier"
	}

	image := observation.Billing.Image
	u := observation.Usage

	if image.ImageInput > u.Input || image.TextInput != u.Input-image.ImageInput || u.CachedInput != 0 || u.CacheWrite != 0 {
		return nil, false, "unpriced-image"
	}

	var cost int64

	for _, part := range []struct{ quantity, rate int64 }{{image.TextInput, 5000}, {image.ImageInput, 8000}, {u.Output, 30000}} {
		if part.quantity > (math.MaxInt64-cost)/part.rate {
			return nil, false, "overflow"
		}

		cost += part.quantity * part.rate
	}

	return &cost, !observation.AdditionalCostUnknown, "openai-images-2026-09-30"
}
