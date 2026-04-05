package bot

import (
	"context"
	stdjson "encoding/json"
	"errors"
	"fmt"
	"log/slog"
	"maps"
	"strings"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
	jsonx "github.com/kapu/chat-bot-go-kakao/internal/json"
	"github.com/kapu/chat-bot-go-kakao/internal/messageprovider"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
	"github.com/kapu/chat-bot-go-kakao/internal/simstate"
)

const (
	narrativeFlagEnabledValue = "true"
	simCheckpointInterval     = 20
)

var errSimCheckpointSessionReset = errors.New("simulation checkpoint session reset failed")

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

func (s *Service) handleSimHelpCommand(ctx context.Context, meta *messageContext, _ ParsedCommand) {
	if s.rejectIfBanned(meta) {
		return
	}

	hasState, err := s.hasActiveSimState(ctx, meta)
	if err != nil {
		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.errors.generation_failed"), replyPolicy{failureLog: "send sim help failure message failed"})
		return
	}

	key := "bot.sim.help.idle"

	if hasState {
		key = "bot.sim.help.active"
	}

	s.sendReplyWithPolicy(ctx, meta, s.messages.Get(key), replyPolicy{failureLog: "send sim help message failed"})
}

func (s *Service) handleSimStartCommand(ctx context.Context, meta *messageContext, _ ParsedCommand) {
	if s.rejectIfBanned(meta) {
		return
	}

	release, ok := s.acquireUserLock(ctx, meta, userLockScopeSim, s.generationTimeout+userLockSlack)
	if !ok {
		return
	}

	defer release()

	s.metrics.ObserveBotAskAccepted()

	hasState, err := s.hasActiveSimState(ctx, meta)
	if err != nil {
		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.errors.generation_failed"), replyPolicy{failureLog: "send sim start failure message failed"})
		return
	}

	if hasState {
		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.sim.start.exists"), replyPolicy{failureLog: "send sim start exists message failed"})
		return
	}

	s.runSimulationPipeline(ctx, meta, "")
}

func (s *Service) handleSimActionCommand(ctx context.Context, meta *messageContext, parsed ParsedCommand) {
	if s.rejectIfBanned(meta) {
		return
	}

	release, ok := s.acquireUserLock(ctx, meta, userLockScopeSim, s.generationTimeout+userLockSlack)
	if !ok {
		return
	}

	defer release()

	s.metrics.ObserveBotAskAccepted()

	hasState, err := s.hasActiveSimState(ctx, meta)
	if err != nil {
		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.errors.generation_failed"), replyPolicy{failureLog: "send sim action preflight failure message failed"})
		return
	}

	if !hasState {
		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.sim.start.guide_no_active"), replyPolicy{failureLog: "send sim start guide message failed"})
		return
	}

	s.runSimulationPipeline(ctx, meta, parsed.Prompt)
}

//nolint:funlen,gocognit,gocyclo,nlreturn,wsl_v5 // Resume keeps rollback and reply selection explicit.
func (s *Service) handleSimResumeCommand(ctx context.Context, meta *messageContext, _ ParsedCommand) {
	if s.rejectIfBanned(meta) {
		return
	}

	release, ok := s.acquireUserLock(ctx, meta, userLockScopeSim, s.generationTimeout+userLockSlack)
	if !ok {
		return
	}

	defer release()

	if s.simCheckpoints == nil || s.simStates == nil {
		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.sim.resume.empty"), replyPolicy{failureLog: "send sim resume unavailable message failed"})
		return
	}

	checkpoint, ok, err := s.simCheckpoints.LoadCheckpoint(ctx, meta.roomID, meta.threadID, meta.userID)
	if err != nil {
		if s.logger != nil {
			s.logger.Warn("sim_checkpoint_load_failed", slog.Any("error", err))
		}

		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.errors.generation_failed"), replyPolicy{failureLog: "send sim resume load failure message failed"})
		return
	}

	if !ok {
		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.sim.resume.empty"), replyPolicy{failureLog: "send sim resume empty message failed"})
		return
	}

	if !s.guardSimState(ctx, meta, checkpoint.State) {
		return
	}

	previousState, hadPreviousState, err := s.simStates.Load(ctx, meta.roomID, meta.threadID, meta.userID)
	if err != nil {
		if s.logger != nil {
			s.logger.Warn("sim_previous_state_load_failed", slog.Any("error", err))
		}

		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.errors.generation_failed"), replyPolicy{failureLog: "send sim resume previous state load failure message failed"})
		return
	}

	if err := s.applyCheckpointState(ctx, meta, previousState, hadPreviousState, checkpoint, false); err != nil {
		if s.logger != nil {
			s.logger.Warn("sim_resume_apply_failed", slog.Any("error", err))
		}

		messageKey := "bot.errors.generation_failed"

		if errors.Is(err, errSimCheckpointSessionReset) {
			messageKey = "bot.errors.session_reset_failed"
		}

		s.sendReplyWithPolicy(ctx, meta, s.messages.Get(messageKey), replyPolicy{failureLog: "send sim resume apply failure message failed"})
		return
	}

	message := s.messages.Get("bot.sim.resume.done", messageprovider.P("summary", summarizeSimState(checkpoint.State)))
	s.sendReplyWithPolicy(ctx, meta, message, replyPolicy{failureLog: "send sim resume done message failed"})
}

