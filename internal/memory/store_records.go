package memory

import (
	"context"
	"crypto/sha256"
	"database/sql"
	"encoding/hex"
	"errors"
	"fmt"
	"strings"
	"time"

	"github.com/google/uuid"
	"github.com/pgvector/pgvector-go"
)

func (s *Store) LoadRecords(ctx context.Context, ids []string) ([]Record, error) {
	if len(ids) == 0 {
		return nil, nil
	}

	normalizedIDs := normalizeRecordIDs(ids)
	if len(normalizedIDs) == 0 {
		return nil, nil
	}

	//nolint:gosec // Query shape is assembled from package constants and internally generated placeholders only.
	query := fmt.Sprintf(
		`SELECT id, scope_key, content_hash, room_id, user_id, thread_id, title, summary, body, tags, importance, source_kind, embed_model, index_model, created_at, updated_at
		FROM %s
		WHERE id IN (%s)`,
		memoryTableName,
		strings.Join(numberedPlaceholders(1, len(normalizedIDs)), ", "),
	)

	args := make([]any, 0, len(normalizedIDs))
	for _, id := range normalizedIDs {
		args = append(args, id)
	}

	rows, err := s.db.QueryContext(ctx, query, args...)
	if err != nil {
		return nil, fmt.Errorf("load semantic memories by id: %w", err)
	}
	defer rows.Close() //nolint:errcheck // Read-only query cleanup.

	recordsByID := make(map[string]Record, len(normalizedIDs))

	for rows.Next() {
		record, scanErr := scanRecord(rows)
		if scanErr != nil {
			return nil, fmt.Errorf("scan semantic memory record: %w", scanErr)
		}

		recordsByID[record.ID] = record
	}

	if err := rows.Err(); err != nil {
		return nil, fmt.Errorf("iterate semantic memory records: %w", err)
	}

	records := make([]Record, 0, len(normalizedIDs))
	for _, id := range normalizedIDs {
		record, ok := recordsByID[id]
		if !ok {
			continue
		}

		records = append(records, record)
	}

	return records, nil
}

func (s *Store) ListByScope(ctx context.Context, scopeKey string, opts ...ListOptions) (ListResult, error) {
	o := ListOptions{Limit: 50}

	if len(opts) > 0 {
		o = opts[0].Normalized()
	}

	args := []any{strings.TrimSpace(scopeKey)}
	query := fmt.Sprintf(
		`SELECT id, scope_key, content_hash, room_id, user_id, thread_id, title, summary, body, tags, importance, source_kind, embed_model, index_model, created_at, updated_at
		FROM %s
		WHERE scope_key = $1`,
		memoryTableName,
	)

	if !o.Cursor.IsZero() {
		query += fmt.Sprintf(" AND (updated_at < $%d OR (updated_at = $%d AND id > $%d))", len(args)+1, len(args)+2, len(args)+3)

		args = append(args, o.Cursor.UpdatedAt, o.Cursor.UpdatedAt, o.Cursor.ID)
	}

	query += fmt.Sprintf(" ORDER BY updated_at DESC, id ASC LIMIT $%d", len(args)+1)

	args = append(args, o.Limit)

	rows, err := s.db.QueryContext(ctx, query, args...)
	if err != nil {
		return ListResult{}, fmt.Errorf("list semantic memories: %w", err)
	}
	defer rows.Close() //nolint:errcheck // Read-only query cleanup.

	records := make([]Record, 0, o.Limit)

	for rows.Next() {
		record, scanErr := scanRecord(rows)
		if scanErr != nil {
			return ListResult{}, fmt.Errorf("scan list semantic memory row: %w", scanErr)
		}

		records = append(records, record)
	}

	if err := rows.Err(); err != nil {
		return ListResult{}, fmt.Errorf("iterate semantic memory rows: %w", err)
	}

	result := ListResult{Records: records}
	if len(records) == o.Limit {
		last := records[len(records)-1]

		result.Next = &ListCursor{UpdatedAt: last.UpdatedAt, ID: last.ID}
	}

	return result, nil
}

