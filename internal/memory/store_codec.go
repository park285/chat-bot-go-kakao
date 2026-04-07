package memory

import (
	"context"
	"database/sql"
	"fmt"
	"strings"

	jsonx "github.com/kapu/chat-bot-go-kakao/internal/json"
)

func scanMemoryModel(scanner rowScanner) (memoryModel, error) {
	var row memoryModel

	var rawTags []byte

	err := scanner.Scan(
		&row.ID,
		&row.ScopeKey,
		&row.ContentHash,
		&row.RoomID,
		&row.UserID,
		&row.ThreadID,
		&row.Title,
		&row.Summary,
		&row.Body,
		&rawTags,
		&row.Importance,
		&row.SourceKind,
		&row.EmbedModel,
		&row.IndexModel,
		&row.Embedding,
		&row.CreatedAt,
		&row.UpdatedAt,
	)
	if err != nil {
		return row, fmt.Errorf("scan memory model row: %w", err)
	}

	tags, err := decodeTags(rawTags)
	if err != nil {
		return row, fmt.Errorf("decode memory model tags: %w", err)
	}

	row.Tags = tags

	return row, nil
}

func scanRecord(scanner rowScanner) (Record, error) {
	var record Record

	var rawTags []byte

	err := scanner.Scan(
		&record.ID,
		&record.ScopeKey,
		&record.ContentHash,
		&record.RoomID,
		&record.UserID,
		&record.ThreadID,
		&record.Title,
		&record.Summary,
		&record.Body,
		&rawTags,
		&record.Importance,
		&record.SourceKind,
		&record.EmbedModel,
		&record.IndexModel,
		&record.CreatedAt,
		&record.UpdatedAt,
	)
	if err != nil {
		return record, fmt.Errorf("scan record row: %w", err)
	}

	tags, err := decodeTags(rawTags)
	if err != nil {
		return record, fmt.Errorf("decode record tags: %w", err)
	}

	record.Tags = tags

	return record, nil
}

func decodeTags(raw []byte) ([]string, error) {
	if len(raw) == 0 || string(raw) == "null" {
		return nil, nil
	}

	var tags []string
	if err := jsonx.Unmarshal(raw, &tags); err != nil {
		return nil, fmt.Errorf("decode tags json: %w", err)
	}

	return tags, nil
}

func encodeTags(tags []string) (string, error) {
	if tags == nil {
		return "null", nil
	}

	data, err := jsonx.Marshal(tags)
	if err != nil {
		return "", fmt.Errorf("encode tags json: %w", err)
	}

	return string(data), nil
}

func numberedPlaceholders(startAt, count int) []string {
	placeholders := make([]string, 0, count)

	for i := range count {
		placeholders = append(placeholders, fmt.Sprintf("$%d", startAt+i))
	}

	return placeholders
}

func memoryInsertColumns() []string {
	return []string{
		"id",
		"scope_key",
		"content_hash",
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
		"created_at",
		"updated_at",
	}
}

func memoryInsertValues(row *memoryModel) ([]any, error) {
	tags, err := encodeTags(row.Tags)
	if err != nil {
		return nil, fmt.Errorf("encode tags for insert: %w", err)
	}

	return []any{
		row.ID,
		row.ScopeKey,
		row.ContentHash,
		row.RoomID,
		row.UserID,
		row.ThreadID,
		row.Title,
		row.Summary,
		row.Body,
		tags,
		row.Importance,
		row.SourceKind,
		row.EmbedModel,
		row.IndexModel,
		row.Embedding,
		row.CreatedAt,
		row.UpdatedAt,
	}, nil
}

func insertMemoryModels(ctx context.Context, tx *sql.Tx, rows []memoryModel) error {
	if len(rows) == 0 {
		return nil
	}

	columns := memoryInsertColumns()
	args := make([]any, 0, len(rows)*len(columns))
	valueGroups := make([]string, 0, len(rows))
	placeholder := 1

	for i := range rows {
		values, err := memoryInsertValues(&rows[i])
		if err != nil {
			return fmt.Errorf("build insert values: %w", err)
		}

		group := make([]string, 0, len(values))
		for index, value := range values {
			column := columns[index]
			placeholderSQL := fmt.Sprintf("$%d", placeholder)

			if column == "tags" {
				placeholderSQL += "::jsonb"
			}

			group = append(group, placeholderSQL)
			args = append(args, value)
			placeholder++
		}

		valueGroups = append(valueGroups, "("+strings.Join(group, ", ")+")")
	}

	//nolint:gosec // Query is composed from package-owned column lists and generated placeholders only.
	query := fmt.Sprintf(
		"INSERT INTO %s (%s) VALUES %s ON CONFLICT (scope_key, content_hash) DO UPDATE SET %s",
		memoryTableName,
		strings.Join(columns, ", "),
		strings.Join(valueGroups, ", "),
		upsertAssignmentClause(),
	)

	if _, err := tx.ExecContext(ctx, query, args...); err != nil {
		return fmt.Errorf("exec insert memory models: %w", err)
	}

	return nil
}

func rollbackTx(tx *sql.Tx) {
	if tx == nil {
		return
	}

	_ = tx.Rollback() //nolint:errcheck // Rollback after commit returns ErrTxDone; safe to ignore in deferred cleanup.
}
