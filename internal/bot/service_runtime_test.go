package bot

import (
	"testing"
	"time"

	"github.com/park285/iris-client-go/webhook"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/userlock"
)

func TestHandleIncoming_DispatchesKnownCommand(t *testing.T) {
	t.Parallel()

	replier := &stubReplier{}
	hangang := &stubHangangReporter{result: "[한강 수온]\n선유 9.6°C"}
	metrics := &stubMetrics{}
	svc := newTestService(t,
		&stubSessionStore{},
		&stubMemoryContextClient{},
		&stubPublisher{},
		&stubGenerator{reply: "ok"},
		replier,
		allowGuard{},
		metrics,
		Options{AsyncOptions: AsyncOptions{CaptureTimeout: time.Second}, Hangang: hangang},
	)
	t.Cleanup(func() { _ = svc.Close() })

	handleIrisMessage(t.Context(), svc, &webhook.Message{
		Msg:  "!한강",
		Room: captureTestRoomID,
		JSON: &webhook.MessageJSON{UserID: captureTestUserID},
	})

	if len(replier.messages) != 1 {
		t.Fatalf("reply count = %d, want 1", len(replier.messages))
	}

	if replier.messages[0] != hangang.result {
		t.Fatalf("reply = %q, want %q", replier.messages[0], hangang.result)
	}

	if metrics.ignored != 0 {
		t.Fatalf("ignored = %d, want 0", metrics.ignored)
	}
}

func TestHandleIncoming_IgnoresUnknownCommand(t *testing.T) {
	t.Parallel()

	replier := &stubReplier{}
	metrics := &stubMetrics{}
	svc := newTestService(t,
		&stubSessionStore{},
		&stubMemoryContextClient{},
		&stubPublisher{},
		&stubGenerator{reply: "ok"},
		replier,
		allowGuard{},
		metrics,
		Options{AsyncOptions: AsyncOptions{CaptureTimeout: time.Second}},
	)
	t.Cleanup(func() { _ = svc.Close() })

	handleIrisMessage(t.Context(), svc, &webhook.Message{
		Msg:  "그냥 텍스트",
		Room: captureTestRoomID,
		JSON: &webhook.MessageJSON{UserID: captureTestUserID},
	})

	if len(replier.messages) != 0 {
		t.Fatalf("messages = %#v, want no replies", replier.messages)
	}

	if metrics.ignored != 1 {
		t.Fatalf("ignored = %d, want 1", metrics.ignored)
	}
}

func TestHandleIncoming_RejectsBannedUser(t *testing.T) {
	t.Parallel()

	replier := &stubReplier{}
	metrics := &stubMetrics{}
	generator := &stubGenerator{reply: "ok"}
	svc := newTestService(t,
		&stubSessionStore{},
		&stubMemoryContextClient{},
		&stubPublisher{},
		generator,
		replier,
		allowGuard{},
		metrics,
		Options{AsyncOptions: AsyncOptions{CaptureTimeout: time.Second}, BannedUserIDs: []string{testBannedUser}},
	)
	t.Cleanup(func() { _ = svc.Close() })

	handleIrisMessage(t.Context(), svc, &webhook.Message{
		Msg:  testAskCommand,
		Room: captureTestRoomID,
		JSON: &webhook.MessageJSON{UserID: testBannedUser},
	})

	if generator.calls != 0 {
		t.Fatalf("generator.calls = %d, want 0", generator.calls)
	}

	if len(replier.messages) != 0 {
		t.Fatalf("messages = %#v, want no replies for banned user", replier.messages)
	}

	if metrics.ignored != 1 {
		t.Fatalf("ignored = %d, want 1", metrics.ignored)
	}

	if metrics.askAccepted != 0 {
		t.Fatalf("askAccepted = %d, want 0", metrics.askAccepted)
	}
}

func TestHandleIncoming_NilMessage(t *testing.T) {
	t.Parallel()

	replier := &stubReplier{}
	metrics := &stubMetrics{}
	svc := newTestService(t,
		&stubSessionStore{},
		&stubMemoryContextClient{},
		&stubPublisher{},
		&stubGenerator{reply: "ok"},
		replier,
		allowGuard{},
		metrics,
		Options{AsyncOptions: AsyncOptions{CaptureTimeout: time.Second}},
	)
	t.Cleanup(func() { _ = svc.Close() })

	svc.HandleIncoming(t.Context(), nil)

	if len(replier.messages) != 0 {
		t.Fatalf("messages = %#v, want no replies", replier.messages)
	}

	if metrics.ignored != 0 {
		t.Fatalf("ignored = %d, want 0 for nil message", metrics.ignored)
	}
}

func TestHandleIncoming_EmptyTextAndRoom(t *testing.T) {
	t.Parallel()

	replier := &stubReplier{}
	metrics := &stubMetrics{}
	svc := newTestService(t,
		&stubSessionStore{},
		&stubMemoryContextClient{},
		&stubPublisher{},
		&stubGenerator{reply: "ok"},
		replier,
		allowGuard{},
		metrics,
		Options{AsyncOptions: AsyncOptions{CaptureTimeout: time.Second}},
	)
	t.Cleanup(func() { _ = svc.Close() })

	svc.HandleIncoming(t.Context(), &IncomingMessage{Text: "  ", RoomID: "  "})

	if len(replier.messages) != 0 {
		t.Fatalf("messages = %#v, want no replies", replier.messages)
	}
}

