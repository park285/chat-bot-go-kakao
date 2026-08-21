package cliproxy

import (
	"context"
	"errors"
	"maps"
	"slices"
	"testing"
	"time"
)

func newTestBreaker(failureThreshold, halfOpenMax uint32, openTimeout time.Duration) *responseBreaker {
	breaker := newResponseBreaker("test", &ClientOptions{
		BreakerEnabled:      true,
		BreakerInterval:     time.Minute,
		BreakerOpenTimeout:  openTimeout,
		BreakerFailureCount: failureThreshold,
		BreakerHalfOpenMax:  halfOpenMax,
	})
	if breaker == nil {
		panic("test response breaker is nil")
	}

	return breaker
}

func tripBreakerOpen(b *responseBreaker, failureThreshold uint32) {
	for range failureThreshold {
		probeToken, err := b.beforeExecute()
		if err != nil {
			continue
		}

		b.afterExecute(context.Background(), probeToken, errors.New("backend failure"))
	}
}

func TestCB06BreakerHalfOpenRecoversAfterExcludedProbe_b0e9f218(t *testing.T) {
	b := newTestBreaker(1, 1, 50*time.Millisecond)

	tripBreakerOpen(b, 1)

	if b.state != responseBreakerStateOpen {
		t.Fatalf("state = %q, want open", b.state)
	}

	time.Sleep(60 * time.Millisecond)

	probeToken, err := b.beforeExecute()
	if err != nil {
		t.Fatalf("half-open probe rejected: %v", err)
	}

	b.afterExecute(t.Context(), probeToken, context.DeadlineExceeded)

	nextToken, err := b.beforeExecute()
	if err != nil {
		t.Fatalf("breaker stuck after excluded probe released slot: %v", err)
	}

	b.afterExecute(t.Context(), nextToken, nil)

	if b.state != responseBreakerStateClosed {
		t.Fatalf("state = %q, want closed after successful probe", b.state)
	}
}

func TestCB06BreakerHalfOpenTimeoutFallsBackToOpen_b0e9f218(t *testing.T) {
	b := newTestBreaker(1, 1, 50*time.Millisecond)

	tripBreakerOpen(b, 1)

	time.Sleep(60 * time.Millisecond)

	if _, err := b.beforeExecute(); err != nil {
		t.Fatalf("first half-open probe rejected: %v", err)
	}

	b.mu.Lock()

	if b.state != responseBreakerStateHalfOpen || b.halfOpenRequests != 1 {
		b.mu.Unlock()
		t.Fatalf("not in half-open after probe: state=%q halfOpen=%d", b.state, b.halfOpenRequests)
	}

	b.mu.Unlock()

	if _, err := b.beforeExecute(); err == nil {
		t.Fatal("second concurrent probe should be rejected while slot consumed")
	}

	time.Sleep(60 * time.Millisecond)

	if _, err := b.beforeExecute(); err == nil {
		t.Fatal("expected rejection on timeout transition back to open")
	}

	b.mu.Lock()

	state := b.state
	b.mu.Unlock()

	if state != responseBreakerStateOpen {
		t.Fatalf("state = %q, want open after half-open timeout", state)
	}

	time.Sleep(60 * time.Millisecond)

	if _, err := b.beforeExecute(); err != nil {
		t.Fatalf("breaker did not resume retry cycle: %v", err)
	}
}

type breakerSnapshot struct {
	state                responseBreakerState
	consecutiveFailures  uint32
	failedProbeWatermark uint64
	openedAt             time.Time
	lastResetAt          time.Time
	halfOpenPermits      []uint64
	retainedPermits      []uint64
}

func snapshotBreaker(b *responseBreaker) breakerSnapshot {
	b.mu.Lock()
	defer b.mu.Unlock()

	return breakerSnapshot{
		state:                b.state,
		consecutiveFailures:  b.consecutiveFailures,
		failedProbeWatermark: b.failedProbeWatermark,
		openedAt:             b.openedAt,
		lastResetAt:          b.lastResetAt,
		halfOpenPermits:      slices.Sorted(maps.Keys(b.halfOpenPermits)),
		retainedPermits:      slices.Sorted(maps.Keys(b.retainedPermits)),
	}
}

