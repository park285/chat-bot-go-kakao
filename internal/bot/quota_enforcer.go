//nolint:wsl_v5 // 쿼터 정책 분기는 경로별 반환을 인접하게 둔다.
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

// Execute는 쿼터를 선차감(reserve)한 뒤 생성 함수를 실행한다.
//
//nolint:gocognit,gocyclo,nestif // 쿼터 정책 분기는 제품 동작을 직접 드러내야 하므로 한 함수에 둔다.
func (e *QuotaEnforcer) Execute(ctx context.Context, userID string, fn func() (*DrawImageResult, error)) (*DrawImageResult, int, error) {
	if e == nil {
		result, err := fn()
		if err != nil {
			return nil, -1, fmt.Errorf("image generation: %w", err)
		}

		return result, -1, nil
	}

	if e.unavailable || e.repo == nil {
		if e.failOpen {
			result, err := fn()
			if err != nil {
				return nil, -1, fmt.Errorf("image generation: %w", err)
			}

			return result, -1, nil
		}

		return nil, -1, ErrQuotaUnavailable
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
			result, genErr := fn()
			if genErr != nil {
				return nil, -1, fmt.Errorf("image generation: %w", genErr)
			}

			return result, -1, nil
		}

		return nil, -1, fmt.Errorf("reserve image quota: %w", err)
	}

	if !reserved.Allowed {
		return nil, 0, &QuotaExceededError{Used: reserved.Used, Limit: e.limit}
	}

	result, fnErr := fn()
	remaining := e.limit - reserved.Used
	if fnErr != nil {
		return nil, remaining, fmt.Errorf("image generation: %w", fnErr)
	}

	return result, remaining, nil
}
