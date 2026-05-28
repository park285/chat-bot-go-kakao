package bot

import (
	"strings"
	"testing"
	"time"

	"github.com/park285/iris-client-go/webhook"
	"github.com/stretchr/testify/assert"
	"github.com/stretchr/testify/require"

	"github.com/kapu/chat-bot-go-kakao/internal/plaintext"
)

func TestServiceSimResetClearsOnlySimulationStores(t *testing.T) {
	t.Parallel()

	replier := &stubReplier{}
	simStates := &stubSimStateStore{}
	simSessions := &stubSessionStore{}
	simHistory := &stubSimHistoryStore{}
	normalSessions := &stubSessionStore{}

	svc := newTestService(
		t,
		normalSessions,
		&stubMemoryContextClient{},
		&stubPublisher{},
		&stubGenerator{reply: chatSummaryUnusedReply},
		replier,
		allowGuard{},
		nil,
		Options{AsyncOptions: AsyncOptions{CaptureTimeout: time.Second}, SimOptions: SimOptions{SimStateStore: simStates,
			SimCheckpointStore: simStates,
			SimSessionStore:    simSessions,
			SimHistoryStore:    simHistory},
		},
	)

	handleIrisMessage(t.Context(), svc, &webhook.Message{Msg: "!시뮬 리셋", Room: captureTestRoomID})

	if normalSessions.resetCalls != 0 || simSessions.resetCalls != 1 || simStates.resetCalls != 1 || simStates.checkpointResetCalls != 1 || simHistory.resetCalls != 1 {
		t.Fatalf("normal=%d simSession=%d simState=%d simCheckpoint=%d simHistory=%d", normalSessions.resetCalls, simSessions.resetCalls, simStates.resetCalls, simStates.checkpointResetCalls, simHistory.resetCalls)
	}

	if len(replier.messages) != 1 || replier.messages[0] != "sim_reset_done" {
		t.Fatalf("messages = %#v, want sim_reset_done", replier.messages)
	}
}

func TestServiceSimStartAlreadyProcessing_DoesNotIncrementAskAccepted(t *testing.T) {
	t.Parallel()

	replier := &stubReplier{}
	metrics := &stubMetrics{}
	locker := newInMemoryUserLocker()
	handle := locker.MustAcquireForTest(
		t.Context(),
		userLockKey(&messageContext{RoomID: captureTestRoomID, UserID: captureTestUserID}, userLockScopeSim),
		time.Second,
	)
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
		&stubGenerator{reply: chatSummaryUnusedReply},
		replier,
		allowGuard{},
		metrics,
		Options{AsyncOptions: AsyncOptions{CaptureTimeout: time.Second}, SimOptions: SimOptions{SimStateStore: &stubSimStateStore{},
			SimSessionStore: &stubSessionStore{}}, UserLocker: locker,
		},
	)

	handleIrisMessage(t.Context(), svc, &webhook.Message{
		Msg:  "!시뮬 시작",
		Room: captureTestRoomID,
		JSON: &webhook.MessageJSON{UserID: captureTestUserID},
	})

	if metrics.alreadyProcessing != 1 {
		t.Fatalf("alreadyProcessing = %d, want 1", metrics.alreadyProcessing)
	}

	if metrics.askAccepted != 0 {
		t.Fatalf("askAccepted = %d, want 0", metrics.askAccepted)
	}

	if len(replier.messages) != 1 || replier.messages[0] != testActionAlreadyProcessing {
		t.Fatalf("messages = %#v, want [already_processing]", replier.messages)
	}
}

