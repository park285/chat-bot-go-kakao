package memory

import (
	"cmp"
	"slices"
	"strings"
)

//nolint:gocritic // search result 조립도 value-based 옵션 계약을 유지한다.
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

func searchResultIDs(results []SearchResult) []string {
	if len(results) == 0 {
		return nil
	}

	ids := make([]string, 0, len(results))
	for i := range results {
		if strings.TrimSpace(results[i].ID) == "" {
			continue
		}

		ids = append(ids, results[i].ID)
	}

	return ids
}

func hydrateSearchResults(results []SearchResult, records []Record) []SearchResult {
	if len(results) == 0 {
		return nil
	}

	recordsByID := make(map[string]Record, len(records))
	for i := range records {
		recordsByID[records[i].ID] = records[i]
	}

	hydrated := make([]SearchResult, 0, len(results))
	for i := range results {
		record, ok := recordsByID[results[i].ID]
		if !ok {
			continue
		}

		hydrated = append(hydrated, SearchResult{
			Record: record,
			Score:  results[i].Score,
		})
	}

	return hydrated
}

//nolint:gocritic // 단일 결과 조립도 value-based 옵션 계약을 유지한다.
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
