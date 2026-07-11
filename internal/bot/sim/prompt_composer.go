package sim

import (
	"errors"
	"fmt"
	"log/slog"
	"strings"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/prompt"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
	"github.com/kapu/chat-bot-go-kakao/internal/simstate"
)

type simPromptComposer struct {
	prompts                  *prompt.Store
	guard                    PromptGuard
	logger                   *slog.Logger
	structuredOutputsEnabled bool
}

func newSimPromptComposer(prompts *prompt.Store, guard PromptGuard, logger *slog.Logger) *simPromptComposer {
	return &simPromptComposer{prompts: prompts, guard: guard, logger: logger}
}

func newStructuredSimPromptComposer(prompts *prompt.Store, guard PromptGuard, logger *slog.Logger) *simPromptComposer {
	return &simPromptComposer{
		prompts:                  prompts,
		guard:                    guard,
		logger:                   logger,
		structuredOutputsEnabled: true,
	}
}

func (c *simPromptComposer) Compose(state *simstate.SimState, sess session.Session, promptText string) ([]cliproxy.Message, error) {
	if c.structuredOutputsEnabled {
		messages, err := c.composeStructured(state, sess, promptText)
		if err != nil {
			return nil, fmt.Errorf("build structured sim prompt messages: %w", err)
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
		"currentTime": currentTimeInKSTNow().Format(time.TimeOnly),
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

	messages = append(messages, sessionTurnMessages(sess)...)
	messages = append(messages, cliproxy.Message{Role: messageRoleUser, Content: promptText})

	if err := c.validatePromptBundle(messages); err != nil {
		return nil, &promptValidationError{cause: err}
	}

	return messages, nil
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
		"currentTime": currentTimeInKSTNow().Format(time.TimeOnly),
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

	messages = append(messages, sessionTurnMessages(sess)...)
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
	if err := c.guard.EnsureSafeFrom(block, "sim_state"); err != nil {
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
		case "assistant":
			if !seenDeveloper {
				return fmt.Errorf("validate sim prompt bundle: data message at index %d appears before developer", i)
			}

			seenData = true

			continue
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

	if err := c.guard.EnsureSafeFrom(strings.Join(parts, "\n\n"), "sim_bundle"); err != nil {
		return fmt.Errorf("validate sim prompt bundle: %w", err)
	}

	return nil
}
