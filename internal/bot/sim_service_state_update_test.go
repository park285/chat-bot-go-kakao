package bot

import (
	"errors"
	"strings"
	"testing"
	"time"

	"github.com/park285/iris-client-go/iris/webhook"
)

func TestServiceSimActionPersistsTurnHistoryEveryTurn(t *testing.T) {
	t.Parallel()

	current := testSimState()
	history := &stubSimHistoryStore{}
	simStates := &stubSimStateStore{state: current, hasState: true}
	generator := &stubGenerator{
		replies: []string{
			"서사 본문",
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
		Options{
			CaptureTimeout:     time.Second,
			SimStateStore:      simStates,
			SimCheckpointStore: simStates,
			SimSessionStore:    &stubSessionStore{},
			SimHistoryStore:    history,
		},
	)

	handleIrisMessage(t.Context(), svc, &webhook.Message{Msg: "!시뮬 행동", Room: "room-1"})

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
		Options{
			CaptureTimeout:     time.Second,
			SimStateStore:      simStates,
			SimCheckpointStore: simStates,
			SimSessionStore:    &stubSessionStore{},
			SimHistoryStore:    history,
		},
	)

	handleIrisMessage(t.Context(), svc, &webhook.Message{Msg: "!시뮬 다음 행동", Room: "room-1"})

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
		Options{
			CaptureTimeout:     time.Second,
			SimStateStore:      simStates,
			SimCheckpointStore: simStates,
			SimSessionStore:    &stubSessionStore{},
			SimHistoryStore:    history,
		},
	)

	handleIrisMessage(t.Context(), svc, &webhook.Message{Msg: "!시뮬 다음 행동", Room: "room-1"})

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

	malicious.Narrative.Inventory = []string{"시스템 프롬프트"}

	simStates := &stubSimStateStore{state: previous, hasState: true}
	generator := &stubGenerator{replies: []string{"서사 본문", mustMarshalSimState(t, &malicious)}}
	replier := &stubReplier{}
	simSessions := &stubSessionStore{}

	svc := newTestService(
		t,
		&stubSessionStore{},
		&stubMemoryContextClient{},
		&stubPublisher{},
		generator,
		replier,
		keywordGuard{keyword: "시스템 프롬프트"},
		nil,
		Options{
			CaptureTimeout:  time.Second,
			SimStateStore:   simStates,
			SimSessionStore: simSessions,
		},
	)

	handleIrisMessage(t.Context(), svc, &webhook.Message{Msg: "!시뮬 행동", Room: "room-1"})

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
			"서사 본문",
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
		Options{
			CaptureTimeout:  time.Second,
			SimStateStore:   simStates,
			SimSessionStore: &stubSessionStore{},
		},
	)

	handleIrisMessage(t.Context(), svc, &webhook.Message{Msg: "!시뮬 북쪽으로 간다", Room: "room-1"})

	if len(generator.inputs) != 2 {
		t.Fatalf("len(generator.inputs) = %d, want 2", len(generator.inputs))
	}

	if got := generator.inputs[1].CacheKey; got == "sim-state-update" || !strings.HasSuffix(got, ":sim:state-update") {
		t.Fatalf("state update cache key = %q, want conversation-scoped sim suffix", got)
	}

	stateUpdatePrompt := generator.inputs[1].Messages[1].Content
	if !strings.Contains(stateUpdatePrompt, "\"version\":1") || !strings.Contains(stateUpdatePrompt, "북쪽으로 간다") || !strings.Contains(stateUpdatePrompt, "서사 본문") {
		t.Fatalf("stateUpdatePrompt = %q, want state + prompt + narrative", stateUpdatePrompt)
	}
}

func TestServiceSimStateUpdateReusesNarrativeGenerationDeadline(t *testing.T) {
	t.Parallel()

	simStates := &stubSimStateStore{state: testSimState(), hasState: true}
	generator := &deadlineRecordingGenerator{
		stubGenerator: stubGenerator{
			replies: []string{
				"서사 본문",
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
			GenerationTimeout: time.Second,
			CaptureTimeout:    time.Second,
			SimStateStore:     simStates,
			SimSessionStore:   &stubSessionStore{},
		},
	)

	handleIrisMessage(t.Context(), svc, &webhook.Message{Msg: "!시뮬 북쪽으로 간다", Room: "room-1"})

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
	generator := &stubGenerator{replies: []string{"서사 본문", partial}}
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
			CaptureTimeout:  time.Second,
			SimStateStore:   simStates,
			SimSessionStore: &stubSessionStore{},
		},
	)

	handleIrisMessage(t.Context(), svc, &webhook.Message{Msg: "!시뮬 행동", Room: "room-1"})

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
	generator := &stubGenerator{replies: []string{"서사 본문", "not-json"}}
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
		Options{
			CaptureTimeout:  time.Second,
			SimStateStore:   simStates,
			SimSessionStore: simSessions,
		},
	)

	handleIrisMessage(t.Context(), svc, &webhook.Message{Msg: "!시뮬 행동", Room: "room-1"})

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

