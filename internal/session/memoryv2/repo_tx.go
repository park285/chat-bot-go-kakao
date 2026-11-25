package memoryv2

import (
	"context"
	"errors"
	"fmt"

	"github.com/jackc/pgx/v5"
	"github.com/jackc/pgx/v5/pgconn"
	"github.com/park285/shared-go/postgres/pgxdb"

	"github.com/kapu/chat-bot-go-kakao/internal/storage/pgwrite"
)

var errContextStorage = errors.New("session context storage failure")

func contextDBError(err error) error {
	if err == nil {
		return nil
	}

	for _, known := range [...]error{context.Canceled, context.DeadlineExceeded, pgx.ErrTxCommitRollback, errContextOwner, errUnsupportedSessionMemorySnapshot, errRecentTooShort, errPrefixFirstMismatch, errPrefixLastMismatch, errVersionMismatch} {
		if errors.Is(err, known) {
			return known
		}
	}

	if server, ok := errors.AsType[*pgconn.PgError](err); ok {
		return fmt.Errorf("%w (%s)", errContextStorage, server.Code)
	}

	return errContextStorage
}

func (r *Repository) mutate(ctx context.Context, sid string, apply func(pgx.Tx) error) error {
	if r == nil || r.pool == nil {
		return errRepositoryUnavailable
	}

	err := pgwrite.Run(ctx, r.pool, errContextStorage, func(tx pgx.Tx) error {
		if _, err := pgxdb.Exec(ctx, tx, lockReplySessionSQL, sid); err != nil {
			return err
		}

		if _, err := pgxdb.Exec(ctx, tx, lockSessionPartsSQL, sid); err != nil {
			return err
		}

		if _, err := pgxdb.Exec(ctx, tx, deleteExpiredPartsSQL, sid); err != nil {
			return err
		}

		return apply(tx)
	}, errContextOwner, errUnsupportedSessionMemorySnapshot, errRecentTooShort, errPrefixFirstMismatch, errPrefixLastMismatch, errVersionMismatch)
	if err != nil {
		return fmt.Errorf("write session context: %w", err)
	}

	return nil
}

func savePart(ctx context.Context, tx pgx.Tx, sid, part, body string) error {
	_, err := pgxdb.Exec(ctx, tx, savePartSQL, sid, part, body)

	return err
}

func refreshExpiry(ctx context.Context, tx pgx.Tx, sid string, seconds int) error {
	_, err := pgxdb.Exec(ctx, tx, refreshExpirySQL, sid, seconds)

	return err
}

func PruneExpired(ctx context.Context, tx pgx.Tx, limit int) (int64, error) {
	if limit <= 0 {
		return 0, errors.New("session context prune limit must be positive")
	}

	tag, err := pgxdb.Exec(ctx, tx, pruneContextPartsSQL, limit)
	if err != nil {
		return 0, contextDBError(err)
	}

	return tag.RowsAffected(), nil
}
