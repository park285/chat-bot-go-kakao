package memory

import (
	"context"
	"database/sql"
	"errors"
	"fmt"

	"github.com/pgvector/pgvector-go"
)

// isSemanticDuplicate는 cosine similarity score가 dedup threshold 이상인지 보고한다.
func isSemanticDuplicate(score, threshold float64) bool {
	return score >= threshold
}

// dedupRow는 semantic dedup merge에 필요한 최소 필드를 담는다.
type dedupRow struct {
	ID            string
	ContentHash   string
	Importance    float64
	SemanticScore float64
}

// findSimilarRow는 트랜잭션 내에서 의미적 유사 레코드를 조회한다.
func findSimilarRow(ctx context.Context, tx *sql.Tx, scopeKey string, vec pgvector.Vector, threshold float64) (dedupRow, bool, error) {
	var row dedupRow

	err := tx.QueryRowContext(
		ctx,
		fmt.Sprintf(`SELECT id, content_hash, importance, 1 - (embedding <=> $1) AS semantic_score
			FROM %s
			WHERE scope_key = $2
			ORDER BY semantic_score DESC
			LIMIT 1`, memoryTableName),
		vec,
		scopeKey,
	).Scan(&row.ID, &row.ContentHash, &row.Importance, &row.SemanticScore)
	if err != nil {
		if errors.Is(err, sql.ErrNoRows) {
			return row, false, nil
		}

		return row, false, fmt.Errorf("scan similar memory row: %w", err)
	}

	return row, isSemanticDuplicate(row.SemanticScore, threshold), nil
}

// FindSimilar는 같은 scope에서 가장 유사한 기존 record를 반환한다.
// Threshold를 만족하는 record가 없으면 ErrNoSimilarRecord를 반환한다.
func (s *Store) FindSimilar(ctx context.Context, scopeKey string, embedding []float32, threshold float64) (*Record, error) {
	if threshold <= 0 {
		threshold = defaultSemanticDedupThreshold
	}

	tx, err := s.db.BeginTx(ctx, &sql.TxOptions{ReadOnly: true})
	if err != nil {
		return nil, fmt.Errorf("begin find similar transaction: %w", err)
	}
	defer rollbackTx(tx)

	if settingsErr := applySearchSessionSettings(ctx, tx, SearchOptions{}); settingsErr != nil {
		return nil, fmt.Errorf("apply search session settings: %w", settingsErr)
	}

	row, found, err := findSimilarRow(ctx, tx, scopeKey, pgvector.NewVector(embedding), threshold)
	if err != nil {
		return nil, fmt.Errorf("find similar memory: %w", err)
	}

	if err := tx.Commit(); err != nil {
		return nil, fmt.Errorf("commit find similar transaction: %w", err)
	}

	if !found {
		return nil, ErrNoSimilarRecord
	}

	return &Record{ID: row.ID, ContentHash: row.ContentHash, Importance: row.Importance}, nil
}

// applySemanticDedup는 동일 TX 내에서 의미적 중복 레코드를 조회하여
// content_hash와 importance를 기존 레코드에 맞게 조정한다.
func applySemanticDedup(ctx context.Context, tx *sql.Tx, model *memoryModel, input *UpsertInput) error {
	if len(input.Embedding) == 0 {
		return nil
	}

	if settingsErr := applySearchSessionSettings(ctx, tx, SearchOptions{}); settingsErr != nil {
		return fmt.Errorf("apply search session settings: %w", settingsErr)
	}

	row, found, err := findSimilarRow(ctx, tx, input.ScopeKey, model.Embedding, defaultSemanticDedupThreshold)
	if err != nil {
		return fmt.Errorf("find semantic duplicate: %w", err)
	}

	if !found {
		return nil
	}

	model.ContentHash = row.ContentHash

	if row.Importance > model.Importance {
		model.Importance = row.Importance
	}

	return nil
}
