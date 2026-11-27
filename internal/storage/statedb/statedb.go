package statedb

import (
	"context"
	"database/sql"
	"embed"
	jsonv2 "encoding/json/v2"
	"errors"
	"fmt"
	"log/slog"
	"strings"
	"time"

	"github.com/ncruces/go-sqlite3"
	"github.com/park285/shared-go/sqlite/sqlitedb"
)

const (
	readConns          = 4
	connMaxIdleTime    = 30 * time.Second
	busyTimeout        = 5 * time.Second
	journalSizeLimit   = 64 << 20
	checkpointInterval = 5 * time.Minute
)

var ErrCommitUnknown = errors.New("state commit outcome unknown")

//go:embed migrations/*.sql
var migrationAssets embed.FS

type DB = sqlitedb.DB

type Tx struct {
	*sql.Tx

	Now time.Time
}

func (tx *Tx) NowMS() int64 {
	return tx.Now.UnixMilli()
}

func Options(path string, logger *slog.Logger) sqlitedb.Options {
	return sqlitedb.Options{
		Path:               path,
		ReadConns:          readConns,
		ConnMaxIdleTime:    connMaxIdleTime,
		BusyTimeout:        busyTimeout,
		JournalSizeLimit:   journalSizeLimit,
		CheckpointInterval: checkpointInterval,
		Logger:             logger,
	}
}

func Open(ctx context.Context, path string, logger *slog.Logger) (*DB, error) {
	migrations, err := sqlitedb.LoadMigrations(migrationAssets, "migrations")
	if err != nil {
		return nil, fmt.Errorf("statedb: load migrations: %w", err)
	}

	db, err := sqlitedb.Open(ctx, Options(path, logger))
	if err != nil {
		return nil, fmt.Errorf("statedb: open: %w", err)
	}

	if err := db.Migrate(ctx, migrations); err != nil {
		return nil, errors.Join(fmt.Errorf("statedb: migrate: %w", err), db.Close(context.WithoutCancel(ctx)))
	}

	return db, nil
}

func Attach(ctx context.Context, path string, logger *slog.Logger) (*DB, error) {
	db, err := sqlitedb.Attach(ctx, Options(path, logger))
	if err != nil {
		return nil, fmt.Errorf("statedb: attach: %w", err)
	}

	return db, nil
}

func Write(ctx context.Context, db *DB, apply func(*Tx) error) error {
	if db == nil {
		return errors.New("statedb: database is required")
	}

	if err := db.WriteTx(ctx, func(tx *sql.Tx) error {
		return apply(&Tx{Tx: tx, Now: time.Now()})
	}); err != nil {
		return fmt.Errorf("statedb: %w", err)
	}

	return nil
}

func Run(ctx context.Context, db *DB, unavailable error, apply func(*Tx) error, rejection ...error) error {
	err := Write(ctx, db, apply)
	if err == nil {
		return nil
	}

	for _, known := range rejection {
		if errors.Is(err, known) {
			return err
		}
	}

	if errors.Is(err, sqlitedb.ErrCommit) {
		return errors.Join(ErrCommitUnknown, unavailable, ctx.Err())
	}

	return errors.Join(unavailable, ctx.Err())
}

func IsUnique(err error) bool {
	return errors.Is(err, sqlite3.CONSTRAINT_UNIQUE) || errors.Is(err, sqlite3.CONSTRAINT_PRIMARYKEY)
}

func IsConstraint(err error) bool {
	return errors.Is(err, sqlite3.CONSTRAINT)
}

func IsTriggerRejection(err error, code string) bool {
	sqliteErr, ok := errors.AsType[*sqlite3.Error](err)
	if !ok || sqliteErr.ExtendedCode() != sqlite3.CONSTRAINT_TRIGGER {
		return false
	}

	return strings.Contains(sqliteErr.Error(), ": "+code+":")
}

func JSONList[T any](values []T) (string, error) {
	if values == nil {
		values = []T{}
	}

	return JSONValue(values)
}

func JSONValue(value any) (string, error) {
	encoded, err := jsonv2.Marshal(value)
	if err != nil {
		return "", fmt.Errorf("statedb: encode JSON parameter: %w", err)
	}

	return string(encoded), nil
}
