package memory

import (
	"context"
	"fmt"
)

//nolint:gocritic // 검색 옵션은 boundary에서 value-based로 고정한다.
func (s *Store) Search(ctx context.Context, scopeKey string, embedding []float32, opts SearchOptions) ([]SearchResult, error) {
	results, err := s.searchInternal(ctx, scopeKey, embedding, opts)
	if err != nil {
		return nil, fmt.Errorf("search semantic memories: %w", err)
	}

	if len(results) == 0 {
		return nil, nil
	}

	records, err := s.LoadRecords(ctx, searchResultIDs(results))
	if err != nil {
		return nil, fmt.Errorf("load searched memory records: %w", err)
	}

	return hydrateSearchResults(results, records), nil
}

//nolint:gocritic // 검색 옵션은 boundary에서 value-based로 고정한다.
func (s *Store) SearchCandidates(ctx context.Context, scopeKey string, embedding []float32, opts SearchOptions) ([]Hit, error) {
	results, err := s.searchInternal(ctx, scopeKey, embedding, opts)
	if err != nil {
		return nil, fmt.Errorf("search candidate semantic memories: %w", err)
	}

	if len(results) == 0 {
		return nil, nil
	}

	hits := make([]Hit, 0, len(results))
	for i := range results {
		hits = append(hits, Hit{ID: results[i].ID, Score: results[i].Score})
	}

	return hits, nil
}
