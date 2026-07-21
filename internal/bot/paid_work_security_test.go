package bot

import (
	"context"
	"errors"
	"fmt"
	"testing"
	"time"

	"github.com/park285/iris-client-go/webhook"
)

func TestPaidWorkAdmissionSerializesSameUserAcrossRooms(t *testing.T) {
	t.Parallel()

	roomA := mustPaidWorkPartition(t, &messageContext{RoomID: testRoomA, UserID: captureTestUserID}, ExecutionLaneStandard)
	roomB := mustPaidWorkPartition(t, &messageContext{RoomID: "room-b", UserID: captureTestUserID}, ExecutionLaneStandard)

	if roomA.PaidWorkKey() != roomB.PaidWorkKey() {
		t.Fatalf("same user keys differ across rooms: %q != %q", roomA.PaidWorkKey(), roomB.PaidWorkKey())
	}

	assertPaidWorkPartitionSerializes(t, roomA, roomB)
}

func TestPaidWorkAdmissionSeparatesStandardAndDrawLanes(t *testing.T) {
	t.Parallel()

	meta := &messageContext{RoomID: testRoomA, UserID: captureTestUserID}
	standard := mustPaidWorkPartition(t, meta, ExecutionLaneStandard)
	draw := mustPaidWorkPartition(t, meta, ExecutionLaneDraw)

	if standard.PaidWorkKey() == draw.PaidWorkKey() {
		t.Fatalf("standard and draw paid-work keys are equal: %q", standard.PaidWorkKey())
	}

	limiter := newPaidWorkLimiter(0, 0)

	releaseDraw, err := limiter.acquire(t.Context(), draw)
	if err != nil {
		t.Fatalf("acquire draw lane: %v", err)
	}
	defer releaseDraw()

	releaseStandard, err := limiter.acquire(t.Context(), standard)
	if err != nil {
		t.Fatalf("acquire standard lane while draw is active: %v", err)
	}

	releaseStandard()
}

func TestPaidWorkAdmissionSerializesWithinEachLane(t *testing.T) {
	t.Parallel()

	for _, lane := range []ExecutionLane{ExecutionLaneStandard, ExecutionLaneDraw} {
		t.Run(string(lane), func(t *testing.T) {
			t.Parallel()

			first := mustPaidWorkPartition(t, &messageContext{RoomID: testRoomA, UserID: captureTestUserID}, lane)
			second := mustPaidWorkPartition(t, &messageContext{RoomID: "room-b", UserID: captureTestUserID}, lane)
			assertPaidWorkPartitionSerializes(t, first, second)
		})
	}
}

func TestPaidWorkIdentityLessFallbackMatchesRoomThreadBoundary(t *testing.T) {
	t.Parallel()

	standard := mustPaidWorkPartition(t, &messageContext{RoomID: testRoomA, ThreadID: "thread-a"}, ExecutionLaneStandard)
	draw := mustPaidWorkPartition(t, &messageContext{RoomID: testRoomA, ThreadID: "thread-a"}, ExecutionLaneDraw)
	otherThread := mustPaidWorkPartition(t, &messageContext{RoomID: testRoomA, ThreadID: "thread-b"}, ExecutionLaneStandard)

	if !standard.IsFallback() || !draw.IsFallback() {
		t.Fatal("identity-less paid work must use fallback partitions")
	}

	if standard.PaidWorkKey() != draw.PaidWorkKey() {
		t.Fatal("identity-less standard and draw work must serialize together")
	}

	if standard.PaidWorkKey() == otherThread.PaidWorkKey() {
		t.Fatal("identity-less work in different threads must not share a paid-work partition")
	}
}

func TestPaidWorkPartitionRejectsUnknownExecutionLane(t *testing.T) {
	t.Parallel()

	meta := &messageContext{UserID: captureTestUserID}
	if _, err := paidWorkPartition(meta, ExecutionLane("unknown")); !errors.Is(err, ErrPaidWorkIdentityUnavailable) {
		t.Fatalf("paidWorkPartition() error = %v, want ErrPaidWorkIdentityUnavailable", err)
	}
}

