package bot

import (
	"context"
	"errors"
	"fmt"
	"log/slog"
	"strings"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/cliproxy"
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

func (s simController) loadSimResumeCheckpoint(ctx context.Context, meta *messageContext) (*simstate.Checkpoint, bool) {
	checkpoint, ok, err := s.simCheckpoints.LoadCheckpoint(ctx, meta.roomID, meta.sessionThreadKey(), meta.userID)
	if err != nil {
		if s.logger != nil {
			s.logger.Warn("sim_checkpoint_load_failed", slog.Any("error", err))
		}

		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.errors.generation_failed"), replyPolicy{failureLog: "send sim resume load failure message failed"})

		return nil, false
	}

	if !ok {
		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.sim.resume.empty"), replyPolicy{failureLog: "send sim resume empty message failed"})

		return nil, false
	}

	return &checkpoint, true
}

func (s simController) applySimResumeCheckpoint(ctx context.Context, meta *messageContext, checkpoint *simstate.Checkpoint) bool {
	previousState, hadPreviousState, err := s.simStates.Load(ctx, meta.roomID, meta.sessionThreadKey(), meta.userID)
	if err != nil {
		if s.logger != nil {
			s.logger.Warn("sim_previous_state_load_failed", slog.Any("error", err))
		}

		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.errors.generation_failed"), replyPolicy{failureLog: "send sim resume previous state load failure message failed"})

		return false
	}

	if err := s.applyCheckpointState(ctx, meta, &previousState, hadPreviousState, checkpoint, false); err != nil {
		if s.logger != nil {
			s.logger.Warn("sim_resume_apply_failed", slog.Any("error", err))
		}

		messageKey := "bot.errors.generation_failed"

		if errors.Is(err, errSimCheckpointSessionReset) {
			messageKey = "bot.errors.session_reset_failed"
		}

		s.sendReplyWithPolicy(ctx, meta, s.messages.Get(messageKey), replyPolicy{failureLog: "send sim resume apply failure message failed"})

		return false
	}

	return true
}

func (s simController) hasActiveSimState(ctx context.Context, meta *messageContext) (bool, error) {
	if s.simStates == nil {
		return false, nil
	}

	_, ok, err := s.simStates.Load(ctx, meta.roomID, meta.sessionThreadKey(), meta.userID)
	if err != nil {
		if s.logger != nil {
			s.logger.Warn("sim_state_load_failed", slog.Any("error", err))
		}

		return false, fmt.Errorf("load active sim state: %w", err)
	}

	return ok, nil
}

func (s simController) loadSimulationSession(ctx context.Context, meta *messageContext) (session.Session, error) {
	sess, err := s.simSessions.Load(ctx, meta.roomID, meta.sessionThreadKey(), meta.userID)
	if err != nil {
		return session.Session{}, fmt.Errorf("load sim session: %w", err)
	}

	return sess, nil
}

func (s simController) loadSimulationTurnState(ctx context.Context, meta *messageContext) (simulationTurnState, bool) {
	if s.simStates == nil || s.simSessions == nil {
		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.errors.generation_failed"), replyPolicy{failureLog: "send sim unavailable message failed"})

		return simulationTurnState{}, false
	}

	state, hasState, err := s.simStates.Load(ctx, meta.roomID, meta.sessionThreadKey(), meta.userID)
	if err != nil {
		if s.logger != nil {
			s.logger.Warn("sim_state_load_failed", slog.Any("error", err))
		}

		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.errors.generation_failed"), replyPolicy{failureLog: "send sim state load failure message failed"})

		return simulationTurnState{}, false
	}

	if hasState && !s.guardSimState(ctx, meta, &state) {
		return simulationTurnState{state: state, hasState: true}, false
	}

	if hasState && state.Session.Terminal {
		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.sim.terminal.done"), replyPolicy{failureLog: "send sim terminal message failed"})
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

func (s simController) commitSimulationTurn(
	ctx context.Context,
	meta *messageContext,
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
	if !s.sendAnswer(ctx, meta, replyText) {
		if turnResult.stateUpdated {
			rollbackCtx, rollbackCancel := s.newSessionAppendContext(ctx)
			s.rollbackLoadedSimState(rollbackCtx, meta, &turnState.state, turnState.hasState)
			rollbackCancel()
		}

		return
	}

	appendCtx, appendCancel := s.newSessionAppendContext(ctx)
	defer appendCancel()

	if err := s.simSessions.AppendTurnPair(appendCtx, meta.roomID, meta.sessionThreadKey(), meta.userID, promptText, turnResult.narrative, cliproxy.TokenUsage{}, ""); err != nil && s.logger != nil {
		s.logger.Warn("sim_session_append_failed", slog.Any("error", err))
	}

	if turnResult.stateUpdated {
		record := &simstate.TurnRecord{
			Turn:    turnResult.nextState.Session.Turn,
			SavedAt: turnResult.nextState.Session.UpdatedAt,
			Reason:  "normal_turn",
			State:   turnResult.nextState,
		}

		if err := s.appendSimulationHistory(appendCtx, meta, record); err != nil && s.logger != nil {
			s.logger.Warn("sim_history_append_failed", slog.Any("error", err))
		}
	}
}

func (s simController) loadSimulationHistory(ctx context.Context, meta *messageContext) ([]simstate.TurnRecord, error) {
	if s.simHistory == nil {
		return []simstate.TurnRecord{}, nil
	}

	records, err := s.simHistory.LoadAll(ctx, meta.roomID, meta.sessionThreadKey(), meta.userID)
	if err != nil {
		return nil, fmt.Errorf("load sim history: %w", err)
	}

	return records, nil
}

func (s simController) appendSimulationHistory(ctx context.Context, meta *messageContext, record *simstate.TurnRecord) error {
	if s.simHistory == nil {
		return nil
	}

	if err := s.simHistory.Append(ctx, meta.roomID, meta.sessionThreadKey(), meta.userID, *record); err != nil {
		return fmt.Errorf("append sim history: %w", err)
	}

	return nil
}

func (s simController) handleSimComposeError(ctx context.Context, meta *messageContext, err error) {
	var validationErr *promptValidationError
	if errors.As(err, &validationErr) {
		s.handleGuardFailure(ctx, meta, validationErr.cause)
		return
	}

	s.metrics.ObserveBotTemplateFailure()

	if s.logger != nil {
		s.logger.Error("sim_prompt_build_failed", slog.Any("error", err))
	}

	s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.errors.template_failed"), replyPolicy{failureLog: "send sim template failure message failed"})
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