func TestClose_ShutsDownPools(t *testing.T) {
	t.Parallel()

	svc := newTestService(t,
		&stubSessionStore{},
		&stubMemoryContextClient{},
		&stubPublisher{},
		&stubGenerator{reply: "ok"},
		&stubReplier{},
		allowGuard{},
		nil,
		Options{AsyncOptions: AsyncOptions{CaptureTimeout: time.Second}},
	)

	if err := svc.Close(); err != nil {
		t.Fatalf("Close() error = %v", err)
	}
}

func TestClose_NilService(t *testing.T) {
	t.Parallel()

	var svc *Service

	if err := svc.Close(); err != nil {
		t.Fatalf("Close() on nil service error = %v", err)
	}
}

func TestAcquireUserLock_Success(t *testing.T) {
	t.Parallel()

	locker := userlock.NewInMemoryLocker()
	svc := newPartialServiceForTest(partialServiceForTest{
		sessions:   &stubSessionStore{},
		memory:     &stubMemoryContextClient{},
		irisClient: &stubReplier{},
		messages:   testMessages(t),
		metrics:    &stubMetrics{},
		userLocker: locker,
	})

	meta := &messageContext{RoomID: captureTestRoomID, UserID: captureTestUserID}

	release, ok := svc.acquireUserLock(t.Context(), meta, userLockScopeAsk, time.Minute)
	if !ok {
		t.Fatal("acquireUserLock() ok = false, want true")
	}

	if release == nil {
		t.Fatal("acquireUserLock() release = nil, want non-nil")
	}

	release()
}

func TestAcquireUserLock_AlreadyHeld(t *testing.T) {
	t.Parallel()

	locker := userlock.NewInMemoryLocker()
	replier := &stubReplier{}
	metrics := &stubMetrics{}
	svc := newPartialServiceForTest(partialServiceForTest{
		sessions:   &stubSessionStore{},
		memory:     &stubMemoryContextClient{},
		irisClient: replier,
		messages:   testMessages(t),
		metrics:    metrics,
		userLocker: locker,
	})

	meta := &messageContext{RoomID: captureTestRoomID, UserID: captureTestUserID}

	release, ok := svc.acquireUserLock(t.Context(), meta, userLockScopeAsk, time.Minute)
	if !ok {
		t.Fatal("first acquireUserLock() ok = false, want true")
	}

	defer release()

	_, secondOK := svc.acquireUserLock(t.Context(), meta, userLockScopeAsk, time.Minute)
	if secondOK {
		t.Fatal("second acquireUserLock() ok = true, want false (already held)")
	}

	if metrics.alreadyProcessing != 1 {
		t.Fatalf("alreadyProcessing = %d, want 1", metrics.alreadyProcessing)
	}

	if len(replier.messages) != 1 || replier.messages[0] != testActionAlreadyProcessing {
		t.Fatalf("messages = %#v, want [already_processing]", replier.messages)
	}
}

func TestAcquireUserLock_EmptyUserID(t *testing.T) {
	t.Parallel()

	locker := userlock.NewInMemoryLocker()
	replier := &stubReplier{}
	metrics := &stubMetrics{}
	svc := newPartialServiceForTest(partialServiceForTest{
		sessions:   &stubSessionStore{},
		memory:     &stubMemoryContextClient{},
		irisClient: replier,
		messages:   testMessages(t),
		metrics:    metrics,
		userLocker: locker,
	})

	meta := &messageContext{RoomID: captureTestRoomID, UserID: ""}

	_, ok := svc.acquireUserLock(t.Context(), meta, userLockScopeAsk, time.Minute)
	if ok {
		t.Fatal("acquireUserLock() with empty userID ok = true, want false")
	}

	if len(replier.messages) != 1 || replier.messages[0] != testGenerationFailedMessage {
		t.Fatalf("messages = %#v, want [%s]", replier.messages, testGenerationFailedMessage)
	}
}

func TestAcquireUserLock_ReleaseAllowsReacquire(t *testing.T) {
	t.Parallel()

	locker := userlock.NewInMemoryLocker()
	svc := newPartialServiceForTest(partialServiceForTest{
		sessions:   &stubSessionStore{},
		memory:     &stubMemoryContextClient{},
		irisClient: &stubReplier{},
		messages:   testMessages(t),
		metrics:    &stubMetrics{},
		userLocker: locker,
	})

	meta := &messageContext{RoomID: captureTestRoomID, UserID: captureTestUserID}

	release, ok := svc.acquireUserLock(t.Context(), meta, userLockScopeAsk, time.Minute)
	if !ok {
		t.Fatal("first acquireUserLock() ok = false")
	}

	release()

	release2, ok2 := svc.acquireUserLock(t.Context(), meta, userLockScopeAsk, time.Minute)
	if !ok2 {
		t.Fatal("re-acquire after release ok = false, want true")
	}

	release2()
}

func TestObserveIgnoredCommand(t *testing.T) {
	t.Parallel()

	metrics := &stubMetrics{}
	svc := newPartialServiceForTest(partialServiceForTest{
		sessions:   &stubSessionStore{},
		memory:     &stubMemoryContextClient{},
		irisClient: &stubReplier{},
		messages:   testMessages(t),
		metrics:    metrics,
	})

	svc.observeIgnoredCommand()
	svc.observeIgnoredCommand()

	if metrics.ignored != 2 {
		t.Fatalf("ignored = %d, want 2", metrics.ignored)
	}
}