func (s *Store) DeleteByID(ctx context.Context, id string) error {
	if strings.TrimSpace(id) == "" {
		return errors.New("memory id is required")
	}

	if _, err := s.db.ExecContext(ctx, fmt.Sprintf("DELETE FROM %s WHERE id = $1", memoryTableName), strings.TrimSpace(id)); err != nil {
		return fmt.Errorf("delete semantic memory: %w", err)
	}

	return nil
}

func (s *Store) DeleteByScope(ctx context.Context, scopeKey string) (int64, error) {
	if strings.TrimSpace(scopeKey) == "" {
		return 0, errors.New("memory scope key is required")
	}

	result, err := s.db.ExecContext(ctx, fmt.Sprintf("DELETE FROM %s WHERE scope_key = $1", memoryTableName), strings.TrimSpace(scopeKey))
	if err != nil {
		return 0, fmt.Errorf("delete semantic memories by scope: %w", err)
	}

	deleted, err := result.RowsAffected()
	if err != nil {
		return 0, fmt.Errorf("rows affected delete semantic memories by scope: %w", err)
	}

	return deleted, nil
}

// isSemanticDuplicate reports whether a cosine similarity score meets the dedup threshold.
func isSemanticDuplicate(score, threshold float64) bool {
	return score >= threshold
}

// dedupRow holds the minimal fields needed for semantic dedup merging.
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

// FindSimilar returns the most similar existing record in the same scope.
// Returns ErrNoSimilarRecord if no record meets the threshold.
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

// resolveUpsertInput는 nil 입력을 처리하고 타임스탬프 기본값을 적용한다.
func resolveUpsertInput(input *UpsertInput) UpsertInput {
	resolved := UpsertInput{}

	if input != nil {
		resolved = *input
	}

	if resolved.CreatedAt.IsZero() {
		resolved.CreatedAt = time.Now().UTC()
	}

	return resolved
}

// buildUpsertModel은 입력으로부터 upsert용 memoryModel을 구성한다.
func buildUpsertModel(input *UpsertInput) memoryModel {
	now := time.Now().UTC()
	hash := hashContent(input.ScopeKey, input.Title, input.Summary, input.Body)

	return memoryModel{
		ID:          uuid.NewString(),
		ScopeKey:    input.ScopeKey,
		ContentHash: hash,
		RoomID:      input.RoomID,
		UserID:      input.UserID,
		ThreadID:    input.ThreadID,
		Title:       input.Title,
		Summary:     input.Summary,
		Body:        input.Body,
		Tags:        input.Tags,
		Importance:  input.Importance,
		SourceKind:  input.SourceKind,
		EmbedModel:  input.EmbedModel,
		IndexModel:  input.IndexModel,
		Embedding:   pgvector.NewVector(input.Embedding),
		CreatedAt:   input.CreatedAt,
		UpdatedAt:   now,
	}
}

