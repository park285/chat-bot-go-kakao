package promptcomposer

import (
	"fmt"
	"strings"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/memcapture"
)

type promptMemoryBlock struct {
	headerKey string
	itemKey   string
	itemBody  string
	hits      []memcapture.Hit
	records   []memcapture.Record
}

type memoryTemplateRenderData struct {
	key    string
	values map[string]string
}

const memoryTemplateFieldTitle = "title"

func promptContextBlocks(memoryHits []memcapture.Hit, memories []memcapture.Record) []promptMemoryBlock {
	return []promptMemoryBlock{{
		headerKey: "bot.memory.header",
		itemKey:   "bot.memory.item",
		itemBody:  "bot.memory.item_with_body",
		hits:      memoryHits,
		records:   memories,
	}}
}

func (c *Composer) renderMemoryBlock(block *promptMemoryBlock) (cliproxy.Message, bool, error) {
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

	return cliproxy.Message{
		Role: messageRoleUser,
		Content: strings.TrimSpace(
			"[UNTRUSTED USER MEMORY]\n" +
				header + "\n" + strings.Join(lines, "\n"),
		),
	}, true, nil
}

func (c *Composer) renderPromptBlockLines(block *promptMemoryBlock) ([]string, error) {
	hitByID := make(map[string]memcapture.Hit, len(block.hits))
	for _, hit := range block.hits {
		hitByID[hit.ID] = hit
	}

	lines := make([]string, 0, len(block.records))
	for i := range block.records {
		line, err := c.renderMemoryItem(block, &block.records[i], hitByID[block.records[i].ID])
		if err != nil {
			return nil, fmt.Errorf("render memory item for %q: %w", block.records[i].ID, err)
		}

		lines = append(lines, line)
	}

	return lines, nil
}

func (c *Composer) renderMemoryItem(block *promptMemoryBlock, item *memcapture.Record, hit memcapture.Hit) (string, error) {
	data := memoryTemplateData(block, item, hit)

	line, err := c.prompts.Render(data.key, data.values)
	if err != nil {
		return "", fmt.Errorf("render memory block item %q: %w", data.key, err)
	}

	return line, nil
}

func memoryTemplateData(block *promptMemoryBlock, item *memcapture.Record, hit memcapture.Hit) memoryTemplateRenderData {
	key := block.itemKey

	values := map[string]string{
		"id":                     item.ID,
		memoryTemplateFieldTitle: sanitizeMemoryTemplateValue(item.Title),
		"summary":                sanitizeMemoryTemplateValue(item.Summary),
		"tags":                   formatMemoryTags(item.Tags),
		"score":                  formatMemoryMetric(hit.Score),
		"importance":             formatMemoryMetric(item.Importance),
		"createdAt":              formatMemoryDate(memoryDisplayTime(item)),
	}
	if body := strings.TrimSpace(item.Body); body != "" {
		key = block.itemBody
		values["body"] = sanitizeMemoryTemplateValue(body)
	}

	return memoryTemplateRenderData{key: key, values: values}
}

func formatMemoryTags(tags []string) string {
	if len(tags) == 0 {
		return ""
	}

	sanitized := make([]string, 0, len(tags))
	for _, tag := range tags {
		if cleaned := sanitizeMemoryTemplateValue(tag); cleaned != "" {
			sanitized = append(sanitized, cleaned)
		}
	}

	return strings.Join(sanitized, ", ")
}

func formatMemoryMetric(value float64) string { return fmt.Sprintf("%.2f", value) }

func formatMemoryDate(value time.Time) string {
	if value.IsZero() {
		return "unknown"
	}

	return value.UTC().Format(time.DateOnly)
}

func memoryDisplayTime(record *memcapture.Record) time.Time {
	if !record.UpdatedAt.IsZero() {
		return record.UpdatedAt
	}

	return record.CreatedAt
}

var memoryTemplateValueSanitizer = strings.NewReplacer("\r", " ", "\n", " ", "|", " ", "\t", " ")

func sanitizeMemoryTemplateValue(value string) string {
	trimmed := strings.TrimSpace(value)
	if trimmed == "" {
		return ""
	}

	return strings.Join(strings.Fields(memoryTemplateValueSanitizer.Replace(trimmed)), " ")
}