func TestPaidWorkAndWebhookShareExecutionPartition(t *testing.T) {
	t.Parallel()

	paid := mustPaidWorkPartition(t, &messageContext{RoomID: testRoomID, UserID: captureTestUserID}, ExecutionLaneDraw)
	webhookPartition, ok := ResolveWebhookExecutionPartition(&webhook.Message{
		Msg:  "!그림 고양이",
		Room: testRoomID,
		JSON: &webhook.MessageJSON{UserID: captureTestUserID},
	})

	if !ok {
		t.Fatal("ResolveWebhookExecutionPartition() failed")
	}

	if paid.PaidWorkKey() != webhookPartition.OrderingPartitionKey() {
		t.Fatalf("execution partition keys differ: paid=%q webhook=%q", paid.PaidWorkKey(), webhookPartition.OrderingPartitionKey())
	}

	if paid.Lane() != webhookPartition.Lane() || paid.Identity() != webhookPartition.Identity() {
		t.Fatalf("execution partition metadata differs: paid=%#v webhook=%#v", paid, webhookPartition)
	}
}

func TestPaidWorkAdmissionCanceledWaiterDoesNotLeakCapacity(t *testing.T) {
	t.Parallel()

	limiter := newPaidWorkLimiter(1, time.Second)
	partition := mustPaidWorkPartition(t, &messageContext{RoomID: testRoomID, UserID: captureTestUserID}, ExecutionLaneStandard)

	releaseFirst, err := limiter.acquire(t.Context(), partition)
	if err != nil {
		t.Fatalf("first acquire: %v", err)
	}

	waitCtx, cancel := context.WithCancel(t.Context())
	waitResult := make(chan error, 1)

	go func() {
		_, acquireErr := limiter.acquire(waitCtx, partition)
		waitResult <- acquireErr
	}()

	waitForPaidWorkWaiters(t, limiter, partition, 1)
	cancel()

	if waitErr := <-waitResult; !errors.Is(waitErr, context.Canceled) {
		t.Fatalf("canceled waiter error = %v, want context.Canceled", waitErr)
	}

	releaseFirst()

	releaseNext, err := limiter.acquire(t.Context(), partition)
	if err != nil {
		t.Fatalf("acquire after canceled waiter: %v", err)
	}

	releaseNext()
	if slots := limiter.activeSlotCount(); slots != 0 {
		t.Fatalf("active slots after canceled waiter cleanup = %d, want 0", slots)
	}
}

func TestPaidWorkAdmissionBoundsQueue(t *testing.T) {
	t.Parallel()

	limiter := newPaidWorkLimiter(1, time.Second)
	partition := mustPaidWorkPartition(t, &messageContext{RoomID: testRoomID, UserID: captureTestUserID}, ExecutionLaneStandard)

	releaseFirst, err := limiter.acquire(t.Context(), partition)
	if err != nil {
		t.Fatalf("first acquire: %v", err)
	}
	defer releaseFirst()

	waitCtx, cancel := context.WithCancel(t.Context())
	defer cancel()

	go func() {
		_, _ = limiter.acquire(waitCtx, partition)
	}()

	waitForPaidWorkWaiters(t, limiter, partition, 1)

	if _, err := limiter.acquire(t.Context(), partition); !errors.Is(err, ErrPaidWorkQueueFull) {
		t.Fatalf("third acquire error = %v, want ErrPaidWorkQueueFull", err)
	}
}

func TestPaidWorkZeroWaitFailsImmediatelyWithoutWaiterLeak(t *testing.T) {
	t.Parallel()

	limiter := newPaidWorkLimiter(1, 0)
	partition := mustPaidWorkPartition(t, &messageContext{RoomID: testRoomID, UserID: captureTestUserID}, ExecutionLaneStandard)

	release, err := limiter.acquire(t.Context(), partition)
	if err != nil {
		t.Fatalf("first acquire: %v", err)
	}
	defer release()

	started := time.Now()
	if _, err := limiter.acquire(t.Context(), partition); !errors.Is(err, ErrPaidWorkWaitTimeout) {
		t.Fatalf("second acquire error = %v, want ErrPaidWorkWaitTimeout", err)
	}
	if elapsed := time.Since(started); elapsed > 100*time.Millisecond {
		t.Fatalf("zero-wait acquire took %v, want immediate rejection", elapsed)
	}
	if waiters := limiter.waiterCount(partition.PaidWorkKey()); waiters != 0 {
		t.Fatalf("zero-wait waiter count = %d, want 0", waiters)
	}
}

