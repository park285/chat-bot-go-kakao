package bot

import (
	"errors"
	"testing"
	"time"

	"github.com/park285/iris-client-go/iris/webhook"

	"github.com/kapu/chat-bot-go-kakao/internal/simstate"
)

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
