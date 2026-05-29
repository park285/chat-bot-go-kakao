package memory

import (
	"context"
	"database/sql"
	"fmt"
	"strings"

	"github.com/pgvector/pgvector-go"
)

func applySearchSessionSettings(ctx context.Context, tx sqlExecutor, resolvedOpts SearchOptions) error {
	mode := strings.TrimSpace(resolvedOpts.HNSWIterativeScan)
	if mode == "" && resolvedOpts.HNSWEFSearch <= 0 {
		return nil
	}

	if mode != "" {
		if !validHNSWIterativeScanModes[mode] {
			return fmt.Errorf("invalid hnsw.iterative_scan mode: %s", mode)
		}

		if err := execSearchSetting(ctx, tx, "SET LOCAL hnsw.iterative_scan = '"+mode+"'"); err != nil {
			return fmt.Errorf("set local hnsw.iterative_scan: %w", err)
		}
	}

	if resolvedOpts.HNSWEFSearch > 0 {
		if err := execSearchSetting(ctx, tx, fmt.Sprintf("SET LOCAL hnsw.ef_search = %d", clampHNSWEFSearch(resolvedOpts.HNSWEFSearch))); err != nil {
			return fmt.Errorf("set local hnsw.ef_search: %w", err)
		}
	}

	return nil
}

func clampHNSWEFSearch(value int) int {
	const maxEFSearch = 1000

	if value > maxEFSearch {
		return maxEFSearch
	}

	return value
}

func execSearchSetting(ctx context.Context, tx sqlExecutor, query string) error {
	if tx == nil {
		return nil
	}

	if _, err := tx.ExecContext(ctx, query); err != nil {
		return fmt.Errorf("exec search setting: %w", err)
	}

	return nil
}

func scanSearchRows(ctx context.Context, tx *sql.Tx, scopeKey string, queryVector pgvector.Vector, candidateLimit int, opts SearchOptions) ([]searchRow, error) {
	resolvedOpts := opts.normalized()
	finalScoreProjection := searchFinalScoreProjection(4, resolvedOpts)
	args := make([]any, 0, 3+len(finalScoreProjection.vars)+1+1)

	args = append(args, queryVector, scopeKey, candidateLimit)

	args = append(args, finalScoreProjection.vars...)

	minScorePlaceholder := len(args) + 1

	args = append(args, resolvedOpts.MinScore)

	limitPlaceholder := len(args) + 1

	args = append(args, resolvedOpts.Limit)

	//nolint:gosec // Query is composed from package-controlled SQL fragments and numbered placeholders.
	query := fmt.Sprintf(`WITH candidates AS (
		SELECT id, importance, updated_at, 1 - (embedding <=> $1) AS semantic_score
		FROM %s
		WHERE scope_key = $2
		ORDER BY embedding <=> $1
		LIMIT $3
	),
	ranked AS (
		SELECT id, semantic_score, updated_at, %s AS final_score
		FROM candidates
		WHERE semantic_score >= $%d
		ORDER BY final_score DESC, semantic_score DESC, updated_at DESC, id ASC
		LIMIT $%d
	)
	SELECT m.id, m.scope_key, m.content_hash, m.room_id, m.user_id, m.thread_id,
		m.title, m.summary, m.body, m.tags, m.importance, m.source_kind,
		m.embed_model, m.index_model, m.created_at, m.updated_at,
		r.semantic_score, r.final_score
	FROM ranked r
	JOIN %s m ON m.id = r.id
	ORDER BY r.final_score DESC, r.semantic_score DESC, r.updated_at DESC, m.id ASC`,
		memoryTableName, finalScoreProjection.sql, minScorePlaceholder, limitPlaceholder, memoryTableName)

	rows, err := tx.QueryContext(ctx, query, args...)
	if err != nil {
		return nil, fmt.Errorf("query search rows: %w", err)
	}
	defer rows.Close()

	searchRows, collectErr := collectSearchRows(rows, resolvedOpts.Limit)
	if collectErr != nil {
		return nil, fmt.Errorf("collect search rows: %w", collectErr)
	}

	return searchRows, nil
}

func searchFinalScoreProjection(startAt int, opts SearchOptions) searchScoreProjection {
	resolvedOpts := opts.normalized()

	totalWeight := resolvedOpts.SemanticWeight + resolvedOpts.ImportanceWeight + resolvedOpts.FreshnessWeight
	if totalWeight <= 0 {
		return searchScoreProjection{sql: "semantic_score"}
	}

	semanticWeightPlaceholder := fmt.Sprintf("$%d", startAt)
	importanceWeightPlaceholder := fmt.Sprintf("$%d", startAt+1)
	nowFloorPlaceholder := fmt.Sprintf("$%d", startAt+2)
	nowPlaceholder := fmt.Sprintf("$%d", startAt+3)
	halfLifePlaceholder := fmt.Sprintf("$%d", startAt+4)
	freshnessWeightPlaceholder := fmt.Sprintf("$%d", startAt+5)
	totalWeightPlaceholder := fmt.Sprintf("$%d", startAt+6)

	return searchScoreProjection{
		sql: strings.Join([]string{
			"(",
			fmt.Sprintf("(semantic_score * %s)", semanticWeightPlaceholder),
			fmt.Sprintf("+ (importance * %s)", importanceWeightPlaceholder),
			"+ (",
			"CASE",
			fmt.Sprintf("WHEN %s <= updated_at THEN 1", nowFloorPlaceholder),
			fmt.Sprintf("ELSE POWER(0.5, GREATEST(EXTRACT(EPOCH FROM (%s - updated_at)), 0) / %s)", nowPlaceholder, halfLifePlaceholder),
			"END",
			fmt.Sprintf(") * %s", freshnessWeightPlaceholder),
			fmt.Sprintf(") / %s", totalWeightPlaceholder),
		}, " "),
		vars: []any{
			resolvedOpts.SemanticWeight,
			resolvedOpts.ImportanceWeight,
			resolvedOpts.Now,
			resolvedOpts.Now,
			resolvedOpts.FreshnessHalfLife.Seconds(),
			resolvedOpts.FreshnessWeight,
			totalWeight,
		},
	}
}

func collectSearchRows(rows *sql.Rows, limit int) ([]searchRow, error) {
	out := make([]searchRow, 0, limit)

	for rows.Next() {
		var row searchRow

		var rawTags []byte

		var finalScore sql.NullFloat64

		if scanErr := rows.Scan(
			&row.ID, &row.ScopeKey, &row.ContentHash, &row.RoomID, &row.UserID, &row.ThreadID,
			&row.Title, &row.Summary, &row.Body, &rawTags, &row.Importance, &row.SourceKind,
			&row.EmbedModel, &row.IndexModel, &row.CreatedAt, &row.UpdatedAt,
			&row.SemanticScore, &finalScore,
		); scanErr != nil {
			return nil, fmt.Errorf("scan search row: %w", scanErr)
		}

		tags, decErr := decodeTags(rawTags)
		if decErr != nil {
			return nil, fmt.Errorf("decode search row tags: %w", decErr)
		}

		row.Tags = tags

		if finalScore.Valid {
			score := finalScore.Float64

			row.FinalScore = &score
		}

		out = append(out, row)
	}

	if err := rows.Err(); err != nil {
		return nil, fmt.Errorf("iterate search rows: %w", err)
	}

	return out, nil
}
