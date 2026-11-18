package bot

import (
	"context"
	"errors"
	"testing"
	"testing/synctest"
	"time"

	"github.com/park285/iris-client-go/v5/webhook"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

func TestPaidWorkAdmissionSerializesSameUserAcrossRooms(t *testing.T) {
	t.Parallel()

	roomA := mustPaidWorkPartition(t, &types.MessageContext{RoomID: testRoomA, UserID: captureTestUserID}, types.ExecutionLaneStandard)
	roomB := mustPaidWorkPartition(t, &types.MessageContext{RoomID: "room-b", UserID: captureTestUserID}, types.ExecutionLaneStandard)

	if roomA.PaidWorkCoordinate().String() != roomB.PaidWorkCoordinate().String() {
		t.Fatalf("same user keys differ across rooms: %q != %q", roomA.PaidWorkCoordinate().String(), roomB.PaidWorkCoordinate().String())
	}

	assertPaidWorkPartitionSerializes(t, roomA, roomB)
}

func TestPaidWorkAdmissionSeparatesStandardAndDrawLanes(t *testing.T) {
	t.Parallel()

	meta := &types.MessageContext{RoomID: testRoomA, UserID: captureTestUserID}
	standard := mustPaidWorkPartition(t, meta, types.ExecutionLaneStandard)
	draw := mustPaidWorkPartition(t, meta, types.ExecutionLaneDraw)

	if standard.PaidWorkCoordinate().String() == draw.PaidWorkCoordinate().String() {
		t.Fatalf("standard and draw paid-work keys are equal: %q", standard.PaidWorkCoordinate().String())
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

	for _, lane := range []types.ExecutionLane{types.ExecutionLaneStandard, types.ExecutionLaneDraw} {
		t.Run(string(lane), func(t *testing.T) {
			t.Parallel()

			first := mustPaidWorkPartition(t, &types.MessageContext{RoomID: testRoomA, UserID: captureTestUserID}, lane)
			second := mustPaidWorkPartition(t, &types.MessageContext{RoomID: "room-b", UserID: captureTestUserID}, lane)
			assertPaidWorkPartitionSerializes(t, first, second)
		})
	}
}

func TestPaidWorkIdentityLessFallbackMatchesRoomThreadBoundary(t *testing.T) {
	t.Parallel()

	standard := mustPaidWorkPartition(t, &types.MessageContext{RoomID: testRoomA, ThreadID: "thread-a"}, types.ExecutionLaneStandard)
	draw := mustPaidWorkPartition(t, &types.MessageContext{RoomID: testRoomA, ThreadID: "thread-a"}, types.ExecutionLaneDraw)
	otherThread := mustPaidWorkPartition(t, &types.MessageContext{RoomID: testRoomA, ThreadID: "thread-b"}, types.ExecutionLaneStandard)

	if !standard.IsFallback() || !draw.IsFallback() {
		t.Fatal("identity-less paid work must use fallback partitions")
	}

	if standard.PaidWorkCoordinate().String() != draw.PaidWorkCoordinate().String() {
		t.Fatal("identity-less standard and draw work must serialize together")
	}

	if standard.PaidWorkCoordinate().String() == otherThread.PaidWorkCoordinate().String() {
		t.Fatal("identity-less work in different threads must not share a paid-work partition")
	}
}

func TestPaidWorkPartitionRejectsUnknownExecutionLane(t *testing.T) {
	t.Parallel()

	meta := &types.MessageContext{UserID: captureTestUserID}
	if _, err := paidWorkPartition(meta, types.ExecutionLane("unknown")); !errors.Is(err, ErrPaidWorkIdentityUnavailable) {
		t.Fatalf("paidWorkPartition() error = %v, want ErrPaidWorkIdentityUnavailable", err)
	}
}

func TestPaidWorkAndWebhookShareExecutionPartition(t *testing.T) {
	t.Parallel()

	paid := mustPaidWorkPartition(t, &types.MessageContext{RoomID: testRoomID, UserID: captureTestUserID}, types.ExecutionLaneDraw)
	webhookPartition, ok := ResolveWebhookExecutionPartition(&webhook.Message{
		Msg:  "!그림 고양이",
		Room: testRoomID,
		JSON: &webhook.MessageJSON{UserID: captureTestUserID},
	})

	if !ok {
		t.Fatal("ResolveWebhookExecutionPartition() failed")
	}

	if paid.PaidWorkCoordinate().String() != webhookPartition.OrderingPartitionKey() {
		t.Fatalf("execution partition keys differ: paid=%q webhook=%q", paid.PaidWorkCoordinate().String(), webhookPartition.OrderingPartitionKey())
	}

	if paid.Lane() != webhookPartition.Lane() || paid.Identity() != webhookPartition.Identity() {
		t.Fatalf("execution partition metadata differs: paid=%#v webhook=%#v", paid, webhookPartition)
	}
}

func TestPaidWorkAdmissionBoundsQueue(t *testing.T) {
	t.Parallel()

	synctest.Test(t, func(t *testing.T) {
		limiter := newPaidWorkLimiter(1, time.Second)
		partition := mustPaidWorkPartition(t, &types.MessageContext{RoomID: testRoomID, UserID: captureTestUserID}, types.ExecutionLaneStandard)

		releaseFirst, err := limiter.acquire(t.Context(), partition)
		if err != nil {
			t.Fatalf("first acquire: %v", err)
		}
		defer releaseFirst()

		waitCtx, cancel := context.WithCancel(t.Context())
		defer cancel()

		waiterErr := make(chan error, 1)

		go func() {
			release, err := limiter.acquire(waitCtx, partition)
			if err == nil {
				release()
			}

			waiterErr <- err
		}()

		waitForPaidWorkWaiters(t, limiter, partition, 1)

		if _, err := limiter.acquire(t.Context(), partition); !errors.Is(err, ErrPaidWorkQueueFull) {
			t.Fatalf("third acquire error = %v, want ErrPaidWorkQueueFull", err)
		}

		cancel()

		if err := <-waiterErr; err != nil && !errors.Is(err, context.Canceled) {
			t.Errorf("waiting acquire error = %v, want nil or context.Canceled", err)
		}
	})
}

func TestAcquirePaidWorkReportsContention(t *testing.T) {
	replier := &stubReplier{}
	metrics := &stubMetrics{}
	service := newTestService(
		t,
		&stubSessionStore{},
		&stubUserPreferences{},
		&stubGenerator{},
		replier,
		allowGuard{},
		metrics,
		Options{},
	)

	service.paidWork = newPaidWorkLimiter(1, time.Millisecond)

	meta := &types.MessageContext{RoomID: testRoomID, UserID: captureTestUserID}
	partition := mustPaidWorkPartition(t, meta, types.ExecutionLaneStandard)

	release, err := service.paidWork.acquire(t.Context(), partition)
	if err != nil {
		t.Fatalf("first acquire: %v", err)
	}
	defer release()

	if _, admitted := acquirePaidWork(t.Context(), service, meta, types.ExecutionLaneStandard); admitted {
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
		&stubUserPreferences{},
		&stubGenerator{},
		replier,
		allowGuard{},
		metrics,
		Options{},
	)

	reported := 0

	service.questionStatus.ReportFailure = func(context.Context) { reported++ }

	partition, ok := types.ResolveExecutionPartition(captureTestUserID, testRoomID, "thread", types.ExecutionLaneDraw)

	if !ok {
		t.Fatal("ResolveExecutionPartition() failed")
	}

	if _, admitted := acquirePaidWork(t.Context(), service, &types.MessageContext{
		RoomID:             testRoomID,
		UserID:             captureTestUserID,
		ExecutionPartition: partition,
	}, types.ExecutionLaneStandard); admitted {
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
		&stubUserPreferences{},
		&stubGenerator{},
		replier,
		allowGuard{},
		metrics,
		Options{},
	)

	reported := 0

	service.questionStatus.ReportFailure = func(context.Context) { reported++ }
	service.paidWork = newPaidWorkLimiter(0, 0)

	meta := &types.MessageContext{RoomID: testRoomID, UserID: captureTestUserID}
	partition := mustPaidWorkPartition(t, meta, types.ExecutionLaneStandard)

	release, err := service.paidWork.acquire(t.Context(), partition)
	if err != nil {
		t.Fatalf("first acquire: %v", err)
	}
	defer release()

	if _, admitted := acquirePaidWork(t.Context(), service, meta, types.ExecutionLaneStandard); admitted {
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
		&stubUserPreferences{},
		&stubGenerator{},
		replier,
		allowGuard{},
		metrics,
		Options{},
	)

	service.paidWork = newPaidWorkLimiter(1, time.Second)

	meta := &types.MessageContext{RoomID: testRoomID, UserID: captureTestUserID}
	partition := mustPaidWorkPartition(t, meta, types.ExecutionLaneStandard)

	release, err := service.paidWork.acquire(t.Context(), partition)
	if err != nil {
		t.Fatalf("first acquire: %v", err)
	}
	defer release()

	requestCtx, cancel := context.WithCancel(t.Context())
	cancel()

	if _, admitted := acquirePaidWork(requestCtx, service, meta, types.ExecutionLaneStandard); admitted {
		t.Fatal("acquirePaidWork() admitted = true, want false")
	}

	if metrics.alreadyProcessing != 0 {
		t.Fatalf("alreadyProcessing = %d, want 0", metrics.alreadyProcessing)
	}

	if len(replier.messages) != 0 {
		t.Fatalf("messages = %#v, want empty", replier.messages)
	}
}

func assertPaidWorkPartitionSerializes(t *testing.T, first, second types.ExecutionPartition) {
	t.Helper()

	synctest.Test(t, func(t *testing.T) {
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
	})
}

func mustPaidWorkPartition(t *testing.T, meta *types.MessageContext, lane types.ExecutionLane) types.ExecutionPartition {
	t.Helper()

	partition, err := paidWorkPartition(meta, lane)
	if err != nil {
		t.Fatalf("paidWorkPartition(): %v", err)
	}

	return partition
}

func waitForPaidWorkWaiters(t *testing.T, limiter *paidWorkLimiter, partition types.ExecutionPartition, want int) {
	t.Helper()

	key := partition.PaidWorkCoordinate()

	synctest.Wait()

	if got := limiter.waiterCount(key); got != want {
		t.Fatalf("waiters for %q = %d, want %d", key, got, want)
	}
}
