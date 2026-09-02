package sim

import (
	"errors"
	"fmt"
	"log/slog"
	"strings"
	"time"

	promptguard "github.com/park285/shared-go/v2/pkg/promptguard"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/prompt"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
	"github.com/kapu/chat-bot-go-kakao/internal/simstate"
)

type simPromptComposer struct {
	prompts                  *prompt.Store
	guard                    PromptGuard
	logger                   *slog.Logger
	structuredOutputsEnabled bool
	now                      func() time.Time
}

func newSimPromptComposer(prompts *prompt.Store, guard PromptGuard, logger *slog.Logger, now func() time.Time) *simPromptComposer {
	return &simPromptComposer{prompts: prompts, guard: guard, logger: logger, now: now}
}

func newStructuredSimPromptComposer(prompts *prompt.Store, guard PromptGuard, logger *slog.Logger, now func() time.Time) *simPromptComposer {
	return &simPromptComposer{
		prompts:                  prompts,
		guard:                    guard,
		logger:                   logger,
		structuredOutputsEnabled: true,
		now:                      now,
	}
}

func (c *simPromptComposer) Compose(state *simstate.SimState, sess session.Session, promptText string) ([]cliproxy.Message, error) {
	filteredSession, err := c.filterSessionContext(sess)
	if err != nil {
		return nil, &promptValidationError{cause: fmt.Errorf("validate simulation session context: %w", err)}
	}

	sess = filteredSession

	if c.structuredOutputsEnabled {
		messages, composeErr := c.composeStructured(state, sess, promptText)
		if composeErr != nil {
			return nil, fmt.Errorf("build structured sim prompt messages: %w", composeErr)
		}

		return messages, nil
	}

	systemPrompt, err := c.prompts.Static("sim.system")
	if err != nil {
		return nil, fmt.Errorf("load sim system prompt: %w", err)
	}

	developerPrompt, err := c.prompts.Static("sim.developer")
	if err != nil {
		return nil, fmt.Errorf("load sim developer prompt: %w", err)
	}

	finalOutputRules, err := c.prompts.Static("sim.final_output_rules")
	if err != nil {
		return nil, fmt.Errorf("load sim final output rules: %w", err)
	}

	timeContext, err := c.prompts.Render("sim.time_context", map[string]string{
		"currentTime": c.currentTime().Format(time.TimeOnly),
	})
	if err != nil {
		return nil, fmt.Errorf("render sim time context: %w", err)
	}

	stateBlock, err := c.renderStateBlock(state)
	if err != nil {
		return nil, fmt.Errorf("render sim state block: %w", err)
	}

	messages := make([]cliproxy.Message, 0, 5+len(sess.Turns)+1)

	messages = append(messages,
		cliproxy.Message{Role: messageRoleSystem, Content: strings.TrimSpace(systemPrompt)},
		cliproxy.Message{Role: messageRoleDeveloper, Content: strings.TrimSpace(developerPrompt)},
		cliproxy.Message{Role: messageRoleDeveloper, Content: strings.TrimSpace(finalOutputRules)},
		cliproxy.Message{Role: messageRoleUser, Content: strings.TrimSpace(timeContext)},
		cliproxy.Message{Role: messageRoleUser, Content: stateBlock},
	)

	messages = append(messages, session.ContextMessages(sess, "simulation session memory")...)
	messages = append(messages, cliproxy.Message{Role: messageRoleUser, Content: promptText})

	if err := c.validatePromptBundle(messages); err != nil {
		return nil, &promptValidationError{cause: err}
	}

	return messages, nil
}

