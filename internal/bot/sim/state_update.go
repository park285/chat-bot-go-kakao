package sim

import (
	"context"
	"errors"
	"fmt"
	"log/slog"
	"strings"

	json "github.com/park285/shared-go/pkg/json"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/simstate"
)

func (s Controller) guardSimState(ctx context.Context, meta *messageContext, state *simstate.SimState) bool {
	if err := s.validateSimState(state); err != nil {
		s.handleSimComposeError(ctx, meta, err)

		return false
	}

	return true
}

func (s Controller) validateSimState(state *simstate.SimState) error {
	composer := newSimPromptComposer(s.Deps.Prompts, s.Deps.Guard, s.Deps.Logger)
	if _, err := composer.renderStateBlock(state); err != nil {
		return fmt.Errorf("render sim state block: %w", err)
	}

	raw, err := json.Marshal(state)
	if err != nil {
		return fmt.Errorf("marshal sim state: %w", err)
	}

	if err := s.Deps.Guard.EnsureSafeFrom(string(raw), "sim_state"); err != nil {
		return fmt.Errorf("validate sim state json: %w", err)
	}

	return nil
}

func (s Controller) persistSimulationState(ctx context.Context, meta *messageContext, state *simstate.SimState) error {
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
	var validationErr *promptValidationError

	if errors.As(err, &validationErr) {
		return validationErr.cause
	}

	return err
}

func (s Controller) generateSimulationStateUpdate(ctx context.Context, meta *messageContext, prev *simstate.SimState, promptText, narrative string) (simstate.SimState, bool) {
	userPrompt, ok := s.buildSimStateUpdatePrompt(prev, promptText, narrative)
	if !ok {
		return simstate.SimState{}, false
	}

	baseInvariant, err := s.Deps.Prompts.Static("sim.system")
	if err != nil {
		if s.Deps.Logger != nil {
			s.Deps.Logger.Warn("sim_state_update_invariant_load_failed", slog.Any("error", err))
		}

		return simstate.SimState{}, false
	}

	stateInvariant, err := s.Deps.Prompts.Static("sim.state_update.system")
	if err != nil {
		if s.Deps.Logger != nil {
			s.Deps.Logger.Warn("sim_state_update_system_load_failed", slog.Any("error", err))
		}

		return simstate.SimState{}, false
	}

	developerPrompt, err := s.Deps.Prompts.Static("sim.state_update.developer")
	if err != nil {
		if s.Deps.Logger != nil {
			s.Deps.Logger.Warn("sim_state_update_developer_load_failed", slog.Any("error", err))
		}

		return simstate.SimState{}, false
	}

	output, err := s.Deps.Generator.Complete(ctx, &cliproxy.CompletionRequest{
		Messages: []cliproxy.Message{
			{Role: messageRoleSystem, Content: strings.TrimSpace(baseInvariant) + "\n" + strings.TrimSpace(stateInvariant)},
			{Role: messageRoleDeveloper, Content: strings.TrimSpace(developerPrompt)},
			{Role: messageRoleUser, Content: strings.TrimSpace(userPrompt)},
		},
		CacheKey:       s.Deps.Runtime.PromptCacheKey(meta) + ":sim:state-update",
		AllowWebSearch: false,
	})
	if err != nil {
		if s.Deps.Logger != nil {
			s.Deps.Logger.Warn("sim_state_update_generation_failed", slog.Any("error", err))
		}

		return simstate.SimState{}, false
	}

	next, err := parseSimulationStateUpdate(output.Text)
	if err != nil {
		if s.Deps.Logger != nil {
			s.Deps.Logger.Warn("sim_state_update_parse_failed", slog.Any("error", err))
		}

		return simstate.SimState{}, false
	}

	return hydrateSimulationState(prev, &next), true
}

func (s Controller) buildSimStateUpdatePrompt(prev *simstate.SimState, promptText, narrative string) (string, bool) {
	stateRaw, err := json.Marshal(prev)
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
