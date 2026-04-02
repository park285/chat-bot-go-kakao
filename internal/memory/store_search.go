package memory

import (
	"context"
	"database/sql"
	"fmt"
	"sort"
	"strings"
	"time"

	"github.com/pgvector/pgvector-go"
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

//nolint:gocritic // 내부 검색 파이프라인도 nil semantics 없이 value-based로 유지한다.
func (s *Store) searchInternal(ctx context.Context, scopeKey string, embedding []float32, opts SearchOptions) ([]SearchResult, error) {
	plan := newSearchPlan(scopeKey, embedding, opts)

	rows, err := runSearchPlan(ctx, s.db, plan)
	if err != nil {
		return nil, fmt.Errorf("native vector search semantic memories: %w", err)
	}

	return buildSearchResults(rows, plan.opts), nil
}

//nolint:gocritic // search plan은 normalized value 옵션만 받는다.
func newSearchPlan(scopeKey string, embedding []float32, opts SearchOptions) searchPlan {
	normalizedOpts := opts.normalized()

	return searchPlan{
		scopeKey:       scopeKey,
		queryVector:    pgvector.NewVector(embedding),
		opts:           normalizedOpts,
		candidateLimit: max(normalizedOpts.Limit, normalizedOpts.Limit*normalizedOpts.CandidateMultiplier),
	}
}

//nolint:gocritic // value-based plan을 그대로 실행해 포인터 nil contract를 피한다.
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

//nolint:gocritic // 세션 설정도 value-based 검색 옵션만 사용한다.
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

//nolint:gocritic // 쿼리 단계에서도 value-based 옵션 계약을 유지한다.
func scanSearchRows(ctx context.Context, tx *sql.Tx, scopeKey string, queryVector pgvector.Vector, candidateLimit int, opts SearchOptions) ([]searchRow, error) {
	resolvedOpts := opts.normalized()
	finalScoreProjection := searchFinalScoreProjection(4, resolvedOpts)
	args := []any{queryVector, scopeKey, candidateLimit}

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
	)
	SELECT id, importance, updated_at, semantic_score, %s AS final_score
	FROM candidates
	WHERE semantic_score >= $%d
	ORDER BY final_score DESC, semantic_score DESC, updated_at DESC, id ASC
	LIMIT $%d`, memoryTableName, finalScoreProjection.sql, minScorePlaceholder, limitPlaceholder)

	rows, err := tx.QueryContext(ctx, query, args...)
	if err != nil {
		return nil, fmt.Errorf("query search rows: %w", err)
	}
	defer rows.Close() //nolint:errcheck // Read-only query cleanup.

	searchRows, collectErr := collectSearchRows(rows, resolvedOpts.Limit)
	if collectErr != nil {
		return nil, fmt.Errorf("collect search rows: %w", collectErr)
	}

	return searchRows, nil
}

//nolint:gocritic // score projection은 normalized value 옵션만 참조한다.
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

		var finalScore sql.NullFloat64

		if scanErr := rows.Scan(&row.ID, &row.Importance, &row.UpdatedAt, &row.SemanticScore, &finalScore); scanErr != nil {
			return nil, fmt.Errorf("scan search row: %w", scanErr)
		}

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
		sort.SliceStable(results, func(i, j int) bool {
			return results[i].Score > results[j].Score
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
