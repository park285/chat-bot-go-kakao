package promptcomposer

import (
	"errors"
	"fmt"
	"log/slog"
	"slices"
	"strings"
	"sync"
	"time"

	promptguard "github.com/park285/shared-go/v2/pkg/promptguard"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/persona"
	bottypes "github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/prompt"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

type Guard interface {
	Check(req promptguard.CheckRequest) (promptguard.Evaluation, error)
}

type Composer struct {
	prompts                  *prompt.Store
	userTemplates            *prompt.UserTemplateStore
	guard                    Guard
	logger                   *slog.Logger
	personaDeveloper         *persona.DeveloperParts
	skillDeveloper           string
	structuredOutputsEnabled bool
}

var (
	currentTimeInKSTMu sync.RWMutex
	currentTimeInKST   = func() time.Time { return time.Now().In(bottypes.KSTZone) }
)

const (
	messageRoleSystem       = "system"
	messageRoleDeveloper    = "developer"
	messageRoleUser         = "user"
	messageRoleAssistant    = "assistant"
	promptTimeContextLayout = "2006-01-02 15:04"
)

func NewComposer(prompts *prompt.Store, userTemplates *prompt.UserTemplateStore, guard Guard, logger *slog.Logger) *Composer {
	return &Composer{prompts: prompts, userTemplates: userTemplates, guard: guard, logger: logger}
}

func NewStructuredComposer(prompts *prompt.Store, userTemplates *prompt.UserTemplateStore, guard Guard, logger *slog.Logger) *Composer {
	return &Composer{
		prompts:                  prompts,
		userTemplates:            userTemplates,
		guard:                    guard,
		logger:                   logger,
		structuredOutputsEnabled: true,
	}
}

func (c *Composer) WithPersonaDeveloper(parts persona.DeveloperParts) *Composer {
	if parts == (persona.DeveloperParts{}) {
		return c
	}

	c.personaDeveloper = &parts

	return c
}

func (c *Composer) WithSkillDeveloper(text string) *Composer {
	c.skillDeveloper = strings.TrimSpace(text)

	return c
}

func CurrentTimeInKSTNow() time.Time {
	currentTimeInKSTMu.RLock()
	defer currentTimeInKSTMu.RUnlock()

	return currentTimeInKST()
}

func (c *Composer) Compose(
	sess session.Session,
	promptText string,
) ([]cliproxy.Message, error) {
	sess = c.filterSafeSession(sess)

	messages, err := c.buildMessages(sess, promptText)
	if err != nil {
		return nil, fmt.Errorf("build prompt messages: %w", err)
	}

	if err := c.validatePromptBundle(messages); err != nil {
		return nil, &ValidationError{cause: err}
	}

	return messages, nil
}

func (c *Composer) buildMessages(
	sess session.Session,
	promptText string,
) ([]cliproxy.Message, error) {
	if c.structuredOutputsEnabled {
		messages, err := c.buildStructuredMessages(sess, promptText)
		if err != nil {
			return nil, fmt.Errorf("build structured prompt messages: %w", err)
		}

		return messages, nil
	}

	systemPrompt, err := c.prompts.Static("bot.system")
	if err != nil {
		return nil, fmt.Errorf("load bot system prompt: %w", err)
	}

	developerParts, err := c.loadDeveloperParts("bot.developer")
	if err != nil {
		return nil, fmt.Errorf("load bot developer prompt: %w", err)
	}

	messages := []cliproxy.Message{
		{Role: messageRoleSystem, Content: strings.TrimSpace(systemPrompt)},
		{Role: messageRoleDeveloper, Content: strings.TrimSpace(developerParts.Shared)},
	}

	finalOutputRules, err := c.prompts.Static("bot.final_output_rules")
	if err != nil {
		return nil, fmt.Errorf("load bot final output rules: %w", err)
	}

	messages = append(messages, cliproxy.Message{Role: messageRoleDeveloper, Content: strings.TrimSpace(finalOutputRules)})

	messages, err = c.appendAnswerGuidance(messages)
	if err != nil {
		return nil, fmt.Errorf("append answer guidance: %w", err)
	}

	messages = c.appendCachedDeveloperPrompts(messages, developerParts.Identity)

	messages = appendSessionContextMessages(messages, sess)

	timeContext, err := c.buildTimeContextUserMessage("bot.time_context")
	if err != nil {
		return nil, fmt.Errorf("build bot time context message: %w", err)
	}

	messages = append(messages, timeContext)

	userMessage, err := c.buildAskUserMessage(promptText)
	if err != nil {
		return nil, fmt.Errorf("build ask user message: %w", err)
	}

	messages = append(messages, userMessage)

	return messages, nil
}

func (c *Composer) buildStructuredMessages(
	sess session.Session,
	promptText string,
) ([]cliproxy.Message, error) {
	baseInvariant, err := c.prompts.Static("bot.system")
	if err != nil {
		return nil, fmt.Errorf("load bot invariant prompt: %w", err)
	}

	structuredInvariant, err := c.prompts.Static("bot.structured.system")
	if err != nil {
		return nil, fmt.Errorf("load bot structured invariant prompt: %w", err)
	}

	developerParts, err := c.loadDeveloperParts("bot.structured.developer")
	if err != nil {
		return nil, fmt.Errorf("load bot structured developer prompt: %w", err)
	}

	messages := []cliproxy.Message{
		{Role: messageRoleSystem, Content: strings.TrimSpace(baseInvariant) + "\n" + strings.TrimSpace(structuredInvariant)},
		{Role: messageRoleDeveloper, Content: strings.TrimSpace(developerParts.Shared)},
	}

	finalOutputRules, err := c.prompts.Static("bot.final_output_rules")
	if err != nil {
		return nil, fmt.Errorf("load bot final output rules: %w", err)
	}

	messages = append(messages, cliproxy.Message{Role: messageRoleDeveloper, Content: strings.TrimSpace(finalOutputRules)})

	messages, err = c.appendAnswerGuidance(messages)
	if err != nil {
		return nil, fmt.Errorf("append answer guidance: %w", err)
	}

	messages = c.appendCachedDeveloperPrompts(messages, developerParts.Identity)

	messages = appendSessionContextMessages(messages, sess)

	timeContext, err := c.buildTimeContextUserMessage("bot.structured.time_context")
	if err != nil {
		return nil, fmt.Errorf("build bot structured time context message: %w", err)
	}

	messages = append(messages, timeContext)

	userMessage, err := c.buildAskUserMessage(promptText)
	if err != nil {
		return nil, fmt.Errorf("build ask user message: %w", err)
	}

	messages = append(messages, userMessage)

	return messages, nil
}

func (c *Composer) appendCachedDeveloperPrompts(messages []cliproxy.Message, identity string) []cliproxy.Message {
	messages[len(messages)-1].CacheBreakpoint = true

	if c.skillDeveloper != "" {
		messages = append(messages, cliproxy.Message{
			Role:            messageRoleDeveloper,
			Content:         c.skillDeveloper,
			CacheBreakpoint: true,
		})
	}

	return append(messages, cliproxy.Message{
		Role:            messageRoleDeveloper,
		Content:         strings.TrimSpace(identity),
		CacheBreakpoint: true,
	})
}

func appendSessionContextMessages(messages []cliproxy.Message, sess session.Session) []cliproxy.Message {
	sessionMessages := session.ContextMessages(sess, "session memory")

	for i, message := range slices.Backward(sessionMessages) {
		if message.Role == messageRoleAssistant {
			continue
		}

		sessionMessages[i].CacheBreakpoint = true

		break
	}

	return append(messages, sessionMessages...)
}

func (c *Composer) loadDeveloperParts(key string) (persona.DeveloperParts, error) {
	developerPrompt, err := c.prompts.Static(key)
	if err != nil {
		return persona.DeveloperParts{}, fmt.Errorf("load default developer prompt %q: %w", key, err)
	}

	defaultParts, err := persona.ParseDeveloperParts(developerPrompt)
	if err != nil {
		return persona.DeveloperParts{}, fmt.Errorf("parse default developer prompt %q: %w", key, err)
	}

	if c.personaDeveloper == nil {
		return defaultParts, nil
	}

	override := *c.personaDeveloper
	if strings.TrimSpace(override.Identity) == "" {
		return persona.DeveloperParts{}, errors.New("persona developer identity is blank")
	}

	if strings.TrimSpace(override.Shared) == "" {
		return persona.DeveloperParts{}, errors.New("persona developer shared prompt is blank")
	}

	if override.Shared != defaultParts.Shared {
		return persona.DeveloperParts{}, errors.New("persona developer shared prompt does not match the default")
	}

	return override, nil
}

func (c *Composer) buildTimeContextUserMessage(key string) (cliproxy.Message, error) {
	timeContext, err := c.prompts.Render(key, map[string]string{
		"currentTime": CurrentTimeInKSTNow().Format(promptTimeContextLayout),
	})
	if err != nil {
		return cliproxy.Message{}, fmt.Errorf("render %s: %w", key, err)
	}

	return cliproxy.Message{Role: messageRoleUser, Content: strings.TrimSpace(timeContext)}, nil
}

func (c *Composer) buildAskUserMessage(promptText string) (cliproxy.Message, error) {
	content := strings.TrimSpace(promptText)

	return cliproxy.Message{Role: messageRoleUser, Content: content}, nil
}
