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

var (
	ErrQuotaExceeded    = errors.New("image quota exceeded")
	ErrQuotaUnavailable = errors.New("image quota unavailable")
)

type QuotaExceededError struct {
	Used  int
	Limit int
}

func (e *QuotaExceededError) Error() string {
	return fmt.Sprintf("image quota exceeded: used %d of %d", e.Used, e.Limit)
}

func (e *QuotaExceededError) Unwrap() error { return ErrQuotaExceeded }

type QuotaRepo interface {
	Reserve(ctx context.Context, userID string, date time.Time, limit int) (QuotaReserveResult, error)
	GetUsage(ctx context.Context, userID string, date time.Time) (int, error)
}

type QuotaReserveResult struct {
	Allowed bool
	Used    int
}

type QuotaEnforcer struct {
	repo        QuotaRepo
	limit       int
	now         func() time.Time
	logger      *slog.Logger
	failOpen    bool
	unavailable bool
}

func NewQuotaEnforcer(repo QuotaRepo, limit int, logger *slog.Logger) *QuotaEnforcer {
	return NewQuotaEnforcerWithPolicy(repo, limit, false, logger)
}

func NewQuotaEnforcerWithPolicy(repo QuotaRepo, limit int, failOpen bool, logger *slog.Logger) *QuotaEnforcer {
	return &QuotaEnforcer{
		repo:        repo,
		limit:       limit,
		now:         time.Now,
		logger:      logger,
		failOpen:    failOpen,
		unavailable: repo == nil,
	}
}

func NewUnavailableQuotaEnforcer(limit int, failOpen bool, logger *slog.Logger) *QuotaEnforcer {
	return &QuotaEnforcer{
		limit:       limit,
		now:         time.Now,
		logger:      logger,
		failOpen:    failOpen,
		unavailable: true,
	}
}

func (e *QuotaEnforcer) Limit() int { return e.limit }

// Reserve는 이미지 생성 작업을 시작하기 전에 쿼터를 예약한다.
func (e *QuotaEnforcer) Reserve(ctx context.Context, userID string) (int, error) {
	if e == nil {
		return -1, nil
	}

	if e.unavailable || e.repo == nil {
		if e.failOpen {
			return -1, nil
		}

		return -1, ErrQuotaUnavailable
	}

	today := kstToday(e.now())

	reserved, err := e.repo.Reserve(ctx, userID, today, e.limit)
	if err != nil {
		if e.logger != nil {
			e.logger.LogAttrs(ctx, slog.LevelWarn, "quota_reserve_failed",
				slog.String("user_id", userID),
				slog.String("error", err.Error()))
		}

		if e.failOpen {
			return -1, nil
		}

		return -1, fmt.Errorf("reserve image quota: %w", err)
	}

	if !reserved.Allowed {
		return 0, &QuotaExceededError{Used: reserved.Used, Limit: e.limit}
	}

	return e.limit - reserved.Used, nil
}

// Execute는 쿼터를 선차감(reserve)한 뒤 생성 함수를 실행한다.
func (e *QuotaEnforcer) Execute(ctx context.Context, userID string, fn func() (*DrawImageResult, error)) (*DrawImageResult, int, error) {
	remaining, err := e.Reserve(ctx, userID)
	if err != nil {
		return nil, remaining, fmt.Errorf("reserve image quota: %w", err)
	}

	result, fnErr := fn()
	if fnErr != nil {
		return nil, remaining, fmt.Errorf("image generation: %w", fnErr)
	}

	return result, remaining, nil
}