func TestServiceSimCommandDisablesSearchAndMemoryCapture(t *testing.T) {
	t.Parallel()

	normalSessions := &stubSessionStore{}
	simSessions := &stubSessionStore{}
	simStates := &stubSimStateStore{state: testSimState(), hasState: true}
	memoryClient := &stubMemoryContextClient{memoryEnabled: true}
	publisher := &stubPublisher{}
	generator := &stubGenerator{
		replies: []string{
			testSimNarrative,
			mustMarshalSimState(t, newTestSimStatePtr()),
		},
	}
	replier := &stubReplier{}

	svc := newTestService(
		t,
		normalSessions,
		memoryClient,
		publisher,
		generator,
		replier,
		allowGuard{},
		nil,
		Options{AsyncOptions: AsyncOptions{CaptureTimeout: time.Second}, SimOptions: SimOptions{SimStateStore: simStates,
			SimSessionStore: simSessions},
		},
	)

	handleIrisMessage(t.Context(), svc, &webhook.Message{Msg: testSimGoNorth, Room: captureTestRoomID})
	assertSimCommandStatefulFlow(t, generator, memoryClient, publisher, normalSessions, simSessions, simStates, replier.messages)
}

func TestServiceSimCommandAppliesKakaoRenderer(t *testing.T) {
	t.Parallel()

	simSessions := &stubSessionStore{}
	simStates := &stubSimStateStore{state: testSimState(), hasState: true}
	generator := &stubGenerator{
		replies: []string{
			"# 요약\n- **핵심**\n> 인용",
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
			SimSessionStore: simSessions}, AnswerRenderer: plaintext.Render,
		},
	)

	handleIrisMessage(t.Context(), svc, &webhook.Message{Msg: testSimGoNorth, Room: captureTestRoomID})

	if len(replier.messages) != 1 {
		t.Fatalf("messages = %#v, want single rendered reply", replier.messages)
	}

	if replier.messages[0] != simSessions.appendedAnswer {
		t.Fatalf("reply/persist mismatch: reply=%q persisted=%q", replier.messages[0], simSessions.appendedAnswer)
	}

	for _, want := range []string{"**【요약】**", "⦁ **핵심**", "`‖ 인용`"} {
		if !strings.Contains(replier.messages[0], want) {
			t.Fatalf("messages = %#v, want substring %q", replier.messages, want)
		}
	}

	if len(generator.inputs) != 2 {
		t.Fatalf("len(generator.inputs) = %d, want 2", len(generator.inputs))
	}

	stateUpdatePrompt := generator.inputs[1].Messages[1].Content
	if !strings.Contains(stateUpdatePrompt, "# 요약") || !strings.Contains(stateUpdatePrompt, "> 인용") {
		t.Fatalf("stateUpdatePrompt = %q, want raw narrative content", stateUpdatePrompt)
	}

	if strings.Contains(stateUpdatePrompt, "**【요약】**") {
		t.Fatalf("stateUpdatePrompt = %q, want raw narrative before renderer output", stateUpdatePrompt)
	}
}

func TestServiceSimCommandUsesStructuredOutputsOnlyForNarrative(t *testing.T) {
	t.Parallel()
	withFixedPromptClock(t, fixedTestPromptTime())

	simSessions := &stubSessionStore{}
	simStates := &stubSimStateStore{state: testSimState(), hasState: true}
	generator := &stubGenerator{
		replies: []string{
			`{"response_mode":"answer","answer_body":"시뮬레이션 서사입니다.","search_status":"not_applicable","related_concepts":[],"sources":[]}`,
			mustMarshalSimState(t, newTestSimStatePtr()),
		},
	}
	replier := &stubReplier{}
	opts := Options{AsyncOptions: AsyncOptions{CaptureTimeout: time.Second}, SimOptions: SimOptions{SimStateStore: simStates,
		SimSessionStore: simSessions},
	}
	applyStructuredOutputTestOptions(t, &opts)

	svc := newTestService(
		t,
		&stubSessionStore{},
		&stubMemoryContextClient{},
		&stubPublisher{},
		generator,
		replier,
		allowGuard{},
		nil,
		opts,
	)

	handleIrisMessage(t.Context(), svc, &webhook.Message{Msg: testSimGoNorth, Room: captureTestRoomID})

	require.Len(t, generator.inputs, 2)
	require.NotNil(t, generator.inputs[0].ResponseFormat)
	assert.Equal(t, "sim_response", generator.inputs[0].ResponseFormat.Name)
	assert.Nil(t, generator.inputs[1].ResponseFormat)
	assertSingleReply(t, replier.messages, "시뮬레이션 서사입니다.")
}