func (c *simPromptComposer) filterSessionContext(sess session.Session) (session.Session, error) {
	filtered := sess

	filtered.Turns = make([]session.Turn, 0, len(sess.Turns))

	rejected := 0

	keep := func(text string) (bool, error) {
		if strings.TrimSpace(text) == "" {
			return false, nil
		}

		err := checkSimGuard(c.guard, text, promptguard.SourceSessionContext, promptguard.EnforcementPersistent)
		if err == nil {
			return true, nil
		}

		blocked, unavailable := classifySimGuardError(err)
		if unavailable {
			return false, promptguard.ErrGuardUnavailable
		}

		if blocked {
			rejected++
		}

		return false, nil
	}

	if strings.TrimSpace(sess.Summary) != "" {
		allowed, err := keep(sess.Summary)
		if err != nil {
			return session.Session{}, fmt.Errorf("filter simulation session summary: %w", err)
		}

		if allowed {
			filtered.Summary = sess.Summary
		} else {
			filtered.Summary = ""
		}
	}

	for _, turn := range sess.Turns {
		allowed, err := keep(turn.Content)
		if err != nil {
			return session.Session{}, fmt.Errorf("filter simulation session turn: %w", err)
		}

		if allowed {
			filtered.Turns = append(filtered.Turns, turn)
		}
	}

	if rejected > 0 && c.logger != nil {
		c.logger.Warn("simulation_session_context_excluded", slog.Int("guard_rejected", rejected))
	}

	return filtered, nil
}

func (c *simPromptComposer) composeStructured(state *simstate.SimState, sess session.Session, promptText string) ([]cliproxy.Message, error) {
	baseInvariant, err := c.prompts.Static("sim.system")
	if err != nil {
		return nil, fmt.Errorf("load sim invariant prompt: %w", err)
	}

	structuredInvariant, err := c.prompts.Static("sim.structured.system")
	if err != nil {
		return nil, fmt.Errorf("load sim structured invariant prompt: %w", err)
	}

	developerPrompt, err := c.prompts.Static("sim.developer")
	if err != nil {
		return nil, fmt.Errorf("load sim developer prompt: %w", err)
	}

	finalOutputRules, err := c.prompts.Static("sim.final_output_rules")
	if err != nil {
		return nil, fmt.Errorf("load sim final output rules: %w", err)
	}

	timeContext, err := c.prompts.Render("sim.structured.time_context", map[string]string{
		"currentTime": c.currentTime().Format(time.TimeOnly),
	})
	if err != nil {
		return nil, fmt.Errorf("render sim structured time context: %w", err)
	}

	stateBlock, err := c.renderStateBlock(state)
	if err != nil {
		return nil, fmt.Errorf("render sim state block: %w", err)
	}

	messages := make([]cliproxy.Message, 0, 5+len(sess.Turns)+1)

	messages = append(messages,
		cliproxy.Message{Role: messageRoleSystem, Content: strings.TrimSpace(baseInvariant) + "\n" + strings.TrimSpace(structuredInvariant)},
		cliproxy.Message{Role: messageRoleDeveloper, Content: strings.TrimSpace(developerPrompt)},
		cliproxy.Message{Role: messageRoleDeveloper, Content: strings.TrimSpace(finalOutputRules)},
		cliproxy.Message{Role: messageRoleUser, Content: strings.TrimSpace(timeContext)},
		cliproxy.Message{Role: messageRoleUser, Content: stateBlock},
	)

	messages = append(messages, session.ContextMessages(sess, "simulation session memory")...)
	messages = append(messages, cliproxy.Message{Role: messageRoleUser, Content: promptText})

	if err := c.validatePromptBundle(messages); err != nil {
		return nil, &promptValidationError{cause: err}
	}

	return messages, nil
}

