package userprefs

import (
	"context"
	"errors"
	"fmt"
	"strings"

	"github.com/jackc/pgx/v5"
	"github.com/jackc/pgx/v5/pgxpool"
	"github.com/park285/shared-go/postgres/pgxdb"
)

type Store struct {
	pool *pgxpool.Pool
}

func NewStore(pool *pgxpool.Pool) *Store {
	return &Store{pool: pool}
}

type Preferences struct {
	ThreadRepliesEnabled bool
	PersonaID            string
}

var defaultPreferences = Preferences{ThreadRepliesEnabled: true}

func (s *Store) Preferences(ctx context.Context, userID string) (Preferences, error) {
	if s == nil || s.pool == nil {
		return defaultPreferences, nil
	}

	userID = strings.TrimSpace(userID)
	if userID == "" {
		return defaultPreferences, nil
	}

	var prefs Preferences

	err := pgxdb.QueryRow(ctx, s.pool, getPreferencesSQL, userID).Scan(&prefs.ThreadRepliesEnabled, &prefs.PersonaID)
	if errors.Is(err, pgx.ErrNoRows) {
		return defaultPreferences, nil
	}

	if err != nil {
		return defaultPreferences, fmt.Errorf("query user preferences: %w", err)
	}

	return prefs, nil
}

func (s *Store) SetThreadRepliesEnabled(ctx context.Context, userID string, enabled bool) error {
	if s == nil || s.pool == nil {
		return errors.New("user preference store unavailable")
	}

	userID = strings.TrimSpace(userID)
	if userID == "" {
		return errors.New("user id is required")
	}

	if _, err := pgxdb.Exec(ctx, s.pool, setThreadRepliesEnabledSQL, userID, enabled); err != nil {
		return fmt.Errorf("upsert thread reply preference: %w", err)
	}

	return nil
}

func (s *Store) SetPersonaID(ctx context.Context, userID, personaID string) error {
	if s == nil || s.pool == nil {
		return errors.New("user preference store unavailable")
	}

	userID = strings.TrimSpace(userID)
	if userID == "" {
		return errors.New("user id is required")
	}

	if _, err := pgxdb.Exec(ctx, s.pool, setPersonaIDSQL, userID, strings.TrimSpace(personaID)); err != nil {
		return fmt.Errorf("upsert persona preference: %w", err)
	}

	return nil
}
