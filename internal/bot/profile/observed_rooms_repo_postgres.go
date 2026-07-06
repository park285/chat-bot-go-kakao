package profile

import (
	"context"
	"database/sql"
	"errors"
	"fmt"
	"strings"
)

var ErrRuntimeSchemaMigrationDisabled = errors.New("runtime DB schema migration is no longer supported; run cmd/db-migrate before service start")

type PostgresObservedRoomStore struct {
	db *sql.DB
}

func NewPostgresObservedRoomStore(db *sql.DB) *PostgresObservedRoomStore {
	if db == nil {
		return nil
	}

	return &PostgresObservedRoomStore{db: db}
}

func MigrateObservedRoomsSchema(context.Context, *sql.DB) error {
	return ErrRuntimeSchemaMigrationDisabled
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
