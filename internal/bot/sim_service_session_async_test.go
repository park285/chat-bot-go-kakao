package bot

import (
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/sim"
)

func TestHandleSimActionCommandReturnsWhileSimulationJobRuns(t *testing.T) {
	t.Parallel()

	started := make(chan struct{}, 1)
	unblock := make(chan struct{})
	gen := &blockingGenerator{reply: "시뮬 본문", started: started, unblock: unblock}
	replier := &stubReplier{}
	svc := newTestService(
		t,
		&stubSessionStore{},
		&stubMemoryContextClient{},
		&stubPublisher{},
		gen,
		replier,
		allowGuard{},
		nil,
		Options{AsyncOptions: AsyncOptions{CaptureTimeout: time.Second}, SimOptions: SimOptions{SimStateStore: &stubSimStateStore{state: testSimState(), hasState: true},
			SimCheckpointStore: &stubSimStateStore{},
			SimSessionStore:    &stubSessionStore{}},
		},
	)

	svc.inlineCommandJobs = false

	defer func() {
		close(unblock)

		if err := svc.Close(); err != nil {
			t.Fatalf("Close() error = %v", err)
		}
	}()

	done := make(chan struct{})

	go func() {
		defer close(done)

		(sim.Controller{Deps: svc.simDepsVal()}).HandleSimActionCommand(t.Context(), &messageContext{RoomID: captureTestRoomID, UserID: captureTestUserID}, parse.ParsedCommand{Prompt: "go north"})
	}()

	select {
	case <-done:
	case <-time.After(200 * time.Millisecond):
		t.Fatal("handleSimActionCommand did not return while simulation job was still running")
	}

	select {
	case <-started:
	case <-time.After(time.Second):
		t.Fatal("simulation job did not start")
	}
}

func TestHandleSimSaveCommandReturnsWhileCompactionJobRuns(t *testing.T) {
	t.Parallel()

	state := testSimState()
	started := make(chan struct{}, 1)
	unblock := make(chan struct{})
	gen := &blockingGenerator{reply: mustMarshalSimState(t, &state), started: started, unblock: unblock}
	replier := &stubReplier{}
	simStates := &stubSimStateStore{state: state, hasState: true}
	svc := newTestService(
		t,
		&stubSessionStore{},
		&stubMemoryContextClient{},
		&stubPublisher{},
		gen,
		replier,
		allowGuard{},
		nil,
		Options{AsyncOptions: AsyncOptions{CaptureTimeout: time.Second}, SimOptions: SimOptions{SimStateStore: simStates,
			SimCheckpointStore: simStates,
			SimSessionStore:    &stubSessionStore{}},
		},
	)

	svc.inlineCommandJobs = false

	defer func() {
		close(unblock)

		if err := svc.Close(); err != nil {
			t.Fatalf("Close() error = %v", err)
		}
	}()

	done := make(chan struct{})

	go func() {
		defer close(done)

		(sim.Controller{Deps: svc.simDepsVal()}).HandleSimSaveCommand(t.Context(), &messageContext{RoomID: captureTestRoomID, UserID: captureTestUserID}, parse.ParsedCommand{})
	}()

	select {
	case <-done:
	case <-time.After(200 * time.Millisecond):
		t.Fatal("handleSimSaveCommand did not return while compaction job was still running")
	}

	select {
	case <-started:
	case <-time.After(time.Second):
		t.Fatal("compaction job did not start")
	}
}
