package sim

import (
	"context"
	jsonv2 "encoding/json/v2"
	"errors"
	"fmt"
	"log/slog"
	"strings"

	promptguard "github.com/park285/shared-go/v2/pkg/promptguard"

	generationprotect "github.com/kapu/chat-bot-go-kakao/internal/bot/generationprotect"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/analytics"
	"github.com/kapu/chat-bot-go-kakao/internal/simstate"
)

func (s Controller) guardSimState(ctx context.Context, meta *types.MessageContext, state *simstate.SimState) bool {
	if err := s.validateSimState(state); err != nil {
		s.Deps.Runtime.HandleGuardFailure(ctx, meta, err)

		return false
	}

	return true
}

func (s Controller) validateSimState(state *simstate.SimState) error {
	if err := validateSimStateWithGuard(s.Deps.Guard, state); err != nil {
		return fmt.Errorf("validate simulation state: %w", err)
	}

	return nil
}

func validateSimStateWithGuard(guard PromptGuard, state *simstate.SimState) error {
	if state == nil {
		return errors.New("simulation state is nil")
	}

	raw, err := jsonv2.Marshal(state)
	if err != nil {
		return fmt.Errorf("marshal sim state: %w", err)
	}

	if err := checkSimGuard(guard, string(raw), promptguard.SourceSimulationState, promptguard.EnforcementPersistent); err != nil {
		return fmt.Errorf("validate sim state json: %w", err)
	}

	return nil
}

func validateSimCheckpoint(guard PromptGuard, checkpoint *simstate.Checkpoint) error {
	if checkpoint == nil {
		return errors.New("simulation checkpoint is nil")
	}

	raw, err := jsonv2.Marshal(checkpoint)
	if err != nil {
		return fmt.Errorf("marshal sim checkpoint: %w", err)
	}

	if err := checkSimGuard(guard, string(raw), promptguard.SourceSimulationState, promptguard.EnforcementPersistent); err != nil {
		return fmt.Errorf("validate sim checkpoint json: %w", err)
	}

	return nil
}

func (s Controller) persistSimulationState(ctx context.Context, meta *types.MessageContext, state *simstate.SimState) error {
	if err := s.validateSimState(state); err != nil {
		if s.Deps.Logger != nil {
			s.Deps.Logger.Warn("sim_state_update_validation_failed", slog.Any("error", unwrapSimStateValidationError(err)))
		}

		return fmt.Errorf("validate sim state update: %w", err)
	}

	if err := s.Deps.SimStates.Save(ctx, meta.RoomID, meta.SessionThreadKey(), meta.UserID, *state); err != nil {
		if s.Deps.Logger != nil {
			s.Deps.Logger.Warn("sim_state_save_failed", slog.Any("error", err))
		}

		return fmt.Errorf("save sim state update: %w", err)
	}

	return nil
}

func unwrapSimStateValidationError(err error) error {
	if validationErr, ok := errors.AsType[*promptValidationError](err); ok {
		return validationErr.cause
	}

	return err
}

func (s Controller) generateSimulationStateUpdate(ctx context.Context, meta *types.MessageContext, prev *simstate.SimState, promptText, narrative string) (simstate.SimState, bool) {
	userPrompt, ok := s.buildSimStateUpdatePrompt(prev, promptText, narrative)
	if !ok {
		return simstate.SimState{}, false
	}

	messages, failureLog, err := buildSimulationStateUpdateMessages(s.Deps.Prompts.Static, userPrompt)
	if err != nil {
		if s.Deps.Logger != nil {
			s.Deps.Logger.Warn(failureLog, slog.Any("error", err))
		}

		return simstate.SimState{}, false
	}

	next, ok := completeSimulationStateUpdate(ctx, &s.Deps, meta, messages)
	if !ok {
		return simstate.SimState{}, false
	}

	return hydrateSimulationState(prev, &next), true
}

func buildSimulationStateUpdateMessages(static func(string) (string, error), userPrompt string) ([]cliproxy.Message, string, error) {
	baseInvariant, err := static("sim.system")
	if err != nil {
		return nil, "sim_state_update_invariant_load_failed", fmt.Errorf("load simulation invariant: %w", err)
	}

	stateInvariant, err := static("sim.state_update.system")
	if err != nil {
		return nil, "sim_state_update_system_load_failed", fmt.Errorf("load simulation state-update invariant: %w", err)
	}

	developerPrompt, err := static("sim.state_update.developer")
	if err != nil {
		return nil, "sim_state_update_developer_load_failed", fmt.Errorf("load simulation state-update developer prompt: %w", err)
	}

	return []cliproxy.Message{
		{Role: messageRoleSystem, Content: strings.TrimSpace(baseInvariant) + "\n" + strings.TrimSpace(stateInvariant)},
		{Role: messageRoleDeveloper, Content: strings.TrimSpace(developerPrompt)},
		{Role: messageRoleUser, Content: strings.TrimSpace(userPrompt)},
	}, "", nil
}

func completeSimulationStateUpdate(ctx context.Context, deps *Deps, meta *types.MessageContext, messages []cliproxy.Message) (simstate.SimState, bool) {
	protection, err := generationprotect.NewGenerationProtection(messages)
	if err != nil {
		if deps.Logger != nil {
			deps.Logger.Warn("sim_state_update_protection_failed", slog.Any("error", err))
		}

		return simstate.SimState{}, false
	}

	output, err := deps.Generator.Complete(analytics.WithOperation(ctx, "context_simulation"), &cliproxy.CompletionRequest{
		Messages:       messages,
		CacheKey:       deps.Runtime.PromptCacheKey(meta) + ":sim:state-update",
		AllowWebSearch: false,
	})
	if err != nil {
		if deps.Logger != nil {
			deps.Logger.Warn("sim_state_update_generation_failed", slog.Any("error", err))
		}

		return simstate.SimState{}, false
	}

	if protectionErr := protection.Validate(output.Text); protectionErr != nil {
		if deps.Logger != nil {
			deps.Logger.Warn("sim_state_update_output_blocked", slog.Any("error", protectionErr))
		}

		return simstate.SimState{}, false
	}

	next, err := parseSimulationStateUpdate(output.Text)
	if err != nil {
		if deps.Logger != nil {
			deps.Logger.Warn("sim_state_update_parse_failed", slog.Any("error", err))
		}

		return simstate.SimState{}, false
	}

	return next, true
}

func (s Controller) buildSimStateUpdatePrompt(prev *simstate.SimState, promptText, narrative string) (string, bool) {
	stateRaw, err := jsonv2.Marshal(prev)
	if err != nil {
		if s.Deps.Logger != nil {
			s.Deps.Logger.Warn("sim_state_update_prev_marshal_failed", slog.Any("error", err))
		}

		return "", false
	}

	userPrompt, err := s.Deps.Prompts.Render("sim.state_update.user", map[string]string{
		"state":     string(stateRaw),
		"prompt":    promptText,
		"narrative": narrative,
		"answer":    narrative,
	})
	if err != nil {
		if s.Deps.Logger != nil {
			s.Deps.Logger.Warn("sim_state_update_user_render_failed", slog.Any("error", err))
		}

		return "", false
	}

	return userPrompt, true
}