func TestPaidWorkLimiterReclaimsIdleSlots(t *testing.T) {
	t.Parallel()

	limiter := newPaidWorkLimiter(0, 0)
	for index := range 1000 {
		partition := mustPaidWorkPartition(t, &messageContext{
			RoomID: testRoomID,
			UserID: fmt.Sprintf("user-%d", index),
		}, ExecutionLaneStandard)

		release, err := limiter.acquire(t.Context(), partition)
		if err != nil {
			t.Fatalf("acquire user %d: %v", index, err)
		}
		release()
	}

	if slots := limiter.activeSlotCount(); slots != 0 {
		t.Fatalf("active slots after sequential release = %d, want 0", slots)
	}
}

func TestAcquirePaidWorkReportsContention(t *testing.T) {
	replier := &stubReplier{}
	metrics := &stubMetrics{}
	service := newTestService(
		t,
		&stubSessionStore{},
		&stubMemoryContextClient{},
		&stubPublisher{},
		&stubGenerator{},
		replier,
		allowGuard{},
		metrics,
		Options{},
	)

	service.paidWork = newPaidWorkLimiter(1, time.Millisecond)

	meta := &messageContext{RoomID: testRoomID, UserID: captureTestUserID}
	partition := mustPaidWorkPartition(t, meta, ExecutionLaneStandard)

	release, err := service.paidWork.acquire(t.Context(), partition)
	if err != nil {
		t.Fatalf("first acquire: %v", err)
	}
	defer release()

	if _, admitted := acquirePaidWork(t.Context(), service, meta, ExecutionLaneStandard); admitted {
		t.Fatal("acquirePaidWork() admitted = true, want false")
	}

	if metrics.alreadyProcessing != 1 {
		t.Fatalf("alreadyProcessing = %d, want 1", metrics.alreadyProcessing)
	}

	if len(replier.messages) != 1 || replier.messages[0] != testActionAlreadyProcessing {
		t.Fatalf("messages = %#v, want [already_processing]", replier.messages)
	}
}

func TestAcquirePaidWorkInvariantFailureDoesNotMasqueradeAsContention(t *testing.T) {
	replier := &stubReplier{}
	metrics := &stubMetrics{}
	service := newTestService(
		t,
		&stubSessionStore{},
		&stubMemoryContextClient{},
		&stubPublisher{},
		&stubGenerator{},
		replier,
		allowGuard{},
		metrics,
		Options{},
	)

	reported := 0
	service.questionStatus.reportFailure = func(context.Context) { reported++ }
	partition, ok := ResolveExecutionPartition(captureTestUserID, testRoomID, "thread", ExecutionLaneDraw)
	if !ok {
		t.Fatal("ResolveExecutionPartition() failed")
	}

	if _, admitted := acquirePaidWork(t.Context(), service, &messageContext{
		RoomID:             testRoomID,
		UserID:             captureTestUserID,
		ExecutionPartition: partition,
	}, ExecutionLaneStandard); admitted {
		t.Fatal("acquirePaidWork() admitted lane mismatch")
	}

	if reported != 1 {
		t.Fatalf("processing failure reports = %d, want 1", reported)
	}
	if metrics.alreadyProcessing != 0 || len(replier.messages) != 0 {
		t.Fatalf("invariant failure masqueraded as contention: metrics=%d messages=%#v", metrics.alreadyProcessing, replier.messages)
	}
}

