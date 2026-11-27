package main

import (
	"context"
	"errors"
	"flag"
	"fmt"
	"io"
	"log/slog"
	"maps"
	"os"
	"path/filepath"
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
	rehearse := flags.Bool("rehearse", false, "임시 SQLite에 전체 이관을 실행한 뒤 버린다. PostgreSQL writer lease와 STATE_DB_PATH는 건드리지 않는다")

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

	run := importRun{
		databaseURL: databaseURL, targetID: *targetID, stdout: stdout, stderr: stderr,
		logger: slog.New(slog.NewJSONHandler(stderr, nil)),
	}

	if *rehearse {
		return run.rehearse(ctx)
	}

	return run.into(ctx, config.StateDBPathFromEnv(), false)
}

type importRun struct {
	databaseURL string
	targetID    string
	stdout      io.Writer
	stderr      io.Writer
	logger      *slog.Logger
}

func (r importRun) rehearse(ctx context.Context) int {
	dir, err := os.MkdirTemp("", "chatbotgo-rehearsal-")
	if err != nil {
		reportStartupFailure(r.stderr, "create rehearsal directory", err)

		return 1
	}

	code := r.into(ctx, filepath.Join(dir, "state.db"), true)
	if err := os.RemoveAll(dir); err != nil {
		reportStartupFailure(r.stderr, "remove rehearsal directory", err)

		return 1
	}

	return code
}

func (r importRun) into(ctx context.Context, statePath string, rehearse bool) int {
	db, err := statedb.Open(ctx, statePath, r.logger)
	if err != nil {
		reportStartupFailure(r.stderr, "open state database", err)

		return 1
	}

	result, importErr := importPostgres(ctx, r.databaseURL, db, r.targetID, rehearse, r.logger)
	if importErr == nil {
		importErr = printImportResult(r.stdout, result, rehearse)
	}

	if err := errors.Join(importErr, db.Close(context.WithoutCancel(ctx))); err != nil {
		reportStartupFailure(r.stderr, importPostgresCommand, err)

		return 1
	}

	return 0
}

func importPostgres(ctx context.Context, databaseURL string, db *statedb.DB, targetID string, rehearse bool, logger *slog.Logger) (pgimport.Result, error) {
	pool, err := pgxdb.OpenPoolDSN(ctx, databaseURL, pgxdb.Options{
		Logger: logger,
		Pool:   pgxdb.PoolConfig{MaxConns: 2},
		Ping:   pgxdb.PingConfig{PingTimeout: 5 * time.Second},
	})
	if err != nil {
		return pgimport.Result{}, fmt.Errorf("open PostgreSQL source: %w", err)
	}
	defer pool.Close()

	run := pgimport.Import

	if rehearse {
		run = pgimport.Rehearse
	}

	result, err := run(ctx, pool, db, targetID)
	if err != nil {
		return pgimport.Result{}, fmt.Errorf("import into state database: %w", err)
	}

	return result, nil
}

func printImportResult(stdout io.Writer, result pgimport.Result, rehearse bool) error {
	var err error

	for _, table := range slices.Sorted(maps.Keys(result.Rows)) {
		_, writeErr := fmt.Fprintf(stdout, "rows %s=%d\n", table, result.Rows[table])

		err = errors.Join(err, writeErr)
	}

	for _, column := range slices.Sorted(maps.Keys(result.MillisecondCollisions)) {
		_, writeErr := fmt.Fprintf(stdout, "millisecond_collisions %s=%d\n", column, result.MillisecondCollisions[column])

		err = errors.Join(err, writeErr)
	}

	outcome := "imported"

	if rehearse {
		outcome = "rehearsed"
	}

	_, writeErr := fmt.Fprintf(stdout, "%s source_target_id=%s\n", outcome, result.SourceTargetID)

	return errors.Join(err, writeErr)
}
