package userprefs

import (
	"context"
	"database/sql"
	"errors"
	"fmt"
	"strings"

	"github.com/kapu/chat-bot-go-kakao/internal/storage/statedb"
)

type Store struct {
	db *statedb.DB
}

func NewStore(db *statedb.DB) *Store {
	return &Store{db: db}
}

type Preferences struct {
	ThreadRepliesEnabled bool
	PersonaID            string
}

var defaultPreferences = Preferences{ThreadRepliesEnabled: true}

func (s *Store) Preferences(ctx context.Context, userID string) (Preferences, error) {
	if s == nil || s.db == nil {
		return defaultPreferences, nil
	}

	userID = strings.TrimSpace(userID)
	if userID == "" {
		return defaultPreferences, nil
	}

	var prefs Preferences

	err := s.db.Reader().QueryRowContext(ctx, getPreferencesSQL, userID).Scan(&prefs.ThreadRepliesEnabled, &prefs.PersonaID)
	if errors.Is(err, sql.ErrNoRows) {
		return defaultPreferences, nil
	}

	if err != nil {
		return defaultPreferences, fmt.Errorf("query user preferences: %w", err)
	}

	return prefs, nil
}

func (s *Store) SetThreadRepliesEnabled(ctx context.Context, userID string, enabled bool) error {
	return s.upsert(ctx, userID, "thread reply", setThreadRepliesEnabledSQL, enabled)
}

func (s *Store) SetPersonaID(ctx context.Context, userID, personaID string) error {
	return s.upsert(ctx, userID, "persona", setPersonaIDSQL, strings.TrimSpace(personaID))
}

func (s *Store) upsert(ctx context.Context, userID, name, statement string, value any) error {
	if s == nil || s.db == nil {
		return errors.New("user preference store unavailable")
	}

	userID = strings.TrimSpace(userID)
	if userID == "" {
		return errors.New("user id is required")
	}

	if err := statedb.Write(ctx, s.db, func(tx *statedb.Tx) error {
		_, err := tx.ExecContext(ctx, statement, userID, value, tx.NowMS())

		return err //nolint:wrapcheck // wrapped once below with the preference name
	}); err != nil {
		return fmt.Errorf("upsert %s preference: %w", name, err)
	}

	return nil
}
