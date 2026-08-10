package chatstats

import (
	"context"
	"errors"
	"fmt"

	"github.com/jackc/pgx/v5"
	"github.com/jackc/pgx/v5/pgxpool"
)

type PostgresCursorStore struct {
	db *pgxpool.Pool
}

func NewPostgresCursorStore(db *pgxpool.Pool) *PostgresCursorStore {
	if db == nil {
		return nil
	}

	return &PostgresCursorStore{db: db}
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

	err := s.db.QueryRow(ctx,
		queryLoadCursor,
		scope.RoomID,
		scope.UserID,
		scope.ThreadID,
	).Scan(&cursor)
	if errors.Is(err, pgx.ErrNoRows) {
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

	_, err := s.db.Exec(ctx,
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
