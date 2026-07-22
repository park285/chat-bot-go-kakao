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

type ChatSettings struct {
	Model       string
	Temperature *float64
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

func (s *Store) GetChatSettings(ctx context.Context, userID string) (ChatSettings, error) {
	if s == nil || s.pool == nil {
		return ChatSettings{}, nil
	}

	userID = strings.TrimSpace(userID)
	if userID == "" {
		return ChatSettings{}, nil
	}

	var settings ChatSettings

	err := s.pool.QueryRow(ctx, queryGetChatSettings, userID).Scan(&settings.Model, &settings.Temperature)
	if errors.Is(err, pgx.ErrNoRows) {
		return ChatSettings{}, nil
	}

	if err != nil {
		return ChatSettings{}, fmt.Errorf("query chat settings: %w", err)
	}

	return settings, nil
}

func (s *Store) SetChatSettings(ctx context.Context, userID string, settings ChatSettings) error {
	if s == nil || s.pool == nil {
		return errors.New("user preference store unavailable")
	}

	userID = strings.TrimSpace(userID)
	if userID == "" {
		return errors.New("user id is required")
	}

	if _, err := s.pool.Exec(ctx, querySetChatSettings, userID, strings.TrimSpace(settings.Model), settings.Temperature); err != nil {
		return fmt.Errorf("upsert chat settings: %w", err)
	}

	return nil
}
