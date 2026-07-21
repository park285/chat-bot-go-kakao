package bot

import (
	"context"
	"errors"
	"fmt"
	"log/slog"
	"strings"
	"sync"
	"time"
)

const (
	defaultPaidWorkMaxWaiters = 1
	defaultPaidWorkWait       = 2 * time.Second
)

var (
	ErrPaidWorkIdentityUnavailable = errors.New("paid work execution partition unavailable")
	ErrPaidWorkLaneMismatch        = errors.New("paid work execution lane mismatch")
	ErrPaidWorkQueueFull           = errors.New("paid work user queue full")
	ErrPaidWorkWaitTimeout         = errors.New("paid work user wait timeout")
)

type paidWorkLimiter struct {
	mu         sync.Mutex
	slots      map[string]*paidWorkSlot
	maxWaiters int
	wait       time.Duration
}

type paidWorkSlot struct {
	permit  chan struct{}
	waiters int
}

func newPaidWorkLimiter(maxWaiters int, wait time.Duration) *paidWorkLimiter {
	if maxWaiters < 0 {
		maxWaiters = 0
	}

	if wait < 0 {
		wait = 0
	}

	return &paidWorkLimiter{
		slots:      make(map[string]*paidWorkSlot),
		maxWaiters: maxWaiters,
		wait:       wait,
	}
}

func (l *paidWorkLimiter) acquire(ctx context.Context, partition ExecutionPartition) (func(), error) {
	if l == nil {
		return func() {}, nil
	}

	if !partition.Valid() {
		return nil, ErrPaidWorkIdentityUnavailable
	}

	partitionKey := partition.PaidWorkKey()

	if ctx == nil {
		ctx = context.Background()
	}

	slot, acquired, err := l.reservePaidWorkSlot(partitionKey)
	if err != nil {
		return nil, fmt.Errorf("reserve paid work slot: %w", err)
	}

	if acquired {
		return l.releaseFunc(partitionKey, slot), nil
	}

	release, err := l.waitForPaidWorkSlot(ctx, partitionKey, slot)
	if err != nil {
		return nil, fmt.Errorf("wait for paid work slot: %w", err)
	}

	return release, nil
}

func (l *paidWorkLimiter) reservePaidWorkSlot(partitionKey string) (*paidWorkSlot, bool, error) {
	l.mu.Lock()
	defer l.mu.Unlock()

	slot := l.slots[partitionKey]
	if slot == nil {
		slot = &paidWorkSlot{permit: make(chan struct{}, 1)}
		l.slots[partitionKey] = slot
	}

	select {
	case slot.permit <- struct{}{}:
		return slot, true, nil
	default:
	}

	if slot.waiters >= l.maxWaiters {
		return nil, false, ErrPaidWorkQueueFull
	}

	slot.waiters++

	return slot, false, nil
}

func (l *paidWorkLimiter) waitForPaidWorkSlot(ctx context.Context, partitionKey string, slot *paidWorkSlot) (func(), error) {
	waitCtx := ctx
	cancel := func() {}

	if l.wait > 0 {
		waitCtx, cancel = context.WithTimeout(ctx, l.wait)
	}

	defer cancel()

	acquired := false

	select {
	case slot.permit <- struct{}{}:
		acquired = true
	case <-waitCtx.Done():
	}

	l.mu.Lock()

	slot.waiters--

	if !acquired {
		l.deleteIdleSlotLocked(partitionKey, slot)
	}

	l.mu.Unlock()

	if !acquired {
		if ctxErr := ctx.Err(); ctxErr != nil {
			return nil, fmt.Errorf("wait for paid work: %w", ctxErr)
		}

		return nil, fmt.Errorf("%w: %w", ErrPaidWorkWaitTimeout, waitCtx.Err())
	}

	if ctxErr := ctx.Err(); ctxErr != nil {
		l.release(partitionKey, slot)

		return nil, fmt.Errorf("paid work canceled after permit: %w", ctxErr)
	}

	return l.releaseFunc(partitionKey, slot), nil
}

func (l *paidWorkLimiter) releaseFunc(partitionKey string, slot *paidWorkSlot) func() {
	return sync.OnceFunc(func() {
		l.release(partitionKey, slot)
	})
}

func (l *paidWorkLimiter) release(partitionKey string, slot *paidWorkSlot) {
	select {
	case <-slot.permit:
	default:
		return
	}

	l.mu.Lock()
	l.deleteIdleSlotLocked(partitionKey, slot)
	l.mu.Unlock()
}

func (l *paidWorkLimiter) deleteIdleSlotLocked(partitionKey string, slot *paidWorkSlot) {
	if l.slots[partitionKey] == slot && slot.waiters == 0 && len(slot.permit) == 0 {
		delete(l.slots, partitionKey)
	}
}

func paidWorkPartition(meta *messageContext, lane ExecutionLane) (ExecutionPartition, error) {
	partition, err := resolvePaidWorkPartition(context.Background(), meta, lane)
	if err != nil {
		return ExecutionPartition{}, fmt.Errorf("resolve paid work partition: %w", err)
	}

	return partition, nil
}

func resolvePaidWorkPartition(ctx context.Context, meta *messageContext, lane ExecutionLane) (ExecutionPartition, error) {
	if partition, ok := executionPartitionFromContext(ctx); ok {
		if partition.Lane() != lane {
			return ExecutionPartition{}, fmt.Errorf(
				"%w: resolved=%s requested=%s",
				ErrPaidWorkLaneMismatch,
				partition.Lane(),
				lane,
			)
		}

		return partition, nil
	}

	if meta == nil {
		return ExecutionPartition{}, ErrPaidWorkIdentityUnavailable
	}

	partition, ok := ResolveExecutionPartition(meta.UserID, meta.RoomID, meta.ThreadID, lane)
	if !ok {
		return ExecutionPartition{}, ErrPaidWorkIdentityUnavailable
	}

	return partition, nil
}

func acquirePaidWork(ctx context.Context, service *Service, meta *messageContext, lane ExecutionLane) (func(), bool) {
	if service == nil || service.paidWork == nil {
		return func() {}, true
	}

	partition, err := resolvePaidWorkPartition(ctx, meta, lane)
	if err == nil {
		var release func()

		release, err = service.paidWork.acquire(ctx, partition)
		if err == nil {
			return release, true
		}
	}

	if service.logger != nil {
		userID := ""

		if meta != nil {
			userID = strings.TrimSpace(meta.UserID)
		}

		service.logger.Info("bot_paid_work_admission_rejected",
			slog.String("user_id", userID),
			slog.String("lane", string(lane)),
			slog.Any("error", err),
		)
	}

	if ctx == nil || ctx.Err() == nil {
		service.metrics.ObserveBotAlreadyProcessing()
		service.sendReplyWithPolicy(ctx, meta, service.messages.Get("bot.errors.already_processing"), replyPolicy{
			failureLog: "send_paid_work_admission_message_failed",
		})
	}

	return nil, false
}

func runPaidCommandJob(ctx context.Context, service *Service, meta *messageContext, run func(context.Context, *messageContext)) {
	if run == nil {
		return
	}

	release, ok := acquirePaidWork(ctx, service, meta, ExecutionLaneStandard)
	if !ok {
		return
	}

	defer release()

	run(ctx, meta)
}
