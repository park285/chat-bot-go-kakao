package sim

import (
	"context"
	jsonv2 "encoding/json/v2"
	"errors"
	"fmt"
	"log/slog"
	"strings"
	"time"

	generationprotect "github.com/kapu/chat-bot-go-kakao/internal/bot/generationprotect"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/analytics"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
	"github.com/kapu/chat-bot-go-kakao/internal/simstate"
)

const (
	narrativeFlagEnabledValue = "true"
	simCheckpointInterval     = 20
)

var errSimCheckpointSessionReset = errors.New("simulation checkpoint session reset failed")

func (s Controller) compactSimulation(ctx context.Context, meta *types.MessageContext, state *simstate.SimState, reason string) (*simstate.Checkpoint, error) {
	if err := s.validateSimState(state); err != nil {
		return nil, fmt.Errorf("validate sim state before compaction: %w", err)
	}

	baseInvariant, err := s.Deps.Prompts.Static("sim.system")
	if err != nil {
		return nil, fmt.Errorf("load sim invariant prompt: %w", err)
	}

	saveInvariant, err := s.Deps.Prompts.Static("sim.save.system")
	if err != nil {
		return nil, fmt.Errorf("load sim save invariant prompt: %w", err)
	}

	developerPrompt, err := s.Deps.Prompts.Static("sim.save.developer")
	if err != nil {
		return nil, fmt.Errorf("load sim save developer prompt: %w", err)
	}

	userPrompt, err := s.renderSimCompactionPrompt(ctx, meta, state, reason)
	if err != nil {
		return nil, fmt.Errorf("render sim compaction prompt: %w", err)
	}

	messages := buildSimulationCompactionMessages(baseInvariant, saveInvariant, developerPrompt, userPrompt)

	protection, err := generationprotect.NewGenerationProtection(messages)
	if err != nil {
		return nil, fmt.Errorf("create sim checkpoint generation protection: %w", err)
	}

	output, err := s.Deps.Generator.Complete(analytics.WithOperation(ctx, "context_simulation"), &cliproxy.CompletionRequest{
		Messages:       messages,
		CacheKey:       s.Deps.Runtime.PromptCacheKey(meta) + ":sim:save",
		AllowWebSearch: false,
	})
	if err != nil {
		return nil, fmt.Errorf("generate sim checkpoint compaction: %w", err)
	}

	if protectionErr := protection.Validate(output.Text); protectionErr != nil {
		return nil, fmt.Errorf("validate compacted sim output: %w", protectionErr)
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

func buildSimulationCompactionMessages(baseInvariant, saveInvariant, developerPrompt, userPrompt string) []cliproxy.Message {
	return []cliproxy.Message{
		{Role: messageRoleSystem, Content: strings.TrimSpace(baseInvariant) + "\n" + strings.TrimSpace(saveInvariant)},
		{Role: messageRoleDeveloper, Content: strings.TrimSpace(developerPrompt)},
		{Role: messageRoleUser, Content: strings.TrimSpace(userPrompt)},
	}
}

func (s Controller) renderSimCompactionPrompt(ctx context.Context, meta *types.MessageContext, state *simstate.SimState, reason string) (string, error) {
	sess := session.Session{}

	if s.Deps.SimSessions != nil {
		loadedSession, err := s.Deps.SimSessions.Load(ctx, meta.RoomID, meta.SessionThreadKey(), meta.UserID)
		if err != nil {
			return "", fmt.Errorf("load sim session for compaction: %w", err)
		}

		sess = loadedSession
	}

	history, err := s.loadSimulationHistory(ctx, meta)
	if err != nil {
		return "", fmt.Errorf("load sim history for compaction: %w", err)
	}

	filteredSession, rejectedSessionFields, err := filterSimCompactionSession(s.Deps.Guard, sess)
	if err != nil {
		return "", fmt.Errorf("filter sim session for compaction: %w", err)
	}

	filteredHistory, rejectedHistoryRecords, err := filterSimCompactionHistory(s.Deps.Guard, history)
	if err != nil {
		return "", fmt.Errorf("filter sim history for compaction: %w", err)
	}

	if s.Deps.Logger != nil && (rejectedSessionFields > 0 || rejectedHistoryRecords > 0) {
		s.Deps.Logger.Warn("sim_compaction_content_omitted",
			slog.Int("rejected_session_fields", rejectedSessionFields),
			slog.Int("rejected_history_records", rejectedHistoryRecords),
		)
	}

	stateRaw, err := jsonv2.Marshal(state)
	if err != nil {
		return "", fmt.Errorf("marshal sim state for compaction: %w", err)
	}

	sessionRaw, err := jsonv2.Marshal(filteredSession)
	if err != nil {
		return "", fmt.Errorf("marshal sim session for compaction: %w", err)
	}

	historyRaw, err := jsonv2.Marshal(filteredHistory)
	if err != nil {
		return "", fmt.Errorf("marshal sim history for compaction: %w", err)
	}

	userPrompt, err := s.Deps.Prompts.Render("sim.save.user", map[string]string{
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

func (s Controller) parseCompactedSimulationState(output string, previous *simstate.SimState) (*simstate.SimState, error) {
	next, err := parseSimulationStateUpdate(output)
	if err == nil {
		hydrated := hydrateCheckpointState(previous, &next)

		return &hydrated, nil
	}

	if s.Deps.SimSerializer == nil {
		return nil, fmt.Errorf("parse compacted sim state: %w", err)
	}

	imported, importErr := s.Deps.SimSerializer.Import(output)
	if importErr != nil {
		return nil, fmt.Errorf("parse compacted sim state: %w; import compacted sim state: %w", err, importErr)
	}

	hydrated := hydrateCheckpointState(previous, &imported)

	return &hydrated, nil
}

func (s Controller) applyCheckpointState(ctx context.Context, meta *types.MessageContext, previousState *simstate.SimState, hadPreviousState bool, checkpoint *simstate.Checkpoint, persistCheckpoint bool) error {
	if checkpoint == nil {
		return errors.New("simulation checkpoint is nil")
	}

	storeCtx, cancel := s.Deps.Runtime.NewSessionAppendContext(ctx)

	defer cancel()

	if persistCheckpoint {
		if s.Deps.SimCheckpoints == nil {
			return errors.New("simulation checkpoint store unavailable")
		}

		if err := validateSimCheckpoint(s.Deps.Guard, checkpoint); err != nil {
			return fmt.Errorf("validate sim checkpoint before save: %w", err)
		}

		if err := s.Deps.SimCheckpoints.SaveCheckpoint(storeCtx, meta.RoomID, meta.SessionThreadKey(), meta.UserID, *checkpoint); err != nil {
			return fmt.Errorf("save sim checkpoint: %w", err)
		}
	}

	if s.Deps.SimStates == nil {
		return errors.New("simulation state store unavailable")
	}

	if err := s.validateSimState(&checkpoint.State); err != nil {
		return fmt.Errorf("validate sim checkpoint state before save: %w", err)
	}

	if err := s.Deps.SimStates.Save(storeCtx, meta.RoomID, meta.SessionThreadKey(), meta.UserID, checkpoint.State); err != nil {
		return fmt.Errorf("save sim checkpoint state: %w", err)
	}

	if s.Deps.SimSessions != nil {
		if err := s.Deps.SimSessions.Reset(storeCtx, meta.RoomID, meta.SessionThreadKey(), meta.UserID); err != nil {
			s.rollbackLoadedSimState(storeCtx, meta, previousState, hadPreviousState)

			return fmt.Errorf("%w: %w", errSimCheckpointSessionReset, err)
		}
	}

	if err := s.appendSimulationHistory(storeCtx, meta, &simstate.TurnRecord{
		Turn:    checkpoint.SourceTurn,
		SavedAt: checkpoint.SavedAt,
		Reason:  checkpoint.Reason,
		State:   checkpoint.State,
	}); err != nil && s.Deps.Logger != nil {
		s.Deps.Logger.Warn("sim_checkpoint_history_append_failed", slog.Any("error", err))
	}

	return nil
}

type autoCheckpointResult struct {
	state     simstate.SimState
	compacted bool
}

func (s Controller) maybeAutoCheckpointBeforeTurn(ctx context.Context, meta *types.MessageContext, state *simstate.SimState, hasState bool) (autoCheckpointResult, error) {
	if !hasState || !shouldAutoCheckpointBeforeNextTurn(state) {
		return autoCheckpointResult{state: *state}, nil
	}

	if !s.Deps.Runtime.SendSimReply(ctx, meta, s.Deps.Messages.Get("bot.sim.compacting.wait"), "send_sim_compacting_wait_message_failed") {
		return autoCheckpointResult{state: *state}, errors.New("send sim compacting wait")
	}

	compactCtx, cancel := s.Deps.Runtime.NewGenerationContext(ctx, s.Deps.GenerationTimeout)
	defer cancel()

	checkpoint, compactionErr := s.compactSimulation(compactCtx, meta, state, "auto_checkpoint")
	if compactionErr != nil {
		if s.Deps.Logger != nil {
			s.Deps.Logger.Warn("sim_auto_compaction_failed", slog.Any("error", compactionErr))
		}

		s.Deps.Runtime.SendSimReply(ctx, meta, s.Deps.Messages.Get("bot.sim.compacting.failed"), "send_sim_compacting_failed_message_failed")

		return autoCheckpointResult{state: *state}, fmt.Errorf("compact sim checkpoint before turn: %w", compactionErr)
	}

	if applyErr := s.applyCheckpointState(ctx, meta, state, true, checkpoint, true); applyErr != nil {
		if s.Deps.Logger != nil {
			s.Deps.Logger.Warn("sim_auto_compaction_apply_failed", slog.Any("error", applyErr))
		}

		s.Deps.Runtime.SendSimReply(ctx, meta, s.Deps.Messages.Get("bot.sim.compacting.failed"), "send_sim_compacting_apply_failure_message_failed")

		return autoCheckpointResult{state: *state}, fmt.Errorf("apply auto sim checkpoint: %w", applyErr)
	}

	return autoCheckpointResult{state: checkpoint.State, compacted: true}, nil
}

func (s Controller) rollbackLoadedSimState(ctx context.Context, meta *types.MessageContext, previousState *simstate.SimState, hadPreviousState bool) {
	if !hadPreviousState {
		if err := s.Deps.SimStates.Reset(ctx, meta.RoomID, meta.SessionThreadKey(), meta.UserID); err != nil && s.Deps.Logger != nil {
			s.Deps.Logger.Warn("sim_state_reset_after_failed_load_failed", slog.Any("error", err))
		}

		return
	}

	if err := s.validateSimState(previousState); err != nil {
		if s.Deps.Logger != nil {
			s.Deps.Logger.Warn("sim_state_rollback_validation_failed", slog.Any("error", err))
		}

		return
	}

	if err := s.Deps.SimStates.Save(ctx, meta.RoomID, meta.SessionThreadKey(), meta.UserID, *previousState); err != nil && s.Deps.Logger != nil {
		s.Deps.Logger.Warn("sim_state_rollback_failed", slog.Any("error", err))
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
