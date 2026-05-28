package bot

import (
	"errors"
	"strings"
	"testing"
	"time"

	"github.com/park285/iris-client-go/webhook"
)

func TestServiceSimActionPersistsTurnHistoryEveryTurn(t *testing.T) {
	t.Parallel()

	current := testSimState()
	history := &stubSimHistoryStore{}
	simStates := &stubSimStateStore{state: current, hasState: true}
	generator := &stubGenerator{
		replies: []string{
			testSimNarrative,
			mustMarshalSimState(t, newTestSimStatePtr()),
		},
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
		Options{AsyncOptions: AsyncOptions{CaptureTimeout: time.Second}, SimOptions: SimOptions{SimStateStore: simStates,
			SimCheckpointStore: simStates,
			SimSessionStore:    &stubSessionStore{},
			SimHistoryStore:    history},
		},
	)

	handleIrisMessage(t.Context(), svc, &webhook.Message{Msg: testSimAction, Room: captureTestRoomID})

	if len(history.records) != 1 {
		t.Fatalf("len(history.records) = %d, want 1", len(history.records))
	}

	if history.records[0].Reason != "normal_turn" {
		t.Fatalf("history.records[0].Reason = %q, want normal_turn", history.records[0].Reason)
	}
}

func TestServiceSimBoundaryAtTurn20SendsWaitingMessageThenContinues(t *testing.T) {
	t.Parallel()

	current := testSimState()

	current.Session.Turn = 20
	current.Session.SaveHintAt = 20

	compacted := current

	compacted.World.Progress = "정리된 20턴"

	next := current

	next.Session.Turn = 21
	next.Session.SaveHintAt = 40

	history := &stubSimHistoryStore{}
	simStates := &stubSimStateStore{state: current, hasState: true}
	generator := &stubGenerator{
		replies: []string{
			mustMarshalSimState(t, &compacted),
			"21턴 서사",
			mustMarshalSimState(t, &next),
		},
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
		Options{AsyncOptions: AsyncOptions{CaptureTimeout: time.Second}, SimOptions: SimOptions{SimStateStore: simStates,
			SimCheckpointStore: simStates,
			SimSessionStore:    &stubSessionStore{},
			SimHistoryStore:    history},
		},
	)

	handleIrisMessage(t.Context(), svc, &webhook.Message{Msg: "!시뮬 다음 행동", Room: captureTestRoomID})

	if got := replier.messages; len(got) != 2 || got[0] != "sim_compacting_wait" || got[1] != "21턴 서사" {
		t.Fatalf("messages = %#v, want wait then narrative", got)
	}

	if generator.calls != 3 {
		t.Fatalf("generator.calls = %d, want 3", generator.calls)
	}

	if len(history.records) != 2 || history.records[0].Reason != "auto_checkpoint" || history.records[1].Reason != "normal_turn" {
		t.Fatalf("history.records = %#v, want auto_checkpoint then normal_turn", history.records)
	}
}

func TestServiceSimBoundaryStopsWhenAutoCompactionFails(t *testing.T) {
	t.Parallel()

	current := testSimState()

	current.Session.Turn = 20
	current.Session.SaveHintAt = 20

	history := &stubSimHistoryStore{}
	simStates := &stubSimStateStore{state: current, hasState: true, importErr: errors.New("invalid payload")}
	generator := &stubGenerator{reply: "not-json"}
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
			SimCheckpointStore: simStates,
			SimSessionStore:    &stubSessionStore{},
			SimHistoryStore:    history},
		},
	)

	handleIrisMessage(t.Context(), svc, &webhook.Message{Msg: "!시뮬 다음 행동", Room: captureTestRoomID})

	if got := replier.messages; len(got) != 2 || got[0] != "sim_compacting_wait" || got[1] != "sim_compaction_failed" {
		t.Fatalf("messages = %#v, want wait then sim_compaction_failed", got)
	}

	if generator.calls != 1 {
		t.Fatalf("generator.calls = %d, want 1", generator.calls)
	}

	if len(history.records) != 0 {
		t.Fatalf("history.records = %#v, want empty", history.records)
	}
}

func TestServiceSimStateUpdateBlockedStateKeepsPreviousState(t *testing.T) {
	t.Parallel()

	previous := testSimState()
	malicious := testSimState()

	malicious.Narrative.Inventory = []string{testSystemPromptText}

	simStates := &stubSimStateStore{state: previous, hasState: true}
	generator := &stubGenerator{replies: []string{testSimNarrative, mustMarshalSimState(t, &malicious)}}
	replier := &stubReplier{}
	simSessions := &stubSessionStore{}

	svc := newTestService(
		t,
		&stubSessionStore{},
		&stubMemoryContextClient{},
		&stubPublisher{},
		generator,
		replier,
		keywordGuard{keyword: testSystemPromptText},
		nil,
		Options{AsyncOptions: AsyncOptions{CaptureTimeout: time.Second}, SimOptions: SimOptions{SimStateStore: simStates,
			SimSessionStore: simSessions},
		},
	)

	handleIrisMessage(t.Context(), svc, &webhook.Message{Msg: testSimAction, Room: captureTestRoomID})

	if simStates.saveCalls != 0 {
		t.Fatalf("simStates.saveCalls = %d, want 0", simStates.saveCalls)
	}

	if len(replier.messages) != 1 || !strings.Contains(replier.messages[0], "sim_state_update_failed") {
		t.Fatalf("messages = %#v, want narrative reply with state_update_failed", replier.messages)
	}
}

