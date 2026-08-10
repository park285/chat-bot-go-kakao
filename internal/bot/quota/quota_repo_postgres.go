package quota

import (
	"context"
	"errors"
	"fmt"
	"time"

	"github.com/jackc/pgx/v5"
	"github.com/jackc/pgx/v5/pgxpool"
)

type PostgresRepo struct {
	db *pgxpool.Pool
}

func NewPostgresRepo(db *pgxpool.Pool) *PostgresRepo {
	return &PostgresRepo{db: db}
}

func (r *PostgresRepo) GetUsage(ctx context.Context, userID string, date time.Time) (int, error) {
	var count int

	err := r.db.QueryRow(ctx, queryGetUsage, userID, date).Scan(&count)
	if errors.Is(err, pgx.ErrNoRows) {
		return 0, nil
	}

	if err != nil {
		return 0, fmt.Errorf("select image_quota_usage: %w", err)
	}

	return count, nil
}

func (r *PostgresRepo) Release(ctx context.Context, userID string, date time.Time) error {
	if _, err := r.db.Exec(ctx, queryReleaseUsage, userID, date); err != nil {
		return fmt.Errorf("release image quota: %w", err)
	}

	return nil
}

func (r *PostgresRepo) Reserve(ctx context.Context, userID string, date time.Time, limit int) (ReserveResult, error) {
	var result ReserveResult

	if err := r.db.QueryRow(ctx, queryReserveUsage, userID, date, limit).Scan(&result.Allowed, &result.Used); err != nil {
		return ReserveResult{}, fmt.Errorf("reserve image quota: %w", err)
	}

	return result, nil
}
