package pgwrite

import (
	"context"
	"errors"
	"fmt"
	"strings"

	"github.com/jackc/pgx/v5"
	"github.com/jackc/pgx/v5/pgconn"
	"github.com/jackc/pgx/v5/pgxpool"
	"github.com/park285/shared-go/postgres/pgxdb"
)

var ErrCommitUnknown = errors.New("postgres commit outcome unknown")

func Run(ctx context.Context, pool *pgxpool.Pool, unavailable error, apply func(pgx.Tx) error, rejection ...error) (result error) {
	tx, err := pool.BeginTx(ctx, pgx.TxOptions{IsoLevel: pgx.ReadCommitted})
	if err != nil {
		return errors.Join(unavailable, ctx.Err())
	}

	committing := false

	defer func() {
		if !committing {
			if rollbackErr := pgxdb.Rollback(ctx, tx); rollbackErr != nil && !errors.Is(rollbackErr, pgx.ErrTxClosed) {
				result = errors.Join(result, unavailable)
			}
		}
	}()

	if err := apply(tx); err != nil {
		for _, known := range rejection {
			if errors.Is(err, known) {
				return err
			}
		}

		return errors.Join(unavailable, ctx.Err())
	}

	committing = true

	if err := tx.Commit(ctx); err != nil {
		if commitUnknown(err) {
			return errors.Join(ErrCommitUnknown, unavailable, ctx.Err())
		}

		return errors.Join(unavailable, ctx.Err())
	}

	return nil
}

func Savepoint(ctx context.Context, tx pgx.Tx, apply func(pgx.Tx) error) error {
	sub, err := tx.Begin(ctx)
	if err != nil {
		return fmt.Errorf("begin savepoint: %w", err)
	}

	if applyErr := apply(sub); applyErr != nil {
		if rollbackErr := pgxdb.Rollback(ctx, sub); rollbackErr != nil {
			return fmt.Errorf("roll back savepoint: %w", rollbackErr)
		}

		return applyErr
	}

	if err := sub.Commit(ctx); err != nil {
		return fmt.Errorf("release savepoint: %w", err)
	}

	return nil
}

func commitUnknown(err error) bool {
	if errors.Is(err, pgx.ErrTxCommitRollback) || pgconn.SafeToRetry(err) {
		return false
	}

	server, ok := errors.AsType[*pgconn.PgError](err)

	return !ok || strings.HasPrefix(server.Code, "08") || server.Code == "40003" || server.Severity == "FATAL" || server.Severity == "PANIC"
}
