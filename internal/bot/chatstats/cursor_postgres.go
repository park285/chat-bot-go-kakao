package chatstats

import (
	"context"
	"database/sql"
	"errors"
	"fmt"
)

var ErrRuntimeSchemaMigrationDisabled = errors.New("runtime DB schema migration is no longer supported; run cmd/db-migrate before service start")

type PostgresCursorStore struct {
	db *sql.DB
}

func NewPostgresCursorStore(db *sql.DB) *PostgresCursorStore {
	if db == nil {
		return nil
	}

	return &PostgresCursorStore{db: db}
}

func MigrateCursorSchema(context.Context, *sql.DB) error {
	return ErrRuntimeSchemaMigrationDisabled
}

func (s *PostgresCursorStore) Load(ctx context.Context, scope Scope) (int64, bool, error) {
	if s == nil || s.db == nil {
		return 0, false, nil
	}

	scope = NormalizeScope(scope)
	if scope.RoomID == "" || scope.UserID == "" {
		return 0, false, nil
	}

	var cursor int64

	err := s.db.QueryRowContext(ctx,
		queryLoadCursor,
		scope.RoomID,
		scope.UserID,
		scope.ThreadID,
	).Scan(&cursor)
	if err == sql.ErrNoRows {
		return 0, false, nil
	}

	if err != nil {
		return 0, false, fmt.Errorf("select chat_summary_cursors: %w", err)
	}

	return cursor, true, nil
}

func (s *PostgresCursorStore) Store(ctx context.Context, scope Scope, cursor int64) error {
	if s == nil || s.db == nil {
		return nil
	}

	scope = NormalizeScope(scope)
	if scope.RoomID == "" || scope.UserID == "" || cursor <= 0 {
		return nil
	}

	_, err := s.db.ExecContext(ctx,
		queryStoreCursor,
		scope.RoomID,
		scope.UserID,
		scope.ThreadID,
		cursor,
	)
	if err != nil {
		return fmt.Errorf("upsert chat_summary_cursors: %w", err)
	}

	return nil
}
