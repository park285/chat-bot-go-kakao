package bot

import (
	"context"
	"errors"
	"fmt"
	"log/slog"
	"strings"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/cliproxy"
	jsonx "github.com/kapu/chat-bot-go-kakao/internal/json"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
	"github.com/kapu/chat-bot-go-kakao/internal/simstate"
)

const (
	narrativeFlagEnabledValue = "true"
	simCheckpointInterval     = 20
)

var errSimCheckpointSessionReset = errors.New("simulation checkpoint session reset failed")

func (s simController) compactSimulation(ctx context.Context, meta *messageContext, state *simstate.SimState, reason string) (*simstate.Checkpoint, error) {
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

func (s simController) renderSimCompactionPrompt(ctx context.Context, meta *messageContext, state *simstate.SimState, reason string) (string, error) {
	sess := session.Session{}

	if s.simSessions != nil {
		loadedSession, err := s.simSessions.Load(ctx, meta.roomID, meta.sessionThreadKey(), meta.userID)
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

func (s simController) parseCompactedSimulationState(output string, previous *simstate.SimState) (*simstate.SimState, error) {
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

func (s simController) applyCheckpointState(ctx context.Context, meta *messageContext, previousState *simstate.SimState, hadPreviousState bool, checkpoint *simstate.Checkpoint, persistCheckpoint bool) error {
	storeCtx, cancel := s.newSessionAppendContext(ctx)
	defer cancel()

	if persistCheckpoint {
		if s.simCheckpoints == nil {
			return errors.New("simulation checkpoint store unavailable")
		}

		if err := s.simCheckpoints.SaveCheckpoint(storeCtx, meta.roomID, meta.sessionThreadKey(), meta.userID, *checkpoint); err != nil {
			return fmt.Errorf("save sim checkpoint: %w", err)
		}
	}

	if s.simStates == nil {
		return errors.New("simulation state store unavailable")
	}

	if err := s.simStates.Save(storeCtx, meta.roomID, meta.sessionThreadKey(), meta.userID, checkpoint.State); err != nil {
		return fmt.Errorf("save sim checkpoint state: %w", err)
	}

	if s.simSessions != nil {
		if err := s.simSessions.Reset(storeCtx, meta.roomID, meta.sessionThreadKey(), meta.userID); err != nil {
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

type autoCheckpointResult struct {
	state     simstate.SimState
	compacted bool
}

func (s simController) maybeAutoCheckpointBeforeTurn(ctx context.Context, meta *messageContext, state *simstate.SimState, hasState bool) (autoCheckpointResult, error) {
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

func (s simController) rollbackLoadedSimState(ctx context.Context, meta *messageContext, previousState *simstate.SimState, hadPreviousState bool) {
	if hadPreviousState {
		if err := s.simStates.Save(ctx, meta.roomID, meta.sessionThreadKey(), meta.userID, *previousState); err != nil && s.logger != nil {
			s.logger.Warn("sim_state_rollback_failed", slog.Any("error", err))
		}

		return
	}

	if err := s.simStates.Reset(ctx, meta.roomID, meta.sessionThreadKey(), meta.userID); err != nil && s.logger != nil {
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
