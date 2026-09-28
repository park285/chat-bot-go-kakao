package bot

import (
	"errors"
	"fmt"
	"sync"
	"sync/atomic"
	"testing"
	"time"

	"github.com/park285/iris-client-go/v3/webhook"
)

func TestQueueFullNoticeGateAllowsOncePerWindow(t *testing.T) {
	t.Parallel()

	gate := newQueueFullNoticeGate()
	base := time.Now()

	if !gate.allow(testRoomA, "bot.errors.queue_full", base) {
		t.Fatal("first notice should be allowed")
	}

	if gate.allow(testRoomA, "bot.errors.queue_full", base.Add(queueFullNoticeSuppressWindow-time.Second)) {
		t.Fatal("notice within suppress window should be suppressed")
	}

	if !gate.allow(testRoomA, "bot.errors.queue_full", base.Add(queueFullNoticeSuppressWindow)) {
		t.Fatal("notice after suppress window should be allowed")
	}

	if !gate.allow("room-b", "bot.errors.queue_full", base) {
		t.Fatal("different room should be independent")
	}

	if !gate.allow(testRoomA, "bot.draw.queue_full", base) {
		t.Fatal("different message key should be independent")
	}
}

func TestQueueFullNoticeGateReleaseReopensWindow(t *testing.T) {
	t.Parallel()

	gate := newQueueFullNoticeGate()
	base := time.Now()

	if !gate.allow(testRoomA, "bot.errors.queue_full", base) {
		t.Fatal("first notice should be allowed")
	}

	gate.release(testRoomA, "bot.errors.queue_full", base)

	next := base.Add(time.Second)
	if !gate.allow(testRoomA, "bot.errors.queue_full", next) {
		t.Fatal("released window should reopen")
	}

	gate.release(testRoomA, "bot.errors.queue_full", base)

	if gate.allow(testRoomA, "bot.errors.queue_full", base.Add(2*time.Second)) {
		t.Fatal("stale release must not reopen a newer window")
	}
}

func TestQueueFullNoticeGateBoundsDistinctRooms(t *testing.T) {
	t.Parallel()

	gate := newQueueFullNoticeGate()
	now := time.Now()

	for index := range queueFullNoticeMaxEntries + 100 {
		if !gate.allow(fmt.Sprintf("room-%d", index), "bot.errors.queue_full", now) {
			t.Fatalf("distinct room %d was rejected", index)
		}
	}

	if got := len(gate.last); got != queueFullNoticeMaxEntries {
		t.Fatalf("gate entries = %d, want %d", got, queueFullNoticeMaxEntries)
	}
}

func TestQueueFullNoticeGateConcurrentSingleWinner(t *testing.T) {
	t.Parallel()

	gate := newQueueFullNoticeGate()
	now := time.Now()

	var wg sync.WaitGroup

	var allowed atomic.Int32

	for range 16 {
		wg.Go(func() {
			if gate.allow(testRoomA, "bot.errors.queue_full", now) {
				allowed.Add(1)
			}
		})
	}

	wg.Wait()

	if allowed.Load() != 1 {
		t.Fatalf("allowed = %d, want 1", allowed.Load())
	}
}

func TestHandleAskCommandQueueFullNoticeSuppressedWithinWindow(t *testing.T) {
	t.Parallel()

	metrics := &stubMetrics{}
	replier := &stubReplier{}
	svc := newTestService(t, &stubSessionStore{}, &stubUserPreferences{}, &stubGenerator{reply: testActionAnswer}, replier, allowGuard{}, metrics, Options{GenerationTimeout: time.Second, AsyncOptions: AsyncOptions{}})

	svc.inlineCommandJobs = false
	svc.commandPool = &rejectingTaskQueue{}

	first := incomingMessageFromIris(&webhook.Message{
		Msg:  testAskHello,
		Room: captureTestRoomID,
		JSON: &webhook.MessageJSON{UserID: captureTestUserID},
	})
	svc.HandleIncoming(t.Context(), &first)

	second := incomingMessageFromIris(&webhook.Message{
		Msg:  "!질문 다시",
		Room: captureTestRoomID,
		JSON: &webhook.MessageJSON{UserID: captureTestUserID},
	})
	svc.HandleIncoming(t.Context(), &second)

	if len(replier.messages) != 1 || replier.messages[0] != "queue_full" {
		t.Fatalf("replies = %#v, want suppressed single [queue_full]", replier.messages)
	}

	if metrics.commandQueueFull != 2 {
		t.Fatalf("commandQueueFull = %d, want 2", metrics.commandQueueFull)
	}

	otherRoom := incomingMessageFromIris(&webhook.Message{
		Msg:  testAskHello,
		Room: "queue-full-other-room",
		JSON: &webhook.MessageJSON{UserID: captureTestUserID},
	})
	svc.HandleIncoming(t.Context(), &otherRoom)

	if len(replier.messages) != 2 {
		t.Fatalf("replies = %#v, want independent notice for other room", replier.messages)
	}
}

func TestHandleAskCommandQueueFullNoticeRetriesAfterSendFailure(t *testing.T) {
	t.Parallel()

	metrics := &stubMetrics{}
	replier := &stubReplier{err: errors.New("send failed")}
	svc := newTestService(t, &stubSessionStore{}, &stubUserPreferences{}, &stubGenerator{reply: testActionAnswer}, replier, allowGuard{}, metrics, Options{GenerationTimeout: time.Second, AsyncOptions: AsyncOptions{}})

	svc.inlineCommandJobs = false
	svc.commandPool = &rejectingTaskQueue{}

	first := incomingMessageFromIris(&webhook.Message{
		Msg:  testAskHello,
		Room: captureTestRoomID,
		JSON: &webhook.MessageJSON{UserID: captureTestUserID},
	})
	svc.HandleIncoming(t.Context(), &first)

	replier.err = nil

	second := incomingMessageFromIris(&webhook.Message{
		Msg:  "!질문 다시",
		Room: captureTestRoomID,
		JSON: &webhook.MessageJSON{UserID: captureTestUserID},
	})
	svc.HandleIncoming(t.Context(), &second)

	if replier.calls != 2 {
		t.Fatalf("calls = %d, want notice retried after send failure", replier.calls)
	}
}
