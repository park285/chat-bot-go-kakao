package promptcomposer

import (
	"fmt"
	"strings"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/memcapture"
	"github.com/kapu/chat-bot-go-kakao/internal/prompt"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

func (c *Composer) appendAnswerGuidance(messages []cliproxy.Message) ([]cliproxy.Message, error) {
	if c == nil || c.userTemplates == nil || c.prompts == nil {
		return messages, nil
	}

	values := map[string]string{
		"context":        c.requiredPromptStatic(c.answerGuidancePromptKey("context")),
		"constraints":    c.requiredPromptStatic(c.answerGuidancePromptKey("constraints")),
		"desired_output": c.requiredPromptStatic(c.answerGuidancePromptKey("desired_output")),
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

	return append(messages, cliproxy.Message{Role: messageRoleDeveloper, Content: strings.TrimSpace(guidance)}), nil
}

func (c *Composer) appendRenderedPromptContext(messages []cliproxy.Message, memoryHits []memcapture.Hit, memories []memcapture.Record) ([]cliproxy.Message, error) {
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

func (c *Composer) answerGuidancePromptKey(suffix string) string {
	if c != nil && c.structuredOutputsEnabled {
		return "bot.structured.developer_guidance." + suffix
	}

	return "bot.developer_guidance." + suffix
}

func (c *Composer) requiredPromptStatic(key string) string {
	if c == nil || c.prompts == nil {
		return ""
	}

	value, err := c.prompts.Static(key)
	if err != nil {
		return ""
	}

	return strings.TrimSpace(value)
}

func normalizeSessionTurns(turns []session.Turn) []cliproxy.Message {
	messages := make([]cliproxy.Message, 0, len(turns))
	for _, turn := range turns {
		if strings.TrimSpace(turn.Content) == "" {
			continue
		}

		role := strings.ToLower(strings.TrimSpace(turn.Role))
		if role != messageRoleAssistant {
			role = messageRoleUser
		}

		messages = append(messages, cliproxy.Message{Role: role, Content: turn.Content})
	}

	return messages
}

func sessionTurnMessages(sess session.Session) []cliproxy.Message {
	var messages []cliproxy.Message

	if trimmed := strings.TrimSpace(sess.Summary); trimmed != "" {
		msg := prompt.BuildUntrustedContextMessage("session memory", trimmed)
		if msg.Content != "" {
			messages = append(messages, msg)
		}
	}

	messages = append(messages, normalizeSessionTurns(sess.Turns)...)

	return messages
}