func forceReopenAroundSlowProbe(t *testing.T, b *responseBreaker) breakerExecutionToken {
	t.Helper()

	probeToken, err := b.beforeExecute()
	if err != nil {
		t.Fatalf("half-open probe rejected: %v", err)
	}

	time.Sleep(60 * time.Millisecond)

	if _, err := b.beforeExecute(); !errors.Is(err, errResponseBreakerOpen) {
		t.Fatalf("traffic during slow probe error = %v, want %v", err, errResponseBreakerOpen)
	}

	snapshot := snapshotBreaker(b)
	if snapshot.state != responseBreakerStateOpen {
		t.Fatalf("state = %q, want open after forced reopen", snapshot.state)
	}

	if !slices.Contains(snapshot.retainedPermits, probeToken.permitID) {
		t.Fatalf("forced reopen dropped in-flight probe %d: retained=%v", probeToken.permitID, snapshot.retainedPermits)
	}

	return probeToken
}

func admitSlowHalfOpenProbe(t *testing.T, b *responseBreaker, failureThreshold uint32) breakerExecutionToken {
	t.Helper()

	tripBreakerOpen(b, failureThreshold)

	if state := snapshotBreaker(b).state; state != responseBreakerStateOpen {
		t.Fatalf("state = %q, want open", state)
	}

	time.Sleep(60 * time.Millisecond)

	return forceReopenAroundSlowProbe(t, b)
}

func TestCB06BreakerHonorsSlowProbeSuccessAfterForcedReopen_b0e9f218(t *testing.T) {
	b := newTestBreaker(1, 1, 50*time.Millisecond)

	probeToken := admitSlowHalfOpenProbe(t, b, 1)

	b.afterExecute(t.Context(), probeToken, nil)

	snapshot := snapshotBreaker(b)
	if snapshot.state != responseBreakerStateClosed {
		t.Fatalf("state = %q, want closed after slow probe succeeded", snapshot.state)
	}

	if len(snapshot.retainedPermits) != 0 {
		t.Fatalf("retained permits = %v, want empty after recovery", snapshot.retainedPermits)
	}

	if _, err := b.beforeExecute(); err != nil {
		t.Fatalf("closed breaker rejected traffic: %v", err)
	}
}

func TestCB06BreakerSlowProbeFailureKeepsRetryCycle_b0e9f218(t *testing.T) {
	b := newTestBreaker(1, 1, 50*time.Millisecond)

	probeToken := admitSlowHalfOpenProbe(t, b, 1)

	before := snapshotBreaker(b)

	b.afterExecute(t.Context(), probeToken, errors.New("backend failure"))

	after := snapshotBreaker(b)
	if after.state != responseBreakerStateOpen {
		t.Fatalf("state = %q, want open after slow probe failed", after.state)
	}

	if slices.Contains(after.retainedPermits, probeToken.permitID) {
		t.Fatalf("retained permit %d leaked after the probe reported", probeToken.permitID)
	}

	if !after.openedAt.Equal(before.openedAt) {
		t.Fatalf("late failure extended the cooldown: openedAt %v -> %v", before.openedAt, after.openedAt)
	}

	if _, err := b.beforeExecute(); !errors.Is(err, errResponseBreakerOpen) {
		t.Fatalf("breaker admitted traffic during cooldown: %v", err)
	}

	time.Sleep(60 * time.Millisecond)

	if _, err := b.beforeExecute(); err != nil {
		t.Fatalf("breaker did not resume retry cycle: %v", err)
	}
}

func TestCB06BreakerStaleProbeSuccessYieldsToFresherFailure_b0e9f218(t *testing.T) {
	b := newTestBreaker(1, 1, 50*time.Millisecond)

	staleProbe := admitSlowHalfOpenProbe(t, b, 1)

	time.Sleep(60 * time.Millisecond)

	freshProbe, err := b.beforeExecute()
	if err != nil {
		t.Fatalf("fresh half-open probe rejected: %v", err)
	}

	b.afterExecute(t.Context(), freshProbe, errors.New("backend failure"))

	if state := snapshotBreaker(b).state; state != responseBreakerStateOpen {
		t.Fatalf("state = %q, want open after fresh probe failed", state)
	}

	b.afterExecute(t.Context(), staleProbe, nil)

	snapshot := snapshotBreaker(b)
	if snapshot.state != responseBreakerStateOpen {
		t.Fatalf("state = %q, want open: stale success overrode a fresher failure", snapshot.state)
	}

	if slices.Contains(snapshot.retainedPermits, staleProbe.permitID) {
		t.Fatalf("retained permit %d leaked after the stale probe reported", staleProbe.permitID)
	}

	if _, err := b.beforeExecute(); !errors.Is(err, errResponseBreakerOpen) {
		t.Fatalf("breaker admitted traffic during cooldown: %v", err)
	}
}

