package bot

import (
	"context"
	"errors"
	"fmt"
	"log/slog"
	"maps"
	"strings"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/cliproxy"
	botresponse "github.com/kapu/chat-bot-go-kakao/internal/bot/response"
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

type simulationNarrativeResult struct {
	raw      string
	rendered string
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

	s.runSimulationPipeline(ctx, meta, "", CommandSimStart)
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

	s.runSimulationPipeline(ctx, meta, parsed.Prompt, CommandSimAction)
}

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

	checkpoint, ok := s.loadSimResumeCheckpoint(ctx, meta)
	if !ok {
		return
	}

	if !s.guardSimState(ctx, meta, &checkpoint.State) {
		return
	}

	if !s.applySimResumeCheckpoint(ctx, meta, checkpoint) {
		return
	}

	message := s.messages.Get("bot.sim.resume.done", messageprovider.P("summary", summarizeSimState(&checkpoint.State)))
	s.sendReplyWithPolicy(ctx, meta, message, replyPolicy{failureLog: "send sim resume done message failed"})
}

func (s *Service) loadSimResumeCheckpoint(ctx context.Context, meta *messageContext) (*simstate.Checkpoint, bool) {
	checkpoint, ok, err := s.simCheckpoints.LoadCheckpoint(ctx, meta.roomID, meta.threadID, meta.userID)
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

func (s *Service) applySimResumeCheckpoint(ctx context.Context, meta *messageContext, checkpoint *simstate.Checkpoint) bool {
	previousState, hadPreviousState, err := s.simStates.Load(ctx, meta.roomID, meta.threadID, meta.userID)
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

	checkpoint, err := s.compactSimulation(compactCtx, meta, &state, "manual_save")
	if err != nil {
		if s.logger != nil {
			s.logger.Warn("sim_compaction_failed", slog.Any("error", err))
		}

		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.sim.errors.compacting"), replyPolicy{failureLog: "send sim save compaction failure message failed"})

		return
	}

	if err := s.applyCheckpointState(ctx, meta, &state, true, checkpoint, true); err != nil {
		if s.logger != nil {
			s.logger.Warn("sim_compaction_apply_failed", slog.Any("error", err))
		}

		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.sim.errors.compacting"), replyPolicy{failureLog: "send sim save apply failure message failed"})

		return
	}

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

func (s *Service) loadSimulationSession(ctx context.Context, meta *messageContext) (session.Session, error) {
	sess, err := s.simSessions.Load(ctx, meta.roomID, meta.threadID, meta.userID)
	if err != nil {
		return session.Session{}, fmt.Errorf("load sim session: %w", err)
	}

	return sess, nil
}

func (s *Service) buildSimulationReplyText(narrative string, nextState *simstate.SimState, stateUpdated, stateUpdateFailed bool) string {
	replyText := narrative

	if stateUpdated && nextState != nil && shouldRecommendSimSave(nextState) {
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
			s.rollbackLoadedSimState(rollbackCtx, meta, &turnState.state, turnState.hasState)
			rollbackCancel()
		}

		return
	}

	appendCtx, appendCancel := s.newSessionAppendContext(ctx)
	defer appendCancel()

	if err := s.simSessions.AppendTurnPair(appendCtx, meta.roomID, meta.threadID, meta.userID, promptText, turnResult.narrative, cliproxy.TokenUsage{}, ""); err != nil && s.logger != nil {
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

func (s *Service) runSimulationPipeline(ctx context.Context, meta *messageContext, promptText string, commandKind CommandKind) {
	if err := s.guard.EnsureSafeFrom(promptText, "user_prompt"); err != nil {
		s.handleGuardFailure(ctx, meta, err)

		return
	}

	turnState, ok := s.loadSimulationTurnState(ctx, meta)
	if !ok {
		return
	}

	sess, ok := s.loadSimulationSessionForPipeline(ctx, meta)
	if !ok {
		return
	}

	normalizedPrompt := normalizeSimPrompt(promptText, turnState.hasState)

	generationCtx, cancel := s.newGenerationContext(ctx, s.generationTimeout)
	defer cancel()

	narrativeResult, ok := s.generateSimulationNarrative(generationCtx, meta, &turnState, sess, normalizedPrompt, commandKind)
	if !ok {
		return
	}

	turnResult := simulationTurnResult{
		narrative:         narrativeResult.rendered,
		stateUpdateFailed: true,
	}

	s.updateSimulationStateForTurn(ctx, generationCtx, meta, &turnState, &turnResult, normalizedPrompt, narrativeResult.raw)
	s.commitSimulationTurn(ctx, meta, normalizedPrompt, &turnState, &turnResult)
}

func (s *Service) loadSimulationSessionForPipeline(ctx context.Context, meta *messageContext) (session.Session, bool) {
	sess, err := s.loadSimulationSession(ctx, meta)
	if err != nil {
		if s.logger != nil {
			s.logger.Warn("sim_session_load_failed", slog.Any("error", err))
		}

		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.errors.generation_failed"), replyPolicy{failureLog: "send sim session load failure message failed"})

		return session.Session{}, false
	}

	return sess, true
}

func (s *Service) generateSimulationNarrative(ctx context.Context, meta *messageContext, turnState *simulationTurnState, sess session.Session, normalizedPrompt string, commandKind CommandKind) (simulationNarrativeResult, bool) {
	messages, err := s.composeSimulationNarrativeMessages(turnState, sess, normalizedPrompt, commandKind)
	if err != nil {
		s.handleSimComposeError(ctx, meta, err)

		return simulationNarrativeResult{}, false
	}

	req := &cliproxy.CompletionRequest{
		Messages:       messages,
		CacheKey:       promptCacheKey(meta) + ":sim:narrative",
		AllowWebSearch: false,
	}

	if format := s.structuredResponseFormat(commandKind); format != nil {
		req.ResponseFormat = format
	}

	narrative, err := s.generator.Complete(ctx, req)
	if err != nil {
		s.handleGenerationError(ctx, meta, normalizedPrompt, s.generationTimeout, err)

		return simulationNarrativeResult{}, false
	}

	result := s.processSimulationNarrativeOutput(meta, normalizedPrompt, commandKind, resolveStoredModel(narrative.Model, meta.sessionModel), narrative.Text)

	if err := validateSimulationNarrativeResult(result); err != nil {
		s.handleAnswerBlocked(ctx, meta, err)

		return simulationNarrativeResult{}, false
	}

	return result, true
}

func (s *Service) composeSimulationNarrativeMessages(turnState *simulationTurnState, sess session.Session, normalizedPrompt string, commandKind CommandKind) ([]cliproxy.Message, error) {
	composer := newSimPromptComposer(s.prompts, s.guard, s.logger)
	if s.shouldUseStructuredOutputs(commandKind) {
		composer = newStructuredSimPromptComposer(s.prompts, s.guard, s.logger)
	}

	messages, err := composer.Compose(&turnState.state, sess, normalizedPrompt)
	if err != nil {
		return nil, fmt.Errorf("compose sim narrative messages: %w", err)
	}

	return messages, nil
}

func (s *Service) processSimulationNarrativeOutput(meta *messageContext, normalizedPrompt string, commandKind CommandKind, model, narrative string) simulationNarrativeResult {
	rawNarrative := narrative
	renderedNarrative := s.renderAnswerOutput(narrative)

	if !s.shouldUseStructuredOutputs(commandKind) || s.structuredOutputRenderer == nil {
		return simulationNarrativeResult{raw: rawNarrative, rendered: renderedNarrative}
	}

	parsed, parseMeta, parseErr := botresponse.ParseForModel(model, narrative)
	if parseErr != nil {
		s.logStructuredOutputFallback(meta, commandKind, "parse_failed", parseErr)
		return simulationNarrativeResult{raw: rawNarrative, rendered: renderedNarrative}
	}

	if parseMeta.UsedFallback {
		s.logStructuredOutputFallback(meta, commandKind, "parse_recovered", nil)
	}

	rawNarrative = parsed.AnswerBody
	renderedNarrative = s.renderAnswerOutput(parsed.AnswerBody)

	rendered, err := s.structuredOutputRenderer.Render(&parsed, botresponse.RenderContext{
		Locale:      botresponse.ResolveLocale(normalizedPrompt),
		CurrentTime: currentTimeInKSTNow(),
	})
	if err != nil {
		s.logStructuredOutputFallback(meta, commandKind, "render_failed", err)
		return simulationNarrativeResult{raw: rawNarrative, rendered: renderedNarrative}
	}

	return simulationNarrativeResult{raw: rawNarrative, rendered: s.renderAnswerOutput(rendered)}
}

func validateSimulationNarrativeResult(result simulationNarrativeResult) error {
	if err := validateGeneratedAnswer(result.rendered); err != nil {
		return fmt.Errorf("validate rendered sim narrative: %w", err)
	}

	raw := strings.TrimSpace(result.raw)
	if raw != "" && raw != result.rendered {
		if err := validateGeneratedAnswer(raw); err != nil {
			return fmt.Errorf("validate raw sim narrative: %w", err)
		}
	}

	return nil
}

func (s *Service) updateSimulationStateForTurn(ctx, generationCtx context.Context, meta *messageContext, turnState *simulationTurnState, turnResult *simulationTurnResult, normalizedPrompt, rawNarrative string) {
	nextState, ok := s.generateSimulationStateUpdate(generationCtx, meta, &turnState.state, normalizedPrompt, rawNarrative)
	if !ok {
		return
	}

	turnResult.nextState = nextState

	stateCtx, stateCancel := s.newSessionAppendContext(ctx)
	defer stateCancel()

	if err := s.persistSimulationState(stateCtx, meta, &nextState); err != nil {
		turnResult.stateUpdateFailed = true

		return
	}

	turnResult.stateUpdated = true
	turnResult.stateUpdateFailed = false
}

func (s *Service) compactSimulation(ctx context.Context, meta *messageContext, state *simstate.SimState, reason string) (*simstate.Checkpoint, error) {
	systemPrompt, err := s.prompts.Static("sim.save.system")
	if err != nil {
		return nil, fmt.Errorf("load sim save system prompt: %w", err)
	}

	userPrompt, err := s.renderSimCompactionPrompt(ctx, meta, state, reason)
	if err != nil {
		return nil, fmt.Errorf("render sim compaction prompt: %w", err)
	}

	output, err := s.generator.Complete(ctx, &cliproxy.CompletionRequest{
		Messages: []cliproxy.Message{
			{Role: messageRoleSystem, Content: strings.TrimSpace(systemPrompt)},
			{Role: messageRoleUser, Content: strings.TrimSpace(userPrompt)},
		},
		CacheKey:       promptCacheKey(meta) + ":sim:save",
		AllowWebSearch: false,
	})
	if err != nil {
		return nil, fmt.Errorf("generate sim checkpoint compaction: %w", err)
	}

	compacted, err := s.parseCompactedSimulationState(output.Text, state)
	if err != nil {
		return nil, fmt.Errorf("parse compacted sim state: %w", err)
	}

	return &simstate.Checkpoint{
		Version:    simstate.SaveVersion,
		SavedAt:    time.Now().UTC(),
		SourceTurn: compacted.Session.Turn,
		Reason:     reason,
		State:      *compacted,
	}, nil
}

func (s *Service) renderSimCompactionPrompt(ctx context.Context, meta *messageContext, state *simstate.SimState, reason string) (string, error) {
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

func (s *Service) parseCompactedSimulationState(output string, previous *simstate.SimState) (*simstate.SimState, error) {
	next, err := parseSimulationStateUpdate(output)
	if err == nil {
		hydrated := hydrateCheckpointState(previous, &next)

		return &hydrated, nil
	}

	if s.simSerializer == nil {
		return nil, fmt.Errorf("parse compacted sim state: %w", err)
	}

	imported, importErr := s.simSerializer.Import(output)
	if importErr != nil {
		return nil, fmt.Errorf("parse compacted sim state: %w; import compacted sim state: %w", err, importErr)
	}

	hydrated := hydrateCheckpointState(previous, &imported)

	return &hydrated, nil
}

func (s *Service) applyCheckpointState(ctx context.Context, meta *messageContext, previousState *simstate.SimState, hadPreviousState bool, checkpoint *simstate.Checkpoint, persistCheckpoint bool) error {
	storeCtx, cancel := s.newSessionAppendContext(ctx)
	defer cancel()

	if persistCheckpoint {
		if s.simCheckpoints == nil {
			return errors.New("simulation checkpoint store unavailable")
		}

		if err := s.simCheckpoints.SaveCheckpoint(storeCtx, meta.roomID, meta.threadID, meta.userID, *checkpoint); err != nil {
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

	if err := s.appendSimulationHistory(storeCtx, meta, &simstate.TurnRecord{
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

func (s *Service) appendSimulationHistory(ctx context.Context, meta *messageContext, record *simstate.TurnRecord) error {
	if s.simHistory == nil {
		return nil
	}

	if err := s.simHistory.Append(ctx, meta.roomID, meta.threadID, meta.userID, *record); err != nil {
		return fmt.Errorf("append sim history: %w", err)
	}

	return nil
}

type autoCheckpointResult struct {
	state     simstate.SimState
	compacted bool
}

func (s *Service) maybeAutoCheckpointBeforeTurn(ctx context.Context, meta *messageContext, state *simstate.SimState, hasState bool) (autoCheckpointResult, error) {
	if !hasState || !shouldAutoCheckpointBeforeNextTurn(state) {
		return autoCheckpointResult{state: *state}, nil
	}

	if !s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.sim.compacting.wait"), replyPolicy{failureLog: "send sim compacting wait message failed"}) {
		return autoCheckpointResult{state: *state}, errors.New("send sim compacting wait")
	}

	compactCtx, cancel := s.newGenerationContext(ctx, s.generationTimeout)
	defer cancel()

	checkpoint, compactionErr := s.compactSimulation(compactCtx, meta, state, "auto_checkpoint")
	if compactionErr != nil {
		if s.logger != nil {
			s.logger.Warn("sim_auto_compaction_failed", slog.Any("error", compactionErr))
		}

		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.sim.compacting.failed"), replyPolicy{failureLog: "send sim compacting failed message failed"})

		return autoCheckpointResult{state: *state}, fmt.Errorf("compact sim checkpoint before turn: %w", compactionErr)
	}

	if applyErr := s.applyCheckpointState(ctx, meta, state, true, checkpoint, true); applyErr != nil {
		if s.logger != nil {
			s.logger.Warn("sim_auto_compaction_apply_failed", slog.Any("error", applyErr))
		}

		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.sim.compacting.failed"), replyPolicy{failureLog: "send sim compacting apply failure message failed"})

		return autoCheckpointResult{state: *state}, fmt.Errorf("apply auto sim checkpoint: %w", applyErr)
	}

	return autoCheckpointResult{state: checkpoint.State, compacted: true}, nil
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

func (s *Service) guardSimState(ctx context.Context, meta *messageContext, state *simstate.SimState) bool {
	if err := s.validateSimState(state); err != nil {
		s.handleSimComposeError(ctx, meta, err)

		return false
	}

	return true
}

func (s *Service) validateSimState(state *simstate.SimState) error {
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
	if err := s.validateSimState(state); err != nil {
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

func (s *Service) generateSimulationStateUpdate(ctx context.Context, meta *messageContext, prev *simstate.SimState, promptText, narrative string) (simstate.SimState, bool) {
	userPrompt, ok := s.buildSimStateUpdatePrompt(prev, promptText, narrative)
	if !ok {
		return simstate.SimState{}, false
	}

	systemPrompt, err := s.prompts.Static("sim.state_update.system")
	if err != nil {
		if s.logger != nil {
			s.logger.Warn("sim_state_update_system_load_failed", slog.Any("error", err))
		}

		return simstate.SimState{}, false
	}

	output, err := s.generator.Complete(ctx, &cliproxy.CompletionRequest{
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

	next, err := parseSimulationStateUpdate(output.Text)
	if err != nil {
		if s.logger != nil {
			s.logger.Warn("sim_state_update_parse_failed", slog.Any("error", err))
		}

		return simstate.SimState{}, false
	}

	return hydrateSimulationState(prev, &next), true
}

func (s *Service) buildSimStateUpdatePrompt(prev *simstate.SimState, promptText, narrative string) (string, bool) {
	stateRaw, err := jsonx.Marshal(prev)
	if err != nil {
		if s.logger != nil {
			s.logger.Warn("sim_state_update_prev_marshal_failed", slog.Any("error", err))
		}

		return "", false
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

		return "", false
	}

	return userPrompt, true
}

func parseSimulationStateUpdate(output string) (simstate.SimState, error) {
	var next simstate.SimState
	if err := jsonx.Unmarshal([]byte(output), &next); err == nil {
		return next, nil
	}

	extracted, ok := extractFirstJSONObject(output)
	if ok {
		parsed, parsedOK, err := parseExtractedSimulationStateUpdate(extracted)
		if err != nil {
			return simstate.SimState{}, fmt.Errorf("parse extracted simulation state update: %w", err)
		}

		if parsedOK {
			return parsed, nil
		}
	}

	normalization, normalizeErr := normalizeSimulationStateUpdateJSON(output)
	if normalizeErr != nil {
		return simstate.SimState{}, fmt.Errorf("normalize simulation state update: %w", normalizeErr)
	}

	if !normalization.changed {
		return simstate.SimState{}, fmt.Errorf("parse simulation state update: %w", jsonx.Unmarshal([]byte(output), &next))
	}

	if retryErr := jsonx.Unmarshal(normalization.data, &next); retryErr != nil {
		return simstate.SimState{}, fmt.Errorf("parse normalized simulation state update: %w", retryErr)
	}

	return next, nil
}

func parseExtractedSimulationStateUpdate(extracted string) (simstate.SimState, bool, error) {
	var next simstate.SimState
	if err := jsonx.Unmarshal([]byte(extracted), &next); err == nil {
		return next, true, nil
	}

	normalization, normalizeErr := normalizeSimulationStateUpdateJSON(extracted)
	if normalizeErr != nil {
		return simstate.SimState{}, false, fmt.Errorf("normalize extracted simulation state update: %w", normalizeErr)
	}

	if !normalization.changed {
		return simstate.SimState{}, false, nil
	}

	if retryErr := jsonx.Unmarshal(normalization.data, &next); retryErr != nil {
		return simstate.SimState{}, false, fmt.Errorf("parse normalized extracted simulation state update: %w", retryErr)
	}

	return next, true, nil
}

type simStateUpdateNormalization struct {
	data    []byte
	changed bool
}

func normalizeSimulationStateUpdateJSON(output string) (simStateUpdateNormalization, error) {
	var root map[string]any
	if err := jsonx.Unmarshal([]byte(output), &root); err != nil {
		return simStateUpdateNormalization{}, fmt.Errorf("unmarshal simulation state update fallback json: %w", err)
	}

	narrativeRaw, ok := root["narrative"]
	if !ok {
		return simStateUpdateNormalization{}, nil
	}

	narrative, ok := narrativeRaw.(map[string]any)
	if !ok {
		return simStateUpdateNormalization{}, nil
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
		return simStateUpdateNormalization{}, nil
	}

	normalized, err := jsonx.Marshal(root)
	if err != nil {
		return simStateUpdateNormalization{}, fmt.Errorf("marshal normalized simulation state update json: %w", err)
	}

	return simStateUpdateNormalization{data: normalized, changed: true}, nil
}

func extractFirstJSONObject(raw string) (string, bool) {
	start := strings.Index(raw, "{")
	if start < 0 {
		return "", false
	}

	end, ok := findBalancedJSONObjectEnd(raw[start:])
	if !ok {
		return "", false
	}

	return strings.TrimSpace(raw[start : start+end]), true
}

func findBalancedJSONObjectEnd(raw string) (int, bool) {
	depth := 0
	inString := false
	escaped := false

	for i, r := range raw {
		if inString {
			if escaped {
				escaped = false
				continue
			}

			switch r {
			case '\\':
				escaped = true
			case '"':
				inString = false
			}

			continue
		}

		switch r {
		case '"':
			inString = true
		case '{':
			depth++
		case '}':
			depth--
			if depth == 0 {
				return i + 1, true
			}
		}
	}

	return 0, false
}

func normalizeNarrativeFlags(raw any) (map[string]string, bool) {
	switch flags := raw.(type) {
	case []any:
		out := make(map[string]string, len(flags))
		for _, item := range flags {
			entry := parseNarrativeFlagEntry(item)
			if !entry.ok {
				continue
			}

			out[entry.key] = entry.value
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

type narrativeFlagEntry struct {
	key   string
	value string
	ok    bool
}

func parseNarrativeFlagEntry(raw any) narrativeFlagEntry {
	switch value := raw.(type) {
	case string:
		return splitNarrativeFlagString(value)
	default:
		text := strings.TrimSpace(fmt.Sprint(value))
		if text == "" {
			return narrativeFlagEntry{}
		}

		return narrativeFlagEntry{key: text, value: narrativeFlagEnabledValue, ok: true}
	}
}

func splitNarrativeFlagString(raw string) narrativeFlagEntry {
	trimmed := strings.TrimSpace(raw)
	if trimmed == "" {
		return narrativeFlagEntry{}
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

		return narrativeFlagEntry{key: key, value: value, ok: true}
	}

	return narrativeFlagEntry{key: trimmed, value: narrativeFlagEnabledValue, ok: true}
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

func hydrateSimulationState(prev, next *simstate.SimState) simstate.SimState {
	now := time.Now().UTC()
	hydrated := *next

	if hydrated.Version <= 0 {
		hydrated.Version = simstate.SaveVersion
	}

	if hydrated.Session.Turn <= 0 {
		hydrated.Session.Turn = prev.Session.Turn + 1
	}

	if hydrated.Session.StartedAt.IsZero() {
		if prev.Session.StartedAt.IsZero() {
			hydrated.Session.StartedAt = now
		} else {
			hydrated.Session.StartedAt = prev.Session.StartedAt
		}
	}

	if hydrated.Session.UpdatedAt.IsZero() {
		hydrated.Session.UpdatedAt = now
	}

	if hydrated.Session.SaveHintAt <= 0 {
		if prev.Session.SaveHintAt > 0 {
			hydrated.Session.SaveHintAt = prev.Session.SaveHintAt
		} else {
			hydrated.Session.SaveHintAt = 20
		}
	}

	if hydrated.Narrative.Flags == nil {
		hydrated.Narrative.Flags = copyStringMap(prev.Narrative.Flags)
	} else if len(hydrated.Narrative.Flags) == 0 && len(prev.Narrative.Flags) > 0 {
		hydrated.Narrative.Flags = copyStringMap(prev.Narrative.Flags)
	}

	hydrated.Protagonist = mergeProtagonistState(&prev.Protagonist, &hydrated.Protagonist)
	hydrated.World = mergeWorldState(&prev.World, &hydrated.World)
	hydrated.Narrative = mergeNarrativeState(&prev.Narrative, &hydrated.Narrative)

	return hydrated
}

func (s *Service) rollbackLoadedSimState(ctx context.Context, meta *messageContext, previousState *simstate.SimState, hadPreviousState bool) {
	if hadPreviousState {
		if err := s.simStates.Save(ctx, meta.roomID, meta.threadID, meta.userID, *previousState); err != nil && s.logger != nil {
			s.logger.Warn("sim_state_rollback_failed", slog.Any("error", err))
		}

		return
	}

	if err := s.simStates.Reset(ctx, meta.roomID, meta.threadID, meta.userID); err != nil && s.logger != nil {
		s.logger.Warn("sim_state_reset_after_failed_load_failed", slog.Any("error", err))
	}
}

func shouldRecommendSimSave(state *simstate.SimState) bool {
	if state.Session.SaveHintAt <= 0 || state.Session.Turn <= 0 {
		return false
	}

	return state.Session.Turn%state.Session.SaveHintAt == 0
}

func hydrateCheckpointState(prev, next *simstate.SimState) simstate.SimState {
	now := time.Now().UTC()
	hydrated := *next

	if hydrated.Version <= 0 {
		hydrated.Version = simstate.SaveVersion
	}

	if hydrated.Session.Turn <= 0 {
		hydrated.Session.Turn = prev.Session.Turn
	}

	if hydrated.Session.StartedAt.IsZero() {
		if prev.Session.StartedAt.IsZero() {
			hydrated.Session.StartedAt = now
		} else {
			hydrated.Session.StartedAt = prev.Session.StartedAt
		}
	}

	if hydrated.Session.UpdatedAt.IsZero() {
		hydrated.Session.UpdatedAt = now
	}

	if hydrated.Session.SaveHintAt <= hydrated.Session.Turn {
		hydrated.Session.SaveHintAt = nextSimCheckpointTurn(hydrated.Session.Turn)
	}

	if hydrated.Narrative.Flags == nil {
		hydrated.Narrative.Flags = copyStringMap(prev.Narrative.Flags)
	} else if len(hydrated.Narrative.Flags) == 0 && len(prev.Narrative.Flags) > 0 {
		hydrated.Narrative.Flags = copyStringMap(prev.Narrative.Flags)
	}

	hydrated.Protagonist = mergeProtagonistState(&prev.Protagonist, &hydrated.Protagonist)
	hydrated.World = mergeWorldState(&prev.World, &hydrated.World)
	hydrated.Narrative = mergeNarrativeState(&prev.Narrative, &hydrated.Narrative)

	return hydrated
}

func shouldAutoCheckpointBeforeNextTurn(state *simstate.SimState) bool {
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

func mergeProtagonistState(prev, next *simstate.ProtagonistState) simstate.ProtagonistState {
	out := *next

	if strings.TrimSpace(out.Name) == "" {
		out.Name = prev.Name
	}

	if strings.TrimSpace(out.Age) == "" {
		out.Age = prev.Age
	}

	if strings.TrimSpace(out.NativeLanguage) == "" {
		out.NativeLanguage = prev.NativeLanguage
	}

	if strings.TrimSpace(out.Class) == "" {
		out.Class = prev.Class
	}

	if strings.TrimSpace(out.Livelihood) == "" {
		out.Livelihood = prev.Livelihood
	}

	if strings.TrimSpace(out.Skills) == "" {
		out.Skills = prev.Skills
	}

	if strings.TrimSpace(out.Limits) == "" {
		out.Limits = prev.Limits
	}

	return out
}

func mergeWorldState(prev, next *simstate.WorldState) simstate.WorldState {
	out := *next

	if strings.TrimSpace(out.LocationName) == "" {
		out.LocationName = prev.LocationName
	}

	if out.Latitude == 0 {
		out.Latitude = prev.Latitude
	}

	if out.Longitude == 0 {
		out.Longitude = prev.Longitude
	}

	if strings.TrimSpace(out.TimeText) == "" {
		out.TimeText = prev.TimeText
	}

	if strings.TrimSpace(out.Weather) == "" {
		out.Weather = prev.Weather
	}

	if strings.TrimSpace(out.MoonPhase) == "" {
		out.MoonPhase = prev.MoonPhase
	}

	if strings.TrimSpace(out.Temperature) == "" {
		out.Temperature = prev.Temperature
	}

	if strings.TrimSpace(out.EventName) == "" {
		out.EventName = prev.EventName
	}

	if strings.TrimSpace(out.Progress) == "" {
		out.Progress = prev.Progress
	}

	return out
}

func mergeNarrativeState(prev, next *simstate.NarrativeState) simstate.NarrativeState {
	out := *next

	if len(out.Summary) == 0 {
		out.Summary = append([]string(nil), prev.Summary...)
	}

	if len(out.Inventory) == 0 {
		out.Inventory = append([]string(nil), prev.Inventory...)
	}

	if len(out.OpenThreads) == 0 {
		out.OpenThreads = append([]string(nil), prev.OpenThreads...)
	}

	if strings.TrimSpace(out.Hope) == "" {
		out.Hope = prev.Hope
	}

	if strings.TrimSpace(out.CriticalState) == "" {
		out.CriticalState = prev.CriticalState
	}

	if strings.TrimSpace(out.LanguageMode) == "" {
		out.LanguageMode = prev.LanguageMode
	}

	if !out.AbsoluteLawShown {
		out.AbsoluteLawShown = prev.AbsoluteLawShown
	}

	return out
}

func copyStringMap(in map[string]string) map[string]string {
	if len(in) == 0 {
		return map[string]string{}
	}

	out := make(map[string]string, len(in))
	maps.Copy(out, in)

	return out
}
