package sim

import (
	"context"
	"errors"
	"fmt"
	"log/slog"
	"strings"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
	"github.com/kapu/chat-bot-go-kakao/internal/simstate"
)

type simulationTurnState struct {
	state    simstate.SimState
	hasState bool
	terminal bool
}

type simulationTurnResult struct {
	narrative         string
	nextState         simstate.SimState
	stateUpdated      bool
	stateUpdateFailed bool
}

type simulationNarrativeResult struct {
	raw      string
	rendered string
}

func (s Controller) loadSimResumeCheckpoint(ctx context.Context, meta *types.MessageContext) (*simstate.Checkpoint, bool) {
	checkpoint, ok, err := s.Deps.SimCheckpoints.LoadCheckpoint(ctx, meta.RoomID, meta.SessionThreadKey(), meta.UserID)
	if err != nil {
		if s.Deps.Logger != nil {
			s.Deps.Logger.Warn("sim_checkpoint_load_failed", slog.Any("error", err))
		}

		s.Deps.Runtime.SendSimReply(ctx, meta, s.Deps.Messages.Get("bot.errors.generation_failed"), "send_sim_resume_load_failure_message_failed")

		return nil, false
	}

	if !ok {
		s.Deps.Runtime.SendSimReply(ctx, meta, s.Deps.Messages.Get("bot.sim.resume.empty"), "send_sim_resume_empty_message_failed")

		return nil, false
	}

	return &checkpoint, true
}

func (s Controller) applySimResumeCheckpoint(ctx context.Context, meta *types.MessageContext, checkpoint *simstate.Checkpoint) bool {
	previousState, hadPreviousState, err := s.Deps.SimStates.Load(ctx, meta.RoomID, meta.SessionThreadKey(), meta.UserID)
	if err != nil {
		if s.Deps.Logger != nil {
			s.Deps.Logger.Warn("sim_previous_state_load_failed", slog.Any("error", err))
		}

		s.Deps.Runtime.SendSimReply(ctx, meta, s.Deps.Messages.Get("bot.errors.generation_failed"), "send_sim_resume_previous_state_load_failure_message_failed")

		return false
	}

	if err := s.applyCheckpointState(ctx, meta, &previousState, hadPreviousState, checkpoint, false); err != nil {
		if s.Deps.Logger != nil {
			s.Deps.Logger.Warn("sim_resume_apply_failed", slog.Any("error", err))
		}

		messageKey := "bot.errors.generation_failed"

		if errors.Is(err, errSimCheckpointSessionReset) {
			messageKey = "bot.errors.session_reset_failed"
		}

		s.Deps.Runtime.SendSimReply(ctx, meta, s.Deps.Messages.Get(messageKey), "send_sim_resume_apply_failure_message_failed")

		return false
	}

	return true
}

func (s Controller) hasActiveSimState(ctx context.Context, meta *types.MessageContext) (bool, error) {
	if s.Deps.SimStates == nil {
		return false, nil
	}

	_, ok, err := s.Deps.SimStates.Load(ctx, meta.RoomID, meta.SessionThreadKey(), meta.UserID)
	if err != nil {
		if s.Deps.Logger != nil {
			s.Deps.Logger.Warn("sim_state_load_failed", slog.Any("error", err))
		}

		return false, fmt.Errorf("load active sim state: %w", err)
	}

	return ok, nil
}

func (s Controller) loadSimulationSession(ctx context.Context, meta *types.MessageContext) (session.Session, error) {
	sess, err := s.Deps.SimSessions.Load(ctx, meta.RoomID, meta.SessionThreadKey(), meta.UserID)
	if err != nil {
		return session.Session{}, fmt.Errorf("load sim session: %w", err)
	}

	return sess, nil
}

func (s Controller) loadSimulationTurnState(ctx context.Context, meta *types.MessageContext) (simulationTurnState, bool) {
	if s.Deps.SimStates == nil || s.Deps.SimSessions == nil {
		s.Deps.Runtime.SendSimReply(ctx, meta, s.Deps.Messages.Get("bot.errors.generation_failed"), "send_sim_unavailable_message_failed")

		return simulationTurnState{}, false
	}

	state, hasState, err := s.Deps.SimStates.Load(ctx, meta.RoomID, meta.SessionThreadKey(), meta.UserID)
	if err != nil {
		if s.Deps.Logger != nil {
			s.Deps.Logger.Warn("sim_state_load_failed", slog.Any("error", err))
		}

		s.Deps.Runtime.SendSimReply(ctx, meta, s.Deps.Messages.Get("bot.errors.generation_failed"), "send_sim_state_load_failure_message_failed")

		return simulationTurnState{}, false
	}

	if hasState && !s.guardSimState(ctx, meta, &state) {
		return simulationTurnState{state: state, hasState: true}, false
	}

	if hasState && state.Session.Terminal {
		s.Deps.Runtime.SendSimReply(ctx, meta, s.Deps.Messages.Get("bot.sim.terminal.done"), "send_sim_terminal_message_failed")

		return simulationTurnState{state: state, hasState: true, terminal: true}, false
	}

	autoResult, err := s.maybeAutoCheckpointBeforeTurn(ctx, meta, &state, hasState)
	if err != nil {
		return simulationTurnState{}, false
	}

	if autoResult.compacted {
		state = autoResult.state
		hasState = true
	}

	return simulationTurnState{
		state:    state,
		hasState: hasState,
	}, true
}

