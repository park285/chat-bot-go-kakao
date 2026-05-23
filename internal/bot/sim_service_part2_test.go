//nolint:gocritic // 테스트 stub은 production interface의 값 전달 시그니처를 그대로 구현한다.
package bot

import (
	"testing"
	"time"

	jsonx "github.com/kapu/chat-bot-go-kakao/internal/json"
	"github.com/kapu/chat-bot-go-kakao/internal/simstate"
)

func newLockedSimMutationService(t *testing.T) (*Service, *stubReplier, *stubSimStateStore, *stubSessionStore) {
	t.Helper()

	replier := &stubReplier{}
	simStates := &stubSimStateStore{
		state:         testSimState(),
		hasState:      true,
		checkpoint:    simstate.Checkpoint{Version: simstate.SaveVersion, SavedAt: time.Now().UTC(), SourceTurn: testSimState().Session.Turn, Reason: "manual_save", State: testSimState()},
		hasCheckpoint: true,
	}
	simSessions := &stubSessionStore{}
	locker := newInMemoryUserLocker()
	handle := locker.MustAcquireForTest(t.Context(), userLockKey(&messageContext{roomID: "room-1", userID: "user-1"}, userLockScopeSim), time.Second)
	t.Cleanup(func() {
		if err := handle.Release(t.Context()); err != nil {
			t.Fatalf("Release() error = %v", err)
		}
	})

	svc := newTestService(
		t,
		&stubSessionStore{},
		&stubMemoryContextClient{},
		&stubPublisher{},
		&stubGenerator{reply: "unused"},
		replier,
		allowGuard{},
		nil,
		Options{
			CaptureTimeout:     time.Second,
			SimStateStore:      simStates,
			SimCheckpointStore: simStates,
			SimSessionStore:    simSessions,
			UserLocker:         locker,
		},
	)

	return svc, replier, simStates, simSessions
}

func assertSimCommandStatefulFlow(
	t *testing.T,
	generator *stubGenerator,
	memoryClient *stubMemoryContextClient,
	publisher *stubPublisher,
	normalSessions *stubSessionStore,
	simSessions *stubSessionStore,
	simStates *stubSimStateStore,
	replies []string,
) {
	t.Helper()

	if generator.calls != 2 || len(generator.inputs) != 2 {
		t.Fatalf("generator.calls = %d inputs = %d, want 2", generator.calls, len(generator.inputs))
	}

	if generator.inputs[0].AllowWebSearch || generator.inputs[1].AllowWebSearch {
		t.Fatalf("AllowWebSearch flags = %#v, want both false", []bool{generator.inputs[0].AllowWebSearch, generator.inputs[1].AllowWebSearch})
	}

	if memoryClient.loadCalls != 0 || publisher.requestCount() != 0 {
		t.Fatalf("memoryLoadCalls = %d publisherRequests = %#v, want zero", memoryClient.loadCalls, publisher.snapshotRequests())
	}

	if normalSessions.appendCalls != 0 || simSessions.appendCalls != 1 {
		t.Fatalf("normalAppend = %d simAppend = %d, want 0 and 1", normalSessions.appendCalls, simSessions.appendCalls)
	}

	if simStates.saveCalls != 1 {
		t.Fatalf("simStates.saveCalls = %d, want 1", simStates.saveCalls)
	}

	if len(replies) != 1 || replies[0] != "서사 본문" {
		t.Fatalf("messages = %#v, want narrative reply", replies)
	}
}

func newTestSimStatePtr() *simstate.SimState {
	state := testSimState()
	return &state
}

func mustMarshalSimState(t *testing.T, state *simstate.SimState) string {
	t.Helper()

	raw, err := jsonx.Marshal(state)
	if err != nil {
		t.Fatalf("json.Marshal() error = %v", err)
	}

	return string(raw)
}
