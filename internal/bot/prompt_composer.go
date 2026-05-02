package bot

import (
	"errors"
	"fmt"
	"log/slog"
	"strings"
	"sync"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/prompt"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

type promptComposer struct {
	prompts                  *prompt.Store
	userTemplates            *prompt.UserTemplateStore
	guard                    promptGuard
	logger                   *slog.Logger
	structuredOutputsEnabled bool
}

var (
	koreaStandardTime  = time.FixedZone("KST", 9*60*60)
	currentTimeInKSTMu sync.RWMutex
	currentTimeInKST   = func() time.Time { return time.Now().In(koreaStandardTime) }
)

const (
	messageRoleSystem       = "system"
	messageRoleUser         = "user"
	promptTimeContextLayout = "15:04"
)

type promptValidationError struct {
	cause error
}

func (e *promptValidationError) Error() string { return e.cause.Error() }
func (e *promptValidationError) Unwrap() error { return e.cause }

func newPromptComposer(prompts *prompt.Store, userTemplates *prompt.UserTemplateStore, guard promptGuard, logger *slog.Logger) *promptComposer {
	return &promptComposer{prompts: prompts, userTemplates: userTemplates, guard: guard, logger: logger}
}

func newStructuredPromptComposer(prompts *prompt.Store, userTemplates *prompt.UserTemplateStore, guard promptGuard, logger *slog.Logger) *promptComposer {
	return &promptComposer{
		prompts:                  prompts,
		userTemplates:            userTemplates,
		guard:                    guard,
		logger:                   logger,
		structuredOutputsEnabled: true,
	}
}

func currentTimeInKSTNow() time.Time {
	currentTimeInKSTMu.RLock()
	defer currentTimeInKSTMu.RUnlock()

	return currentTimeInKST()
}

func (c *promptComposer) Compose(
	sess session.Session,
	memoryHits []MemoryHit,
	memories []MemoryRecord,
	promptText string,
) ([]cliproxy.Message, error) {
	memoryHits, memories = c.filterSafeMemories(memoryHits, memories)

	messages, err := c.buildMessages(sess, memoryHits, memories, promptText)
	if err != nil {
		return nil, fmt.Errorf("build prompt messages: %w", err)
	}

	if err := c.validatePromptBundle(messages); err != nil {
		return nil, &promptValidationError{cause: err}
	}

	return messages, nil
}

func (c *promptComposer) buildMessages(
	sess session.Session,
	memoryHits []MemoryHit,
	memories []MemoryRecord,
	promptText string,
) ([]cliproxy.Message, error) {
	if c.structuredOutputsEnabled {
		messages, err := c.buildStructuredMessages(sess, memoryHits, memories, promptText)
		if err != nil {
			return nil, fmt.Errorf("build structured prompt messages: %w", err)
		}

		return messages, nil
	}

	systemPrompt, err := c.prompts.Static("bot.system")
	if err != nil {
		return nil, fmt.Errorf("load bot system prompt: %w", err)
	}

	messages := []cliproxy.Message{{Role: messageRoleSystem, Content: strings.TrimSpace(systemPrompt)}}

	finalOutputRules, err := c.prompts.Static("bot.final_output_rules")
	if err != nil {
		return nil, fmt.Errorf("load bot final output rules: %w", err)
	}

	messages = append(messages, cliproxy.Message{Role: messageRoleSystem, Content: strings.TrimSpace(finalOutputRules)})

	messages, err = c.appendAnswerGuidance(messages)
	if err != nil {
		return nil, fmt.Errorf("append answer guidance: %w", err)
	}

	messages, err = c.appendRenderedPromptContext(messages, memoryHits, memories)
	if err != nil {
		return nil, fmt.Errorf("append prompt context: %w", err)
	}

	messages = append(messages, sessionTurnMessages(sess)...)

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

func (c *promptComposer) buildStructuredMessages(
	sess session.Session,
	memoryHits []MemoryHit,
	memories []MemoryRecord,
	promptText string,
) ([]cliproxy.Message, error) {
	systemPrompt, err := c.prompts.Static("bot.structured.system")
	if err != nil {
		return nil, fmt.Errorf("load bot structured system prompt: %w", err)
	}

	messages := []cliproxy.Message{{Role: messageRoleSystem, Content: strings.TrimSpace(systemPrompt)}}

	messages, err = c.appendAnswerGuidance(messages)
	if err != nil {
		return nil, fmt.Errorf("append answer guidance: %w", err)
	}

	messages, err = c.appendRenderedPromptContext(messages, memoryHits, memories)
	if err != nil {
		return nil, fmt.Errorf("append prompt context: %w", err)
	}

	messages = append(messages, sessionTurnMessages(sess)...)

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

func (c *promptComposer) buildTimeContextUserMessage(key string) (cliproxy.Message, error) {
	timeContext, err := c.prompts.Render(key, map[string]string{
		"currentTime": currentTimeInKSTNow().Format(promptTimeContextLayout),
	})
	if err != nil {
		return cliproxy.Message{}, fmt.Errorf("render %s: %w", key, err)
	}

	return cliproxy.Message{Role: messageRoleUser, Content: strings.TrimSpace(timeContext)}, nil
}

func (c *promptComposer) buildAskUserMessage(promptText string) (cliproxy.Message, error) {
	content := strings.TrimSpace(promptText)

	return cliproxy.Message{Role: messageRoleUser, Content: content}, nil
}

func (c *promptComposer) appendAnswerGuidance(messages []cliproxy.Message) ([]cliproxy.Message, error) {
	if c == nil || c.userTemplates == nil || c.prompts == nil {
		return messages, nil
	}

	values := map[string]string{
		"context":        c.requiredPromptStatic(c.userPromptKey("context")),
		"constraints":    c.requiredPromptStatic(c.userPromptKey("constraints")),
		"desired_output": c.requiredPromptStatic(c.userPromptKey("desired_output")),
	}

	for key, value := range values {
		if value == "" {
			return nil, fmt.Errorf("empty answer guidance value %q", key)
		}
	}

	guidance := strings.Join([]string{
		"Answering guidance:",
		values["context"],
		values["constraints"],
		values["desired_output"],
	}, "\n\n")

	return append(messages, cliproxy.Message{Role: messageRoleSystem, Content: strings.TrimSpace(guidance)}), nil
}

func (c *promptComposer) appendRenderedPromptContext(messages []cliproxy.Message, memoryHits []MemoryHit, memories []MemoryRecord) ([]cliproxy.Message, error) {
	blocks := promptContextBlocks(memoryHits, memories)
	for i := range blocks {
		block := blocks[i]

		message, ok, renderErr := c.renderMemoryBlock(&block)
		if renderErr != nil {
			return nil, fmt.Errorf("render prompt memory block: %w", renderErr)
		}

		if ok {
			messages = append(messages, message)
		}
	}

	return messages, nil
}

func (c *promptComposer) userPromptKey(suffix string) string {
	if c != nil && c.structuredOutputsEnabled {
		return "bot.structured.user." + suffix
	}

	return "bot.user." + suffix
}

func (c *promptComposer) requiredPromptStatic(key string) string {
	if c == nil || c.prompts == nil {
		return ""
	}

	value, err := c.prompts.Static(key)
	if err != nil {
		return ""
	}

	return strings.TrimSpace(value)
}

func (c *promptComposer) filterSafeMemories(hits []MemoryHit, memories []MemoryRecord) ([]MemoryHit, []MemoryRecord) {
	if len(memories) == 0 {
		return hits, memories
	}

	result := c.safeMemoryPromptRecords(memories)
	if len(result.filteredRecords) == len(memories) {
		return hits, memories
	}

	filteredHits := filterMemoryHitsByID(hits, result.safeIDs)

	return filteredHits, result.filteredRecords
}

func normalizeSessionTurns(turns []session.Turn) []cliproxy.Message {
	messages := make([]cliproxy.Message, 0, len(turns))
	for _, turn := range turns {
		if strings.TrimSpace(turn.Content) == "" {
			continue
		}

		role := strings.ToLower(strings.TrimSpace(turn.Role))
		if role != "assistant" {
			role = messageRoleUser
		}

		messages = append(messages, cliproxy.Message{Role: role, Content: turn.Content})
	}

	return messages
}

func sessionTurnMessages(sess session.Session) []cliproxy.Message {
	var messages []cliproxy.Message

	// 압축 요약이 있으면 세션 턴 앞에 시스템 메시지로 삽입한다.
	if trimmed := strings.TrimSpace(sess.Summary); trimmed != "" {
		messages = append(messages, cliproxy.Message{
			Role:    messageRoleSystem,
			Content: "[세션 기억]\n" + trimmed,
		})
	}

	messages = append(messages, normalizeSessionTurns(sess.Turns)...)

	return messages
}

type safeMemoryPromptRecordsResult struct {
	filteredRecords []MemoryRecord
	safeIDs         map[string]struct{}
}

func (c *promptComposer) safeMemoryPromptRecords(memories []MemoryRecord) safeMemoryPromptRecordsResult {
	safeIDs := make(map[string]struct{}, len(memories))

	filteredRecords := make([]MemoryRecord, 0, len(memories))
	for i := range memories {
		text := memoryPromptText(&memories[i])
		if strings.TrimSpace(text) == "" {
			continue
		}

		if err := c.guard.EnsureSafeFrom(text, "memory_record"); err != nil {
			if c.logger != nil {
				c.logger.Warn("memory_record_blocked", slog.String("memory_id", memories[i].ID), slog.Any("error", err))
			}

			continue
		}

		filteredRecords = append(filteredRecords, memories[i])
		safeIDs[memories[i].ID] = struct{}{}
	}

	return safeMemoryPromptRecordsResult{filteredRecords: filteredRecords, safeIDs: safeIDs}
}

func filterMemoryHitsByID(hits []MemoryHit, safeIDs map[string]struct{}) []MemoryHit {
	filteredHits := make([]MemoryHit, 0, len(hits))
	for _, hit := range hits {
		if _, ok := safeIDs[hit.ID]; ok {
			filteredHits = append(filteredHits, hit)
		}
	}

	return filteredHits
}

func (c *promptComposer) validatePromptBundle(messages []cliproxy.Message) error {
	if len(messages) == 0 {
		return nil
	}

	parts := make([]string, 0, len(messages))
	for i, message := range messages {
		role := strings.ToLower(strings.TrimSpace(message.Role))
		if role == "assistant" {
			continue
		}

		if i == 0 && role == messageRoleSystem {
			continue
		}

		if trimmed := strings.TrimSpace(message.Content); trimmed != "" {
			parts = append(parts, trimmed)
		}
	}

	if len(parts) == 0 {
		return nil
	}

	if err := c.guard.EnsureSafeFrom(strings.Join(parts, "\n\n"), "bundle"); err != nil {
		return fmt.Errorf("validate prompt bundle: %w", err)
	}

	return nil
}

func (c *promptComposer) validationCause(err error) error {
	var validationErr *promptValidationError
	if errors.As(err, &validationErr) {
		return validationErr.cause
	}

	return nil
}