func (s Controller) commitSimulationTurn(
	ctx context.Context,
	meta *types.MessageContext,
	promptText string,
	turnState *simulationTurnState,
	turnResult *simulationTurnResult,
) {
	replyText := s.buildSimulationReplyText(
		turnResult.narrative,
		&turnResult.nextState,
		turnResult.stateUpdated,
		turnResult.stateUpdateFailed,
	)
	if !s.Deps.Runtime.SendSimAnswer(ctx, meta, replyText) {
		if turnResult.stateUpdated {
			rollbackCtx, rollbackCancel := s.Deps.Runtime.NewSessionAppendContext(ctx)
			s.rollbackLoadedSimState(rollbackCtx, meta, &turnState.state, turnState.hasState)
			rollbackCancel()
		}

		return
	}

	appendCtx, appendCancel := s.Deps.Runtime.NewSessionAppendContext(ctx)
	defer appendCancel()

	if err := s.Deps.SimSessions.AppendTurnPair(appendCtx, meta.RoomID, meta.SessionThreadKey(), meta.UserID, promptText, turnResult.narrative, cliproxy.TokenUsage{}, ""); err != nil {
		if s.Deps.Runtime != nil {
			s.Deps.Runtime.ObserveSessionAppendFailure()
		}

		if s.Deps.Logger != nil {
			s.Deps.Logger.Warn("sim_session_append_failed", slog.Any("error", err))
		}
	}

	if turnResult.stateUpdated {
		record := &simstate.TurnRecord{
			Turn:    turnResult.nextState.Session.Turn,
			SavedAt: turnResult.nextState.Session.UpdatedAt,
			Reason:  "normal_turn",
			State:   turnResult.nextState,
		}

		if err := s.appendSimulationHistory(appendCtx, meta, record); err != nil && s.Deps.Logger != nil {
			s.Deps.Logger.Warn("sim_history_append_failed", slog.Any("error", err))
		}
	}
}

func (s Controller) loadSimulationHistory(ctx context.Context, meta *types.MessageContext) ([]simstate.TurnRecord, error) {
	if s.Deps.SimHistory == nil {
		return []simstate.TurnRecord{}, nil
	}

	records, err := s.Deps.SimHistory.LoadAll(ctx, meta.RoomID, meta.SessionThreadKey(), meta.UserID)
	if err != nil {
		return nil, fmt.Errorf("load sim history: %w", err)
	}

	return records, nil
}

func (s Controller) appendSimulationHistory(ctx context.Context, meta *types.MessageContext, record *simstate.TurnRecord) error {
	if s.Deps.SimHistory == nil {
		return nil
	}

	if err := s.Deps.SimHistory.Append(ctx, meta.RoomID, meta.SessionThreadKey(), meta.UserID, *record); err != nil {
		return fmt.Errorf("append sim history: %w", err)
	}

	return nil
}

func (s Controller) handleSimComposeError(ctx context.Context, meta *types.MessageContext, err error) {
	var validationErr *promptValidationError

	if errors.As(err, &validationErr) {
		s.Deps.Runtime.HandleGuardFailure(ctx, meta, validationErr.cause)

		return
	}

	s.Deps.Metrics.ObserveBotTemplateFailure()

	if s.Deps.Logger != nil {
		s.Deps.Logger.Error("sim_prompt_build_failed", slog.Any("error", err))
	}

	s.Deps.Runtime.SendSimReply(ctx, meta, s.Deps.Messages.Get("bot.errors.template_failed"), "send_sim_template_failure_message_failed")
}

func normalizeSimPrompt(promptText string, hasState bool) string {
	trimmed := strings.TrimSpace(promptText)
	if trimmed != "" {
		return trimmed
	}

	if hasState {
		return "현재 상태를 이어서 진행합니다."
	}

	return "시뮬레이션을 시작합니다."
}
