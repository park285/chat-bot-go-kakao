package statedb

import (
	"context"
	"database/sql"
	"errors"
	"fmt"
)

var ErrOriginMissing = errors.New("state database has no origin receipt; writer cannot start")

func RecordFreshOrigin(ctx context.Context, db *DB) error {
	return Write(ctx, db, func(tx *Tx) error {
		if _, err := tx.ExecContext(ctx, recordFreshOriginSQL, tx.NowMS()); err != nil {
			return fmt.Errorf("record fresh origin: %w", err)
		}

		return nil
	})
}

func RecordImportedOrigin(ctx context.Context, tx *Tx, sourceTargetID, counts string) error {
	if _, err := tx.ExecContext(ctx, recordImportedOriginSQL, sourceTargetID, tx.NowMS(), counts); err != nil {
		return fmt.Errorf("record imported origin: %w", err)
	}

	return nil
}

type Origin struct {
	Disposition    string
	SourceTargetID sql.NullString
}

func ReadOrigin(ctx context.Context, db *DB) (Origin, error) {
	var origin Origin

	err := db.Reader().QueryRowContext(ctx, readOriginSQL).Scan(&origin.Disposition, &origin.SourceTargetID)
	if errors.Is(err, sql.ErrNoRows) {
		return Origin{}, ErrOriginMissing
	}

	if err != nil {
		return Origin{}, fmt.Errorf("statedb: read origin receipt: %w", err)
	}

	return origin, nil
}

func RequireOrigin(ctx context.Context, db *DB) error {
	_, err := ReadOrigin(ctx, db)

	return err
}
