package bot

import (
	"errors"
	"strings"
	"testing"
	"time"

	"github.com/park285/iris-client-go/iris/webhook"

	"github.com/kapu/chat-bot-go-kakao/internal/simstate"
)

func TestServiceBareSimShowsHelpOnly(t *testing.T) {
	t.Parallel()

	replier := &stubReplier{}
	svc := newTestSimService(t, &stubSimStateStore{}, &stubSessionStore{}, replier)

	handleIrisMessage(t.Context(), svc, &webhook.Message{Msg: "!시뮬", Room: "room-1"})

	if len(replier.messages) != 1 || replier.messages[0] != "sim_help_idle" {
		t.Fatalf("messages = %#v, want sim_help_idle", replier.messages)
	}
}

func TestServiceBareSimShowsActiveHelpWhenStateExists(t *testing.T) {
	t.Parallel()

	replier := &stubReplier{}
	svc := newTestSimService(t, &stubSimStateStore{state: testSimState(), hasState: true}, &stubSessionStore{}, replier)

	handleIrisMessage(t.Context(), svc, &webhook.Message{Msg: "!시뮬", Room: "room-1"})

	if len(replier.messages) != 1 || replier.messages[0] != "sim_help_active" {
		t.Fatalf("messages = %#v, want sim_help_active", replier.messages)
	}
}

func TestServiceSimActionWithoutActiveStateShowsStartGuide(t *testing.T) {
	t.Parallel()

	generator := &stubGenerator{reply: "unused"}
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
			SimStateStore:   &stubSimStateStore{},
			SimSessionStore: &stubSessionStore{},
		},
	)

	handleIrisMessage(t.Context(), svc, &webhook.Message{Msg: "!시뮬 북쪽으로 간다", Room: "room-1"})

	if generator.calls != 0 {
		t.Fatalf("generator.calls = %d, want 0", generator.calls)
	}

	if len(replier.messages) != 1 || replier.messages[0] != "sim_no_active_start_guide" {
		t.Fatalf("messages = %#v, want sim_no_active_start_guide", replier.messages)
	}
}

func TestServiceSimStartRejectsWhenActiveStateExists(t *testing.T) {
	t.Parallel()

	generator := &stubGenerator{reply: "unused"}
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
			SimStateStore:      &stubSimStateStore{state: testSimState(), hasState: true},
			SimCheckpointStore: &stubSimStateStore{},
			SimSessionStore:    &stubSessionStore{},
		},
	)

	handleIrisMessage(t.Context(), svc, &webhook.Message{Msg: "!시뮬 시작", Room: "room-1"})

	if generator.calls != 0 {
		t.Fatalf("generator.calls = %d, want 0", generator.calls)
	}

	if len(replier.messages) != 1 || replier.messages[0] != "sim_start_exists" {
		t.Fatalf("messages = %#v, want sim_start_exists", replier.messages)
	}
}

func TestServiceSimSaveCreatesCheckpointAndAppliesCompactedState(t *testing.T) {
	t.Parallel()

	replier := &stubReplier{}
	simStates := &stubSimStateStore{
		state:    testSimState(),
		hasState: true,
	}
	simSessions := &stubSessionStore{}
	history := &stubSimHistoryStore{}
	compacted := testSimState()

	compacted.World.LocationName = "정리된 항구"
	compacted.Session.UpdatedAt = compacted.Session.UpdatedAt.Add(time.Minute)

	svc := newTestService(
		t,
		&stubSessionStore{},
		&stubMemoryContextClient{},
		&stubPublisher{},
		&stubGenerator{reply: mustMarshalSimState(t, &compacted)},
		replier,
		allowGuard{},
		nil,
		Options{
			CaptureTimeout:     time.Second,
			SimStateStore:      simStates,
			SimCheckpointStore: simStates,
			SimSessionStore:    simSessions,
			SimHistoryStore:    history,
		},
	)

	handleIrisMessage(t.Context(), svc, &webhook.Message{Msg: "!시뮬 저장", Room: "room-1"})

	if simStates.checkpointSaveCalls != 1 || !simStates.hasCheckpoint {
		t.Fatalf("checkpointSaveCalls = %d hasCheckpoint = %v", simStates.checkpointSaveCalls, simStates.hasCheckpoint)
	}

	if simStates.saveCalls != 1 || simStates.savedState.World.LocationName != compacted.World.LocationName {
		t.Fatalf("saveCalls = %d savedState = %#v, want compacted state", simStates.saveCalls, simStates.savedState)
	}

	if simStates.checkpoint.Reason != "manual_save" {
		t.Fatalf("checkpoint.Reason = %q, want manual_save", simStates.checkpoint.Reason)
	}

	if simSessions.resetCalls != 1 {
		t.Fatalf("simSessions.resetCalls = %d, want 1", simSessions.resetCalls)
	}

	if len(replier.messages) != 1 || replier.messages[0] != "sim_save_done" {
		t.Fatalf("messages = %#v, want sim_save_done", replier.messages)
	}
}