func TestCB06BreakerStaleProbeSuccessDoesNotDisturbLiveProbe_b0e9f218(t *testing.T) {
	b := newTestBreaker(1, 1, 50*time.Millisecond)

	staleProbe := admitSlowHalfOpenProbe(t, b, 1)

	time.Sleep(60 * time.Millisecond)

	liveProbe, err := b.beforeExecute()
	if err != nil {
		t.Fatalf("fresh half-open probe rejected: %v", err)
	}

	b.afterExecute(t.Context(), staleProbe, nil)

	snapshot := snapshotBreaker(b)
	if snapshot.state != responseBreakerStateHalfOpen {
		t.Fatalf("state = %q, want half_open: stale success preempted the live probe", snapshot.state)
	}

	if !slices.Contains(snapshot.halfOpenPermits, liveProbe.permitID) {
		t.Fatalf("stale success cleared live permit %d: half-open=%v", liveProbe.permitID, snapshot.halfOpenPermits)
	}

	b.afterExecute(t.Context(), liveProbe, errors.New("backend failure"))

	if state := snapshotBreaker(b).state; state != responseBreakerStateOpen {
		t.Fatalf("state = %q, want open: the live probe verdict was discarded", state)
	}
}

func TestCB06BreakerRetainsProbesAcrossConsecutiveForcedReopens_b0e9f218(t *testing.T) {
	b := newTestBreaker(1, 1, 50*time.Millisecond)

	firstProbe := admitSlowHalfOpenProbe(t, b, 1)

	time.Sleep(60 * time.Millisecond)

	secondProbe := forceReopenAroundSlowProbe(t, b)

	if secondProbe.permitID == firstProbe.permitID {
		t.Fatalf("second probe reused permit %d", firstProbe.permitID)
	}

	if retained := snapshotBreaker(b).retainedPermits; !slices.Contains(retained, firstProbe.permitID) {
		t.Fatalf("second forced reopen dropped probe %d: retained=%v", firstProbe.permitID, retained)
	}

	b.afterExecute(t.Context(), firstProbe, nil)

	if state := snapshotBreaker(b).state; state != responseBreakerStateClosed {
		t.Fatalf("state = %q, want closed: the earlier retained probe lost its verdict", state)
	}
}

func TestCB06BreakerDropsRetainedProbesOnRecovery_b0e9f218(t *testing.T) {
	b := newTestBreaker(3, 1, 50*time.Millisecond)

	staleProbe := admitSlowHalfOpenProbe(t, b, 3)

	time.Sleep(60 * time.Millisecond)

	freshProbe, err := b.beforeExecute()
	if err != nil {
		t.Fatalf("fresh half-open probe rejected: %v", err)
	}

	b.afterExecute(t.Context(), freshProbe, nil)

	recovered := snapshotBreaker(b)
	if recovered.state != responseBreakerStateClosed {
		t.Fatalf("state = %q, want closed after fresh probe succeeded", recovered.state)
	}

	if len(recovered.retainedPermits) != 0 {
		t.Fatalf("retained permits = %v, want empty after recovery", recovered.retainedPermits)
	}

	time.Sleep(time.Millisecond)

	b.afterExecute(t.Context(), staleProbe, nil)

	snapshot := snapshotBreaker(b)
	if !snapshot.lastResetAt.Equal(recovered.lastResetAt) {
		t.Fatalf(
			"stale success mutated a healthy closed breaker: lastResetAt %v -> %v",
			recovered.lastResetAt,
			snapshot.lastResetAt,
		)
	}

	if snapshot.state != responseBreakerStateClosed {
		t.Fatalf("state = %q, want closed", snapshot.state)
	}
}