func (c *simPromptComposer) renderStateBlock(state *simstate.SimState) (string, error) {
	header, err := c.prompts.Static("sim.state.header")
	if err != nil {
		return "", fmt.Errorf("load sim state header: %w", err)
	}

	lines := []string{strings.TrimSpace(header)}

	for _, item := range []struct {
		label string
		value string
	}{
		{label: "turn", value: fmt.Sprintf("%d", state.Session.Turn)},
		{label: "location", value: state.World.LocationName},
		{label: "time", value: state.World.TimeText},
		{label: "weather", value: state.World.Weather},
		{label: "protagonist", value: state.Protagonist.Name},
		{label: "class", value: state.Protagonist.Class},
		{label: "livelihood", value: state.Protagonist.Livelihood},
		{label: "age", value: state.Protagonist.Age},
		{label: "native_language", value: state.Protagonist.NativeLanguage},
		{label: "skills", value: state.Protagonist.Skills},
		{label: "limits", value: state.Protagonist.Limits},
		{label: "progress", value: state.World.Progress},
		{label: "hope", value: state.Narrative.Hope},
		{label: "critical_state", value: state.Narrative.CriticalState},
		{label: "summary", value: strings.Join(state.Narrative.Summary, ", ")},
		{label: "inventory", value: strings.Join(state.Narrative.Inventory, ", ")},
		{label: "open_threads", value: strings.Join(state.Narrative.OpenThreads, ", ")},
		{label: "flags", value: joinFlagPairs(state.Narrative.Flags)},
	} {
		if strings.TrimSpace(item.value) == "" {
			continue
		}

		rendered, err := c.prompts.Render("sim.state.item", map[string]string{
			"label": item.label,
			"value": item.value,
		})
		if err != nil {
			return "", fmt.Errorf("render sim state item: %w", err)
		}

		lines = append(lines, strings.TrimSpace(rendered))
	}

	block := strings.Join(lines, "\n")
	if err := checkSimGuard(c.guard, block, promptguard.SourceSimulationState, promptguard.EnforcementPersistent); err != nil {
		return "", &promptValidationError{cause: fmt.Errorf("validate sim state block: %w", err)}
	}

	return block, nil
}

func joinFlagPairs(flags map[string]string) string {
	if len(flags) == 0 {
		return ""
	}

	parts := make([]string, 0, len(flags))
	for key, value := range flags {
		parts = append(parts, key+"="+value)
	}

	return strings.Join(parts, ", ")
}

func (c *simPromptComposer) validatePromptBundle(messages []cliproxy.Message) error {
	parts := make([]string, 0, len(messages))
	seenInvariant := false
	seenDeveloper := false
	seenData := false

	for i, message := range messages {
		role := strings.ToLower(strings.TrimSpace(message.Role))
		switch role {
		case messageRoleSystem:
			if seenDeveloper || seenData {
				return fmt.Errorf("validate sim prompt bundle: invariant message at index %d appears after developer or data", i)
			}

			seenInvariant = true

			continue
		case messageRoleDeveloper:
			if !seenInvariant {
				return fmt.Errorf("validate sim prompt bundle: developer message at index %d appears before invariant", i)
			}

			if seenData {
				return fmt.Errorf("validate sim prompt bundle: developer message at index %d appears after data", i)
			}

			seenDeveloper = true

			continue
		case messageRoleAssistant:
			if !seenDeveloper {
				return fmt.Errorf("validate sim prompt bundle: data message at index %d appears before developer", i)
			}

			seenData = true
		default:
			if !seenDeveloper {
				return fmt.Errorf("validate sim prompt bundle: data message at index %d appears before developer", i)
			}

			seenData = true
		}

		if trimmed := strings.TrimSpace(message.Content); trimmed != "" {
			parts = append(parts, trimmed)
		}
	}

	if !seenInvariant {
		return errors.New("validate sim prompt bundle: missing invariant prefix")
	}

	if !seenDeveloper {
		return errors.New("validate sim prompt bundle: missing developer prefix")
	}

	if len(parts) == 0 {
		return nil
	}

	if err := checkSimGuard(c.guard, strings.Join(parts, "\n\n"), promptguard.SourcePromptBundle, promptguard.EnforcementInteractive); err != nil {
		return fmt.Errorf("validate sim prompt bundle: %w", err)
	}

	return nil
}

func (c *simPromptComposer) currentTime() time.Time {
	if c.now != nil {
		return c.now()
	}

	return time.Now().In(types.KSTZone)
}
