//nolint:gocritic // benchmarks preserve the production value-based SearchOptions contract across this file.
package memory

import (
	"cmp"
	"slices"
	"strconv"
	"testing"
	"time"
)

func BenchmarkBuildSearchResults(b *testing.B) {
	now := time.Date(2026, time.March, 17, 12, 0, 0, 0, time.UTC)
	opts := SearchOptions{
		Limit:             12,
		MinScore:          0.25,
		SemanticWeight:    0.7,
		ImportanceWeight:  0.2,
		FreshnessWeight:   0.1,
		FreshnessHalfLife: 30 * 24 * time.Hour,
		Now:               now,
	}

	for _, size := range []int{64, 256} {
		runBuildSearchResultsBenchmark(b, benchmarkSearchRows(size, now, opts, false), opts, "go_rerank", size)
		runBuildSearchResultsBenchmark(b, benchmarkSearchRows(size, now, opts, true), opts, "sql_preranked", size)
	}
}

func runBuildSearchResultsBenchmark(b *testing.B, rows []searchRow, opts SearchOptions, mode string, size int) {
	b.Helper()

	b.Run(mode+"/"+itoa(size), func(b *testing.B) {
		b.ReportAllocs()

		for range b.N {
			got := buildSearchResults(rows, opts)
			if len(got) == 0 {
				b.Fatal("buildSearchResults() returned no results")
			}
		}
	})
}

func benchmarkSearchRows(count int, now time.Time, opts SearchOptions, includeFinalScore bool) []searchRow {
	rows := make([]searchRow, 0, count)

	for i := range count {
		semanticScore := 0.95 - float64(i%20)*0.02
		if semanticScore < 0.05 {
			semanticScore = 0.05
		}

		row := searchRow{
			ID:            "mem-" + itoa(i),
			Importance:    float64((i%10)+1) / 10,
			UpdatedAt:     now.Add(-time.Duration(i) * 6 * time.Hour),
			SemanticScore: semanticScore,
		}

		if includeFinalScore {
			score, ok := scoreSearchRow(&row, opts)
			if ok {
				row.FinalScore = &score
			}
		}

		rows = append(rows, row)
	}

	if includeFinalScore {
		slices.SortStableFunc(rows, func(a, b searchRow) int {
			left := derefFloat64(a.FinalScore)
			right := derefFloat64(b.FinalScore)

			if left == right {
				return cmp.Compare(a.ID, b.ID)
			}

			return cmp.Compare(right, left)
		})
	}

	return rows
}

func derefFloat64(value *float64) float64 {
	if value == nil {
		return 0
	}

	return *value
}

func itoa(value int) string {
	return strconv.Itoa(value)
}