func TestServiceSimStateUpdatePromptIncludesStatePromptAndNarrative(t *testing.T) {
	t.Parallel()

	simStates := &stubSimStateStore{state: testSimState(), hasState: true}
	generator := &stubGenerator{
		replies: []string{
			testSimNarrative,
			mustMarshalSimState(t, newTestSimStatePtr()),
		},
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
		Options{AsyncOptions: AsyncOptions{CaptureTimeout: time.Second}, SimOptions: SimOptions{SimStateStore: simStates,
			SimSessionStore: &stubSessionStore{}},
		},
	)

	handleIrisMessage(t.Context(), svc, &webhook.Message{Msg: testSimGoNorth, Room: captureTestRoomID})

	if len(generator.inputs) != 2 {
		t.Fatalf("len(generator.inputs) = %d, want 2", len(generator.inputs))
	}

	if got := generator.inputs[1].CacheKey; got == "sim-state-update" || !strings.HasSuffix(got, ":sim:state-update") {
		t.Fatalf("state update cache key = %q, want conversation-scoped sim suffix", got)
	}

	stateUpdatePrompt := generator.inputs[1].Messages[1].Content
	if !strings.Contains(stateUpdatePrompt, "\"version\":1") || !strings.Contains(stateUpdatePrompt, "북쪽으로 간다") || !strings.Contains(stateUpdatePrompt, testSimNarrative) {
		t.Fatalf("stateUpdatePrompt = %q, want state + prompt + narrative", stateUpdatePrompt)
	}
}

func TestServiceSimStateUpdateReusesNarrativeGenerationDeadline(t *testing.T) {
	t.Parallel()

	simStates := &stubSimStateStore{state: testSimState(), hasState: true}
	generator := &deadlineRecordingGenerator{
		stubGenerator: stubGenerator{
			replies: []string{
				testSimNarrative,
				mustMarshalSimState(t, newTestSimStatePtr()),
			},
		},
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
		Options{
			GenerationTimeout: time.Second, AsyncOptions: AsyncOptions{CaptureTimeout: time.Second}, SimOptions: SimOptions{SimStateStore: simStates,
				SimSessionStore: &stubSessionStore{}},
		},
	)

	handleIrisMessage(t.Context(), svc, &webhook.Message{Msg: testSimGoNorth, Room: captureTestRoomID})

	if len(generator.deadlines) != 2 || len(generator.hasDeadlines) != 2 {
		t.Fatalf("deadlines = %d hasDeadlines = %d, want 2 and 2", len(generator.deadlines), len(generator.hasDeadlines))
	}

	if !generator.hasDeadlines[0] || !generator.hasDeadlines[1] {
		t.Fatalf("hasDeadlines = %#v, want both true", generator.hasDeadlines)
	}

	if !generator.deadlines[0].Equal(generator.deadlines[1]) {
		t.Fatalf("deadlines = %#v, want same deadline for narrative and state update", generator.deadlines)
	}
}

func TestServiceSimStateUpdatePreservesMissingFieldsFromPreviousState(t *testing.T) {
	t.Parallel()

	previous := testSimState()
	partial := `{"version":1,"session":{"turn":4,"startedAt":"2026-03-27T09:00:00Z","updatedAt":"2026-03-27T10:00:00Z","saveHintAt":20}}`
	simStates := &stubSimStateStore{state: previous, hasState: true}
	generator := &stubGenerator{replies: []string{testSimNarrative, partial}}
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

	if simStates.savedState.World.LocationName != previous.World.LocationName || simStates.savedState.Protagonist.Name != previous.Protagonist.Name || simStates.savedState.Narrative.Hope != previous.Narrative.Hope {
		t.Fatalf("savedState = %#v, want previous fields preserved", simStates.savedState)
	}
}

func TestServiceSimStateUpdateParseFailureKeepsPreviousState(t *testing.T) {
	t.Parallel()

	previous := testSimState()
	simStates := &stubSimStateStore{state: previous, hasState: true}
	generator := &stubGenerator{replies: []string{testSimNarrative, "not-json"}}
	replier := &stubReplier{}
	simSessions := &stubSessionStore{}

	svc := newTestService(
		t,
		&stubSessionStore{},
		&stubMemoryContextClient{memoryEnabled: true},
		&stubPublisher{},
		generator,
		replier,
		allowGuard{},
		nil,
		Options{AsyncOptions: AsyncOptions{CaptureTimeout: time.Second}, SimOptions: SimOptions{SimStateStore: simStates,
			SimSessionStore: simSessions},
		},
	)

	handleIrisMessage(t.Context(), svc, &webhook.Message{Msg: testSimAction, Room: captureTestRoomID})

	if simStates.saveCalls != 0 {
		t.Fatalf("simStates.saveCalls = %d, want 0", simStates.saveCalls)
	}

	if simSessions.appendCalls != 1 {
		t.Fatalf("simSessions.appendCalls = %d, want 1", simSessions.appendCalls)
	}

	if len(replier.messages) != 1 || !strings.Contains(replier.messages[0], "sim_state_update_failed") {
		t.Fatalf("messages = %#v, want narrative reply with state_update_failed", replier.messages)
	}
}
