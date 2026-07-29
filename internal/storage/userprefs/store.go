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

func (s *Store) ThreadRepliesEnabled(ctx context.Context, userID string) (bool, error) {
	if s == nil || s.pool == nil {
		return true, nil
	}

	userID = strings.TrimSpace(userID)
	if userID == "" {
		return true, nil
	}

	var enabled bool

	err := s.pool.QueryRow(ctx, queryGetThreadReplies, userID).Scan(&enabled)
	if errors.Is(err, pgx.ErrNoRows) {
		return true, nil
	}

	if err != nil {
		return true, fmt.Errorf("query thread reply preference: %w", err)
	}

	return enabled, nil
}

func (s *Store) SetThreadRepliesEnabled(ctx context.Context, userID string, enabled bool) error {
	if s == nil || s.pool == nil {
		return errors.New("user preference store unavailable")
	}

	userID = strings.TrimSpace(userID)
	if userID == "" {
		return errors.New("user id is required")
	}

	if _, err := s.pool.Exec(ctx, querySetThreadReplies, userID, enabled); err != nil {
		return fmt.Errorf("upsert thread reply preference: %w", err)
	}

	return nil
}

func (s *Store) PersonaID(ctx context.Context, userID string) (string, error) {
	if s == nil || s.pool == nil {
		return "", nil
	}

	userID = strings.TrimSpace(userID)
	if userID == "" {
		return "", nil
	}

	var personaID string

	err := s.pool.QueryRow(ctx, queryGetPersonaID, userID).Scan(&personaID)
	if errors.Is(err, pgx.ErrNoRows) {
		return "", nil
	}

	if err != nil {
		return "", fmt.Errorf("query persona preference: %w", err)
	}

	return personaID, nil
}

func (s *Store) SetPersonaID(ctx context.Context, userID, personaID string) error {
	if s == nil || s.pool == nil {
		return errors.New("user preference store unavailable")
	}

	userID = strings.TrimSpace(userID)
	if userID == "" {
		return errors.New("user id is required")
	}

	if _, err := s.pool.Exec(ctx, querySetPersonaID, userID, strings.TrimSpace(personaID)); err != nil {
		return fmt.Errorf("upsert persona preference: %w", err)
	}

	return nil
}
