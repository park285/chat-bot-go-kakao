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

var (
	koreaStandardTime = time.FixedZone("KST", 9*60*60)
	currentTimeInKST  = func() time.Time { return time.Now().In(koreaStandardTime) }
)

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

	timeContext, err := c.prompts.Render("bot.time_context", map[string]string{
		"currentTime": currentTimeInKST().Format(time.TimeOnly),
	})
	if err != nil {
		return nil, fmt.Errorf("render bot time context: %w", err)
	}

	messages = append(messages, cliproxy.Message{Role: messageRoleSystem, Content: strings.TrimSpace(timeContext)})

	messages = append(messages, sessionTurnMessages(sess)...)

	blocks := promptContextBlocks(memoryHits, memories, knowledgeHits, knowledge)
	for i := range blocks {
		block := blocks[i]

		message, ok, err := c.renderMemoryBlock(&block)
		if err != nil {
			return nil, fmt.Errorf("render prompt memory block: %w", err)
		}

		if ok {
			messages = append(messages, message)
		}
	}

	messages = append(messages, cliproxy.Message{Role: messageRoleUser, Content: promptText})

	return messages, nil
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
	return normalizeSessionTurns(sess.Turns)
}

type safeMemoryPromptRecordsResult struct {
	filteredRecords []MemoryRecord
	safeIDs         map[string]struct{}
}

func (c *promptComposer) safeMemoryPromptRecords(memories []MemoryRecord) safeMemoryPromptRecordsResult {
	safeIDs := make(map[string]struct{}, len(memories))

	filteredRecords := make([]MemoryRecord, 0, len(memories))
	for _, record := range memories {
		text := memoryPromptText(&record)
		if strings.TrimSpace(text) == "" {
			continue
		}

		if err := c.guard.EnsureSafeFrom(text, "memory_record"); err != nil {
			if c.logger != nil {
				c.logger.Warn("memory_record_blocked", slog.String("memory_id", record.ID), slog.Any("error", err))
			}

			continue
		}

		filteredRecords = append(filteredRecords, record)
		safeIDs[record.ID] = struct{}{}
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