func TestAcquirePaidWorkContentionReplyFailureRequestsRetry(t *testing.T) {
	replier := &stubReplier{err: errors.New("reply unavailable")}
	metrics := &stubMetrics{}
	service := newTestService(
		t,
		&stubSessionStore{},
		&stubMemoryContextClient{},
		&stubPublisher{},
		&stubGenerator{},
		replier,
		allowGuard{},
		metrics,
		Options{},
	)

	reported := 0
	service.questionStatus.reportFailure = func(context.Context) { reported++ }
	service.paidWork = newPaidWorkLimiter(0, 0)
	meta := &messageContext{RoomID: testRoomID, UserID: captureTestUserID}
	partition := mustPaidWorkPartition(t, meta, ExecutionLaneStandard)

	release, err := service.paidWork.acquire(t.Context(), partition)
	if err != nil {
		t.Fatalf("first acquire: %v", err)
	}
	defer release()

	if _, admitted := acquirePaidWork(t.Context(), service, meta, ExecutionLaneStandard); admitted {
		t.Fatal("acquirePaidWork() admitted = true, want false")
	}

	if reported != 1 {
		t.Fatalf("processing failure reports = %d, want 1", reported)
	}
	if metrics.alreadyProcessing != 1 {
		t.Fatalf("alreadyProcessing = %d, want 1", metrics.alreadyProcessing)
	}
}

func TestAcquirePaidWorkSuppressesReplyWhenRequestCanceled(t *testing.T) {
	replier := &stubReplier{}
	metrics := &stubMetrics{}
	service := newTestService(
		t,
		&stubSessionStore{},
		&stubMemoryContextClient{},
		&stubPublisher{},
		&stubGenerator{},
		replier,
		allowGuard{},
		metrics,
		Options{},
	)

	service.paidWork = newPaidWorkLimiter(1, time.Second)

	meta := &messageContext{RoomID: testRoomID, UserID: captureTestUserID}
	partition := mustPaidWorkPartition(t, meta, ExecutionLaneStandard)

	release, err := service.paidWork.acquire(t.Context(), partition)
	if err != nil {
		t.Fatalf("first acquire: %v", err)
	}
	defer release()

	requestCtx, cancel := context.WithCancel(t.Context())
	cancel()

	if _, admitted := acquirePaidWork(requestCtx, service, meta, ExecutionLaneStandard); admitted {
		t.Fatal("acquirePaidWork() admitted = true, want false")
	}

	if metrics.alreadyProcessing != 0 {
		t.Fatalf("alreadyProcessing = %d, want 0", metrics.alreadyProcessing)
	}

	if len(replier.messages) != 0 {
		t.Fatalf("messages = %#v, want empty", replier.messages)
	}
}

func assertPaidWorkPartitionSerializes(t *testing.T, first, second ExecutionPartition) {
	t.Helper()

	limiter := newPaidWorkLimiter(1, time.Second)

	releaseFirst, err := limiter.acquire(t.Context(), first)
	if err != nil {
		t.Fatalf("first acquire: %v", err)
	}

	entered := make(chan func(), 1)

	go func() {
		release, acquireErr := limiter.acquire(t.Context(), second)
		if acquireErr == nil {
			entered <- release
		}
	}()

	waitForPaidWorkWaiters(t, limiter, first, 1)

	select {
	case release := <-entered:
		release()
		t.Fatal("same execution partition entered paid work concurrently")
	default:
	}

	releaseFirst()

	select {
	case release := <-entered:
		release()
	case <-time.After(time.Second):
		t.Fatal("waiting execution partition did not enter after release")
	}
}

func mustPaidWorkPartition(t *testing.T, meta *messageContext, lane ExecutionLane) ExecutionPartition {
	t.Helper()

	partition, err := paidWorkPartition(meta, lane)
	if err != nil {
		t.Fatalf("paidWorkPartition(): %v", err)
	}

	return partition
}

func waitForPaidWorkWaiters(t *testing.T, limiter *paidWorkLimiter, partition ExecutionPartition, want int) {
	t.Helper()

	key := partition.PaidWorkKey()
	deadline := time.Now().Add(time.Second)

	for time.Now().Before(deadline) {
		if waiters := limiter.waiterCount(key); waiters == want {
			return
		}

		time.Sleep(time.Millisecond)
	}

	t.Fatalf("waiters for %q did not reach %d", key, want)
}
