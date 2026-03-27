package bot

import (
	"context"
	"errors"
	"fmt"
	"log/slog"
	"maps"
	"strings"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
	jsonx "github.com/kapu/chat-bot-go-kakao/internal/json"
	"github.com/kapu/chat-bot-go-kakao/internal/messageprovider"
	"github.com/kapu/chat-bot-go-kakao/internal/simstate"
)

func (s *Service) handleSimCommand(ctx context.Context, meta *messageContext, parsed ParsedCommand) {
	if s.rejectIfBanned(meta) {
		return
	}

	s.metrics.ObserveBotAskAccepted()

	if !s.tryAcquireUserLock(ctx, meta) {
		return
	}

	defer s.releaseUserLock(meta)

	s.runSimulationPipeline(ctx, meta, parsed.Prompt)
}

//nolint:nlreturn,wsl_v5 // Handler keeps failure branches adjacent to their reply paths.
func (s *Service) handleSimSaveCommand(ctx context.Context, meta *messageContext, _ ParsedCommand) {
	if !s.tryAcquireUserLock(ctx, meta) {
		return
	}

	defer s.releaseUserLock(meta)

	if s.simStates == nil {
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

	if err := s.simStates.SaveSnapshot(ctx, meta.roomID, meta.threadID, meta.userID, state); err != nil {
		if s.logger != nil {
			s.logger.Warn("sim_snapshot_save_failed", slog.Any("error", err))
		}

		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.errors.generation_failed"), replyPolicy{failureLog: "send sim save snapshot failure message failed"})
		return
	}

	s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.sim.save.done"), replyPolicy{failureLog: "send sim save done message failed"})
}

//nolint:funlen,gocognit,gocyclo,nlreturn,wsl_v5 // Handler keeps failure branches adjacent to their reply paths.
func (s *Service) handleSimLoadCommand(ctx context.Context, meta *messageContext, _ ParsedCommand) {
	if !s.tryAcquireUserLock(ctx, meta) {
		return
	}

	defer s.releaseUserLock(meta)

	if s.simStates == nil {
		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.sim.load.invalid"), replyPolicy{failureLog: "send sim load invalid message failed"})
		return
	}

	state, ok, err := s.simStates.LoadSnapshot(ctx, meta.roomID, meta.threadID, meta.userID)
	if err != nil {
		if s.logger != nil {
			s.logger.Warn("sim_snapshot_load_failed", slog.Any("error", err))
		}

		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.errors.generation_failed"), replyPolicy{failureLog: "send sim load snapshot failure message failed"})
		return
	}

	if !ok {
		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.sim.load.empty"), replyPolicy{failureLog: "send sim load empty message failed"})
		return
	}

	if !s.guardSimState(ctx, meta, state) {
		return
	}

	previousState, hadPreviousState, err := s.simStates.Load(ctx, meta.roomID, meta.threadID, meta.userID)
	if err != nil {
		if s.logger != nil {
			s.logger.Warn("sim_previous_state_load_failed", slog.Any("error", err))
		}

		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.errors.generation_failed"), replyPolicy{failureLog: "send sim previous state load failure message failed"})
		return
	}

	if err := s.simStates.Save(ctx, meta.roomID, meta.threadID, meta.userID, state); err != nil {
		if s.logger != nil {
			s.logger.Warn("sim_state_save_failed", slog.Any("error", err))
		}

		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.errors.generation_failed"), replyPolicy{failureLog: "send sim load save failure message failed"})
		return
	}

	if s.simSessions != nil {
		if err := s.simSessions.Reset(ctx, meta.roomID, meta.threadID, meta.userID); err != nil {
			if s.logger != nil {
				s.logger.Warn("sim_session_reset_after_load_failed", slog.Any("error", err))
			}

			s.rollbackLoadedSimState(ctx, meta, previousState, hadPreviousState)
			s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.errors.session_reset_failed"), replyPolicy{failureLog: "send sim load session reset failure message failed"})
			return
		}
	}

	message := s.messages.Get("bot.sim.load.done", messageprovider.P("summary", summarizeSimState(state)))
	s.sendReplyWithPolicy(ctx, meta, message, replyPolicy{failureLog: "send sim load done message failed"})
}

func (s *Service) handleSimResetCommand(ctx context.Context, meta *messageContext, _ ParsedCommand) {
	if !s.tryAcquireUserLock(ctx, meta) {
		return
	}

	defer s.releaseUserLock(meta)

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

//nolint:funlen,gocognit,gocyclo,maintidx,nlreturn,wsl_v5 // The orchestration is intentionally linear and explicit.
func (s *Service) runSimulationPipeline(ctx context.Context, meta *messageContext, promptText string) {
	if s.simStates == nil || s.simSessions == nil {
		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.errors.generation_failed"), replyPolicy{failureLog: "send sim unavailable message failed"})
		return
	}

	if err := s.guard.EnsureSafeFrom(promptText, "user_prompt"); err != nil {
		s.handleGuardFailure(ctx, meta, err)
		return
	}

	state, hasState, err := s.simStates.Load(ctx, meta.roomID, meta.threadID, meta.userID)
	if err != nil {
		if s.logger != nil {
			s.logger.Warn("sim_state_load_failed", slog.Any("error", err))
		}

		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.errors.generation_failed"), replyPolicy{failureLog: "send sim state load failure message failed"})
		return
	}

	if hasState && !s.guardSimState(ctx, meta, state) {
		return
	}

	if hasState && state.Session.Terminal {
		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.sim.terminal.done"), replyPolicy{failureLog: "send sim terminal message failed"})
		return
	}

	sess, err := s.simSessions.Load(ctx, meta.roomID, meta.threadID, meta.userID)
	if err != nil {
		if s.logger != nil {
			s.logger.Warn("sim_session_load_failed", slog.Any("error", err))
		}

		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.errors.generation_failed"), replyPolicy{failureLog: "send sim session load failure message failed"})
		return
	}

	normalizedPrompt := normalizeSimPrompt(promptText, hasState)
	composer := newSimPromptComposer(s.prompts, s.guard, s.logger)
	messages, err := composer.Compose(state, sess, normalizedPrompt)
	if err != nil {
		s.handleSimComposeError(ctx, meta, err)
		return
	}

	generationCtx, cancel := s.newGenerationContext(ctx)
	defer cancel()

	narrative, err := s.generator.Complete(generationCtx, cliproxy.CompletionRequest{
		Messages:       messages,
		CacheKey:       promptCacheKey(meta) + ":sim:narrative",
		AllowWebSearch: false,
	})
	if err != nil {
		s.handleGenerationError(ctx, meta, normalizedPrompt, err)
		return
	}

	if err := validateGeneratedAnswer(narrative); err != nil {
		s.handleAnswerBlocked(ctx, meta, err)
		return
	}

	appendCtx, appendCancel := s.newSessionAppendContext(ctx)
	defer appendCancel()

	nextState, ok := s.generateSimulationStateUpdate(generationCtx, meta, state, normalizedPrompt, narrative)
	stateUpdated := false
	stateUpdateFailed := !ok
	if ok {
		if err := s.persistSimulationState(appendCtx, meta, &nextState); err != nil {
			stateUpdateFailed = true
		} else {
			stateUpdated = true
		}
	}

	replyText := narrative
	if stateUpdated && shouldRecommendSimSave(nextState) {
		replyText = narrative + "\n\n" + s.messages.Get("bot.sim.save.recommended")
	}

	if stateUpdateFailed {
		replyText = replyText + "\n\n" + s.messages.Get("bot.sim.errors.state_update_failed")
	}

	if !s.sendAnswer(ctx, meta, replyText) {
		if stateUpdated {
			s.rollbackLoadedSimState(appendCtx, meta, state, hasState)
		}

		return
	}

	if err := s.simSessions.AppendTurnPair(appendCtx, meta.roomID, meta.threadID, meta.userID, normalizedPrompt, narrative); err != nil && s.logger != nil {
		s.logger.Warn("sim_session_append_failed", slog.Any("error", err))
	}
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

	var next simstate.SimState
	if err := jsonx.Unmarshal([]byte(output), &next); err != nil {
		if s.logger != nil {
			s.logger.Warn("sim_state_update_parse_failed", slog.Any("error", err))
		}

		return simstate.SimState{}, false
	}

	return hydrateSimulationState(prev, next), true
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
