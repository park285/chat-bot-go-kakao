package memory

import (
	"math"
	"time"
)

//nolint:gocritic // 점수 계산도 value-based 옵션 계약을 유지한다.
func scoreSearchRow(row *searchRow, resolvedOpts SearchOptions) (float64, bool) {
	if row == nil {
		return 0, false
	}

	normalizedOpts := resolvedOpts.normalized()

	if row.SemanticScore < normalizedOpts.MinScore {
		return 0, false
	}

	freshness := freshnessScore(row.UpdatedAt, normalizedOpts.Now, normalizedOpts.FreshnessHalfLife)

	return blendSearchScore(
		row.SemanticScore,
		row.Importance,
		freshness,
		normalizedOpts.SemanticWeight,
		normalizedOpts.ImportanceWeight,
		normalizedOpts.FreshnessWeight,
	), true
}

func freshnessScore(updatedAt, now time.Time, halfLife time.Duration) float64 {
	if updatedAt.IsZero() {
		return 0
	}

	if halfLife <= 0 {
		return 0
	}

	if now.IsZero() {
		now = time.Now().UTC()
	}

	if updatedAt.After(now) {
		return 1
	}

	age := now.Sub(updatedAt)

	return math.Pow(0.5, float64(age)/float64(halfLife))
}

func blendSearchScore(semanticScore, importance, freshness, semanticWeight, importanceWeight, freshnessWeight float64) float64 {
	totalWeight := semanticWeight + importanceWeight + freshnessWeight
	if totalWeight <= 0 {
		return semanticScore
	}

	return ((semanticScore * semanticWeight) + (importance * importanceWeight) + (freshness * freshnessWeight)) / totalWeight
}
