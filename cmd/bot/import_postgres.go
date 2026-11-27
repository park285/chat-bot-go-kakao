package main

import (
	"context"
	"errors"
	"flag"
	"fmt"
	"io"
	"log/slog"
	"maps"
	"slices"
	"time"

	"github.com/park285/shared-go/core/envutil"
	"github.com/park285/shared-go/postgres/pgxdb"

	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/storage/statedb"
	"github.com/kapu/chat-bot-go-kakao/internal/storage/statedb/pgimport"
)

const importPostgresCommand = "import-postgres"

func runImportPostgres(ctx context.Context, args []string, stdout, stderr io.Writer) int {
	flags := flag.NewFlagSet(importPostgresCommand, flag.ContinueOnError)
	flags.SetOutput(stderr)

	targetID := flags.String("target-id", "", "독립적으로 확인한 PostgreSQL 영수증 UUID")

	if err := flags.Parse(args); err != nil || flags.NArg() != 0 || *targetID == "" {
		return 2
	}

	databaseURL, err := envutil.StringOrSecretFile("DATABASE_URL")
	if err == nil && databaseURL == "" {
		err = errors.New("DATABASE_URL is required")
	}

	if err != nil {
		reportStartupFailure(stderr, "load import source", err)

		return 1
	}

	logger := slog.New(slog.NewJSONHandler(stderr, nil))

	db, err := statedb.Open(ctx, config.StateDBPathFromEnv(), logger)
	if err != nil {
		reportStartupFailure(stderr, "open state database", err)

		return 1
	}

	result, importErr := importPostgres(ctx, databaseURL, db, *targetID, logger)
	if importErr == nil {
		importErr = printImportResult(stdout, result)
	}

	if err := errors.Join(importErr, db.Close(context.WithoutCancel(ctx))); err != nil {
		reportStartupFailure(stderr, importPostgresCommand, err)

		return 1
	}

	return 0
}

func importPostgres(ctx context.Context, databaseURL string, db *statedb.DB, targetID string, logger *slog.Logger) (pgimport.Result, error) {
	pool, err := pgxdb.OpenPoolDSN(ctx, databaseURL, pgxdb.Options{
		Logger: logger,
		Pool:   pgxdb.PoolConfig{MaxConns: 2},
		Ping:   pgxdb.PingConfig{PingTimeout: 5 * time.Second},
	})
	if err != nil {
		return pgimport.Result{}, fmt.Errorf("open PostgreSQL source: %w", err)
	}
	defer pool.Close()

	result, err := pgimport.Import(ctx, pool, db, targetID)
	if err != nil {
		return pgimport.Result{}, fmt.Errorf("import into state database: %w", err)
	}

	return result, nil
}

func printImportResult(stdout io.Writer, result pgimport.Result) error {
	var err error

	for _, table := range slices.Sorted(maps.Keys(result.Rows)) {
		_, writeErr := fmt.Fprintf(stdout, "rows %s=%d\n", table, result.Rows[table])

		err = errors.Join(err, writeErr)
	}

	for _, column := range slices.Sorted(maps.Keys(result.MillisecondCollisions)) {
		_, writeErr := fmt.Fprintf(stdout, "millisecond_collisions %s=%d\n", column, result.MillisecondCollisions[column])

		err = errors.Join(err, writeErr)
	}

	_, writeErr := fmt.Fprintf(stdout, "imported source_target_id=%s\n", result.SourceTargetID)

	return errors.Join(err, writeErr)
}
