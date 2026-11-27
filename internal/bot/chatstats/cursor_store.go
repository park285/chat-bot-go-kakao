package chatstats

import (
	"context"
	"database/sql"
	"errors"
	"fmt"

	"github.com/kapu/chat-bot-go-kakao/internal/storage/statedb"
)

type StateCursorStore struct {
	db *statedb.DB
}

func NewStateCursorStore(db *statedb.DB) *StateCursorStore {
	if db == nil {
		return nil
	}

	return &StateCursorStore{db: db}
}

func (s *StateCursorStore) Load(ctx context.Context, scope Scope) (int64, bool, error) {
	scope = NormalizeScope(scope)
	if scope.RoomID == "" || scope.UserID == "" {
		return 0, false, nil
	}

	var cursor int64

	err := s.db.Reader().QueryRowContext(ctx, loadCursorSQL, scope.RoomID, scope.UserID, scope.ThreadID).Scan(&cursor)
	if errors.Is(err, sql.ErrNoRows) {
		return 0, false, nil
	}

	if err != nil {
		return 0, false, fmt.Errorf("select chat_summary_cursors: %w", err)
	}

	return cursor, true, nil
}

func (s *StateCursorStore) Store(ctx context.Context, scope Scope, cursor int64) error {
	if err := s.store(ctx, scope, cursor, storeCursorSQL, "upsert"); err != nil {
		return fmt.Errorf("store cursor: %w", err)
	}

	return nil
}

func (s *StateCursorStore) Rebase(ctx context.Context, scope Scope, cursor int64) error {
	if err := s.store(ctx, scope, cursor, rebaseCursorSQL, "rebase"); err != nil {
		return fmt.Errorf("rebase cursor: %w", err)
	}

	return nil
}

func (s *StateCursorStore) store(ctx context.Context, scope Scope, cursor int64, query, operation string) error {
	scope = NormalizeScope(scope)
	if scope.RoomID == "" || scope.UserID == "" || cursor <= 0 {
		return nil
	}

	if err := statedb.Write(ctx, s.db, func(tx *statedb.Tx) error {
		_, err := tx.ExecContext(ctx, query, scope.RoomID, scope.UserID, scope.ThreadID, cursor, tx.NowMS())

		return err //nolint:wrapcheck // wrapped once below with the operation
	}); err != nil {
		return fmt.Errorf("%s chat_summary_cursors: %w", operation, err)
	}

	return nil
}
