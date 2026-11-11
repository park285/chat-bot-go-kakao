package bot

import (
	"bytes"
	"context"
	"errors"
	"log/slog"
	"strings"
	"sync"
	"sync/atomic"
	"testing"
	"time"

	"github.com/alicebob/miniredis/v2"
	"github.com/park285/iris-client-go/v5/webhook"
	"github.com/valkey-io/valkey-go"

	"github.com/kapu/chat-bot-go-kakao/internal/platform/ttlwindow"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/testutil"
)

func TestQueueFullNoticeGateAllowsOncePerWindowAcrossGates(t *testing.T) {
	t.Parallel()

	gate, mini := newQueueFullNoticeTestGate(t)
	// 같은 Valkey를 쓰는 두 번째 gate는 재시작하거나 인계받은 writer를 뜻한다.
	restarted := newQueueFullNoticeGate(gate.windows, slog.New(slog.DiscardHandler))

	if _, ok := gate.allow(t.Context(), testRoomA, "bot.errors.queue_full"); !ok {
		t.Fatal("first notice should be allowed")
	}

	if ttl := mini.TTL(queueFullNoticeKey(testRoomA, "bot.errors.queue_full")); ttl != queueFullNoticeSuppressWindow {
		t.Fatalf("notice key TTL = %s, want %s", ttl, queueFullNoticeSuppressWindow)
	}

	if _, ok := restarted.allow(t.Context(), testRoomA, "bot.errors.queue_full"); ok {
		t.Fatal("notice within suppress window should be suppressed after restart")
	}

	mini.FastForward(queueFullNoticeSuppressWindow)

	if _, ok := restarted.allow(t.Context(), testRoomA, "bot.errors.queue_full"); !ok {
		t.Fatal("notice after suppress window should be allowed")
	}

	if _, ok := gate.allow(t.Context(), "room-b", "bot.errors.queue_full"); !ok {
		t.Fatal("different room should be independent")
	}

	if _, ok := gate.allow(t.Context(), testRoomA, "bot.draw.queue_full"); !ok {
		t.Fatal("different message key should be independent")
	}
}

func TestQueueFullNoticeGateStaleReleaseKeepsNewerWindow(t *testing.T) {
	t.Parallel()

	gate, _ := newQueueFullNoticeTestGate(t)

	first, ok := gate.allow(t.Context(), testRoomA, "bot.errors.queue_full")
	if !ok || first == "" {
		t.Fatalf("first allow = %q, %v; want token and true", first, ok)
	}

	gate.release(t.Context(), testRoomA, "bot.errors.queue_full", first)

	if _, ok := gate.allow(t.Context(), testRoomA, "bot.errors.queue_full"); !ok {
		t.Fatal("released window should reopen")
	}

	gate.release(t.Context(), testRoomA, "bot.errors.queue_full", first)

	if _, ok := gate.allow(t.Context(), testRoomA, "bot.errors.queue_full"); ok {
		t.Fatal("stale release must not reopen a newer window")
	}
}

func TestQueueFullNoticeGateFailsOpenOnValkeyError(t *testing.T) {
	t.Parallel()

	var logs bytes.Buffer

	gate, mini := newQueueFullNoticeTestGate(t)

	gate.logger = slog.New(slog.NewJSONHandler(&logs, nil))

	mini.SetError("valkey unavailable")

	token, ok := gate.allow(t.Context(), testRoomA, "bot.errors.queue_full")
	if !ok || token == "" {
		t.Fatalf("allow during Valkey error = %q, %v; want release token and true", token, ok)
	}

	if !strings.Contains(logs.String(), "queue_full_notice_gate_failed") {
		t.Fatalf("logs = %q, want queue_full_notice_gate_failed warning", logs.String())
	}
}

func TestQueueFullNoticeGateConcurrentSingleWinner(t *testing.T) {
	t.Parallel()

	gate, _ := newQueueFullNoticeTestGate(t)

	var wg sync.WaitGroup

	var allowed atomic.Int32

	for range 16 {
		wg.Go(func() {
			if _, ok := gate.allow(t.Context(), testRoomA, "bot.errors.queue_full"); ok {
				allowed.Add(1)
			}
		})
	}

	wg.Wait()

	if allowed.Load() != 1 {
		t.Fatalf("allowed = %d, want 1", allowed.Load())
	}
}

func newQueueFullNoticeTestGate(t *testing.T) (*queueFullNoticeGate, *miniredis.Miniredis) {
	t.Helper()

	mini := testutil.RunMiniredis(t)

	client, err := valkey.NewClient(valkey.ClientOption{InitAddress: []string{mini.Addr()}, DisableCache: true, DisableRetry: true})
	if err != nil {
		t.Fatalf("NewClient() error = %v", err)
	}

	t.Cleanup(client.Close)

	return newQueueFullNoticeGate(ttlwindow.NewValkeyStore(client), slog.New(slog.DiscardHandler)), mini
}

func TestHandleAskCommandQueueFullNoticeSuppressedWithinWindow(t *testing.T) {
	t.Parallel()

	metrics := &stubMetrics{}
	replier := &stubReplier{}
	svc := newTestService(t, &stubSessionStore{}, &stubUserPreferences{}, &stubGenerator{reply: testActionAnswer}, replier, allowGuard{}, metrics, Options{GenerationTimeout: time.Second, AsyncOptions: AsyncOptions{}})

	svc.commandPool = &rejectingTaskQueue{}

	first := incomingMessageFromIris(&webhook.Message{
		Msg:  testAskHello,
		Room: captureTestRoomID,
		JSON: &webhook.MessageJSON{UserID: captureTestUserID, ChatLogID: testDefaultChatLogID},
	})
	svc.HandleIncoming(t.Context(), &first)

	second := incomingMessageFromIris(&webhook.Message{
		Msg:  "!질문 다시",
		Room: captureTestRoomID,
		JSON: &webhook.MessageJSON{UserID: captureTestUserID, ChatLogID: testDefaultChatLogID},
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

type appliedThenLostStore struct {
	mu     sync.Mutex
	owners map[string]string
}

func (s *appliedThenLostStore) Reserve(_ context.Context, key, token string, _ time.Duration) (bool, error) {
	s.mu.Lock()
	defer s.mu.Unlock()

	if _, held := s.owners[key]; held {
		return false, nil
	}

	s.owners[key] = token

	return false, errors.New("reply lost after apply")
}

func (s *appliedThenLostStore) Release(_ context.Context, key, token string) error {
	s.mu.Lock()
	defer s.mu.Unlock()

	if s.owners[key] == token {
		delete(s.owners, key)
	}

	return nil
}

func TestQueueFullNoticeGateReleasesWindowOpenedByUnknownReserve(t *testing.T) {
	t.Parallel()

	store := &appliedThenLostStore{owners: map[string]string{}}
	gate := newQueueFullNoticeGate(store, slog.New(slog.DiscardHandler))

	token, ok := gate.allow(t.Context(), testRoomA, "bot.errors.queue_full")
	if !ok {
		t.Fatal("allow during unknown Reserve = false; want fail-open true")
	}

	// 안내 전송이 실패하면 결과 불명 Reserve가 열었을 수 있는 자기 창을 닫아야 다음 재시도가 다시 알린다.
	gate.release(t.Context(), testRoomA, "bot.errors.queue_full", token)

	if owner, held := store.owners[queueFullNoticeKey(testRoomA, "bot.errors.queue_full")]; held {
		t.Fatalf("window still held by %q after release; retry notice would be suppressed for the whole window", owner)
	}
}