func (s *Service) hasActiveSimState(ctx context.Context, meta *messageContext) (bool, error) {
	if s.simStates == nil {
		return false, nil
	}

	_, ok, err := s.simStates.Load(ctx, meta.roomID, meta.threadID, meta.userID)
	if err != nil {
		if s.logger != nil {
			s.logger.Warn("sim_state_load_failed", slog.Any("error", err))
		}

		return false, fmt.Errorf("load active sim state: %w", err)
	}

	return ok, nil
}

//nolint:nlreturn,wsl_v5 // Handler keeps failure branches adjacent to their reply paths.
func (s *Service) handleSimSaveCommand(ctx context.Context, meta *messageContext, _ ParsedCommand) {
	if s.rejectIfBanned(meta) {
		return
	}

	release, ok := s.acquireUserLock(ctx, meta, userLockScopeSim, s.generationTimeout+userLockSlack)
	if !ok {
		return
	}

	defer release()

	if s.simStates == nil || s.simCheckpoints == nil {
		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.errors.generation_failed"), replyPolicy{failureLog: "send sim save unavailable message failed"})
		return
	}

	state, ok, err := s.simStates.Load(ctx, meta.roomID, meta.threadID, meta.userID)
	if err != nil {
		if s.logger != nil {
			s.logger.Warn("sim_state_load_failed", slog.Any("error", err))
		}

		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.errors.generation_failed"), replyPolicy{failureLog: "send sim save load failure message failed"})
		return
	}

	if !ok {
		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.sim.save.empty"), replyPolicy{failureLog: "send sim save empty message failed"})
		return
	}

	compactCtx, cancel := s.newGenerationContext(ctx, s.generationTimeout)
	defer cancel()

	compacted, checkpoint, err := s.compactSimulation(compactCtx, meta, state, "manual_save")
	if err != nil {
		if s.logger != nil {
			s.logger.Warn("sim_compaction_failed", slog.Any("error", err))
		}

		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.sim.errors.compacting"), replyPolicy{failureLog: "send sim save compaction failure message failed"})
		return
	}

	if err := s.applyCheckpointState(ctx, meta, state, true, checkpoint, true); err != nil {
		if s.logger != nil {
			s.logger.Warn("sim_compaction_apply_failed", slog.Any("error", err))
		}

		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.sim.errors.compacting"), replyPolicy{failureLog: "send sim save apply failure message failed"})
		return
	}

	_ = compacted
	s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.sim.save.done"), replyPolicy{failureLog: "send sim save done message failed"})
}

func (s *Service) handleSimResetCommand(ctx context.Context, meta *messageContext, _ ParsedCommand) {
	release, ok := s.acquireUserLock(ctx, meta, userLockScopeSim, s.generationTimeout+userLockSlack)
	if !ok {
		return
	}

	defer release()

	if s.simSessions != nil {
		if err := s.simSessions.Reset(ctx, meta.roomID, meta.threadID, meta.userID); err != nil {
			s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.errors.session_reset_failed"), replyPolicy{failureLog: "send sim session reset failure message failed"})
			return
		}
	}

	if s.simStates != nil {
		if err := s.simStates.Reset(ctx, meta.roomID, meta.threadID, meta.userID); err != nil {
			s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.errors.session_reset_failed"), replyPolicy{failureLog: "send sim state reset failure message failed"})
			return
		}
	}

	if s.simCheckpoints != nil {
		if err := s.simCheckpoints.ResetCheckpoint(ctx, meta.roomID, meta.threadID, meta.userID); err != nil {
			s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.errors.session_reset_failed"), replyPolicy{failureLog: "send sim checkpoint reset failure message failed"})
			return
		}
	}

	if s.simHistory != nil {
		if err := s.simHistory.Reset(ctx, meta.roomID, meta.threadID, meta.userID); err != nil {
			s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.errors.session_reset_failed"), replyPolicy{failureLog: "send sim history reset failure message failed"})
			return
		}
	}

	s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.sim.reset.done"), replyPolicy{failureLog: "send sim reset done message failed"})
}

