package memory

import (
	"context"
	"database/sql"
	"errors"
	"fmt"
	"log/slog"
	"strings"
)

func (s *Store) IsMemoryEnabled(ctx context.Context, userID string) (bool, error) {
	if s == nil || s.db == nil {
		return true, nil
	}

	userID = strings.TrimSpace(userID)
	if userID == "" {
		return true, nil
	}

	var enabled bool

	err := s.db.QueryRowContext(ctx,
		"SELECT memory_enabled FROM user_preferences WHERE user_id = $1",
		userID,
	).Scan(&enabled)

	if errors.Is(err, sql.ErrNoRows) {
		return true, nil
	}

	if err != nil {
		if isUndefinedTableError(err) {
			if s.logger != nil {
				s.logger.Warn("memory_preference_schema_missing",
					slog.String("hint", "run cmd/memory-migrate to create user_preferences"),
					slog.String("user_id", userID),
					slog.Any("error", err),
				)
			}

			return true, nil
		}

		return true, fmt.Errorf("query memory preference: %w", err)
	}

	return enabled, nil
}

func (s *Store) SetMemoryEnabled(ctx context.Context, userID string, enabled bool) error {
	if s == nil || s.db == nil {
		return errors.New("memory store unavailable")
	}

	userID = strings.TrimSpace(userID)
	if userID == "" {
		return errors.New("user id is required")
	}

	_, err := s.db.ExecContext(ctx,
		`INSERT INTO user_preferences (user_id, memory_enabled, created_at, updated_at)
		 VALUES ($1, $2, now(), now())
		 ON CONFLICT (user_id) DO UPDATE SET memory_enabled = $2, updated_at = now()`,
		userID, enabled,
	)
	if err != nil {
		return fmt.Errorf("upsert memory preference: %w", err)
	}

	return nil
}
