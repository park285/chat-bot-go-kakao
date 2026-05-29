package memory

import (
	"cmp"
	"slices"
)

func buildSearchResults(rows []searchRow, resolvedOpts SearchOptions) []SearchResult {
	normalizedOpts := resolvedOpts.normalized()
	useProjectedFinalScore := searchRowsUseProjectedFinalScore(rows)

	results := make([]SearchResult, 0, len(rows))
	for i := range rows {
		result, ok := buildSearchResult(&rows[i], normalizedOpts)
		if !ok {
			continue
		}

		results = append(results, result)
	}

	if !useProjectedFinalScore {
		slices.SortStableFunc(results, func(a, b SearchResult) int {
			return cmp.Compare(b.Score, a.Score)
		})
	}

	if len(results) > normalizedOpts.Limit {
		results = results[:normalizedOpts.Limit]
	}

	return results
}

func searchRowsUseProjectedFinalScore(rows []searchRow) bool {
	if len(rows) == 0 {
		return false
	}

	for i := range rows {
		if rows[i].FinalScore == nil {
			return false
		}
	}

	return true
}

func buildSearchResult(row *searchRow, resolvedOpts SearchOptions) (SearchResult, bool) {
	if row == nil {
		return SearchResult{}, false
	}

	if row.FinalScore != nil {
		return SearchResult{
			Record: row.toRecord(),
			Score:  *row.FinalScore,
		}, true
	}

	score, ok := scoreSearchRow(row, resolvedOpts)
	if !ok {
		return SearchResult{}, false
	}

	return SearchResult{
		Record: row.toRecord(),
		Score:  score,
	}, true
}
