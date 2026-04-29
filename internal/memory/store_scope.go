package memory

import (
	"context"
	"errors"
	"fmt"
	"strings"
)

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

func LongTermScope(roomID, userID string) string {
	if trimmedUser := strings.TrimSpace(userID); trimmedUser != "" {
		return "user::" + trimmedUser
	}

	return "room::" + strings.TrimSpace(roomID)
}

func LegacyLongTermScope(roomID, userID string) string {
	return strings.TrimSpace(roomID) + "::" + strings.TrimSpace(userID)
}