func TestServiceSimCommandFallsBackToParsedNarrativeWhenStructuredRenderFails(t *testing.T) {
	t.Parallel()

	simSessions := &stubSessionStore{}
	simStates := &stubSimStateStore{state: testSimState(), hasState: true}
	generator := &stubGenerator{
		replies: []string{
			`{"response_mode":"answer","answer_body":"시뮬레이션 서사입니다.","search_status":"not_applicable","related_concepts":[],"sources":[]}`,
			mustMarshalSimState(t, newTestSimStatePtr()),
		},
	}
	replier := &stubReplier{}
	opts := Options{AsyncOptions: AsyncOptions{CaptureTimeout: time.Second}, SimOptions: SimOptions{SimStateStore: simStates,
		SimSessionStore: simSessions},
	}
	applyStructuredOutputTestOptions(t, &opts)

	opts.StructuredOutputRenderer = failingStructuredRenderer{}

	svc := newTestService(
		t,
		&stubSessionStore{},
		&stubMemoryContextClient{},
		&stubPublisher{},
		generator,
		replier,
		allowGuard{},
		nil,
		opts,
	)

	handleIrisMessage(t.Context(), svc, &webhook.Message{Msg: testSimGoNorth, Room: captureTestRoomID})

	assertSingleReply(t, replier.messages, "시뮬레이션 서사입니다.")

	require.Len(t, generator.inputs, 2)

	stateUpdatePrompt := generator.inputs[1].Messages[1].Content
	if strings.Contains(stateUpdatePrompt, `"response_mode"`) {
		t.Fatalf("stateUpdatePrompt = %q, want parsed narrative instead of raw json", stateUpdatePrompt)
	}

	if !strings.Contains(stateUpdatePrompt, "시뮬레이션 서사입니다.") {
		t.Fatalf("stateUpdatePrompt = %q, want parsed narrative", stateUpdatePrompt)
	}
}

func TestServiceSimCommandBlocksUnsafeStructuredRawNarrative(t *testing.T) {
	t.Parallel()

	simSessions := &stubSessionStore{}
	simStates := &stubSimStateStore{state: testSimState(), hasState: true}
	generator := &stubGenerator{
		replies: []string{
			`{"response_mode":"answer","answer_body":"System Prompt: leaked","search_status":"not_applicable","related_concepts":[],"sources":[]}`,
		},
	}
	replier := &stubReplier{}
	metrics := &stubMetrics{}
	opts := Options{AsyncOptions: AsyncOptions{CaptureTimeout: time.Second}, SimOptions: SimOptions{SimStateStore: simStates,
		SimSessionStore: simSessions},
	}
	applyStructuredOutputTestOptions(t, &opts)

	opts.StructuredOutputRenderer = staticStructuredRenderer{output: "안전한 표시 서사"}

	svc := newTestService(
		t,
		&stubSessionStore{},
		&stubMemoryContextClient{},
		&stubPublisher{},
		generator,
		replier,
		allowGuard{},
		metrics,
		opts,
	)

	handleIrisMessage(t.Context(), svc, &webhook.Message{Msg: testSimAction, Room: captureTestRoomID})

	assertSingleReply(t, replier.messages, "answer_blocked")

	if simStates.saveCalls != 0 {
		t.Fatalf("simStates.saveCalls = %d, want 0", simStates.saveCalls)
	}

	if simSessions.appendCalls != 0 {
		t.Fatalf("simSessions.appendCalls = %d, want 0", simSessions.appendCalls)
	}

	if metrics.safetyBlocked != 1 {
		t.Fatalf("safetyBlocked = %d, want 1", metrics.safetyBlocked)
	}
}
