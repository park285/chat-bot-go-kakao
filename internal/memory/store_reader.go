package memory

import (
	"context"
	"fmt"
	"strings"
	"time"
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
