package dbmigrate

import (
	"context"
	"errors"
	"fmt"
	"maps"
	"time"

	"github.com/jackc/pgx/v5"
	"github.com/park285/shared-go/postgres/pgxdb"
)

type receiptSet map[string]time.Time

func (receipts receiptSet) load(ctx context.Context, tx pgx.Tx) error {
	rows, err := pgxdb.Query(ctx, tx, loadReceiptsSQL)
	if err != nil {
		return fmt.Errorf("read migration receipts: %w", err)
	}
	defer rows.Close()

	clear(receipts)

	for rows.Next() {
		var name string

		var appliedAt time.Time

		if err := rows.Scan(&name, &appliedAt); err != nil {
			return fmt.Errorf("read recorded timestamp: %w", err)
		}

		if _, duplicate := receipts[name]; duplicate {
			return fmt.Errorf("duplicate migration receipt: %s", name)
		}

		receipts[name] = appliedAt.UTC()
	}

	if err := rows.Err(); err != nil {
		return fmt.Errorf("read migration receipt set: %w", err)
	}

	return nil
}

func (r release) applySuffix(ctx context.Context, tx pgx.Tx, first int) error {
	expected := make(receiptSet)

	if _, err := pgxdb.Exec(ctx, tx, setInstallingEmptyDatabaseSQL, fmt.Sprint(first == 0)); err != nil {
		return fmt.Errorf("bind installation origin: %w", err)
	}

	if first != 0 {
		if _, err := pgxdb.Exec(ctx, tx, lockSchemaMigrationsSQL); err != nil {
			return fmt.Errorf("lock original receipts: %w", err)
		}

		if err := expected.load(ctx, tx); err != nil {
			return err
		}
	}

	actual := make(receiptSet, len(expected)+len(r.names)-first)

	for _, name := range r.names[first:] {
		if err := r.applyFile(ctx, tx, name, expected, actual); err != nil {
			return fmt.Errorf("apply %s: %w", name, err)
		}
	}

	return nil
}

func (r release) applyFile(ctx context.Context, tx pgx.Tx, name string, expected, actual receiptSet) error {
	if err := r.execute(ctx, tx, name); err != nil {
		return err
	}

	restore, err := settleFileConstraints(ctx, tx)
	if err != nil {
		return err
	}

	if err := actual.verify(ctx, tx, expected); err != nil {
		return err
	}

	var appliedAt time.Time

	if err := pgxdb.QueryRow(ctx, tx, insertSchemaMigrationSQL, name).Scan(&appliedAt); err != nil {
		return fmt.Errorf("record executed migration: %w", err)
	}

	expected[name] = appliedAt.UTC()
	if err := actual.verify(ctx, tx, expected); err != nil {
		return err
	}

	if restore != "" {
		if _, err := tx.Exec(ctx, restore); err != nil { //nolint:forbidigo // constraintModesSQL이 만든 SET CONSTRAINTS 문장을 실행한다.
			return fmt.Errorf("restore initially deferred constraints: %w", err)
		}
	}

	return nil
}

func settleFileConstraints(ctx context.Context, tx pgx.Tx) (string, error) {
	var immediate, deferred, ambiguous string

	if err := pgxdb.QueryRow(ctx, tx, constraintModesSQL).Scan(&immediate, &deferred, &ambiguous); err != nil {
		return "", fmt.Errorf("read declared constraint modes: %w", err)
	}

	if ambiguous != "" {
		return "", fmt.Errorf("cannot restore mixed initial modes for constraint %s", ambiguous)
	}

	if immediate != "" {
		if _, err := tx.Exec(ctx, immediate); err != nil { //nolint:forbidigo // constraintModesSQL이 만든 SET CONSTRAINTS 문장을 실행한다.
			return "", fmt.Errorf("resolve deferred constraints: %w", err)
		}
	}

	return deferred, nil
}

func (receipts receiptSet) verify(ctx context.Context, tx pgx.Tx, expected receiptSet) error {
	if err := receipts.load(ctx, tx); err != nil {
		return err
	}

	if !maps.Equal(expected, receipts) {
		return errors.New("executed migrations modified original receipts")
	}

	return nil
}
