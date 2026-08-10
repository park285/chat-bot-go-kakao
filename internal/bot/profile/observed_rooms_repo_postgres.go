package profile

import (
	"context"
	"fmt"
	"strings"

	"github.com/jackc/pgx/v5/pgxpool"
)

type PostgresObservedRoomStore struct {
	db *pgxpool.Pool
}

func NewPostgresObservedRoomStore(db *pgxpool.Pool) *PostgresObservedRoomStore {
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

	if _, err := s.db.Exec(ctx, queryObserveRoom, roomID); err != nil {
		return fmt.Errorf("observe chatbotgo room: %w", err)
	}

	return nil
}
