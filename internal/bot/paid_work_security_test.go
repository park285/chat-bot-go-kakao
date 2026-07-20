package bot

import (
	"context"
	"errors"
	"testing"
	"time"
)

func TestPaidWorkAdmissionSerializesSameUserAcrossRooms(t *testing.T) {
	t.Parallel()

	roomA := &messageContext{RoomID: "room-a", UserID: captureTestUserID}
	roomB := &messageContext{RoomID: "room-b", UserID: captureTestUserID}

	keyA, err := paidWorkUserKey(roomA)
	if err != nil {
		t.Fatalf("paidWorkUserKey(room A): %v", err)
	}

	keyB, err := paidWorkUserKey(roomB)
	if err != nil {
		t.Fatalf("paidWorkUserKey(room B): %v", err)
	}

	if keyA != keyB {
		t.Fatalf("same user keys differ across rooms: %q != %q", keyA, keyB)
	}

	limiter := newPaidWorkLimiter(1, time.Second)

	releaseFirst, err := limiter.acquire(t.Context(), keyA)
	if err != nil {
		t.Fatalf("first acquire: %v", err)
	}

	entered := make(chan func(), 1)

	go func() {
		release, acquireErr := limiter.acquire(t.Context(), keyB)
		if acquireErr == nil {
			entered <- release
		}
	}()

	waitForPaidWorkWaiters(t, limiter, keyA, 1)

	select {
	case release := <-entered:
		release()
		t.Fatal("same user entered paid work concurrently from another room")
	default:
	}

	releaseFirst()

	select {
	case release := <-entered:
		release()
	case <-time.After(time.Second):
		t.Fatal("waiting same-user work did not enter after release")
	}
}

func TestPaidWorkAdmissionCanceledWaiterDoesNotLeakCapacity(t *testing.T) {
	t.Parallel()

	limiter := newPaidWorkLimiter(1, time.Second)

	releaseFirst, err := limiter.acquire(t.Context(), captureTestUserID)
	if err != nil {
		t.Fatalf("first acquire: %v", err)
	}

	waitCtx, cancel := context.WithCancel(t.Context())
	waitResult := make(chan error, 1)

	go func() {
		_, acquireErr := limiter.acquire(waitCtx, captureTestUserID)
		waitResult <- acquireErr
	}()

	waitForPaidWorkWaiters(t, limiter, captureTestUserID, 1)
	cancel()

	if waitErr := <-waitResult; !errors.Is(waitErr, context.Canceled) {
		t.Fatalf("canceled waiter error = %v, want context.Canceled", waitErr)
	}

	releaseFirst()

	releaseNext, err := limiter.acquire(t.Context(), captureTestUserID)
	if err != nil {
		t.Fatalf("acquire after canceled waiter: %v", err)
	}

	releaseNext()
}

func TestPaidWorkAdmissionBoundsQueue(t *testing.T) {
	t.Parallel()

	limiter := newPaidWorkLimiter(1, time.Second)

	releaseFirst, err := limiter.acquire(t.Context(), captureTestUserID)
	if err != nil {
		t.Fatalf("first acquire: %v", err)
	}
	defer releaseFirst()

	waitCtx, cancel := context.WithCancel(t.Context())
	defer cancel()

	go func() {
		_, _ = limiter.acquire(waitCtx, captureTestUserID)
	}()

	waitForPaidWorkWaiters(t, limiter, captureTestUserID, 1)

	if _, err := limiter.acquire(t.Context(), captureTestUserID); !errors.Is(err, ErrPaidWorkQueueFull) {
		t.Fatalf("third acquire error = %v, want ErrPaidWorkQueueFull", err)
	}
}

func TestAcquirePaidWorkReportsInternalWaitTimeout(t *testing.T) {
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

	release, err := service.paidWork.acquire(t.Context(), captureTestUserID)
	if err != nil {
		t.Fatalf("first acquire: %v", err)
	}
	defer release()

	if _, admitted := acquirePaidWork(t.Context(), service, &messageContext{UserID: captureTestUserID}); admitted {
		t.Fatal("acquirePaidWork() admitted = true, want false")
	}

	if metrics.alreadyProcessing != 1 {
		t.Fatalf("alreadyProcessing = %d, want 1", metrics.alreadyProcessing)
	}

	if len(replier.messages) != 1 || replier.messages[0] != testActionAlreadyProcessing {
		t.Fatalf("messages = %#v, want [already_processing]", replier.messages)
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

	release, err := service.paidWork.acquire(t.Context(), captureTestUserID)
	if err != nil {
		t.Fatalf("first acquire: %v", err)
	}
	defer release()

	requestCtx, cancel := context.WithCancel(t.Context())
	cancel()

	if _, admitted := acquirePaidWork(requestCtx, service, &messageContext{UserID: captureTestUserID}); admitted {
		t.Fatal("acquirePaidWork() admitted = true, want false")
	}

	if metrics.alreadyProcessing != 0 {
		t.Fatalf("alreadyProcessing = %d, want 0", metrics.alreadyProcessing)
	}

	if len(replier.messages) != 0 {
		t.Fatalf("messages = %#v, want empty", replier.messages)
	}
}

func waitForPaidWorkWaiters(t *testing.T, limiter *paidWorkLimiter, userID string, want int) {
	t.Helper()

	deadline := time.Now().Add(time.Second)
	for time.Now().Before(deadline) {
		limiter.mu.Lock()

		waiters := 0

		if slot := limiter.slots[userID]; slot != nil {
			waiters = slot.waiters
		}

		limiter.mu.Unlock()

		if waiters == want {
			return
		}

		time.Sleep(time.Millisecond)
	}

	t.Fatalf("waiters for %q did not reach %d", userID, want)
}
