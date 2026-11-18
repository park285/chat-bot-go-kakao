package quota

import (
	"context"
	"errors"
	"fmt"
	"time"

	bottypes "github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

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
	GetUsage(ctx context.Context, userID string, date time.Time) (int, error)
}

type ReserveResult struct {
	Allowed bool
	Used    int
}

type Snapshot struct {
	Used     int
	Limit    int
	UsedDate time.Time
}

type Enforcer struct {
	usage Repo
	draws *PostgresRepo
	limit int
	now   func() time.Time
}

func NewEnforcer(usage Repo, draws *PostgresRepo, limit int) *Enforcer {
	return &Enforcer{
		usage: usage,
		draws: draws,
		limit: limit,
		now:   time.Now,
	}
}

func (e *Enforcer) Limit() int { return e.limit }

func (e *Enforcer) Snapshot(ctx context.Context, userID string) (Snapshot, error) {
	if e == nil || e.usage == nil {
		return Snapshot{}, ErrUnavailable
	}

	today := bottypes.KSTDate(e.now())

	used, err := e.usage.GetUsage(ctx, userID, today)
	if err != nil {
		return Snapshot{}, fmt.Errorf("get image quota snapshot: %w", err)
	}

	return Snapshot{Used: used, Limit: e.limit, UsedDate: today}, nil
}
