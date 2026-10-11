package draw

import (
	"context"
	"crypto/rand"
	"fmt"
	"sync"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/quota"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

type QuotaExceeded struct {
	Used  int
	Limit int
}

type QuotaReservation struct {
	Remaining int
	UsedDate  time.Time
}
type quotaTestRuntime interface {
	ReserveQuota(context.Context, string) (QuotaReservation, *QuotaExceeded, bool, error)
	ReleaseQuota(context.Context, string, QuotaReservation) bool
}

type testDrawReservation struct {
	user        string
	reservation QuotaReservation
}

type testDrawOperations struct {
	runtime      quotaTestRuntime
	mu           sync.Mutex
	reservations map[string]testDrawReservation
}

func (d *testDrawOperations) ReserveDraw(ctx context.Context, meta *types.MessageContext, exempt bool, _ time.Duration) (quota.DrawOperation, error) {
	reservation := QuotaReservation{Remaining: -1}

	if !exempt {
		var (
			exceeded    *QuotaExceeded
			unavailable bool
			err         error
		)

		reservation, exceeded, unavailable, err = d.runtime.ReserveQuota(ctx, meta.UserID)

		if exceeded != nil {
			return quota.DrawOperation{}, &quota.ExceededError{Used: exceeded.Used, Limit: exceeded.Limit}
		}

		if unavailable {
			return quota.DrawOperation{}, quota.ErrUnavailable
		}

		if err != nil {
			return quota.DrawOperation{}, fmt.Errorf("reserve fixture quota: %w", err)
		}
	}

	op := quota.DrawOperation{New: true, MessageID: meta.CanonicalMessageID, ClaimToken: rand.Text(), State: quota.DrawReserved, Remaining: reservation.Remaining}

	d.mu.Lock()
	defer d.mu.Unlock()

	if d.reservations == nil {
		d.reservations = make(map[string]testDrawReservation)
	}

	d.reservations[op.ClaimToken] = testDrawReservation{meta.UserID, reservation}

	return op, nil
}

func (*testDrawOperations) StartDraw(context.Context, quota.DrawOperation) error { return nil }
func (*testDrawOperations) CheckDraw(context.Context, quota.DrawOperation) error { return nil }
func (d *testDrawOperations) FinishDraw(ctx context.Context, op quota.DrawOperation, state quota.DrawState) error {
	d.mu.Lock()

	reserved, ok := d.reservations[op.ClaimToken]
	delete(d.reservations, op.ClaimToken)
	d.mu.Unlock()

	if ok && state == quota.DrawReleased && reserved.reservation.Remaining >= 0 {
		d.runtime.ReleaseQuota(ctx, reserved.user, reserved.reservation)
	}

	return nil
}
