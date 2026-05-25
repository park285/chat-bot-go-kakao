package memory

import (
	"context"
	"database/sql"
	"fmt"

	"github.com/pgvector/pgvector-go"
)

func (s *Store) searchInternal(ctx context.Context, scopeKey string, embedding []float32, opts SearchOptions) ([]SearchResult, error) {
	plan := newSearchPlan(scopeKey, embedding, opts)

	rows, err := runSearchPlan(ctx, s.db, plan)
	if err != nil {
		return nil, fmt.Errorf("native vector search semantic memories: %w", err)
	}

	return buildSearchResults(rows, plan.opts), nil
}

func newSearchPlan(scopeKey string, embedding []float32, opts SearchOptions) searchPlan {
	normalizedOpts := opts.normalized()

	return searchPlan{
		scopeKey:       scopeKey,
		queryVector:    pgvector.NewVector(embedding),
		opts:           normalizedOpts,
		candidateLimit: max(normalizedOpts.Limit, normalizedOpts.Limit*normalizedOpts.CandidateMultiplier),
	}
}

func runSearchPlan(ctx context.Context, db *sql.DB, resolvedPlan searchPlan) ([]searchRow, error) {
	tx, err := db.BeginTx(ctx, &sql.TxOptions{ReadOnly: true})
	if err != nil {
		return nil, fmt.Errorf("begin search transaction: %w", err)
	}
	defer rollbackTx(tx)

	if settingsErr := applySearchSessionSettings(ctx, tx, resolvedPlan.opts); settingsErr != nil {
		return nil, fmt.Errorf("apply search session settings: %w", settingsErr)
	}

	rows, err := scanSearchRows(ctx, tx, resolvedPlan.scopeKey, resolvedPlan.queryVector, resolvedPlan.candidateLimit, resolvedPlan.opts)
	if err != nil {
		return nil, fmt.Errorf("scan search rows: %w", err)
	}

	if err := tx.Commit(); err != nil {
		return nil, fmt.Errorf("commit search transaction: %w", err)
	}

	return rows, nil
}
