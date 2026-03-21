package bot

import (
	"fmt"
	"strings"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
)

type promptMemoryBlock struct {
	headerKey string
	itemKey   string
	itemBody  string
	hits      []MemoryHit
	records   []MemoryRecord
}

type memoryTemplateRenderData struct {
	key    string
	values map[string]string
}

func promptContextBlocks(memoryHits []MemoryHit, memories []MemoryRecord, knowledgeHits []MemoryHit, knowledge []MemoryRecord) []promptMemoryBlock {
	return []promptMemoryBlock{{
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
}

func (c *promptComposer) renderMemoryBlock(block *promptMemoryBlock) (cliproxy.Message, bool, error) {
	if len(block.records) == 0 {
		return cliproxy.Message{}, false, nil
	}

	header, err := c.prompts.Static(block.headerKey)
	if err != nil {
		return cliproxy.Message{}, false, fmt.Errorf("load memory block header %q: %w", block.headerKey, err)
	}

	lines, err := c.renderPromptBlockLines(block)
	if err != nil {
		return cliproxy.Message{}, false, fmt.Errorf("render memory block lines: %w", err)
	}

	return cliproxy.Message{Role: messageRoleSystem, Content: strings.TrimSpace(header + "\n" + strings.Join(lines, "\n"))}, true, nil
}

func (c *promptComposer) renderPromptBlockLines(block *promptMemoryBlock) ([]string, error) {
	hitByID := make(map[string]MemoryHit, len(block.hits))
	for _, hit := range block.hits {
		hitByID[hit.ID] = hit
	}

	lines := make([]string, 0, len(block.records))
	for _, item := range block.records {
		line, err := c.renderMemoryItem(block, &item, hitByID[item.ID])
		if err != nil {
			return nil, fmt.Errorf("render memory item for %q: %w", item.ID, err)
		}

		lines = append(lines, line)
	}

	return lines, nil
}

func (c *promptComposer) renderMemoryItem(block *promptMemoryBlock, item *MemoryRecord, hit MemoryHit) (string, error) {
	data := memoryTemplateData(block, item, hit)

	line, err := c.prompts.Render(data.key, data.values)
	if err != nil {
		return "", fmt.Errorf("render memory block item %q: %w", data.key, err)
	}

	return line, nil
}

func memoryTemplateData(block *promptMemoryBlock, item *MemoryRecord, hit MemoryHit) memoryTemplateRenderData {
	key := block.itemKey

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

	return memoryTemplateRenderData{key: key, values: values}
}

func formatMemoryMetric(value float64) string { return fmt.Sprintf("%.2f", value) }

func formatMemoryDate(value time.Time) string {
	if value.IsZero() {
		return "unknown"
	}

	return value.UTC().Format(time.DateOnly)
}

func memoryDisplayTime(record *MemoryRecord) time.Time {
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
