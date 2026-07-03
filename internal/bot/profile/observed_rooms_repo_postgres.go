package profile

import (
	"context"
	"database/sql"
	"fmt"
	"strings"
)

const observedRoomsDDL = `
CREATE TABLE IF NOT EXISTS chatbotgo_observed_rooms (
    room_id       TEXT        PRIMARY KEY,
    first_seen_at TIMESTAMPTZ NOT NULL DEFAULT now()
);
`

type PostgresObservedRoomStore struct {
	db *sql.DB
}

func NewPostgresObservedRoomStore(db *sql.DB) *PostgresObservedRoomStore {
	if db == nil {
		return nil
	}

	return &PostgresObservedRoomStore{db: db}
}

func MigrateObservedRoomsSchema(ctx context.Context, db *sql.DB) error {
	if _, err := db.ExecContext(ctx, observedRoomsDDL); err != nil {
		return fmt.Errorf("migrate chatbotgo_observed_rooms: %w", err)
	}

	return nil
}

func (s *PostgresObservedRoomStore) ObserveRoom(ctx context.Context, roomID string) error {
	if s == nil || s.db == nil {
		return nil
	}

	roomID = strings.TrimSpace(roomID)
	if roomID == "" {
		return nil
	}

	if _, err := s.db.ExecContext(ctx,
		`INSERT INTO chatbotgo_observed_rooms (room_id)
         VALUES ($1)
         ON CONFLICT DO NOTHING`,
		roomID,
	); err != nil {
		return fmt.Errorf("observe chatbotgo room: %w", err)
	}

	return nil
}
