package profile

import (
	"context"
	"database/sql"
	"fmt"
	"strings"
)

type PostgresObservedRoomStore struct {
	db *sql.DB
}

func NewPostgresObservedRoomStore(db *sql.DB) *PostgresObservedRoomStore {
	if db == nil {
		return nil
	}

	return &PostgresObservedRoomStore{db: db}
}

func (s *PostgresObservedRoomStore) ObserveRoom(ctx context.Context, roomID string) error {
	if s == nil || s.db == nil {
		return nil
	}

	roomID = strings.TrimSpace(roomID)
	if roomID == "" {
		return nil
	}

	if _, err := s.db.ExecContext(ctx, queryObserveRoom, roomID); err != nil {
		return fmt.Errorf("observe chatbotgo room: %w", err)
	}

	return nil
}
