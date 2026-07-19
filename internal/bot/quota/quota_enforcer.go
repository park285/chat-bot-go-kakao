package quota

import (
	"context"
	"errors"
	"fmt"
	"log/slog"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/draw"
	bottypes "github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

func kstToday(now time.Time) time.Time {
	y, m, d := now.In(bottypes.KSTZone).Date()

	return time.Date(y, m, d, 0, 0, 0, 0, bottypes.KSTZone)
}

var (
	ErrExceeded    = errors.New("image quota exceeded")
	ErrUnavailable = errors.New("image quota unavailable")
)

type ExceededError struct {
	Used  int
	Limit int
}

func (e *ExceededError) Error() string {
	return fmt.Sprintf("image quota exceeded: used %d of %d", e.Used, e.Limit)
}

func (e *ExceededError) Unwrap() error { return ErrExceeded }

type Repo interface {
	Reserve(ctx context.Context, userID string, date time.Time, limit int) (ReserveResult, error)
	Release(ctx context.Context, userID string, date time.Time) error
	GetUsage(ctx context.Context, userID string, date time.Time) (int, error)
}

type ReserveResult struct {
	Allowed bool
	Used    int
}

type Reservation struct {
	Remaining int
	UsedDate  time.Time
}

type Snapshot struct {
	Used     int
	Limit    int
	UsedDate time.Time
}

type Enforcer struct {
	repo        Repo
	limit       int
	now         func() time.Time
	logger      *slog.Logger
	failOpen    bool
	unavailable bool
}

func NewEnforcer(repo Repo, limit int, logger *slog.Logger) *Enforcer {
	return NewEnforcerWithPolicy(repo, limit, false, logger)
}

func NewEnforcerWithPolicy(repo Repo, limit int, failOpen bool, logger *slog.Logger) *Enforcer {
	return &Enforcer{
		repo:        repo,
		limit:       limit,
		now:         time.Now,
		logger:      logger,
		failOpen:    failOpen,
		unavailable: repo == nil,
	}
}

func NewUnavailableEnforcer(limit int, failOpen bool, logger *slog.Logger) *Enforcer {
	return &Enforcer{
		limit:       limit,
		now:         time.Now,
		logger:      logger,
		failOpen:    failOpen,
		unavailable: true,
	}
}

func (e *Enforcer) Limit() int { return e.limit }

// Snapshot은 예약을 만들지 않고 오늘의 KST 사용량만 읽는다.
func (e *Enforcer) Snapshot(ctx context.Context, userID string) (Snapshot, error) {
	if e == nil || e.unavailable || e.repo == nil {
		return Snapshot{}, ErrUnavailable
	}

	today := kstToday(e.now())

	used, err := e.repo.GetUsage(ctx, userID, today)
	if err != nil {
		return Snapshot{}, fmt.Errorf("get image quota snapshot: %w", err)
	}

	return Snapshot{Used: used, Limit: e.limit, UsedDate: today}, nil
}

func (e *Enforcer) Reserve(ctx context.Context, userID string) (Reservation, error) {
	if e == nil {
		return Reservation{Remaining: -1}, nil
	}

	if e.unavailable || e.repo == nil {
		if e.failOpen {
			return Reservation{Remaining: -1}, nil
		}

		return Reservation{Remaining: -1}, ErrUnavailable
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
			return Reservation{Remaining: -1}, nil
		}

		return Reservation{Remaining: -1}, fmt.Errorf("reserve image quota: %w", err)
	}

	if !reserved.Allowed {
		return Reservation{Remaining: 0}, &ExceededError{Used: reserved.Used, Limit: e.limit}
	}

	return Reservation{Remaining: e.limit - reserved.Used, UsedDate: today}, nil
}

func (e *Enforcer) Execute(ctx context.Context, userID string, fn func() (*draw.DrawImageResult, error)) (*draw.DrawImageResult, int, error) {
	reservation, err := e.Reserve(ctx, userID)
	if err != nil {
		return nil, reservation.Remaining, fmt.Errorf("reserve image quota: %w", err)
	}

	result, fnErr := fn()
	if fnErr != nil {
		// remaining >= 0일 때만 실제 예약이 소비된 상태다(fail-open/미가용 경로는 -1).
		if reservation.Remaining >= 0 {
			e.Release(ctx, userID, reservation.UsedDate)
		}

		return nil, reservation.Remaining, fmt.Errorf("image generation: %w", fnErr)
	}

	return result, reservation.Remaining, nil
}

const quotaReleaseTimeout = 3 * time.Second

func (e *Enforcer) Release(ctx context.Context, userID string, usedDate time.Time) bool {
	if e == nil || e.repo == nil {
		return false
	}

	releaseCtx, cancel := context.WithTimeout(context.WithoutCancel(ctx), quotaReleaseTimeout)
	defer cancel()

	if err := e.repo.Release(releaseCtx, userID, usedDate); err != nil {
		if e.logger != nil {
			e.logger.LogAttrs(releaseCtx, slog.LevelWarn, "quota_release_failed",
				slog.String("user_id", userID),
				slog.String("error", err.Error()))
		}

		return false
	}

	return true
}
