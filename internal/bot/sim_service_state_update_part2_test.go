package bot

import (
	"errors"
	"strings"
	"testing"
	"time"

	"github.com/park285/iris-client-go/webhook"
)

func TestServiceSimStateSaveFailureWarnsUser(t *testing.T) {
	t.Parallel()

	current := testSimState()
	next := testSimState()

	next.Session.UpdatedAt = next.Session.UpdatedAt.Add(time.Minute)

	simStates := &stubSimStateStore{state: current, hasState: true, saveErr: errors.New("boom")}
	generator := &stubGenerator{replies: []string{testSimNarrative, mustMarshalSimState(t, &next)}}
	replier := &stubReplier{}

	svc := newTestService(
		t,
		&stubSessionStore{},
		&stubMemoryContextClient{},
		&stubPublisher{},
		generator,
		replier,
		allowGuard{},
		nil,
		Options{AsyncOptions: AsyncOptions{CaptureTimeout: time.Second}, SimOptions: SimOptions{SimStateStore: simStates,
			SimSessionStore: &stubSessionStore{}},
		},
	)

	handleIrisMessage(t.Context(), svc, &webhook.Message{Msg: testSimAction, Room: captureTestRoomID})

	if len(replier.messages) != 1 || !strings.Contains(replier.messages[0], "sim_state_update_failed") {
		t.Fatalf("messages = %#v, want state_update_failed warning", replier.messages)
	}
}

func TestServiceSimStateUpdateAcceptsFlagsArray(t *testing.T) {
	t.Parallel()

	current := testSimState()
	simStates := &stubSimStateStore{state: current, hasState: true}
	generator := &stubGenerator{replies: []string{
		testSimNarrative,
		`{"version":1,"session":{"turn":4,"startedAt":"2026-03-27T09:00:00Z","updatedAt":"2026-03-27T10:00:00Z","saveHintAt":20},"narrative":{"flags":["긴급도:중","harbor_open=true","alert"]}}`,
	}}
	replier := &stubReplier{}

	svc := newTestService(
		t,
		&stubSessionStore{},
		&stubMemoryContextClient{},
		&stubPublisher{},
		generator,
		replier,
		allowGuard{},
		nil,
		Options{AsyncOptions: AsyncOptions{CaptureTimeout: time.Second}, SimOptions: SimOptions{SimStateStore: simStates,
			SimSessionStore: &stubSessionStore{}},
		},
	)

	handleIrisMessage(t.Context(), svc, &webhook.Message{Msg: testSimAction, Room: captureTestRoomID})

	if simStates.saveCalls != 1 {
		t.Fatalf("simStates.saveCalls = %d, want 1", simStates.saveCalls)
	}

	if got := simStates.savedState.Narrative.Flags["긴급도"]; got != "중" {
		t.Fatalf("flags[긴급도] = %q, want %q", got, "중")
	}

	if got := simStates.savedState.Narrative.Flags["harbor_open"]; got != "true" {
		t.Fatalf("flags[harbor_open] = %q, want %q", got, "true")
	}

	if got := simStates.savedState.Narrative.Flags["alert"]; got != "true" {
		t.Fatalf("flags[alert] = %q, want %q", got, "true")
	}

	if len(replier.messages) != 1 || strings.Contains(replier.messages[0], "sim_state_update_failed") {
		t.Fatalf("messages = %#v, want narrative reply without state_update_failed", replier.messages)
	}
}

func TestServiceSimStateUpdateAcceptsNarrativeStringFields(t *testing.T) {
	t.Parallel()

	current := testSimState()
	simStates := &stubSimStateStore{state: current, hasState: true}
	generator := &stubGenerator{replies: []string{
		testSimNarrative,
		`{"version":1,"session":{"turn":4,"startedAt":"2026-03-27T09:00:00Z","updatedAt":"2026-03-27T10:00:00Z","saveHintAt":20},"narrative":{"summary":"시뮬레이션이 시작되었다","inventory":"금화 7, 지도 조각 1장","openThreads":"문서의 행방"}}`,
	}}
	replier := &stubReplier{}

	svc := newTestService(
		t,
		&stubSessionStore{},
		&stubMemoryContextClient{},
		&stubPublisher{},
		generator,
		replier,
		allowGuard{},
		nil,
		Options{AsyncOptions: AsyncOptions{CaptureTimeout: time.Second}, SimOptions: SimOptions{SimStateStore: simStates,
			SimSessionStore: &stubSessionStore{}},
		},
	)

	handleIrisMessage(t.Context(), svc, &webhook.Message{Msg: testSimAction, Room: captureTestRoomID})

	if simStates.saveCalls != 1 {
		t.Fatalf("simStates.saveCalls = %d, want 1", simStates.saveCalls)
	}

	if got := simStates.savedState.Narrative.Summary; len(got) != 1 || got[0] != "시뮬레이션이 시작되었다" {
		t.Fatalf("summary = %#v, want single summary item", got)
	}

	if got := simStates.savedState.Narrative.Inventory; len(got) != 1 || got[0] != "금화 7, 지도 조각 1장" {
		t.Fatalf("inventory = %#v, want single inventory item", got)
	}

	if got := simStates.savedState.Narrative.OpenThreads; len(got) != 1 || got[0] != "문서의 행방" {
		t.Fatalf("openThreads = %#v, want single open thread item", got)
	}

	if len(replier.messages) != 1 || strings.Contains(replier.messages[0], "sim_state_update_failed") {
		t.Fatalf("messages = %#v, want narrative reply without state_update_failed", replier.messages)
	}
}