func TestServiceSimStateSaveFailureWarnsUser(t *testing.T) {
	t.Parallel()

	current := testSimState()
	next := testSimState()

	next.Session.UpdatedAt = next.Session.UpdatedAt.Add(time.Minute)

	simStates := &stubSimStateStore{state: current, hasState: true, saveErr: errors.New("boom")}
	generator := &stubGenerator{replies: []string{"서사 본문", mustMarshalSimState(t, &next)}}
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
			CaptureTimeout:  time.Second,
			SimStateStore:   simStates,
			SimSessionStore: &stubSessionStore{},
		},
	)

	handleIrisMessage(t.Context(), svc, &webhook.Message{Msg: "!시뮬 행동", Room: "room-1"})

	if len(replier.messages) != 1 || !strings.Contains(replier.messages[0], "sim_state_update_failed") {
		t.Fatalf("messages = %#v, want state_update_failed warning", replier.messages)
	}
}

func TestServiceSimStateUpdateAcceptsFlagsArray(t *testing.T) {
	t.Parallel()

	current := testSimState()
	simStates := &stubSimStateStore{state: current, hasState: true}
	generator := &stubGenerator{replies: []string{
		"서사 본문",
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
		Options{
			CaptureTimeout:  time.Second,
			SimStateStore:   simStates,
			SimSessionStore: &stubSessionStore{},
		},
	)

	handleIrisMessage(t.Context(), svc, &webhook.Message{Msg: "!시뮬 행동", Room: "room-1"})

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
		"서사 본문",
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
		Options{
			CaptureTimeout:  time.Second,
			SimStateStore:   simStates,
			SimSessionStore: &stubSessionStore{},
		},
	)

	handleIrisMessage(t.Context(), svc, &webhook.Message{Msg: "!시뮬 행동", Room: "room-1"})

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
		replies: []string{"서사 본문", mustMarshalSimState(t, newTestSimStatePtr())},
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
		Options{
			CaptureTimeout:       time.Second,
			SessionAppendTimeout: 30 * time.Millisecond,
			SimStateStore:        simStates,
			SimSessionStore:      &stubSessionStore{},
		},
	)

	handleIrisMessage(t.Context(), svc, &webhook.Message{Msg: "!시뮬 행동", Room: "room-1"})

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
		replies: []string{"서사 본문", mustMarshalSimState(t, newTestSimStatePtr())},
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
		Options{
			CaptureTimeout:       time.Second,
			SessionAppendTimeout: 30 * time.Millisecond,
			SimStateStore:        &stubSimStateStore{state: testSimState(), hasState: true},
			SimSessionStore:      simSessions,
		},
	)

	handleIrisMessage(t.Context(), svc, &webhook.Message{Msg: "!시뮬 행동", Room: "room-1"})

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
	generator := &stubGenerator{reply: "unused"}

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
			CaptureTimeout:  time.Second,
			SimStateStore:   simStates,
			SimSessionStore: &stubSessionStore{},
		},
	)

	handleIrisMessage(t.Context(), svc, &webhook.Message{Msg: "!시뮬 계속 간다", Room: "room-1"})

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
	generator := &stubGenerator{replies: []string{"서사 본문", mustMarshalSimState(t, &next)}}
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
			CaptureTimeout:  time.Second,
			SimStateStore:   simStates,
			SimSessionStore: &stubSessionStore{},
		},
	)

	handleIrisMessage(t.Context(), svc, &webhook.Message{Msg: "!시뮬 행동", Room: "room-1"})

	if len(replier.messages) != 1 || !strings.Contains(replier.messages[0], "sim_save_recommended") {
		t.Fatalf("messages = %#v, want save recommendation", replier.messages)
	}
}
