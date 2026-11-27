package session

import (
	"context"
	"database/sql"
	"errors"
	"fmt"
	"strings"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/session/memoryv2"
	"github.com/kapu/chat-bot-go-kakao/internal/storage/statedb"
)

var (
	errCatalogUnavailable = errors.New("session catalog unavailable")
	errInvalidSessionID   = errors.New("invalid session id: not a ULID")
	errPublicationBlocked = errors.New("session owner missing or deletion in progress")
)

type StateSessionCatalog struct {
	db         *statedb.DB
	sessionTTL time.Duration
}

func NewStateSessionCatalog(db *statedb.DB, sessionTTL time.Duration) *StateSessionCatalog {
	return &StateSessionCatalog{db: db, sessionTTL: sessionTTL}
}

func (c *StateSessionCatalog) CreateSession(ctx context.Context, roomID, userID, sessionID string) (SessionRef, error) {
	ref := SessionRef{SessionID: sessionID, LastActivity: time.Now().UTC().Truncate(time.Second)}
	if err := c.setActiveSessionAt(ctx, roomID, userID, sessionID, ref.LastActivity); err != nil {
		return SessionRef{}, fmt.Errorf("create session: %w", err)
	}

	return ref, nil
}

func (c *StateSessionCatalog) SetActiveSession(ctx context.Context, roomID, userID, sessionID string) error {
	return c.setActiveSessionAt(ctx, roomID, userID, sessionID, time.Now())
}

func (c *StateSessionCatalog) LoadSession(ctx context.Context, binding ThreadBinding) error {
	binding = normalizeThreadBinding(binding)
	if !ValidateSessionID(binding.SessionID) || binding.RoomID == "" || binding.UserID == "" {
		return errPublicationBlocked
	}

	if c == nil || c.db == nil {
		return errCatalogUnavailable
	}

	err := statedb.Run(ctx, c.db, errCatalogUnavailable, func(tx *statedb.Tx) error {
		if binding.ThreadID != "" {
			if _, err := bindExplicitThread(ctx, tx, binding); err != nil {
				return err
			}
		}

		return publishSession(ctx, tx, binding.RoomID, binding.UserID, binding.SessionID, time.Now(), c.sessionTTL)
	}, ErrThreadBindingConflict, ErrThreadBindingOwnerUnavailable, errPublicationBlocked)
	if err != nil {
		return fmt.Errorf("load session: %w", err)
	}

	return nil
}

func (c *StateSessionCatalog) setActiveSessionAt(ctx context.Context, roomID, userID, sessionID string, at time.Time) error {
	if !ValidateSessionID(sessionID) {
		return errInvalidSessionID
	}

	if c == nil || c.db == nil {
		return errCatalogUnavailable
	}

	err := statedb.Write(ctx, c.db, func(tx *statedb.Tx) error {
		return publishSession(ctx, tx, strings.TrimSpace(roomID), strings.TrimSpace(userID), sessionID, at, c.sessionTTL)
	})
	if err != nil {
		return fmt.Errorf("publish session: %w", err)
	}

	return nil
}

func publishSession(ctx context.Context, tx *statedb.Tx, roomID, userID, sessionID string, at time.Time, ttl time.Duration) error {
	allowed, err := memoryv2.TouchSessionCatalog(ctx, tx, memoryv2.CatalogTouch{
		RoomID: roomID, UserID: userID, SessionID: sessionID,
		Activity: float64(at.Unix()), TTL: ttl, Activate: true,
	})
	if err != nil {
		return fmt.Errorf("publish session: %w", err)
	}

	if !allowed {
		return errPublicationBlocked
	}

	return nil
}

