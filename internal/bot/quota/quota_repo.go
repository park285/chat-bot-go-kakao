package quota

import (
	"context"
	"database/sql"
	"errors"
	"fmt"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/storage/statedb"
)

type StateRepo struct {
	db *statedb.DB
}

func NewStateRepo(db *statedb.DB) *StateRepo {
	return &StateRepo{db: db}
}

func quotaDate(date time.Time) string {
	return date.Format(time.DateOnly)
}

func (r *StateRepo) GetUsage(ctx context.Context, userID string, date time.Time) (int, error) {
	var count int

	err := r.db.Reader().QueryRowContext(ctx, getUsageSQL, userID, quotaDate(date)).Scan(&count)
	if errors.Is(err, sql.ErrNoRows) {
		return 0, nil
	}

	if err != nil {
		return 0, fmt.Errorf("select image_quota_usage: %w", err)
	}

	return count, nil
}
