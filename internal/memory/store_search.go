package memory

import (
	"context"
	"fmt"
)

func (s *Store) Search(ctx context.Context, scopeKey string, embedding []float32, opts SearchOptions) ([]SearchResult, error) {
	results, err := s.searchInternal(ctx, scopeKey, embedding, opts)
	if err != nil {
		return nil, fmt.Errorf("search semantic memories: %w", err)
	}

	if len(results) == 0 {
		return nil, nil
	}

	// searchInternal의 단일 쿼리가 record 본문까지 JOIN으로 함께 반환하므로
	// 별도 LoadRecords 왕복 없이 결과를 그대로 반환한다.
	return results, nil
}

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