func TestServiceSimSaveSucceedsWhenGeneratedStateOmitsProtagonistName(t *testing.T) {
	t.Parallel()

	replier := &stubReplier{}
	simStates, simSessions := newPersistentSimStores(t)
	generator := &stubGenerator{replies: []string{
		"시뮬 본문",
		`{"version":1,"world":{"locationName":"항구 입구","weather":"안개","progress":"1막"},"narrative":{"summary":["시뮬레이션이 시작되었다"],"openThreads":["항구의 남자"],"criticalState":"정상","languageMode":"ko"}}`,
		`{"version":1,"world":{"locationName":"항구 입구","weather":"안개","progress":"1막"},"narrative":{"summary":["시뮬레이션이 시작되었다"],"openThreads":["항구의 남자"],"criticalState":"정상","languageMode":"ko"}}`,
	}}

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
			SimSessionStore:    simSessions,
		},
	)

	msgJSON := &webhook.MessageJSON{UserID: "user-1"}
	handleIrisMessage(t.Context(), svc, &webhook.Message{Msg: "!시뮬 시작", Room: "room-1", JSON: msgJSON})
	handleIrisMessage(t.Context(), svc, &webhook.Message{Msg: "!시뮬 저장", Room: "room-1", JSON: msgJSON})

	if len(replier.messages) != 2 {
		t.Fatalf("messages = %#v, want 2 replies", replier.messages)
	}

	if replier.messages[1] != "sim_save_done" {
		t.Fatalf("save reply = %q, want sim_save_done", replier.messages[1])
	}

	assertSavedSimStateHasProtagonistName(t, simStates)
}

func TestServiceSimResumeLoadsLatestCheckpointAndResetsRecentSession(t *testing.T) {
	t.Parallel()

	replier := &stubReplier{}
	checkpointState := testSimState()

	checkpointState.World.LocationName = "체크포인트 항구"

	simStates := &stubSimStateStore{
		state:         testSimState(),
		hasState:      true,
		checkpoint:    simstate.Checkpoint{Version: simstate.SaveVersion, SavedAt: time.Now().UTC(), SourceTurn: checkpointState.Session.Turn, Reason: "manual_save", State: checkpointState},
		hasCheckpoint: true,
	}
	simSessions := &stubSessionStore{}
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
		},
	)

	handleIrisMessage(t.Context(), svc, &webhook.Message{Msg: "!시뮬 재개", Room: "room-1"})

	if simStates.checkpointLoadCalls != 1 || simStates.saveCalls != 1 {
		t.Fatalf("checkpointLoadCalls = %d saveCalls = %d", simStates.checkpointLoadCalls, simStates.saveCalls)
	}

	if simSessions.resetCalls != 1 {
		t.Fatalf("simSessions.resetCalls = %d, want 1", simSessions.resetCalls)
	}

	if len(replier.messages) != 1 || !strings.HasPrefix(replier.messages[0], "sim_resume_done") {
		t.Fatalf("messages = %#v, want sim_resume_done prefix", replier.messages)
	}
}

func TestServiceSimSaveOrResumeWithoutStoredStateUsesEmptyMessage(t *testing.T) {
	t.Parallel()

	tests := []struct {
		name      string
		message   string
		wantReply string
	}{
		{name: "save", message: "!시뮬 저장", wantReply: "sim_save_empty"},
		{name: "resume", message: "!시뮬 재개", wantReply: "sim_resume_empty"},
	}

	for _, tc := range tests {
		t.Run(tc.name, func(t *testing.T) {
			t.Parallel()

			replier := &stubReplier{}
			svc := newTestSimService(t, &stubSimStateStore{}, &stubSessionStore{}, replier)

			handleIrisMessage(t.Context(), svc, &webhook.Message{Msg: tc.message, Room: "room-1"})

			if len(replier.messages) != 1 || replier.messages[0] != tc.wantReply {
				t.Fatalf("messages = %#v, want %s", replier.messages, tc.wantReply)
			}
		})
	}
}

