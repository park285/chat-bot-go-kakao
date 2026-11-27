package memoryv2

import (
	"context"
	"errors"
	"fmt"

	"github.com/ncruces/go-sqlite3"

	"github.com/kapu/chat-bot-go-kakao/internal/storage/statedb"
)

var errContextStorage = errors.New("session context storage failure")

func contextDBError(err error) error {
	if err == nil {
		return nil
	}

	for _, known := range [...]error{context.Canceled, context.DeadlineExceeded, errContextOwner, errUnsupportedSessionMemorySnapshot, errRecentTooShort, errPrefixFirstMismatch, errPrefixLastMismatch, errVersionMismatch} {
		if errors.Is(err, known) {
			return known
		}
	}

	if engine, ok := errors.AsType[*sqlite3.Error](err); ok {
		return fmt.Errorf("%w (sqlite %d)", errContextStorage, int(engine.ExtendedCode()))
	}

	return errContextStorage
}

func (r *Repository) mutate(ctx context.Context, sid string, apply func(*statedb.Tx) error) error {
	if r == nil || r.db == nil {
		return errRepositoryUnavailable
	}

	err := statedb.Run(ctx, r.db, errContextStorage, func(tx *statedb.Tx) error {
		if _, err := tx.ExecContext(ctx, deleteExpiredPartsSQL, sid, tx.NowMS()); err != nil {
			return fmt.Errorf("delete expired context parts: %w", err)
		}

		return apply(tx)
	}, errContextOwner, errUnsupportedSessionMemorySnapshot, errRecentTooShort, errPrefixFirstMismatch, errPrefixLastMismatch, errVersionMismatch)
	if err != nil {
		return fmt.Errorf("write session context: %w", err)
	}

	return nil
}

func savePart(ctx context.Context, tx *statedb.Tx, sid, part, body string) error {
	if _, err := tx.ExecContext(ctx, savePartSQL, sid, part, body); err != nil {
		return fmt.Errorf("save context part %s: %w", part, err)
	}

	return nil
}

func refreshExpiry(ctx context.Context, tx *statedb.Tx, sid string, seconds int) error {
	if _, err := tx.ExecContext(ctx, refreshExpirySQL, sid, seconds, tx.NowMS()); err != nil {
		return fmt.Errorf("refresh context expiry: %w", err)
	}

	return nil
}

func PruneExpired(ctx context.Context, tx *statedb.Tx, limit int) (int64, error) {
	if limit <= 0 {
		return 0, errors.New("session context prune limit must be positive")
	}

	result, err := tx.ExecContext(ctx, pruneContextPartsSQL, limit, tx.NowMS())
	if err != nil {
		return 0, contextDBError(err)
	}

	pruned, err := result.RowsAffected()
	if err != nil {
		return 0, contextDBError(err)
	}

	return pruned, nil
}
