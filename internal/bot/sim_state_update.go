package bot

import (
	"context"
	"errors"
	"fmt"
	"log/slog"
	"strings"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/cliproxy"
	jsonx "github.com/kapu/chat-bot-go-kakao/internal/json"
	"github.com/kapu/chat-bot-go-kakao/internal/simstate"
)

func (s simController) guardSimState(ctx context.Context, meta *messageContext, state *simstate.SimState) bool {
	if err := s.validateSimState(state); err != nil {
		s.handleSimComposeError(ctx, meta, err)

		return false
	}

	return true
}

func (s simController) validateSimState(state *simstate.SimState) error {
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

func (s simController) persistSimulationState(ctx context.Context, meta *messageContext, state *simstate.SimState) error {
	if err := s.validateSimState(state); err != nil {
		if s.logger != nil {
			s.logger.Warn("sim_state_update_validation_failed", slog.Any("error", unwrapSimStateValidationError(err)))
		}

		return fmt.Errorf("validate sim state update: %w", err)
	}

	if err := s.simStates.Save(ctx, meta.roomID, meta.sessionThreadKey(), meta.userID, *state); err != nil {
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

func (s simController) generateSimulationStateUpdate(ctx context.Context, meta *messageContext, prev *simstate.SimState, promptText, narrative string) (simstate.SimState, bool) {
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

func (s simController) buildSimStateUpdatePrompt(prev *simstate.SimState, promptText, narrative string) (string, bool) {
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
