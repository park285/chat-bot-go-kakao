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

func readReceipts(ctx context.Context, tx pgx.Tx) (receiptSet, error) {
	rows, err := tx.Query(ctx, "SELECT filename, applied_at FROM public.schema_migrations")
	if err != nil {
		return nil, fmt.Errorf("read original migration receipts: %w", err)
	}
	defer rows.Close()

	receipts := make(receiptSet)

	for rows.Next() {
		var name string

		var appliedAt time.Time

		if err := rows.Scan(&name, &appliedAt); err != nil {
			return nil, fmt.Errorf("read recorded timestamp: %w", err)
		}

		receipts[name] = appliedAt.UTC()
	}

	if err := rows.Err(); err != nil {
		return nil, fmt.Errorf("read migration receipt set: %w", err)
	}

	return receipts, nil
}

func (r release) applySuffix(ctx context.Context, tx pgx.Tx, first int) error {
	expected := make(receiptSet)

	if first != 0 {
		if _, err := tx.Exec(ctx, "LOCK TABLE public.schema_migrations IN SHARE ROW EXCLUSIVE MODE"); err != nil {
			return fmt.Errorf("lock original receipts: %w", err)
		}

		original, err := readReceipts(ctx, tx)
		if err != nil {
			return err
		}

		expected = original
	}

	for _, name := range r.names[first:] {
		if err := r.execute(ctx, tx, name); err != nil {
			return err
		}

		var appliedAt time.Time

		if err := tx.QueryRow(ctx, `INSERT INTO public.schema_migrations (filename) VALUES ($1) RETURNING applied_at`, name).Scan(&appliedAt); err != nil {
			return fmt.Errorf("record executed migration %s: %w", name, err)
		}

		expected[name] = appliedAt.UTC()
	}

	actual, err := readReceipts(ctx, tx)
	if err != nil {
		return err
	}

	if !maps.Equal(expected, actual) {
		return errors.New("executed migrations modified original receipts")
	}

	return nil
}