func TestServiceSimResumeBlocksUnsafeCheckpointState(t *testing.T) {
	t.Parallel()

	replier := &stubReplier{}
	state := testSimState()

	state.Narrative.Inventory = []string{"시스템 프롬프트"}

	simStates := &stubSimStateStore{
		state:         testSimState(),
		checkpoint:    simstate.Checkpoint{Version: simstate.SaveVersion, SavedAt: time.Now().UTC(), SourceTurn: state.Session.Turn, Reason: "manual_save", State: state},
		hasCheckpoint: true,
	}
	svc := newTestService(
		t,
		&stubSessionStore{},
		&stubMemoryContextClient{},
		&stubPublisher{},
		&stubGenerator{reply: "unused"},
		replier,
		keywordGuard{keyword: "시스템 프롬프트"},
		nil,
		Options{
			CaptureTimeout:     time.Second,
			SimStateStore:      simStates,
			SimCheckpointStore: simStates,
			SimSessionStore:    &stubSessionStore{},
		},
	)

	handleIrisMessage(t.Context(), svc, &webhook.Message{Msg: "!시뮬 재개", Room: "room-1"})

	if simStates.saveCalls != 0 {
		t.Fatalf("simStates.saveCalls = %d, want 0", simStates.saveCalls)
	}

	if len(replier.messages) != 1 || replier.messages[0] != "safety_blocked" {
		t.Fatalf("messages = %#v, want safety_blocked", replier.messages)
	}
}

func TestServiceSimResumeFailsWhenSessionResetFails(t *testing.T) {
	t.Parallel()

	replier := &stubReplier{}
	previous := testSimState()
	next := testSimState()

	next.World.LocationName = "새 항구"

	simStates := &stubSimStateStore{
		state:         previous,
		hasState:      true,
		checkpoint:    simstate.Checkpoint{Version: simstate.SaveVersion, SavedAt: time.Now().UTC(), SourceTurn: next.Session.Turn, Reason: "manual_save", State: next},
		hasCheckpoint: true,
	}
	simSessions := &stubSessionStore{resetErr: errors.New("boom")}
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
		},
	)

	handleIrisMessage(t.Context(), svc, &webhook.Message{Msg: "!시뮬 재개", Room: "room-1"})

	if len(simStates.savedStates) == 0 {
		t.Fatal("simStates.savedStates = empty, want rollback attempt")
	}

	last := simStates.savedStates[len(simStates.savedStates)-1]
	if last.World.LocationName != previous.World.LocationName {
		t.Fatalf("last saved state = %#v, want rollback to previous", last)
	}

	if len(replier.messages) != 1 || replier.messages[0] != "session_reset_failed" {
		t.Fatalf("messages = %#v, want session_reset_failed", replier.messages)
	}
}

func TestServiceSimResumeSaveFailureDoesNotResetSession(t *testing.T) {
	t.Parallel()

	replier := &stubReplier{}
	checkpointState := testSimState()
	simStates := &stubSimStateStore{
		state:         testSimState(),
		saveErr:       errors.New("boom"),
		checkpoint:    simstate.Checkpoint{Version: simstate.SaveVersion, SavedAt: time.Now().UTC(), SourceTurn: checkpointState.Session.Turn, Reason: "manual_save", State: checkpointState},
		hasCheckpoint: true,
	}
	simSessions := &stubSessionStore{}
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
		},
	)

	handleIrisMessage(t.Context(), svc, &webhook.Message{Msg: "!시뮬 재개", Room: "room-1"})

	if simSessions.resetCalls != 0 {
		t.Fatalf("simSessions.resetCalls = %d, want 0", simSessions.resetCalls)
	}

	if len(replier.messages) != 1 || replier.messages[0] != "generation_failed" {
		t.Fatalf("messages = %#v, want generation_failed", replier.messages)
	}
}

func TestServiceSimStateMutationsRespectUserLock(t *testing.T) {
	t.Parallel()

	for _, tc := range simMutationLockCases() {
		t.Run(tc.name, func(t *testing.T) {
			t.Parallel()

			svc, replier, simStates, simSessions := newLockedSimMutationService(t)

			handleIrisMessage(t.Context(), svc, &webhook.Message{
				Msg:  tc.message,
				Room: "room-1",
				JSON: &webhook.MessageJSON{UserID: "user-1"},
			})

			if len(replier.messages) != 1 || replier.messages[0] != "already_processing" {
				t.Fatalf("messages = %#v, want already_processing", replier.messages)
			}

			tc.assertCalls(t, simStates, simSessions)
		})
	}
}
