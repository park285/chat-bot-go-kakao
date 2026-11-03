package userprefs

import (
	"context"
	"errors"
	"fmt"
	"strings"

	"github.com/jackc/pgx/v5"
	"github.com/jackc/pgx/v5/pgxpool"
)

type Store struct {
	pool *pgxpool.Pool
}

func NewStore(pool *pgxpool.Pool) *Store {
	return &Store{pool: pool}
}

// Preferences는 사용자의 쓰레드 답장 설정과 persona 선택을 한 번의 SELECT로 읽는다. 행이 없거나 사용자 ID가
// 비었으면 기본값(쓰레드 답장 켜짐, 기본 persona)을 돌려준다.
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

	err := s.pool.QueryRow(ctx, getPreferencesSQL, userID).Scan(&prefs.ThreadRepliesEnabled, &prefs.PersonaID)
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

	if _, err := s.pool.Exec(ctx, setThreadRepliesEnabledSQL, userID, enabled); err != nil {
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

	if _, err := s.pool.Exec(ctx, setPersonaIDSQL, userID, strings.TrimSpace(personaID)); err != nil {
		return fmt.Errorf("upsert persona preference: %w", err)
	}

	return nil
}
