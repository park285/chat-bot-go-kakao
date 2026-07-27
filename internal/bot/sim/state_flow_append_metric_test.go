package sim

import (
	"errors"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

func TestCommitSimulationTurnObservesSessionAppendFailure(t *testing.T) {
	meta := &types.MessageContext{RoomID: testRoom, ThreadID: testThread, UserID: messageRoleUser}
	next := simTestState()

	next.Session.Turn = 20

	turnState := &simulationTurnState{state: simTestState(), hasState: true}
	turnResult := &simulationTurnResult{narrative: "answer", nextState: next, stateUpdated: true}

	t.Run("failure increments counter once", func(t *testing.T) {
		runtime := &simTestRuntime{sendAnswerOK: true}
		ctrl := Controller{Deps: Deps{
			Runtime:     runtime,
			SimStates:   &simTestStateStore{state: simTestState(), has: true},
			SimSessions: &simTestSessionStore{appendErr: errors.New("append failed")},
			SimHistory:  &simTestHistoryStore{},
		}}

		ctrl.commitSimulationTurn(t.Context(), meta, "prompt", turnState, turnResult)

		if runtime.sessionAppendFail != 1 {
			t.Fatalf("sessionAppendFail = %d, want 1", runtime.sessionAppendFail)
		}
	})

	t.Run("success does not increment counter", func(t *testing.T) {
		runtime := &simTestRuntime{sendAnswerOK: true}
		ctrl := Controller{Deps: Deps{
			Runtime:     runtime,
			SimStates:   &simTestStateStore{state: simTestState(), has: true},
			SimSessions: &simTestSessionStore{},
			SimHistory:  &simTestHistoryStore{},
		}}

		ctrl.commitSimulationTurn(t.Context(), meta, "prompt", turnState, turnResult)

		if runtime.sessionAppendFail != 0 {
			t.Fatalf("sessionAppendFail = %d, want 0", runtime.sessionAppendFail)
		}
	})
}
