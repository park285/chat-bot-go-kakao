package quota

import (
	"context"
	"database/sql"
	"fmt"
	"time"
)

const quotaDDL = `CREATE TABLE IF NOT EXISTS image_quota_usage (
    user_id     TEXT NOT NULL,
    used_date   DATE NOT NULL,
    usage_count INT  NOT NULL DEFAULT 0,
    PRIMARY KEY (user_id, used_date)
)`

type PostgresRepo struct {
	db *sql.DB
}

func NewPostgresRepo(db *sql.DB) *PostgresRepo {
	return &PostgresRepo{db: db}
}

func MigrateSchema(ctx context.Context, db *sql.DB) error {
	if _, err := db.ExecContext(ctx, quotaDDL); err != nil {
		return fmt.Errorf("migrate image_quota_usage: %w", err)
	}

	return nil
}

func (r *PostgresRepo) GetUsage(ctx context.Context, userID string, date time.Time) (int, error) {
	var count int

	err := r.db.QueryRowContext(ctx,
		"SELECT usage_count FROM image_quota_usage WHERE user_id = $1 AND used_date = $2",
		userID, date,
	).Scan(&count)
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

	err := r.db.QueryRowContext(ctx,
		`INSERT INTO image_quota_usage (user_id, used_date, usage_count)
         VALUES ($1, $2, 1)
         ON CONFLICT (user_id, used_date)
         DO UPDATE
            SET usage_count = image_quota_usage.usage_count + 1
          WHERE image_quota_usage.usage_count < $3
         RETURNING usage_count`,
		userID, date, limit,
	).Scan(&used)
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
