package dbmigrate

import (
	"context"
	"errors"
	"fmt"
	"maps"
	"time"

	"github.com/jackc/pgx/v5"
)

type receiptSet map[string]time.Time

func (receipts receiptSet) load(ctx context.Context, tx pgx.Tx) error {
	rows, err := tx.Query(ctx, "SELECT filename, applied_at FROM public.schema_migrations")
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

	if first != 0 {
		if _, err := tx.Exec(ctx, "LOCK TABLE public.schema_migrations IN SHARE ROW EXCLUSIVE MODE"); err != nil {
			return fmt.Errorf("lock original receipts: %w", err)
		}

		if err := expected.load(ctx, tx); err != nil {
			return err
		}
	}

	actual := make(receiptSet, len(expected)+len(r.names)-first)

	for _, name := range r.names[first:] {
		if err := r.execute(ctx, tx, name); err != nil {
			return err
		}

		if err := actual.verify(ctx, tx, expected); err != nil {
			return fmt.Errorf("verify receipts after %s: %w", name, err)
		}

		var appliedAt time.Time

		if err := tx.QueryRow(ctx, `INSERT INTO public.schema_migrations (filename) VALUES ($1) RETURNING applied_at`, name).Scan(&appliedAt); err != nil {
			return fmt.Errorf("record executed migration %s: %w", name, err)
		}

		expected[name] = appliedAt.UTC()
	}

	return actual.verify(ctx, tx, expected)
}

func (receipts receiptSet) verify(ctx context.Context, tx pgx.Tx, expected receiptSet) error {
	if _, err := tx.Exec(ctx, "SET CONSTRAINTS ALL IMMEDIATE"); err != nil {
		return fmt.Errorf("resolve deferred constraints: %w", err)
	}

	if err := receipts.load(ctx, tx); err != nil {
		return err
	}

	if !maps.Equal(expected, receipts) {
		return errors.New("executed migrations modified original receipts")
	}

	return nil
}