//nolint:gocritic,wsl_v5 // Copying the DTO is acceptable in this tiny formatter helper.
func summarizeSimState(state simstate.SimState) string {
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

func (s *Service) loadSimulationSession(ctx context.Context, meta *messageContext) (session.Session, error) {
	sess, err := s.simSessions.Load(ctx, meta.roomID, meta.threadID, meta.userID)
	if err != nil {
		return session.Session{}, fmt.Errorf("load sim session: %w", err)
	}

	return sess, nil
}

func (s *Service) buildSimulationReplyText(narrative string, nextState *simstate.SimState, stateUpdated, stateUpdateFailed bool) string {
	replyText := narrative

	if stateUpdated && nextState != nil && shouldRecommendSimSave(*nextState) {
		replyText += "\n\n" + s.messages.Get("bot.sim.save.recommended")
	}

	if stateUpdateFailed {
		replyText += "\n\n" + s.messages.Get("bot.sim.errors.state_update_failed")
	}

	return replyText
}

func (s *Service) loadSimulationTurnState(ctx context.Context, meta *messageContext) (simulationTurnState, bool) {
	if s.simStates == nil || s.simSessions == nil {
		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.errors.generation_failed"), replyPolicy{failureLog: "send sim unavailable message failed"})

		return simulationTurnState{}, false
	}

	state, hasState, err := s.simStates.Load(ctx, meta.roomID, meta.threadID, meta.userID)
	if err != nil {
		if s.logger != nil {
			s.logger.Warn("sim_state_load_failed", slog.Any("error", err))
		}

		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.errors.generation_failed"), replyPolicy{failureLog: "send sim state load failure message failed"})

		return simulationTurnState{}, false
	}

	if hasState && !s.guardSimState(ctx, meta, state) {
		return simulationTurnState{state: state, hasState: true}, false
	}

	if hasState && state.Session.Terminal {
		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.sim.terminal.done"), replyPolicy{failureLog: "send sim terminal message failed"})
		return simulationTurnState{state: state, hasState: true, terminal: true}, false
	}

	compactedState, compacted, err := s.maybeAutoCheckpointBeforeTurn(ctx, meta, state, hasState)
	if err != nil {
		return simulationTurnState{}, false
	}

	if compacted {
		state = compactedState
		hasState = true
	}

	return simulationTurnState{
		state:    state,
		hasState: hasState,
	}, true
}

func (s *Service) commitSimulationTurn(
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
			s.rollbackLoadedSimState(rollbackCtx, meta, turnState.state, turnState.hasState)
			rollbackCancel()
		}

		return
	}

	appendCtx, appendCancel := s.newSessionAppendContext(ctx)
	defer appendCancel()

	if err := s.simSessions.AppendTurnPair(appendCtx, meta.roomID, meta.threadID, meta.userID, promptText, turnResult.narrative); err != nil && s.logger != nil {
		s.logger.Warn("sim_session_append_failed", slog.Any("error", err))
	}

	if turnResult.stateUpdated {
		record := simstate.TurnRecord{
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

//nolint:funlen,nlreturn,wsl_v5 // The orchestration is intentionally linear and explicit.
func (s *Service) runSimulationPipeline(ctx context.Context, meta *messageContext, promptText string) {
	if err := s.guard.EnsureSafeFrom(promptText, "user_prompt"); err != nil {
		s.handleGuardFailure(ctx, meta, err)
		return
	}

	turnState, ok := s.loadSimulationTurnState(ctx, meta)
	if !ok {
		return
	}

	sess, err := s.loadSimulationSession(ctx, meta)
	if err != nil {
		if s.logger != nil {
			s.logger.Warn("sim_session_load_failed", slog.Any("error", err))
		}

		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.errors.generation_failed"), replyPolicy{failureLog: "send sim session load failure message failed"})
		return
	}

	normalizedPrompt := normalizeSimPrompt(promptText, turnState.hasState)
	composer := newSimPromptComposer(s.prompts, s.guard, s.logger)
	messages, err := composer.Compose(turnState.state, sess, normalizedPrompt)
	if err != nil {
		s.handleSimComposeError(ctx, meta, err)
		return
	}

	generationCtx, cancel := s.newGenerationContext(ctx, s.generationTimeout)
	defer cancel()

	narrative, err := s.generator.Complete(generationCtx, cliproxy.CompletionRequest{
		Messages:       messages,
		CacheKey:       promptCacheKey(meta) + ":sim:narrative",
		AllowWebSearch: false,
	})
	if err != nil {
		s.handleGenerationError(ctx, meta, normalizedPrompt, s.generationTimeout, err)
		return
	}

	renderedNarrative := s.renderAnswerOutput(narrative)

	if err := validateGeneratedAnswer(renderedNarrative); err != nil {
		s.handleAnswerBlocked(ctx, meta, err)
		return
	}

	turnResult := simulationTurnResult{
		narrative:         renderedNarrative,
		stateUpdateFailed: true,
	}

	nextState, ok := s.generateSimulationStateUpdate(generationCtx, meta, turnState.state, normalizedPrompt, narrative)
	if ok {
		turnResult.nextState = nextState
		stateCtx, stateCancel := s.newSessionAppendContext(ctx)
		err := s.persistSimulationState(stateCtx, meta, &nextState)
		stateCancel()
		if err != nil {
			turnResult.stateUpdateFailed = true
		} else {
			turnResult.stateUpdated = true
			turnResult.stateUpdateFailed = false
		}
	}

	s.commitSimulationTurn(ctx, meta, normalizedPrompt, &turnState, &turnResult)
}

//nolint:gocritic // Copying the DTO keeps compaction call sites straightforward.
func (s *Service) compactSimulation(ctx context.Context, meta *messageContext, state simstate.SimState, reason string) (simstate.SimState, simstate.Checkpoint, error) {
	systemPrompt, err := s.prompts.Static("sim.save.system")
	if err != nil {
		return simstate.SimState{}, simstate.Checkpoint{}, fmt.Errorf("load sim save system prompt: %w", err)
	}

	userPrompt, err := s.renderSimCompactionPrompt(ctx, meta, state, reason)
	if err != nil {
		return simstate.SimState{}, simstate.Checkpoint{}, fmt.Errorf("render sim compaction prompt: %w", err)
	}

	output, err := s.generator.Complete(ctx, cliproxy.CompletionRequest{
		Messages: []cliproxy.Message{
			{Role: messageRoleSystem, Content: strings.TrimSpace(systemPrompt)},
			{Role: messageRoleUser, Content: strings.TrimSpace(userPrompt)},
		},
		CacheKey:       promptCacheKey(meta) + ":sim:save",
		AllowWebSearch: false,
	})
	if err != nil {
		return simstate.SimState{}, simstate.Checkpoint{}, fmt.Errorf("generate sim checkpoint compaction: %w", err)
	}

	compacted, err := s.parseCompactedSimulationState(output, state)
	if err != nil {
		return simstate.SimState{}, simstate.Checkpoint{}, fmt.Errorf("parse compacted sim state: %w", err)
	}

	checkpoint := simstate.Checkpoint{
		Version:    simstate.SaveVersion,
		SavedAt:    time.Now().UTC(),
		SourceTurn: compacted.Session.Turn,
		Reason:     reason,
		State:      compacted,
	}

	return compacted, checkpoint, nil
}

//nolint:gocritic,wsl_v5 // Copying the DTO keeps prompt rendering straightforward.
func (s *Service) renderSimCompactionPrompt(ctx context.Context, meta *messageContext, state simstate.SimState, reason string) (string, error) {
	sess := session.Session{}
	if s.simSessions != nil {
		loadedSession, err := s.simSessions.Load(ctx, meta.roomID, meta.threadID, meta.userID)
		if err != nil {
			return "", fmt.Errorf("load sim session for compaction: %w", err)
		}

		sess = loadedSession
	}

	history, err := s.loadSimulationHistory(ctx, meta)
	if err != nil {
		return "", fmt.Errorf("load sim history for compaction: %w", err)
	}

	stateRaw, err := jsonx.Marshal(state)
	if err != nil {
		return "", fmt.Errorf("marshal sim state for compaction: %w", err)
	}

	sessionRaw, err := jsonx.Marshal(sess)
	if err != nil {
		return "", fmt.Errorf("marshal sim session for compaction: %w", err)
	}

	historyRaw, err := jsonx.Marshal(history)
	if err != nil {
		return "", fmt.Errorf("marshal sim history for compaction: %w", err)
	}

	userPrompt, err := s.prompts.Render("sim.save.user", map[string]string{
		"state":   string(stateRaw),
		"session": string(sessionRaw),
		"history": string(historyRaw),
		"reason":  reason,
	})
	if err != nil {
		return "", fmt.Errorf("render sim save prompt: %w", err)
	}

	return userPrompt, nil
}

//nolint:gocritic // Copying the DTO keeps this parser helper simple.
func (s *Service) parseCompactedSimulationState(output string, previous simstate.SimState) (simstate.SimState, error) {
	next, err := parseSimulationStateUpdate(output)
	if err == nil {
		return hydrateCheckpointState(previous, next), nil
	}

	if s.simSerializer == nil {
		return simstate.SimState{}, fmt.Errorf("parse compacted sim state: %w", err)
	}

	imported, importErr := s.simSerializer.Import(output)
	if importErr != nil {
		return simstate.SimState{}, fmt.Errorf("parse compacted sim state: %w; import compacted sim state: %w", err, importErr)
	}

	return hydrateCheckpointState(previous, imported), nil
}

//nolint:gocritic // Copying the DTO keeps rollback call sites straightforward.
func (s *Service) applyCheckpointState(ctx context.Context, meta *messageContext, previousState simstate.SimState, hadPreviousState bool, checkpoint simstate.Checkpoint, persistCheckpoint bool) error {
	storeCtx, cancel := s.newSessionAppendContext(ctx)
	defer cancel()

	if persistCheckpoint {
		if s.simCheckpoints == nil {
			return errors.New("simulation checkpoint store unavailable")
		}

		if err := s.simCheckpoints.SaveCheckpoint(storeCtx, meta.roomID, meta.threadID, meta.userID, checkpoint); err != nil {
			return fmt.Errorf("save sim checkpoint: %w", err)
		}
	}

	if s.simStates == nil {
		return errors.New("simulation state store unavailable")
	}

	if err := s.simStates.Save(storeCtx, meta.roomID, meta.threadID, meta.userID, checkpoint.State); err != nil {
		return fmt.Errorf("save sim checkpoint state: %w", err)
	}

	if s.simSessions != nil {
		if err := s.simSessions.Reset(storeCtx, meta.roomID, meta.threadID, meta.userID); err != nil {
			s.rollbackLoadedSimState(storeCtx, meta, previousState, hadPreviousState)
			return fmt.Errorf("%w: %w", errSimCheckpointSessionReset, err)
		}
	}

	if err := s.appendSimulationHistory(storeCtx, meta, simstate.TurnRecord{
		Turn:    checkpoint.SourceTurn,
		SavedAt: checkpoint.SavedAt,
		Reason:  checkpoint.Reason,
		State:   checkpoint.State,
	}); err != nil && s.logger != nil {
		s.logger.Warn("sim_checkpoint_history_append_failed", slog.Any("error", err))
	}

	return nil
}

func (s *Service) loadSimulationHistory(ctx context.Context, meta *messageContext) ([]simstate.TurnRecord, error) {
	if s.simHistory == nil {
		return []simstate.TurnRecord{}, nil
	}

	records, err := s.simHistory.LoadAll(ctx, meta.roomID, meta.threadID, meta.userID)
	if err != nil {
		return nil, fmt.Errorf("load sim history: %w", err)
	}

	return records, nil
}

//nolint:gocritic // Copying the DTO keeps append call sites straightforward.
func (s *Service) appendSimulationHistory(ctx context.Context, meta *messageContext, record simstate.TurnRecord) error {
	if s.simHistory == nil {
		return nil
	}

	if err := s.simHistory.Append(ctx, meta.roomID, meta.threadID, meta.userID, record); err != nil {
		return fmt.Errorf("append sim history: %w", err)
	}

	return nil
}

//nolint:gocritic,nlreturn,wsl_v5 // Copying the DTO keeps the orchestration explicit.
func (s *Service) maybeAutoCheckpointBeforeTurn(ctx context.Context, meta *messageContext, state simstate.SimState, hasState bool) (simstate.SimState, bool, error) {
	if !hasState || !shouldAutoCheckpointBeforeNextTurn(state) {
		return state, false, nil
	}

	if !s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.sim.compacting.wait"), replyPolicy{failureLog: "send sim compacting wait message failed"}) {
		return state, false, errors.New("send sim compacting wait")
	}

	compactCtx, cancel := s.newGenerationContext(ctx, s.generationTimeout)
	compactedState, checkpoint, compactionErr := s.compactSimulation(compactCtx, meta, state, "auto_checkpoint")
	cancel()
	if compactionErr != nil {
		if s.logger != nil {
			s.logger.Warn("sim_auto_compaction_failed", slog.Any("error", compactionErr))
		}

		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.sim.compacting.failed"), replyPolicy{failureLog: "send sim compacting failed message failed"})
		return state, false, fmt.Errorf("compact sim checkpoint before turn: %w", compactionErr)
	}

	if applyErr := s.applyCheckpointState(ctx, meta, state, true, checkpoint, true); applyErr != nil {
		if s.logger != nil {
			s.logger.Warn("sim_auto_compaction_apply_failed", slog.Any("error", applyErr))
		}

		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.sim.compacting.failed"), replyPolicy{failureLog: "send sim compacting apply failure message failed"})
		return state, false, fmt.Errorf("apply auto sim checkpoint: %w", applyErr)
	}

	return compactedState, true, nil
}

func (s *Service) handleSimComposeError(ctx context.Context, meta *messageContext, err error) {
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

//nolint:gocritic // Copying the DTO is acceptable for this small validation helper.
func (s *Service) guardSimState(ctx context.Context, meta *messageContext, state simstate.SimState) bool {
	if err := s.validateSimState(state); err != nil {
		s.handleSimComposeError(ctx, meta, err)
		return false
	}

	return true
}

//nolint:gocritic // Copying the DTO keeps callers simple in this validation helper.
func (s *Service) validateSimState(state simstate.SimState) error {
	composer := newSimPromptComposer(s.prompts, s.guard, s.logger)
	if _, err := composer.renderStateBlock(state); err != nil {
		return fmt.Errorf("render sim state block: %w", err)
	}

	raw, err := jsonx.Marshal(state)
	if err != nil {
		return fmt.Errorf("marshal sim state: %w", err)
	}

	if err := s.guard.EnsureSafeFrom(string(raw), "sim_state"); err != nil {
		return fmt.Errorf("validate sim state json: %w", err)
	}

	return nil
}

func (s *Service) persistSimulationState(ctx context.Context, meta *messageContext, state *simstate.SimState) error {
	if err := s.validateSimState(*state); err != nil {
		if s.logger != nil {
			s.logger.Warn("sim_state_update_validation_failed", slog.Any("error", unwrapSimStateValidationError(err)))
		}

		return fmt.Errorf("validate sim state update: %w", err)
	}

	if err := s.simStates.Save(ctx, meta.roomID, meta.threadID, meta.userID, *state); err != nil {
		if s.logger != nil {
			s.logger.Warn("sim_state_save_failed", slog.Any("error", err))
		}

		return fmt.Errorf("save sim state update: %w", err)
	}

	return nil
}

func unwrapSimStateValidationError(err error) error {
	var validationErr *promptValidationError
	if errors.As(err, &validationErr) {
		return validationErr.cause
	}

	return err
}

//nolint:gocognit,gocritic // The state-update path is orchestration-heavy and copies the DTO intentionally.
func (s *Service) generateSimulationStateUpdate(ctx context.Context, meta *messageContext, prev simstate.SimState, promptText, narrative string) (simstate.SimState, bool) {
	systemPrompt, err := s.prompts.Static("sim.state_update.system")
	if err != nil {
		if s.logger != nil {
			s.logger.Warn("sim_state_update_system_load_failed", slog.Any("error", err))
		}

		return simstate.SimState{}, false
	}

	stateRaw, err := jsonx.Marshal(prev)
	if err != nil {
		if s.logger != nil {
			s.logger.Warn("sim_state_update_prev_marshal_failed", slog.Any("error", err))
		}

		return simstate.SimState{}, false
	}

	userPrompt, err := s.prompts.Render("sim.state_update.user", map[string]string{
		"state":     string(stateRaw),
		"prompt":    promptText,
		"narrative": narrative,
		"answer":    narrative,
	})
	if err != nil {
		if s.logger != nil {
			s.logger.Warn("sim_state_update_user_render_failed", slog.Any("error", err))
		}

		return simstate.SimState{}, false
	}

	output, err := s.generator.Complete(ctx, cliproxy.CompletionRequest{
		Messages: []cliproxy.Message{
			{Role: messageRoleSystem, Content: strings.TrimSpace(systemPrompt)},
			{Role: messageRoleUser, Content: strings.TrimSpace(userPrompt)},
		},
		CacheKey:       promptCacheKey(meta) + ":sim:state-update",
		AllowWebSearch: false,
	})
	if err != nil {
		if s.logger != nil {
			s.logger.Warn("sim_state_update_generation_failed", slog.Any("error", err))
		}

		return simstate.SimState{}, false
	}

	next, err := parseSimulationStateUpdate(output)
	if err != nil {
		if s.logger != nil {
			s.logger.Warn("sim_state_update_parse_failed", slog.Any("error", err))
		}

		return simstate.SimState{}, false
	}

	return hydrateSimulationState(prev, next), true
}

func parseSimulationStateUpdate(output string) (simstate.SimState, error) {
	var next simstate.SimState
	if err := jsonx.Unmarshal([]byte(output), &next); err == nil {
		return next, nil
	}

	normalized, changed, normalizeErr := normalizeSimulationStateUpdateJSON(output)
	if normalizeErr != nil {
		return simstate.SimState{}, fmt.Errorf("normalize simulation state update: %w", normalizeErr)
	}

	if !changed {
		return simstate.SimState{}, fmt.Errorf("parse simulation state update: %w", jsonx.Unmarshal([]byte(output), &next))
	}

	if retryErr := jsonx.Unmarshal(normalized, &next); retryErr != nil {
		return simstate.SimState{}, fmt.Errorf("parse normalized simulation state update: %w", retryErr)
	}

	return next, nil
}

//nolint:gocritic // Tuple return keeps the normalization call site compact.
func normalizeSimulationStateUpdateJSON(output string) ([]byte, bool, error) {
	var root map[string]any
	if err := stdjson.Unmarshal([]byte(output), &root); err != nil {
		return nil, false, fmt.Errorf("unmarshal simulation state update fallback json: %w", err)
	}

	narrativeRaw, ok := root["narrative"]
	if !ok {
		return nil, false, nil
	}

	narrative, ok := narrativeRaw.(map[string]any)
	if !ok {
		return nil, false, nil
	}

	changed := false

	if flags, ok := narrative["flags"]; ok {
		normalizedFlags, flagsChanged := normalizeNarrativeFlags(flags)
		if flagsChanged {
			narrative["flags"] = normalizedFlags
			changed = true
		}
	}

	for _, key := range []string{"summary", "inventory", "openThreads"} {
		raw, ok := narrative[key]
		if !ok {
			continue
		}

		normalizedItems, itemsChanged := normalizeNarrativeStringSlice(raw)
		if !itemsChanged {
			continue
		}

		narrative[key] = normalizedItems
		changed = true
	}

	if !changed {
		return nil, false, nil
	}

	normalized, err := stdjson.Marshal(root)
	if err != nil {
		return nil, false, fmt.Errorf("marshal normalized simulation state update json: %w", err)
	}

	return normalized, true, nil
}

func normalizeNarrativeFlags(raw any) (map[string]string, bool) {
	switch flags := raw.(type) {
	case []any:
		out := make(map[string]string, len(flags))
		for _, item := range flags {
			key, value, ok := parseNarrativeFlagEntry(item)
			if !ok {
				continue
			}

			out[key] = value
		}

		return out, true
	case map[string]any:
		out := make(map[string]string, len(flags))
		for key, value := range flags {
			trimmedKey := strings.TrimSpace(key)
			if trimmedKey == "" {
				continue
			}

			out[trimmedKey] = stringifyNarrativeFlagValue(value)
		}

		return out, true
	default:
		return nil, false
	}
}

func normalizeNarrativeStringSlice(raw any) ([]string, bool) {
	switch value := raw.(type) {
	case string:
		trimmed := strings.TrimSpace(value)
		if trimmed == "" {
			return []string{}, true
		}

		return []string{trimmed}, true
	case []any:
		out := make([]string, 0, len(value))
		for _, item := range value {
			text := strings.TrimSpace(fmt.Sprint(item))
			if text == "" {
				continue
			}

			out = append(out, text)
		}

		return out, true
	default:
		return nil, false
	}
}

//nolint:gocritic // Tuple return keeps the parser helper lightweight.
func parseNarrativeFlagEntry(raw any) (string, string, bool) {
	switch value := raw.(type) {
	case string:
		return splitNarrativeFlagString(value)
	default:
		text := strings.TrimSpace(fmt.Sprint(value))
		if text == "" {
			return "", "", false
		}

		return text, narrativeFlagEnabledValue, true
	}
}

//nolint:gocritic // Tuple return keeps the parser helper lightweight.
func splitNarrativeFlagString(raw string) (string, string, bool) {
	trimmed := strings.TrimSpace(raw)
	if trimmed == "" {
		return "", "", false
	}

	for _, sep := range []string{"=", ":", "："} {
		key, value, ok := strings.Cut(trimmed, sep)
		if !ok {
			continue
		}

		key = strings.TrimSpace(key)
		value = strings.TrimSpace(value)

		if key == "" {
			continue
		}

		if value == "" {
			value = narrativeFlagEnabledValue
		}

		return key, value, true
	}

	return trimmed, narrativeFlagEnabledValue, true
}

func stringifyNarrativeFlagValue(raw any) string {
	switch value := raw.(type) {
	case string:
		if trimmed := strings.TrimSpace(value); trimmed != "" {
			return trimmed
		}

		return narrativeFlagEnabledValue
	default:
		text := strings.TrimSpace(fmt.Sprint(value))
		if text == "" {
			return narrativeFlagEnabledValue
		}

		return text
	}
}

//nolint:gocritic // Copying the DTO here keeps the caller flow simple.
func hydrateSimulationState(prev, next simstate.SimState) simstate.SimState {
	now := time.Now().UTC()

	if next.Version <= 0 {
		next.Version = simstate.SaveVersion
	}

	if next.Session.Turn <= 0 {
		next.Session.Turn = prev.Session.Turn + 1
	}

	if next.Session.StartedAt.IsZero() {
		if prev.Session.StartedAt.IsZero() {
			next.Session.StartedAt = now
		} else {
			next.Session.StartedAt = prev.Session.StartedAt
		}
	}

	if next.Session.UpdatedAt.IsZero() {
		next.Session.UpdatedAt = now
	}

	if next.Session.SaveHintAt <= 0 {
		if prev.Session.SaveHintAt > 0 {
			next.Session.SaveHintAt = prev.Session.SaveHintAt
		} else {
			next.Session.SaveHintAt = 20
		}
	}

	if next.Narrative.Flags == nil {
		next.Narrative.Flags = copyStringMap(prev.Narrative.Flags)
	} else if len(next.Narrative.Flags) == 0 && len(prev.Narrative.Flags) > 0 {
		next.Narrative.Flags = copyStringMap(prev.Narrative.Flags)
	}

	next.Protagonist = mergeProtagonistState(prev.Protagonist, next.Protagonist)
	next.World = mergeWorldState(prev.World, next.World)
	next.Narrative = mergeNarrativeState(prev.Narrative, next.Narrative)

	return next
}

//nolint:gocritic // Copying the previous DTO keeps rollback call sites straightforward.
func (s *Service) rollbackLoadedSimState(ctx context.Context, meta *messageContext, previousState simstate.SimState, hadPreviousState bool) {
	if hadPreviousState {
		if err := s.simStates.Save(ctx, meta.roomID, meta.threadID, meta.userID, previousState); err != nil && s.logger != nil {
			s.logger.Warn("sim_state_rollback_failed", slog.Any("error", err))
		}

		return
	}

	if err := s.simStates.Reset(ctx, meta.roomID, meta.threadID, meta.userID); err != nil && s.logger != nil {
		s.logger.Warn("sim_state_reset_after_failed_load_failed", slog.Any("error", err))
	}
}

//nolint:gocritic // Copying the DTO is acceptable in this tiny predicate helper.
func shouldRecommendSimSave(state simstate.SimState) bool {
	if state.Session.SaveHintAt <= 0 || state.Session.Turn <= 0 {
		return false
	}

	return state.Session.Turn%state.Session.SaveHintAt == 0
}

//nolint:gocritic // Copying the DTO here keeps the caller flow simple.
func hydrateCheckpointState(prev, next simstate.SimState) simstate.SimState {
	now := time.Now().UTC()

	if next.Version <= 0 {
		next.Version = simstate.SaveVersion
	}

	if next.Session.Turn <= 0 {
		next.Session.Turn = prev.Session.Turn
	}

	if next.Session.StartedAt.IsZero() {
		if prev.Session.StartedAt.IsZero() {
			next.Session.StartedAt = now
		} else {
			next.Session.StartedAt = prev.Session.StartedAt
		}
	}

	if next.Session.UpdatedAt.IsZero() {
		next.Session.UpdatedAt = now
	}

	if next.Session.SaveHintAt <= next.Session.Turn {
		next.Session.SaveHintAt = nextSimCheckpointTurn(next.Session.Turn)
	}

	if next.Narrative.Flags == nil {
		next.Narrative.Flags = copyStringMap(prev.Narrative.Flags)
	} else if len(next.Narrative.Flags) == 0 && len(prev.Narrative.Flags) > 0 {
		next.Narrative.Flags = copyStringMap(prev.Narrative.Flags)
	}

	next.Protagonist = mergeProtagonistState(prev.Protagonist, next.Protagonist)
	next.World = mergeWorldState(prev.World, next.World)
	next.Narrative = mergeNarrativeState(prev.Narrative, next.Narrative)

	return next
}

//nolint:gocritic // Copying the DTO keeps the predicate helper simple.
func shouldAutoCheckpointBeforeNextTurn(state simstate.SimState) bool {
	if state.Session.Turn <= 0 {
		return false
	}

	threshold := state.Session.SaveHintAt
	if threshold <= 0 {
		threshold = simCheckpointInterval
	}

	return state.Session.Turn >= threshold
}

func nextSimCheckpointTurn(turn int) int {
	if turn < simCheckpointInterval {
		return simCheckpointInterval
	}

	return ((turn / simCheckpointInterval) + 1) * simCheckpointInterval
}

//nolint:gocritic // Small DTO copies keep the merge helpers simple.
func mergeProtagonistState(prev, next simstate.ProtagonistState) simstate.ProtagonistState {
	if strings.TrimSpace(next.Name) == "" {
		next.Name = prev.Name
	}

	if strings.TrimSpace(next.Age) == "" {
		next.Age = prev.Age
	}

	if strings.TrimSpace(next.NativeLanguage) == "" {
		next.NativeLanguage = prev.NativeLanguage
	}

	if strings.TrimSpace(next.Class) == "" {
		next.Class = prev.Class
	}

	if strings.TrimSpace(next.Livelihood) == "" {
		next.Livelihood = prev.Livelihood
	}

	if strings.TrimSpace(next.Skills) == "" {
		next.Skills = prev.Skills
	}

	if strings.TrimSpace(next.Limits) == "" {
		next.Limits = prev.Limits
	}

	return next
}

//nolint:gocritic // Small DTO copies keep the merge helpers simple.
func mergeWorldState(prev, next simstate.WorldState) simstate.WorldState {
	if strings.TrimSpace(next.LocationName) == "" {
		next.LocationName = prev.LocationName
	}

	if next.Latitude == 0 {
		next.Latitude = prev.Latitude
	}

	if next.Longitude == 0 {
		next.Longitude = prev.Longitude
	}

	if strings.TrimSpace(next.TimeText) == "" {
		next.TimeText = prev.TimeText
	}

	if strings.TrimSpace(next.Weather) == "" {
		next.Weather = prev.Weather
	}

	if strings.TrimSpace(next.MoonPhase) == "" {
		next.MoonPhase = prev.MoonPhase
	}

	if strings.TrimSpace(next.Temperature) == "" {
		next.Temperature = prev.Temperature
	}

	if strings.TrimSpace(next.EventName) == "" {
		next.EventName = prev.EventName
	}

	if strings.TrimSpace(next.Progress) == "" {
		next.Progress = prev.Progress
	}

	return next
}

//nolint:gocritic // Small DTO copies keep the merge helpers simple.
func mergeNarrativeState(prev, next simstate.NarrativeState) simstate.NarrativeState {
	if len(next.Summary) == 0 {
		next.Summary = append([]string(nil), prev.Summary...)
	}

	if len(next.Inventory) == 0 {
		next.Inventory = append([]string(nil), prev.Inventory...)
	}

	if len(next.OpenThreads) == 0 {
		next.OpenThreads = append([]string(nil), prev.OpenThreads...)
	}

	if strings.TrimSpace(next.Hope) == "" {
		next.Hope = prev.Hope
	}

	if strings.TrimSpace(next.CriticalState) == "" {
		next.CriticalState = prev.CriticalState
	}

	if strings.TrimSpace(next.LanguageMode) == "" {
		next.LanguageMode = prev.LanguageMode
	}

	if !next.AbsoluteLawShown {
		next.AbsoluteLawShown = prev.AbsoluteLawShown
	}

	return next
}

func copyStringMap(in map[string]string) map[string]string {
	if len(in) == 0 {
		return map[string]string{}
	}

	out := make(map[string]string, len(in))
	maps.Copy(out, in)

	return out
}
