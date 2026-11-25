package session

import (
	"context"
	"errors"
	"fmt"
	"strings"
	"time"

	"github.com/jackc/pgx/v5"
	"github.com/jackc/pgx/v5/pgxpool"
	"github.com/park285/shared-go/postgres/pgxdb"

	"github.com/kapu/chat-bot-go-kakao/internal/storage/pgwrite"
)

var (
	errCatalogUnavailable = errors.New("session catalog unavailable")
	errInvalidSessionID   = errors.New("invalid session id: not a ULID")
	errPublicationBlocked = errors.New("session owner missing or deletion in progress")
)

type PGSessionCatalog struct {
	pool       *pgxpool.Pool
	sessionTTL time.Duration
}

func NewPGSessionCatalog(pool *pgxpool.Pool, sessionTTL time.Duration) *PGSessionCatalog {
	return &PGSessionCatalog{pool: pool, sessionTTL: sessionTTL}
}

func (c *PGSessionCatalog) CreateSession(ctx context.Context, roomID, userID, sessionID string) (SessionRef, error) {
	ref := SessionRef{SessionID: sessionID, LastActivity: time.Now().UTC().Truncate(time.Second)}
	if err := c.setActiveSessionAt(ctx, roomID, userID, sessionID, ref.LastActivity); err != nil {
		return SessionRef{}, fmt.Errorf("create session: %w", err)
	}

	return ref, nil
}

func (c *PGSessionCatalog) SetActiveSession(ctx context.Context, roomID, userID, sessionID string) error {
	return c.setActiveSessionAt(ctx, roomID, userID, sessionID, time.Now())
}

func (c *PGSessionCatalog) LoadSession(ctx context.Context, binding ThreadBinding) error {
	binding = normalizeThreadBinding(binding)
	if !ValidateSessionID(binding.SessionID) || binding.RoomID == "" || binding.UserID == "" {
		return errPublicationBlocked
	}

	if c == nil || c.pool == nil {
		return errCatalogUnavailable
	}

	err := pgwrite.Run(ctx, c.pool, errCatalogUnavailable, func(tx pgx.Tx) error {
		if binding.ThreadID != "" {
			if _, err := pgxdb.Exec(ctx, tx, bindThreadSQL, binding.RoomID, binding.UserID, binding.ThreadID, binding.SessionID); err != nil {
				return classifyThreadBindingError(err)
			}
		}

		return publishSession(ctx, tx, binding.RoomID, binding.UserID, binding.SessionID, time.Now(), c.sessionTTL)
	}, ErrThreadBindingConflict, ErrThreadBindingOwnerUnavailable, errPublicationBlocked)
	if err != nil {
		return fmt.Errorf("load session: %w", err)
	}

	return nil
}

func (c *PGSessionCatalog) setActiveSessionAt(ctx context.Context, roomID, userID, sessionID string, at time.Time) error {
	if !ValidateSessionID(sessionID) {
		return errInvalidSessionID
	}

	if c == nil || c.pool == nil {
		return errCatalogUnavailable
	}

	return publishSession(ctx, c.pool, strings.TrimSpace(roomID), strings.TrimSpace(userID), sessionID, at, c.sessionTTL)
}

func publishSession(ctx context.Context, db pgxdb.Querier, roomID, userID, sessionID string, at time.Time, ttl time.Duration,
) error {
	var allowed bool

	if err := pgxdb.QueryRow(ctx, db, touchSessionCatalogSQL,
		roomID, userID, sessionID, float64(at.Unix()), ttl.Milliseconds()).Scan(&allowed); err != nil {
		return fmt.Errorf("publish session: %w", err)
	}

	if !allowed {
		return errPublicationBlocked
	}

	return nil
}

