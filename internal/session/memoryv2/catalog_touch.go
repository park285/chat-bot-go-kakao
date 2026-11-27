package memoryv2

import (
	"context"
	"errors"
	"fmt"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/storage/statedb"
)

const catalogSessionsPerOwner = 200

var errCatalogExpiry = errors.New("invalid session catalog expiry")

type CatalogTouch struct {
	RoomID    string
	UserID    string
	SessionID string
	Activity  float64
	TTL       time.Duration
	Activate  bool
}

func TouchSessionCatalog(ctx context.Context, tx *statedb.Tx, touch CatalogTouch) (bool, error) {
	ttl := touch.TTL.Milliseconds()
	if ttl <= 0 {
		return false, errCatalogExpiry
	}

	var allowed bool

	if err := tx.QueryRowContext(ctx, catalogTouchOwnerSQL, touch.RoomID, touch.UserID, touch.SessionID).Scan(&allowed); err != nil {
		return false, fmt.Errorf("read session catalog owner: %w", err)
	}

	if !allowed {
		return false, nil
	}

	now := tx.NowMS()
	steps := [...]catalogStep{
		{catalogDropExpiredSQL, []any{touch.RoomID, touch.UserID, now}},
		{catalogUpsertIndexSQL, []any{touch.RoomID, touch.UserID, touch.SessionID, touch.Activity, touch.Activate}},
		{catalogTrimIndexSQL, []any{touch.RoomID, touch.UserID, touch.SessionID, catalogSessionsPerOwner - 1}},
		activeCatalogStep(touch, now+ttl, now),
	}

	for _, step := range steps {
		if _, err := tx.ExecContext(ctx, step.query, step.args...); err != nil {
			return false, fmt.Errorf("touch session catalog: %w", err)
		}
	}

	return true, nil
}

type catalogStep struct {
	query string
	args  []any
}

func activeCatalogStep(touch CatalogTouch, expiresAt, now int64) catalogStep {
	if touch.Activate {
		return catalogStep{catalogActivateSQL, []any{touch.RoomID, touch.UserID, touch.SessionID, expiresAt}}
	}

	return catalogStep{catalogExtendActiveSQL, []any{touch.RoomID, touch.UserID, touch.SessionID, expiresAt, now}}
}
