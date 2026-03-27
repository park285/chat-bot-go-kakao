package bot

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

type PostgresQuotaRepo struct {
	db *sql.DB
}

func NewPostgresQuotaRepo(ctx context.Context, db *sql.DB) (*PostgresQuotaRepo, error) {
	if _, err := db.ExecContext(ctx, quotaDDL); err != nil {
		return nil, fmt.Errorf("bootstrap image_quota_usage: %w", err)
	}

	return &PostgresQuotaRepo{db: db}, nil
}

func (r *PostgresQuotaRepo) GetUsage(ctx context.Context, userID string, date time.Time) (int, error) {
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

func (r *PostgresQuotaRepo) Increment(ctx context.Context, userID string, date time.Time) (int, error) {
	var count int

	err := r.db.QueryRowContext(ctx,
		`INSERT INTO image_quota_usage (user_id, used_date, usage_count)
         VALUES ($1, $2, 1)
         ON CONFLICT (user_id, used_date)
         DO UPDATE SET usage_count = image_quota_usage.usage_count + 1
         RETURNING usage_count`,
		userID, date,
	).Scan(&count)
	if err != nil {
		return 0, fmt.Errorf("upsert image_quota_usage: %w", err)
	}

	return count, nil
}
