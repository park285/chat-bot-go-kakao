package bot

import (
	"errors"
	"fmt"
	"log/slog"
	"strings"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/prompt"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

type promptComposer struct {
	prompts *prompt.Store
	guard   promptGuard
	logger  *slog.Logger
}

const (
	messageRoleSystem = "system"
	messageRoleUser   = "user"
)

type promptValidationError struct {
	cause error
}

func (e *promptValidationError) Error() string { return e.cause.Error() }
func (e *promptValidationError) Unwrap() error { return e.cause }

func newPromptComposer(prompts *prompt.Store, guard promptGuard, logger *slog.Logger) *promptComposer {
	return &promptComposer{prompts: prompts, guard: guard, logger: logger}
}

type promptMemoryBlock struct {
	headerKey string
	itemKey   string
	itemBody  string
	hits      []MemoryHit
	records   []MemoryRecord
}

func (c *promptComposer) Compose(
	sess session.Session,
	memoryHits []MemoryHit,
	memories []MemoryRecord,
	knowledgeHits []MemoryHit,
	knowledge []MemoryRecord,
	promptText string,
) ([]cliproxy.Message, error) {
	memoryHits, memories = c.filterSafeMemories(memoryHits, memories)
	knowledgeHits, knowledge = c.filterSafeMemories(knowledgeHits, knowledge)

	messages, err := c.buildMessages(sess, memoryHits, memories, knowledgeHits, knowledge, promptText)
	if err != nil {
		return nil, err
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
	knowledgeHits []MemoryHit,
	knowledge []MemoryRecord,
	promptText string,
) ([]cliproxy.Message, error) {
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

	for _, turn := range sess.Turns {
		role := strings.ToLower(strings.TrimSpace(turn.Role))
		if role != "assistant" {
			role = messageRoleUser
		}
		if strings.TrimSpace(turn.Content) == "" {
			continue
		}
		messages = append(messages, cliproxy.Message{Role: role, Content: turn.Content})
	}
	blocks := []promptMemoryBlock{{
		headerKey: "bot.memory.header",
		itemKey:   "bot.memory.item",
		itemBody:  "bot.memory.item_with_body",
		hits:      memoryHits,
		records:   memories,
	}, {
		headerKey: "bot.knowledge.header",
		itemKey:   "bot.knowledge.item",
		itemBody:  "bot.knowledge.item_with_body",
		hits:      knowledgeHits,
		records:   knowledge,
	}}
	for _, block := range blocks {
		message, ok, err := c.renderMemoryBlock(block)
		if err != nil {
			return nil, err
		}
		if ok {
			messages = append(messages, message)
		}
	}
	messages = append(messages, cliproxy.Message{Role: messageRoleUser, Content: promptText})
	return messages, nil
}

func (c *promptComposer) renderMemoryBlock(block promptMemoryBlock) (cliproxy.Message, bool, error) {
	if len(block.records) == 0 {
		return cliproxy.Message{}, false, nil
	}
	header, err := c.prompts.Static(block.headerKey)
	if err != nil {
		return cliproxy.Message{}, false, fmt.Errorf("load memory block header %q: %w", block.headerKey, err)
	}
	hitByID := make(map[string]MemoryHit, len(block.hits))
	for _, hit := range block.hits {
		hitByID[hit.ID] = hit
	}
	lines := make([]string, 0, len(block.records))
	for _, item := range block.records {
		key := block.itemKey
		hit := hitByID[item.ID]
		values := map[string]string{
			"id":         item.ID,
			"title":      sanitizeMemoryTemplateValue(item.Title),
			"summary":    sanitizeMemoryTemplateValue(item.Summary),
			"score":      formatMemoryMetric(hit.Score),
			"importance": formatMemoryMetric(item.Importance),
			"createdAt":  formatMemoryDate(memoryDisplayTime(item)),
		}
		if body := strings.TrimSpace(item.Body); body != "" {
			key = block.itemBody
			values["body"] = sanitizeMemoryTemplateValue(body)
		}
		line, err := c.prompts.Render(key, values)
		if err != nil {
			return cliproxy.Message{}, false, fmt.Errorf("render memory block item %q: %w", key, err)
		}
		lines = append(lines, line)
	}
	return cliproxy.Message{Role: messageRoleUser, Content: strings.TrimSpace(header + "\n" + strings.Join(lines, "\n"))}, true, nil
}

func (c *promptComposer) filterSafeMemories(hits []MemoryHit, memories []MemoryRecord) ([]MemoryHit, []MemoryRecord) {
	if len(memories) == 0 {
		return hits, memories
	}
	safeIDs := make(map[string]struct{}, len(memories))
	filteredRecords := make([]MemoryRecord, 0, len(memories))
	for _, record := range memories {
		text := memoryPromptText(record)
		if strings.TrimSpace(text) == "" {
			continue
		}
		if err := c.guard.EnsureSafe(text); err != nil {
			if c.logger != nil {
				c.logger.Warn("skip suspicious memory record from prompt context", slog.String("memory_id", record.ID), slog.Any("error", err))
			}
			continue
		}
		filteredRecords = append(filteredRecords, record)
		safeIDs[record.ID] = struct{}{}
	}
	if len(filteredRecords) == len(memories) {
		return hits, memories
	}
	filteredHits := make([]MemoryHit, 0, len(hits))
	for _, hit := range hits {
		if _, ok := safeIDs[hit.ID]; ok {
			filteredHits = append(filteredHits, hit)
		}
	}
	return filteredHits, filteredRecords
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
	if err := c.guard.EnsureSafe(strings.Join(parts, "\n\n")); err != nil {
		return fmt.Errorf("validate prompt bundle: %w", err)
	}
	return nil
}

func formatMemoryMetric(value float64) string { return fmt.Sprintf("%.2f", value) }

func formatMemoryDate(value time.Time) string {
	if value.IsZero() {
		return "unknown"
	}
	return value.UTC().Format("2006-01-02")
}

func memoryDisplayTime(record MemoryRecord) time.Time {
	if !record.UpdatedAt.IsZero() {
		return record.UpdatedAt
	}
	return record.CreatedAt
}

func sanitizeMemoryTemplateValue(value string) string {
	trimmed := strings.TrimSpace(value)
	if trimmed == "" {
		return ""
	}
	replacer := strings.NewReplacer("\r", " ", "\n", " ", "|", " ", "\t", " ")
	return strings.Join(strings.Fields(replacer.Replace(trimmed)), " ")
}

func (c *promptComposer) validationCause(err error) error {
	var validationErr *promptValidationError
	if errors.As(err, &validationErr) {
		return validationErr.cause
	}
	return nil
}