func TestCB06BreakerRetainedSuccessYieldsToFresherRetainedFailure_b0e9f218(t *testing.T) {
	b := newTestBreaker(1, 1, 50*time.Millisecond)

	firstProbe := admitSlowHalfOpenProbe(t, b, 1)

	time.Sleep(60 * time.Millisecond)

	secondProbe := forceReopenAroundSlowProbe(t, b)

	retained := snapshotBreaker(b).retainedPermits
	if !slices.Contains(retained, firstProbe.permitID) || !slices.Contains(retained, secondProbe.permitID) {
		t.Fatalf("retained = %v, want both %d and %d", retained, firstProbe.permitID, secondProbe.permitID)
	}

	b.afterExecute(t.Context(), secondProbe, errors.New("backend failure"))

	b.afterExecute(t.Context(), firstProbe, nil)

	snapshot := snapshotBreaker(b)
	if snapshot.state != responseBreakerStateOpen {
		t.Fatalf("state = %q, want open: an older retained success overrode a fresher retained failure", snapshot.state)
	}

	if _, err := b.beforeExecute(); !errors.Is(err, errResponseBreakerOpen) {
		t.Fatalf("breaker admitted traffic after a fresher retained failure: %v", err)
	}
}

func TestCB06BreakerEvictsOldestRetainedProbes_b0e9f218(t *testing.T) {
	b := newTestBreaker(1, 1, 50*time.Millisecond)

	capacity := b.retainedPermitCapacity()
	overflow := uint64(4)

	b.mu.Lock()

	for permitID := uint64(1); permitID <= capacity+overflow; permitID++ {
		b.halfOpenPermits[permitID] = struct{}{}
		b.retainOutstandingProbes()
		clear(b.halfOpenPermits)
	}

	b.mu.Unlock()

	retained := snapshotBreaker(b).retainedPermits
	if uint64(len(retained)) != capacity {
		t.Fatalf("retained = %d permits, want %d", len(retained), capacity)
	}

	if retained[0] != overflow+1 {
		t.Fatalf("oldest retained = %d, want %d: eviction did not drop the oldest first", retained[0], overflow+1)
	}

	if newest := retained[len(retained)-1]; newest != capacity+overflow {
		t.Fatalf("newest retained = %d, want %d: eviction dropped the freshest probe", newest, capacity+overflow)
	}
}

func TestCB06BreakerRetainedCapacityCoversOneForcedReopen_b0e9f218(t *testing.T) {
	for _, halfOpenMax := range []uint32{1, 2, 16, 64} {
		b := newTestBreaker(1, halfOpenMax, 50*time.Millisecond)

		if capacity := b.retainedPermitCapacity(); capacity < uint64(halfOpenMax) {
			t.Fatalf(
				"halfOpenMax=%d capacity=%d: one forced reopen would truncate probes that are still in flight",
				halfOpenMax,
				capacity,
			)
		}
	}
}

func TestCB06BreakerRecoveryResetsFailedProbeWatermark_b0e9f218(t *testing.T) {
	b := newTestBreaker(1, 1, 50*time.Millisecond)

	staleProbe := admitSlowHalfOpenProbe(t, b, 1)

	b.afterExecute(t.Context(), staleProbe, errors.New("backend failure"))

	if watermark := snapshotBreaker(b).failedProbeWatermark; watermark != staleProbe.permitID {
		t.Fatalf("failedProbeWatermark = %d, want %d after a retained probe failed", watermark, staleProbe.permitID)
	}

	time.Sleep(60 * time.Millisecond)

	freshProbe, err := b.beforeExecute()
	if err != nil {
		t.Fatalf("fresh half-open probe rejected: %v", err)
	}

	b.afterExecute(t.Context(), freshProbe, nil)

	snapshot := snapshotBreaker(b)
	if snapshot.state != responseBreakerStateClosed {
		t.Fatalf("state = %q, want closed after fresh probe succeeded", snapshot.state)
	}

	if snapshot.failedProbeWatermark != 0 {
		t.Fatalf(
			"failedProbeWatermark = %d, want 0: the watermark outlived the outage it belongs to",
			snapshot.failedProbeWatermark,
		)
	}
}
