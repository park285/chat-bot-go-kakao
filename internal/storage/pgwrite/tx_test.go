package pgwrite

import (
	"errors"
	"io"
	"strings"
	"testing"

	"github.com/jackc/pgx/v5"
	"github.com/jackc/pgx/v5/pgconn"
	"github.com/park285/shared-go/postgres/pgxdb"

	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/migrateddb"
)

func TestCommitClassification(t *testing.T) {
	t.Parallel()

	for _, tc := range []struct {
		err     error
		unknown bool
	}{
		{pgx.ErrTxCommitRollback, false},
		{&pgconn.PgError{Severity: "ERROR", Code: "23505"}, false},
		{&pgconn.PgError{Severity: "ERROR", Code: "40003"}, true},
		{&pgconn.PgError{Severity: "FATAL", Code: "57P01"}, true},
		{io.ErrUnexpectedEOF, true},
	} {
		if got := commitUnknown(tc.err); got != tc.unknown {
			t.Errorf("commitUnknown(%v) = %t, want %t", tc.err, got, tc.unknown)
		}
	}
}

func TestDeferredWriteRejectionIsDefiniteAndRedacted(t *testing.T) {
	t.Parallel()

	ctx := t.Context()
	pool := migrateddb.New(t)
	unavailable := errors.New("storage failure")

	if _, err := pool.Exec(ctx, `CREATE TABLE write_fixture (v text UNIQUE DEFERRABLE INITIALLY DEFERRED)`); err != nil {
		t.Fatal(err)
	}

	const marker = "private-duplicate"

	err := Run(ctx, pool, unavailable, func(tx pgx.Tx) error {
		_, err := tx.Exec(ctx, `INSERT INTO write_fixture VALUES ($1), ($1)`, marker)
		return err
	})

	if !errors.Is(err, unavailable) || errors.Is(err, ErrCommitUnknown) || strings.Contains(err.Error(), marker) {
		t.Fatalf("deferred rejection returned incorrect outcome: %v", err)
	}

	var count int

	if err := pool.QueryRow(ctx, `SELECT count(*) FROM write_fixture`).Scan(&count); err != nil || count != 0 {
		t.Fatalf("stored rows = %d, err = %v", count, err)
	}
}

func TestSavepointRollsBackOnlyTheFailedStep(t *testing.T) {
	t.Parallel()

	ctx := t.Context()
	pool := migrateddb.New(t)
	rejected := errors.New("step rejected")

	if _, err := pool.Exec(ctx, `CREATE TABLE savepoint_fixture (v text)`); err != nil {
		t.Fatal(err)
	}

	tx, err := pool.Begin(ctx)
	if err != nil {
		t.Fatal(err)
	}

	defer func() {
		if rollbackErr := pgxdb.Rollback(ctx, tx); rollbackErr != nil {
			t.Error(rollbackErr)
		}
	}()

	kept := Savepoint(ctx, tx, func(sub pgx.Tx) error {
		_, execErr := sub.Exec(ctx, `INSERT INTO savepoint_fixture VALUES ('kept')`)
		return execErr
	})

	failed := Savepoint(ctx, tx, func(sub pgx.Tx) error {
		if _, execErr := sub.Exec(ctx, `INSERT INTO savepoint_fixture VALUES ('discarded')`); execErr != nil {
			return execErr
		}

		return rejected
	})

	if kept != nil || !errors.Is(failed, rejected) {
		t.Fatalf("savepoint outcomes = %v, %v", kept, failed)
	}

	if commitErr := tx.Commit(ctx); commitErr != nil {
		t.Fatal(commitErr)
	}

	var values []string

	rows, err := pool.Query(ctx, `SELECT v FROM savepoint_fixture ORDER BY v`)
	if err == nil {
		values, err = pgx.CollectRows(rows, pgx.RowTo[string])
	}

	if err != nil || len(values) != 1 || values[0] != "kept" {
		t.Fatalf("stored values = %v, err = %v", values, err)
	}
}
