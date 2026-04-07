package memory

import "time"

//nolint:gocritic // normalized는 nil-free value contract의 핵심이다.
func (o SearchOptions) normalized() SearchOptions {
	normalized := o

	if normalized.Limit < 1 {
		normalized.Limit = 1
	}

	if normalized.FreshnessHalfLife <= 0 {
		normalized.FreshnessHalfLife = 30 * 24 * time.Hour
	}

	if normalized.CandidateMultiplier < 1 {
		normalized.CandidateMultiplier = defaultSearchCandidateMultiplier
	}

	if normalized.HNSWEFSearch < 1 {
		normalized.HNSWEFSearch = 100
	}

	if normalized.Now.IsZero() {
		normalized.Now = time.Now().UTC()
	}

	if normalized.SemanticWeight <= 0 && normalized.ImportanceWeight <= 0 && normalized.FreshnessWeight <= 0 {
		normalized.SemanticWeight = 1
	}

	return normalized
}
