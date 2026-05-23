package sim

import (
	"strings"

	"github.com/kapu/chat-bot-go-kakao/internal/simstate"
)

func summarizeSimState(state *simstate.SimState) string {
	parts := make([]string, 0, 3)

	if trimmed := strings.TrimSpace(state.World.LocationName); trimmed != "" {
		parts = append(parts, trimmed)
	}

	if trimmed := strings.TrimSpace(state.World.Progress); trimmed != "" {
		parts = append(parts, trimmed)
	}

	if trimmed := strings.TrimSpace(state.Narrative.Hope); trimmed != "" {
		parts = append(parts, trimmed)
	}

	if len(parts) == 0 {
		return "state restored"
	}

	return strings.Join(parts, " / ")
}

func (s Controller) buildSimulationReplyText(narrative string, nextState *simstate.SimState, stateUpdated, stateUpdateFailed bool) string {
	replyText := narrative

	if stateUpdated && nextState != nil && shouldRecommendSimSave(nextState) {
		replyText += "\n\n" + s.Deps.Messages.Get("bot.sim.save.recommended")
	}

	if stateUpdateFailed {
		replyText += "\n\n" + s.Deps.Messages.Get("bot.sim.errors.state_update_failed")
	}

	return replyText
}
