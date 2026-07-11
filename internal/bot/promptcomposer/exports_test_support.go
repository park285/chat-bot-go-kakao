package promptcomposer

import (
	"fmt"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/memcapture"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

func SetCurrentTimeInKST(fn func() time.Time) func() {
	currentTimeInKSTMu.Lock()

	prev := currentTimeInKST

	currentTimeInKST = fn
	currentTimeInKSTMu.Unlock()

	return func() {
		currentTimeInKSTMu.Lock()

		currentTimeInKST = prev
		currentTimeInKSTMu.Unlock()
	}
}

type PromptMemoryBlock = promptMemoryBlock

func PromptContextBlocks(memoryHits []memcapture.Hit, memories []memcapture.Record) []PromptMemoryBlock {
	return promptContextBlocks(memoryHits, memories)
}

func NormalizeSessionTurns(turns []session.Turn) []cliproxy.Message {
	return normalizeSessionTurns(turns)
}

func SessionTurnMessages(sess session.Session) []cliproxy.Message {
	return sessionTurnMessages(sess)
}

func SanitizeMemoryTemplateValue(value string) string {
	return sanitizeMemoryTemplateValue(value)
}

func MemoryDisplayTime(record *memcapture.Record) time.Time {
	return memoryDisplayTime(record)
}

func MemoryTemplateData(block *PromptMemoryBlock, item *memcapture.Record, hit memcapture.Hit) (string, map[string]string) {
	data := memoryTemplateData(block, item, hit)
	return data.key, data.values
}

func (c *Composer) RenderMemoryBlock(block *PromptMemoryBlock) (cliproxy.Message, bool, error) {
	message, ok, err := c.renderMemoryBlock(block)
	if err != nil {
		return cliproxy.Message{}, false, fmt.Errorf("render memory block: %w", err)
	}

	return message, ok, nil
}

func (c *Composer) RenderPromptBlockLines(block *PromptMemoryBlock) ([]string, error) {
	lines, err := c.renderPromptBlockLines(block)
	if err != nil {
		return nil, fmt.Errorf("render prompt block lines: %w", err)
	}

	return lines, nil
}

func (c *Composer) FilterSafeMemories(hits []memcapture.Hit, memories []memcapture.Record) ([]memcapture.Hit, []memcapture.Record) {
	return c.filterSafeMemories(hits, memories)
}

func (c *Composer) SafeMemoryPromptRecords(memories []memcapture.Record) ([]memcapture.Record, map[string]struct{}) {
	result := c.safeMemoryPromptRecords(memories)
	return result.filteredRecords, result.safeIDs
}

const (
	MessageRoleSystem    = messageRoleSystem
	MessageRoleDeveloper = messageRoleDeveloper
	MessageRoleUser      = messageRoleUser
)

func NewTestPromptMemoryBlock(itemKey, itemBody string, hits []memcapture.Hit, records []memcapture.Record) PromptMemoryBlock {
	return PromptMemoryBlock{
		itemKey:  itemKey,
		itemBody: itemBody,
		hits:     hits,
		records:  records,
	}
}

func (b *PromptMemoryBlock) HeaderKey() string            { return b.headerKey }
func (b *PromptMemoryBlock) ItemKey() string              { return b.itemKey }
func (b *PromptMemoryBlock) ItemBody() string             { return b.itemBody }
func (b *PromptMemoryBlock) Hits() []memcapture.Hit       { return b.hits }
func (b *PromptMemoryBlock) Records() []memcapture.Record { return b.records }
