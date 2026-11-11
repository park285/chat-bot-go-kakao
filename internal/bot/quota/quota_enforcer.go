package quota

import (
	"context"
	"errors"
	"fmt"
	"time"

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

// Enforcer는 사용량을 usage로 읽고, transaction이 필요한 draw operation은 draws로 실행한다. 운영에서는 둘이 같은 저장소다.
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

// Snapshot은 예약을 만들지 않고 오늘의 KST 사용량만 읽는다.
func (e *Enforcer) Snapshot(ctx context.Context, userID string) (Snapshot, error) {
	if e == nil || e.usage == nil {
		return Snapshot{}, ErrUnavailable
	}

	today := kstToday(e.now())

	used, err := e.usage.GetUsage(ctx, userID, today)
	if err != nil {
		return Snapshot{}, fmt.Errorf("get image quota snapshot: %w", err)
	}

	return Snapshot{Used: used, Limit: e.limit, UsedDate: today}, nil
}