func (c *StateSessionCatalog) ListSessions(ctx context.Context, roomID, userID string, limit int) ([]SessionRef, error) {
	if c == nil || c.db == nil {
		return nil, errCatalogUnavailable
	}

	if limit <= 0 {
		return []SessionRef{}, nil
	}

	rows, err := c.db.Reader().QueryContext(ctx, listSessionsSQL, strings.TrimSpace(roomID), strings.TrimSpace(userID), limit, time.Now().UnixMilli())
	if err != nil {
		return nil, fmt.Errorf("list sessions: %w", err)
	}
	defer rows.Close()

	refs := []SessionRef{}

	for rows.Next() {
		var (
			ref   SessionRef
			score float64
		)

		if err := rows.Scan(&ref.SessionID, &score); err != nil {
			return nil, fmt.Errorf("read session score: %w", err)
		}

		ref.LastActivity = time.Unix(int64(score), 0).UTC()
		refs = append(refs, ref)
	}

	if err := rows.Err(); err != nil {
		return nil, fmt.Errorf("read sessions: %w", err)
	}

	return refs, nil
}

func (c *StateSessionCatalog) GetActiveSession(ctx context.Context, roomID, userID string) (string, error) {
	if c == nil || c.db == nil {
		return "", errCatalogUnavailable
	}

	var sid string

	err := c.db.Reader().QueryRowContext(ctx, getActiveSessionSQL, strings.TrimSpace(roomID), strings.TrimSpace(userID), time.Now().UnixMilli()).Scan(&sid)

	if errors.Is(err, sql.ErrNoRows) {
		return "", nil
	}

	if err != nil {
		return "", fmt.Errorf("get active session: %w", err)
	}

	return sid, nil
}

func (c *StateSessionCatalog) DeleteSession(ctx context.Context, roomID, userID, sessionID string) error {
	roomID, userID = strings.TrimSpace(roomID), strings.TrimSpace(userID)

	return c.mutate(ctx, sessionID, func(tx *statedb.Tx) error {
		var owned bool

		if err := tx.QueryRowContext(ctx, deleteSessionOwnerSQL, roomID, userID, sessionID).Scan(&owned); err != nil {
			return fmt.Errorf("remove session state: %w", err)
		}

		if !owned {
			return errors.New("session deletion requires confirmed owner and tombstone")
		}

		if _, err := tx.ExecContext(ctx, deleteSessionPartsSQL, sessionID); err != nil {
			return fmt.Errorf("remove session context: %w", err)
		}

		for _, query := range [...]string{deleteSessionActiveSQL, deleteSessionIndexSQL} {
			if _, err := tx.ExecContext(ctx, query, roomID, userID, sessionID); err != nil {
				return fmt.Errorf("remove session catalog state: %w", err)
			}
		}

		return nil
	})
}

func (c *StateSessionCatalog) PinSession(ctx context.Context, sessionID string) error {
	return c.setPinned(ctx, sessionID, true)
}

func (c *StateSessionCatalog) UnpinSession(ctx context.Context, sessionID string) error {
	return c.setPinned(ctx, sessionID, false)
}

func (c *StateSessionCatalog) setPinned(ctx context.Context, sessionID string, pinned bool) error {
	return c.mutate(ctx, sessionID, func(tx *statedb.Tx) error {
		updated, err := execRows(ctx, tx, setPinnedSQL, sessionID, pinned, tx.NowMS())
		if err != nil {
			return fmt.Errorf("update session pin: %w", err)
		}

		if updated != 1 {
			return errPublicationBlocked
		}

		if _, err := tx.ExecContext(ctx, deleteExpiredContextSQL, sessionID, tx.NowMS()); err != nil {
			return fmt.Errorf("drop expired session context: %w", err)
		}

		if _, err := tx.ExecContext(ctx, refreshPinnedContextExpirySQL, sessionID, pinned, int64(c.sessionTTL/time.Second), tx.NowMS()); err != nil {
			return fmt.Errorf("change session retention: %w", err)
		}

		return nil
	})
}

func (c *StateSessionCatalog) mutate(ctx context.Context, sessionID string, apply func(*statedb.Tx) error) error {
	if !ValidateSessionID(sessionID) {
		return errInvalidSessionID
	}

	if c == nil || c.db == nil {
		return errCatalogUnavailable
	}

	if err := statedb.Write(ctx, c.db, apply); err != nil {
		return fmt.Errorf("mutate session catalog: %w", err)
	}

	return nil
}