func (c *PGSessionCatalog) ListSessions(ctx context.Context, roomID, userID string, limit int) ([]SessionRef, error) {
	if c == nil || c.pool == nil {
		return nil, errCatalogUnavailable
	}

	if limit <= 0 {
		return []SessionRef{}, nil
	}

	rows, listErr := pgxdb.Query(ctx, c.pool, listSessionsSQL, strings.TrimSpace(roomID), strings.TrimSpace(userID), limit)
	if listErr != nil {
		return nil, fmt.Errorf("list sessions: %w", listErr)
	}

	refs, listErr := pgx.CollectRows(rows, func(row pgx.CollectableRow) (SessionRef, error) {
		var (
			ref   SessionRef
			score float64
		)

		if err := row.Scan(&ref.SessionID, &score); err != nil {
			return SessionRef{}, fmt.Errorf("read session score: %w", err)
		}

		ref.LastActivity = time.Unix(int64(score), 0).UTC()

		return ref, nil
	})
	if listErr != nil {
		return nil, fmt.Errorf("read sessions: %w", listErr)
	}

	return refs, nil
}

func (c *PGSessionCatalog) GetActiveSession(ctx context.Context, roomID, userID string) (string, error) {
	if c == nil || c.pool == nil {
		return "", errCatalogUnavailable
	}

	var sid string

	err := pgxdb.QueryRow(ctx, c.pool, getActiveSessionSQL, strings.TrimSpace(roomID), strings.TrimSpace(userID)).Scan(&sid)

	if errors.Is(err, pgx.ErrNoRows) {
		return "", nil
	}

	if err != nil {
		return "", fmt.Errorf("get active session: %w", err)
	}

	return sid, nil
}

func (c *PGSessionCatalog) DeleteSession(ctx context.Context, roomID, userID, sessionID string) error {
	return c.mutate(ctx, sessionID, func(tx pgx.Tx) error {
		var owned bool

		err := pgxdb.QueryRow(ctx, tx, deleteSessionSQL, strings.TrimSpace(roomID), strings.TrimSpace(userID), sessionID).Scan(&owned)
		if err != nil {
			return fmt.Errorf("remove session state: %w", err)
		}

		if !owned {
			return errors.New("session deletion requires confirmed owner and tombstone")
		}

		return nil
	})
}

func (c *PGSessionCatalog) PinSession(ctx context.Context, sessionID string) error {
	return c.setPinned(ctx, sessionID, true)
}

func (c *PGSessionCatalog) UnpinSession(ctx context.Context, sessionID string) error {
	return c.setPinned(ctx, sessionID, false)
}

func (c *PGSessionCatalog) setPinned(ctx context.Context, sessionID string, pinned bool) error {
	return c.mutate(ctx, sessionID, func(tx pgx.Tx) error {
		tag, err := pgxdb.Exec(ctx, tx, setPinnedSQL, sessionID, pinned)
		if err != nil {
			return fmt.Errorf("update session pin: %w", err)
		}

		if tag.RowsAffected() != 1 {
			return errPublicationBlocked
		}

		_, err = pgxdb.Exec(ctx, tx, refreshPinnedContextExpirySQL, sessionID, pinned, int64(c.sessionTTL/time.Second))
		if err != nil {
			return fmt.Errorf("change session retention: %w", err)
		}

		return nil
	})
}

func (c *PGSessionCatalog) mutate(ctx context.Context, sessionID string, apply func(pgx.Tx) error) (err error) {
	if !ValidateSessionID(sessionID) {
		return errInvalidSessionID
	}

	if c == nil || c.pool == nil {
		return errCatalogUnavailable
	}

	tx, err := c.pool.Begin(ctx)
	if err != nil {
		return fmt.Errorf("mutate session catalog: %w", err)
	}

	defer pgxdb.RollbackDeferred(ctx, tx, &err)

	if _, err = pgxdb.Exec(ctx, tx, lockReplySessionSQL, sessionID); err != nil {
		return fmt.Errorf("mutate session catalog: lock session: %w", err)
	}

	if err = apply(tx); err != nil {
		return fmt.Errorf("mutate session catalog: %w", err)
	}

	if err = tx.Commit(ctx); err != nil {
		return fmt.Errorf("mutate session catalog: %w", err)
	}

	return nil
}
