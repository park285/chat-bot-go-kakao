package bot

import (
	"context"
	"errors"
	"fmt"
	"log/slog"
	"time"
)

var kstLoc = time.FixedZone("KST", 9*60*60)

func kstToday(now time.Time) time.Time {
	y, m, d := now.In(kstLoc).Date()

	return time.Date(y, m, d, 0, 0, 0, 0, kstLoc)
}

var ErrQuotaExceeded = errors.New("image quota exceeded")

type QuotaExceededError struct {
	Used  int
	Limit int
}

func (e *QuotaExceededError) Error() string {
	return fmt.Sprintf("image quota exceeded: used %d of %d", e.Used, e.Limit)
}

func (e *QuotaExceededError) Unwrap() error { return ErrQuotaExceeded }

type QuotaRepo interface {
	GetUsage(ctx context.Context, userID string, date time.Time) (int, error)
	Increment(ctx context.Context, userID string, date time.Time) (newCount int, err error)
}

type QuotaEnforcer struct {
	repo   QuotaRepo
	limit  int
	now    func() time.Time
	logger *slog.Logger
}

func NewQuotaEnforcer(repo QuotaRepo, limit int, logger *slog.Logger) *QuotaEnforcer {
	return &QuotaEnforcer{repo: repo, limit: limit, now: time.Now, logger: logger}
}

func (e *QuotaEnforcer) Limit() int { return e.limit }

// Execute checks quota, runs fn, deducts on success, returns remaining count.
// Remaining is -1 if quota state is unknown (DB error).
func (e *QuotaEnforcer) Execute(ctx context.Context, userID string, fn func() (*DrawImageResult, error)) (*DrawImageResult, int, error) {
	today := kstToday(e.now())

	used, err := e.repo.GetUsage(ctx, userID, today)
	if err != nil {
		e.logger.LogAttrs(ctx, slog.LevelWarn, "quota_check_failed",
			slog.String("user_id", userID),
			slog.String("error", err.Error()))

		r, fnErr := fn()
		if fnErr != nil {
			return nil, -1, fmt.Errorf("image generation: %w", fnErr)
		}

		return r, -1, nil
	}

	if used >= e.limit {
		return nil, 0, &QuotaExceededError{Used: used, Limit: e.limit}
	}

	result, fnErr := fn()
	if fnErr != nil {
		return nil, 0, fmt.Errorf("image generation: %w", fnErr)
	}

	newCount, err := e.repo.Increment(ctx, userID, today)
	if err != nil {
		e.logger.LogAttrs(ctx, slog.LevelError, "quota_deduct_failed",
			slog.String("user_id", userID),
			slog.String("error", err.Error()))

		return result, -1, nil
	}

	return result, e.limit - newCount, nil
}
