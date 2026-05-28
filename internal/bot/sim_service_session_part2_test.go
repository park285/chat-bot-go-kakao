package bot

import (
	"errors"
	"testing"
	"time"

	"github.com/park285/iris-client-go/webhook"

	"github.com/kapu/chat-bot-go-kakao/internal/simstate"
)

func TestServiceSimResumeSaveFailureDoesNotResetSession(t *testing.T) {
	t.Parallel()

	replier := &stubReplier{}
	checkpointState := testSimState()
	simStates := &stubSimStateStore{
		state:         testSimState(),
		saveErr:       errors.New("boom"),
		checkpoint:    simstate.Checkpoint{Version: simstate.SaveVersion, SavedAt: time.Now().UTC(), SourceTurn: checkpointState.Session.Turn, Reason: testManualSave, State: checkpointState},
		hasCheckpoint: true,
	}
	simSessions := &stubSessionStore{}
	svc := newTestService(
		t,
		&stubSessionStore{},
		&stubMemoryContextClient{},
		&stubPublisher{},
		&stubGenerator{reply: chatSummaryUnusedReply},
		replier,
		allowGuard{},
		nil,
		Options{AsyncOptions: AsyncOptions{CaptureTimeout: time.Second}, SimOptions: SimOptions{SimStateStore: simStates,
			SimCheckpointStore: simStates,
			SimSessionStore:    simSessions},
		},
	)

	handleIrisMessage(t.Context(), svc, &webhook.Message{Msg: testSimResume, Room: captureTestRoomID})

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
				Room: captureTestRoomID,
				JSON: &webhook.MessageJSON{UserID: captureTestUserID},
			})

			if len(replier.messages) != 1 || replier.messages[0] != testActionAlreadyProcessing {
				t.Fatalf("messages = %#v, want already_processing", replier.messages)
			}

			tc.assertCalls(t, simStates, simSessions)
		})
	}
}
