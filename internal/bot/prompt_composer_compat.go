package bot

import (
	"log/slog"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/memcapture"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/promptcomposer"
	"github.com/kapu/chat-bot-go-kakao/internal/prompt"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

type promptComposer = promptcomposer.Composer

type promptValidationError = promptcomposer.ValidationError

type promptMemoryBlock = promptcomposer.PromptMemoryBlock

const (
	messageRoleSystem = promptcomposer.MessageRoleSystem
	messageRoleUser   = promptcomposer.MessageRoleUser
)

func newPromptComposer(prompts *prompt.Store, userTemplates *prompt.UserTemplateStore, guard promptcomposer.Guard, logger *slog.Logger) *promptcomposer.Composer {
	return promptcomposer.NewComposer(prompts, userTemplates, guard, logger)
}

func newStructuredPromptComposer(prompts *prompt.Store, userTemplates *prompt.UserTemplateStore, guard promptcomposer.Guard, logger *slog.Logger) *promptcomposer.Composer {
	return promptcomposer.NewStructuredComposer(prompts, userTemplates, guard, logger)
}

func normalizeSessionTurns(turns []session.Turn) []cliproxy.Message {
	return promptcomposer.NormalizeSessionTurns(turns)
}

func sessionTurnMessages(sess session.Session) []cliproxy.Message {
	return promptcomposer.SessionTurnMessages(sess)
}

func sanitizeMemoryTemplateValue(value string) string {
	return promptcomposer.SanitizeMemoryTemplateValue(value)
}

func memoryDisplayTime(record *MemoryRecord) time.Time {
	return promptcomposer.MemoryDisplayTime(record)
}

func memoryTemplateData(block *promptMemoryBlock, item *MemoryRecord, hit MemoryHit) struct {
	key    string
	values map[string]string
} {
	key, values := promptcomposer.MemoryTemplateData(block, item, hit)
	return struct {
		key    string
		values map[string]string
	}{key: key, values: values}
}

func promptContextBlocks(memoryHits []memcapture.Hit, memories []memcapture.Record) []promptMemoryBlock {
	return promptcomposer.PromptContextBlocks(memoryHits, memories)
}
