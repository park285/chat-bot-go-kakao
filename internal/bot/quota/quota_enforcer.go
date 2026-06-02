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
	GetUsage(ctx context.Context, userID string, date time.Time) (int, error)
}

type ReserveResult struct {
	Allowed bool
	Used    int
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

func (e *Enforcer) Reserve(ctx context.Context, userID string) (int, error) {
	if e == nil {
		return -1, nil
	}

	if e.unavailable || e.repo == nil {
		if e.failOpen {
			return -1, nil
		}

		return -1, ErrUnavailable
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
		return 0, &ExceededError{Used: reserved.Used, Limit: e.limit}
	}

	return e.limit - reserved.Used, nil
}

func (e *Enforcer) Execute(ctx context.Context, userID string, fn func() (*draw.DrawImageResult, error)) (*draw.DrawImageResult, int, error) {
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
