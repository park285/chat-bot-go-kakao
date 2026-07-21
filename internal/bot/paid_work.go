package bot

import (
	"context"
	"errors"
	"fmt"
	"hash/maphash"
	"log/slog"
	"strings"
	"sync"
	"sync/atomic"
	"time"
)

const (
	defaultPaidWorkMaxWaiters = 1
	defaultPaidWorkWait       = 2 * time.Second
	paidWorkShardCount        = 64
)

var (
	ErrPaidWorkIdentityUnavailable = errors.New("paid work execution partition unavailable")
	ErrPaidWorkLaneMismatch        = errors.New("paid work execution lane mismatch")
	ErrPaidWorkQueueFull           = errors.New("paid work user queue full")
	ErrPaidWorkWaitTimeout         = errors.New("paid work user wait timeout")
)

type paidWorkLimiter struct {
	shards     [paidWorkShardCount]paidWorkShard
	seed       maphash.Seed
	slotPool   sync.Pool
	maxWaiters int
	wait       time.Duration
}

type paidWorkShard struct {
	mu    sync.Mutex
	slots map[ExecutionPartitionKey]*paidWorkSlot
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

	limiter := &paidWorkLimiter{
		seed:       maphash.MakeSeed(),
		maxWaiters: maxWaiters,
		wait:       wait,
	}
	limiter.slotPool.New = func() any {
		return &paidWorkSlot{permit: make(chan struct{}, 1)}
	}

	return limiter
}

func (l *paidWorkLimiter) acquire(ctx context.Context, partition ExecutionPartition) (func(), error) {
	if l == nil {
		return func() {}, nil
	}

	if !partition.Valid() {
		return nil, ErrPaidWorkIdentityUnavailable
	}

	if ctx == nil {
		ctx = context.Background()
	}
	if err := ctx.Err(); err != nil {
		return nil, fmt.Errorf("paid work request canceled before admission: %w", err)
	}

	partitionKey := partition.PaidWorkCoordinate()
	shard, slot, acquired, err := l.reservePaidWorkSlot(partitionKey)
	if err != nil {
		return nil, fmt.Errorf("reserve paid work slot: %w", err)
	}

	if acquired {
		return l.releaseFunc(partitionKey, shard, slot), nil
	}

	release, err := l.waitForPaidWorkSlot(ctx, partitionKey, shard, slot)
	if err != nil {
		return nil, fmt.Errorf("wait for paid work slot: %w", err)
	}

	return release, nil
}

func (l *paidWorkLimiter) reservePaidWorkSlot(partitionKey ExecutionPartitionKey) (*paidWorkShard, *paidWorkSlot, bool, error) {
	shard := l.shardFor(partitionKey)
	shard.mu.Lock()
	defer shard.mu.Unlock()

	if shard.slots == nil {
		shard.slots = make(map[ExecutionPartitionKey]*paidWorkSlot)
	}

	slot := shard.slots[partitionKey]
	if slot == nil {
		slot = l.acquireReusableSlot()
		shard.slots[partitionKey] = slot
	}

	select {
	case slot.permit <- struct{}{}:
		return shard, slot, true, nil
	default:
	}

	if slot.waiters >= l.maxWaiters {
		return nil, nil, false, ErrPaidWorkQueueFull
	}
	if l.wait <= 0 {
		return nil, nil, false, ErrPaidWorkWaitTimeout
	}

	slot.waiters++

	return shard, slot, false, nil
}

func (l *paidWorkLimiter) waitForPaidWorkSlot(
	ctx context.Context,
	partitionKey ExecutionPartitionKey,
	shard *paidWorkShard,
	slot *paidWorkSlot,
) (func(), error) {
	waitCtx, cancel := context.WithTimeout(ctx, l.wait)
	defer cancel()

	acquired := false
	select {
	case slot.permit <- struct{}{}:
		acquired = true
	case <-waitCtx.Done():
	}

	l.finishPaidWorkWait(partitionKey, shard, slot, acquired)

	if !acquired {
		if ctxErr := ctx.Err(); ctxErr != nil {
			return nil, fmt.Errorf("wait for paid work: %w", ctxErr)
		}

		return nil, fmt.Errorf("%w: %w", ErrPaidWorkWaitTimeout, waitCtx.Err())
	}

	if ctxErr := ctx.Err(); ctxErr != nil {
		l.release(partitionKey, shard, slot)

		return nil, fmt.Errorf("paid work canceled after permit: %w", ctxErr)
	}

	return l.releaseFunc(partitionKey, shard, slot), nil
}

func (l *paidWorkLimiter) finishPaidWorkWait(
	partitionKey ExecutionPartitionKey,
	shard *paidWorkShard,
	slot *paidWorkSlot,
	acquired bool,
) {
	shard.mu.Lock()
	if slot.waiters > 0 {
		slot.waiters--
	}

	recycle := false
	if !acquired {
		recycle = l.deleteIdleSlotLocked(partitionKey, shard, slot)
	}
	shard.mu.Unlock()

	if recycle {
		l.recycleSlot(slot)
	}
}

func (l *paidWorkLimiter) releaseFunc(partitionKey ExecutionPartitionKey, shard *paidWorkShard, slot *paidWorkSlot) func() {
	var released atomic.Bool

	return func() {
		if released.CompareAndSwap(false, true) {
			l.release(partitionKey, shard, slot)
		}
	}
}