func TestServiceSimStateSaveUsesFreshTimeoutAfterStateUpdateGeneration(t *testing.T) {
	t.Parallel()

	simStates := &ctxAwareSimStateStore{
		stubSimStateStore: stubSimStateStore{state: testSimState(), hasState: true},
	}
	generator := &delayedGenerator{
		replies: []string{testSimNarrative, mustMarshalSimState(t, newTestSimStatePtr())},
		delays:  []time.Duration{0, 80 * time.Millisecond},
	}
	replier := &stubReplier{}

	svc := newTestService(
		t,
		&stubSessionStore{},
		&stubMemoryContextClient{},
		&stubPublisher{},
		generator,
		replier,
		allowGuard{},
		nil,
		Options{AsyncOptions: AsyncOptions{CaptureTimeout: time.Second}, SessionAppendTimeout: 30 * time.Millisecond, SimOptions: SimOptions{SimStateStore: simStates,
			SimSessionStore: &stubSessionStore{}},
		},
	)

	handleIrisMessage(t.Context(), svc, &webhook.Message{Msg: testSimAction, Room: captureTestRoomID})

	if simStates.saveCalls != 1 {
		t.Fatalf("simStates.saveCalls = %d, want 1", simStates.saveCalls)
	}

	if simStates.saveCtxErr != nil {
		t.Fatalf("simStates.saveCtxErr = %v, want nil", simStates.saveCtxErr)
	}

	if len(replier.messages) != 1 || strings.Contains(replier.messages[0], "sim_state_update_failed") {
		t.Fatalf("messages = %#v, want narrative reply without state_update_failed", replier.messages)
	}
}

func TestServiceSimSessionAppendUsesFreshTimeoutAfterReplySend(t *testing.T) {
	t.Parallel()

	simSessions := &ctxAwareSessionStore{}
	generator := &stubGenerator{
		replies: []string{testSimNarrative, mustMarshalSimState(t, newTestSimStatePtr())},
	}
	replier := &delayedReplier{delay: 80 * time.Millisecond}

	svc := newTestService(
		t,
		&stubSessionStore{},
		&stubMemoryContextClient{},
		&stubPublisher{},
		generator,
		replier,
		allowGuard{},
		nil,
		Options{AsyncOptions: AsyncOptions{CaptureTimeout: time.Second}, SessionAppendTimeout: 30 * time.Millisecond, SimOptions: SimOptions{SimStateStore: &stubSimStateStore{state: testSimState(), hasState: true},
			SimSessionStore: simSessions},
		},
	)

	handleIrisMessage(t.Context(), svc, &webhook.Message{Msg: testSimAction, Room: captureTestRoomID})

	if simSessions.appendCalls != 1 {
		t.Fatalf("simSessions.appendCalls = %d, want 1", simSessions.appendCalls)
	}

	if simSessions.appendCtxErr != nil {
		t.Fatalf("simSessions.appendCtxErr = %v, want nil", simSessions.appendCtxErr)
	}
}

func TestServiceSimTerminalStateShortCircuitsGeneration(t *testing.T) {
	t.Parallel()

	state := testSimState()

	state.Session.Terminal = true

	simStates := &stubSimStateStore{state: state, hasState: true}
	replier := &stubReplier{}
	generator := &stubGenerator{reply: chatSummaryUnusedReply}

	svc := newTestService(
		t,
		&stubSessionStore{},
		&stubMemoryContextClient{},
		&stubPublisher{},
		generator,
		replier,
		allowGuard{},
		nil,
		Options{AsyncOptions: AsyncOptions{CaptureTimeout: time.Second}, SimOptions: SimOptions{SimStateStore: simStates,
			SimSessionStore: &stubSessionStore{}},
		},
	)

	handleIrisMessage(t.Context(), svc, &webhook.Message{Msg: "!시뮬 계속 간다", Room: captureTestRoomID})

	if generator.calls != 0 {
		t.Fatalf("generator.calls = %d, want 0", generator.calls)
	}

	if len(replier.messages) != 1 || replier.messages[0] != "sim_terminal_done" {
		t.Fatalf("messages = %#v, want sim_terminal_done", replier.messages)
	}
}

func TestServiceSimAppendsSaveRecommendationAtConfiguredTurn(t *testing.T) {
	t.Parallel()

	current := testSimState()
	next := testSimState()

	next.Session.Turn = 20
	next.Session.SaveHintAt = 20

	simStates := &stubSimStateStore{state: current, hasState: true}
	generator := &stubGenerator{replies: []string{testSimNarrative, mustMarshalSimState(t, &next)}}
	replier := &stubReplier{}

	svc := newTestService(
		t,
		&stubSessionStore{},
		&stubMemoryContextClient{},
		&stubPublisher{},
		generator,
		replier,
		allowGuard{},
		nil,
		Options{AsyncOptions: AsyncOptions{CaptureTimeout: time.Second}, SimOptions: SimOptions{SimStateStore: simStates,
			SimSessionStore: &stubSessionStore{}},
		},
	)

	handleIrisMessage(t.Context(), svc, &webhook.Message{Msg: testSimAction, Room: captureTestRoomID})

	if len(replier.messages) != 1 || !strings.Contains(replier.messages[0], "sim_save_recommended") {
		t.Fatalf("messages = %#v, want save recommendation", replier.messages)
	}
}
