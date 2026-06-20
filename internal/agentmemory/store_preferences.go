package agentmemory

import (
	"context"
	"errors"
	"fmt"
	"strings"

	"github.com/jackc/pgx/v5"
	"github.com/jackc/pgx/v5/pgconn"
)

// ChatSettings는 사용자별 모델/temperature 설정이다.
type ChatSettings struct {
	Model       string
	Temperature *float64
}

func (s *Store) IsMemoryEnabled(ctx context.Context, userID string) (bool, error) {
	if s == nil || s.pool == nil {
		return true, nil
	}

	userID = strings.TrimSpace(userID)
	if userID == "" {
		return true, nil
	}

	var enabled bool

	err := s.pool.QueryRow(ctx, `SELECT memory_enabled FROM user_preferences WHERE user_id = $1`, userID).Scan(&enabled)
	if errors.Is(err, pgx.ErrNoRows) {
		return true, nil
	}

	if err != nil {
		if isUndefinedSchemaError(err) {
			return false, fmt.Errorf("memory preference schema unavailable: %w", err)
		}

		return false, fmt.Errorf("query memory preference: %w", err)
	}

	return enabled, nil
}

func (s *Store) SetMemoryEnabled(ctx context.Context, userID string, enabled bool) error {
	if s == nil || s.pool == nil {
		return errors.New("agentmemory store unavailable")
	}

	userID = strings.TrimSpace(userID)
	if userID == "" {
		return errors.New("user id is required")
	}

	if _, err := s.pool.Exec(ctx,
		`INSERT INTO user_preferences (user_id, memory_enabled, created_at, updated_at)
		 VALUES ($1, $2, now(), now())
		 ON CONFLICT (user_id) DO UPDATE SET memory_enabled = $2, updated_at = now()`,
		userID, enabled,
	); err != nil {
		return fmt.Errorf("upsert memory preference: %w", err)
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

	err := s.pool.QueryRow(ctx, `SELECT chat_model, chat_temperature FROM user_preferences WHERE user_id = $1`, userID).
		Scan(&settings.Model, &settings.Temperature)
	if errors.Is(err, pgx.ErrNoRows) {
		return ChatSettings{}, nil
	}

	if err != nil {
		if isUndefinedSchemaError(err) {
			return ChatSettings{}, nil
		}

		return ChatSettings{}, fmt.Errorf("query chat settings: %w", err)
	}

	return settings, nil
}

func (s *Store) SetChatSettings(ctx context.Context, userID string, settings ChatSettings) error {
	if s == nil || s.pool == nil {
		return errors.New("agentmemory store unavailable")
	}

	userID = strings.TrimSpace(userID)
	if userID == "" {
		return errors.New("user id is required")
	}

	if _, err := s.pool.Exec(ctx,
		`INSERT INTO user_preferences (user_id, memory_enabled, chat_model, chat_temperature, created_at, updated_at)
		 VALUES ($1, true, $2, $3, now(), now())
		 ON CONFLICT (user_id) DO UPDATE SET chat_model = $2, chat_temperature = $3, updated_at = now()`,
		userID, strings.TrimSpace(settings.Model), settings.Temperature,
	); err != nil {
		return fmt.Errorf("upsert chat settings: %w", err)
	}

	return nil
}

func isUndefinedSchemaError(err error) bool {
	var pgErr *pgconn.PgError

	if errors.As(err, &pgErr) {
		// 42P01 undefined_table, 42703 undefined_column — 마이그레이션 누락 시 graceful 처리.
		return pgErr.Code == "42P01" || pgErr.Code == "42703"
	}

	return false
}