func (l *paidWorkLimiter) release(partitionKey ExecutionPartitionKey, shard *paidWorkShard, slot *paidWorkSlot) {
	select {
	case <-slot.permit:
	default:
		return
	}

	shard.mu.Lock()
	recycle := l.deleteIdleSlotLocked(partitionKey, shard, slot)
	shard.mu.Unlock()

	if recycle {
		l.recycleSlot(slot)
	}
}

func (l *paidWorkLimiter) deleteIdleSlotLocked(partitionKey ExecutionPartitionKey, shard *paidWorkShard, slot *paidWorkSlot) bool {
	if shard.slots[partitionKey] != slot || slot.waiters != 0 || len(slot.permit) != 0 {
		return false
	}

	delete(shard.slots, partitionKey)

	return true
}

func (l *paidWorkLimiter) acquireReusableSlot() *paidWorkSlot {
	slot := l.slotPool.Get().(*paidWorkSlot)
	slot.waiters = 0

	select {
	case <-slot.permit:
	default:
	}

	return slot
}

func (l *paidWorkLimiter) recycleSlot(slot *paidWorkSlot) {
	if slot == nil {
		return
	}

	slot.waiters = 0
	l.slotPool.Put(slot)
}

func (l *paidWorkLimiter) shardFor(partitionKey ExecutionPartitionKey) *paidWorkShard {
	index := partitionKey.Hash(l.seed) & (paidWorkShardCount - 1)

	return &l.shards[index]
}

// waiterCount accepts the typed coordinate used by production code and the
// legacy string representation retained by older white-box tests. String
// lookup is diagnostic-only and intentionally kept off the admission path.
func (l *paidWorkLimiter) waiterCount(partitionKey any) int {
	if l == nil {
		return 0
	}

	switch key := partitionKey.(type) {
	case ExecutionPartitionKey:
		return l.waiterCountCoordinate(key)
	case string:
		if key == "" {
			return 0
		}

		for index := range l.shards {
			shard := &l.shards[index]
			shard.mu.Lock()
			for coordinate, slot := range shard.slots {
				if coordinate.String() == key {
					waiters := slot.waiters
					shard.mu.Unlock()

					return waiters
				}
			}
			shard.mu.Unlock()
		}
	}

	return 0
}

func (l *paidWorkLimiter) waiterCountCoordinate(partitionKey ExecutionPartitionKey) int {
	if !partitionKey.Valid() {
		return 0
	}

	shard := l.shardFor(partitionKey)
	shard.mu.Lock()
	defer shard.mu.Unlock()

	if slot := shard.slots[partitionKey]; slot != nil {
		return slot.waiters
	}

	return 0
}

func (l *paidWorkLimiter) activeSlotCount() int {
	if l == nil {
		return 0
	}

	total := 0
	for index := range l.shards {
		shard := &l.shards[index]
		shard.mu.Lock()
		total += len(shard.slots)
		shard.mu.Unlock()
	}

	return total
}

func paidWorkPartition(meta *messageContext, lane ExecutionLane) (ExecutionPartition, error) {
	if meta == nil {
		return ExecutionPartition{}, ErrPaidWorkIdentityUnavailable
	}

	if partition := meta.ExecutionPartition; partition.Valid() {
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

	if ctx == nil {
		ctx = context.Background()
	}

	partition, err := paidWorkPartition(meta, lane)
	if err != nil {
		reportPaidWorkInvariantFailure(ctx, service, meta, lane, err)

		return nil, false
	}

	release, err := service.paidWork.acquire(ctx, partition)
	if err == nil {
		return release, true
	}

	if ctx.Err() != nil {
		return nil, false
	}

	if errors.Is(err, ErrPaidWorkQueueFull) || errors.Is(err, ErrPaidWorkWaitTimeout) {
		reportPaidWorkContention(ctx, service, meta, lane, err)

		return nil, false
	}

	reportPaidWorkInvariantFailure(ctx, service, meta, lane, err)

	return nil, false
}

func reportPaidWorkContention(ctx context.Context, service *Service, meta *messageContext, lane ExecutionLane, err error) {
	if service.logger != nil {
		service.logger.Info("bot_paid_work_admission_rejected",
			slog.String("user_id", paidWorkUserID(meta)),
			slog.String("lane", string(lane)),
			slog.Any("error", err),
		)
	}

	service.metrics.ObserveBotAlreadyProcessing()
	if !service.sendReplyWithPolicy(ctx, meta, service.messages.Get("bot.errors.already_processing"), replyPolicy{
		failureLog: "send_paid_work_admission_message_failed",
	}) {
		reportQuestionProcessingFailure(ctx, service)
	}
}

func reportPaidWorkInvariantFailure(ctx context.Context, service *Service, meta *messageContext, lane ExecutionLane, err error) {
	if service.logger != nil {
		service.logger.Error("bot_paid_work_partition_failed",
			slog.String("user_id", paidWorkUserID(meta)),
			slog.String("lane", string(lane)),
			slog.Any("error", err),
		)
	}

	reportQuestionProcessingFailure(ctx, service)
}

func paidWorkUserID(meta *messageContext) string {
	if meta == nil {
		return ""
	}

	return strings.TrimSpace(meta.UserID)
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