// applySemanticDedup는 동일 TX 내에서 의미적 중복 레코드를 조회하여
// content_hash와 importance를 기존 레코드에 맞게 조정한다.
func applySemanticDedup(ctx context.Context, tx *sql.Tx, model *memoryModel, input *UpsertInput) error {
	if len(input.Embedding) == 0 {
		return nil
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

func (s *Store) Upsert(ctx context.Context, input *UpsertInput) error {
	resolved := resolveUpsertInput(input)
	model := buildUpsertModel(&resolved)

	tx, err := s.db.BeginTx(ctx, nil)
	if err != nil {
		return fmt.Errorf("begin upsert transaction: %w", err)
	}
	defer rollbackTx(tx)

	if err := applySemanticDedup(ctx, tx, &model, &resolved); err != nil {
		return fmt.Errorf("apply semantic dedup: %w", err)
	}

	if err := insertMemoryModels(ctx, tx, []memoryModel{model}); err != nil {
		return fmt.Errorf("upsert semantic memory: %w", err)
	}

	if err := tx.Commit(); err != nil {
		return fmt.Errorf("commit upsert transaction: %w", err)
	}

	return nil
}

func normalizeRecordIDs(ids []string) []string {
	seen := make(map[string]struct{}, len(ids))

	normalized := make([]string, 0, len(ids))
	for _, id := range ids {
		trimmed := strings.TrimSpace(id)
		if trimmed == "" {
			continue
		}

		if _, ok := seen[trimmed]; ok {
			continue
		}

		seen[trimmed] = struct{}{}
		normalized = append(normalized, trimmed)
	}

	return normalized
}

func LongTermScope(roomID, userID string) string {
	if trimmedUser := strings.TrimSpace(userID); trimmedUser != "" {
		return "user::" + trimmedUser
	}

	return "room::" + strings.TrimSpace(roomID)
}

func LegacyLongTermScope(roomID, userID string) string {
	return strings.TrimSpace(roomID) + "::" + strings.TrimSpace(userID)
}

func upsertAssignmentColumns() []string {
	return []string{
		"room_id",
		"user_id",
		"thread_id",
		"title",
		"summary",
		"body",
		"tags",
		"importance",
		"source_kind",
		"embed_model",
		"index_model",
		"embedding",
		"updated_at",
	}
}

func upsertAssignmentClause() string {
	assignments := make([]string, 0, len(upsertAssignmentColumns()))
	for _, column := range upsertAssignmentColumns() {
		assignments = append(assignments, fmt.Sprintf("%s = EXCLUDED.%s", column, column))
	}

	return strings.Join(assignments, ", ")
}

func (m *memoryModel) toRecord() Record {
	if m == nil {
		return Record{}
	}

	return newRecord(
		m.ID,
		m.ScopeKey,
		m.ContentHash,
		m.RoomID,
		m.UserID,
		m.ThreadID,
		m.Title,
		m.Summary,
		m.Body,
		m.Tags,
		m.Importance,
		m.SourceKind,
		m.EmbedModel,
		m.IndexModel,
		m.CreatedAt,
		m.UpdatedAt,
	)
}

func (r *searchRow) toRecord() Record {
	if r == nil {
		return Record{}
	}

	return newRecord(
		r.ID,
		r.ScopeKey,
		"",
		r.RoomID,
		r.UserID,
		r.ThreadID,
		r.Title,
		r.Summary,
		r.Body,
		r.Tags,
		r.Importance,
		r.SourceKind,
		r.EmbedModel,
		r.IndexModel,
		r.CreatedAt,
		r.UpdatedAt,
	)
}

func newRecord(
	id, scopeKey, contentHash, roomID, userID, threadID, title, summary, body string,
	tags []string,
	importance float64,
	sourceKind, embedModel, indexModel string,
	createdAt, updatedAt time.Time,
) Record {
	return Record{
		ID:          id,
		ScopeKey:    scopeKey,
		ContentHash: contentHash,
		RoomID:      roomID,
		UserID:      userID,
		ThreadID:    threadID,
		Title:       title,
		Summary:     summary,
		Body:        body,
		Tags:        tags,
		Importance:  importance,
		SourceKind:  sourceKind,
		EmbedModel:  embedModel,
		IndexModel:  indexModel,
		CreatedAt:   createdAt,
		UpdatedAt:   updatedAt,
	}
}

func hashContent(scopeKey, title, summary, body string) string {
	sum := sha256.Sum256([]byte(strings.Join([]string{
		strings.TrimSpace(scopeKey),
		normalizeIdentityField(title),
		normalizeIdentityField(summary),
		normalizeIdentityField(body),
	}, "\n")))

	return hex.EncodeToString(sum[:])
}

func normalizeIdentityField(value string) string {
	return strings.ToLower(strings.TrimSpace(value))
}
