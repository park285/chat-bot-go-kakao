package dbmigrate

import (
	"context"
	"fmt"

	"github.com/jackc/pgx/v5"
	"github.com/jackc/pgx/v5/pgconn"
	shareddb "github.com/park285/shared-go/v2/pkg/dbmigrate"

	migrations "github.com/kapu/chat-bot-go-kakao/scripts/migrations"
)

type DB interface {
	Exec(ctx context.Context, sql string, args ...any) (pgconn.CommandTag, error)
	QueryRow(ctx context.Context, sql string, args ...any) pgx.Row
}

func Apply(ctx context.Context, db DB, only ...string) error {
	exec := func(ctx context.Context, query string, args ...any) error {
		if _, err := db.Exec(ctx, query, args...); err != nil {
			return fmt.Errorf("exec migration statement: %w", err)
		}

		return nil
	}

	if err := shareddb.Apply(ctx, migrations.FS, exec, shareddb.ApplyOptions{
		Only:          only,
		Ledger:        &shareddb.Ledger{},
		LedgerQuerier: pgxRowQuerier{db: db},
	}); err != nil {
		return fmt.Errorf("apply migrations: %w", err)
	}

	return nil
}

type pgxRowQuerier struct{ db DB }

func (q pgxRowQuerier) QueryRow(ctx context.Context, query string, args ...any) shareddb.Row {
	return q.db.QueryRow(ctx, query, args...)
}

func Manifest() ([]string, error) {
	names, err := shareddb.Manifest(migrations.FS)
	if err != nil {
		return nil, fmt.Errorf("load migration manifest: %w", err)
	}

	return names, nil
}
