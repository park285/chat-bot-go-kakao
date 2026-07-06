package quota

import (
	"context"
	"database/sql"
	"errors"
	"fmt"
	"time"
)

var ErrRuntimeSchemaMigrationDisabled = errors.New("runtime DB schema migration is no longer supported; run cmd/db-migrate before service start")

type PostgresRepo struct {
	db *sql.DB
}

func NewPostgresRepo(db *sql.DB) *PostgresRepo {
	return &PostgresRepo{db: db}
}

func MigrateSchema(context.Context, *sql.DB) error {
	return ErrRuntimeSchemaMigrationDisabled
}

func (r *PostgresRepo) GetUsage(ctx context.Context, userID string, date time.Time) (int, error) {
	var count int

	err := r.db.QueryRowContext(ctx, queryGetUsage, userID, date).Scan(&count)
	if err == sql.ErrNoRows {
		return 0, nil
	}

	if err != nil {
		return 0, fmt.Errorf("select image_quota_usage: %w", err)
	}

	return count, nil
}

func (r *PostgresRepo) Reserve(ctx context.Context, userID string, date time.Time, limit int) (ReserveResult, error) {
	var used int

	err := r.db.QueryRowContext(ctx, queryReserveUsage, userID, date, limit).Scan(&used)
	if err == sql.ErrNoRows {
		current, getErr := r.GetUsage(ctx, userID, date)
		if getErr != nil {
			return ReserveResult{}, fmt.Errorf("load current quota usage after reserve miss: %w", getErr)
		}

		return ReserveResult{Allowed: false, Used: current}, nil
	}

	if err != nil {
		return ReserveResult{}, fmt.Errorf("reserve image quota: %w", err)
	}

	return ReserveResult{Allowed: true, Used: used}, nil
}
