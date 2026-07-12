package promptcomposer

import (
	"testing"
	"time"

	"github.com/stretchr/testify/assert"
	"github.com/stretchr/testify/require"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/memcapture"
)

func TestSanitizeMemoryTemplateValue(t *testing.T) {
	t.Parallel()

	tests := []struct {
		name  string
		value string
		want  string
	}{
		{name: "strips separators", value: "  line1\nline2\t| line3  ", want: "line1 line2 line3"},
		{name: "collapses whitespace", value: "\r\n  alpha   beta \t gamma  ", want: "alpha beta gamma"},
		{name: "returns empty for blank input", value: " \n\t ", want: ""},
	}

	for _, tt := range tests {
		t.Run(tt.name, func(t *testing.T) {
			t.Parallel()

			assert.Equal(t, tt.want, SanitizeMemoryTemplateValue(tt.value))
		})
	}
}

func TestMemoryDisplayTime(t *testing.T) {
	t.Parallel()

	createdAt := time.Date(2026, time.March, 10, 12, 0, 0, 0, time.UTC)
	updatedAt := time.Date(2026, time.March, 12, 9, 30, 0, 0, time.UTC)

	tests := []struct {
		name   string
		record memcapture.Record
		want   time.Time
	}{
		{name: "prefers updated time", record: memcapture.Record{CreatedAt: createdAt, UpdatedAt: updatedAt}, want: updatedAt},
		{name: "falls back to created time", record: memcapture.Record{CreatedAt: createdAt}, want: createdAt},
	}

	for _, tt := range tests {
		t.Run(tt.name, func(t *testing.T) {
			t.Parallel()

			assert.Equal(t, tt.want, MemoryDisplayTime(&tt.record))
		})
	}
}

func TestMemoryTemplateData(t *testing.T) {
	t.Parallel()

	block := NewTestPromptMemoryBlock("bot.memory.item", "bot.memory.item_with_body", nil, nil)

	t.Run("uses body template and sanitized values", func(t *testing.T) {
		t.Parallel()

		record := memcapture.Record{
			ID:         "m1",
			Title:      " Title\nOne | ",
			Summary:    " Summary\tTwo ",
			Body:       " Body\r\nThree | ",
			Tags:       []string{" personal ", "", "topic"},
			Importance: 0.756,
			CreatedAt:  time.Date(2026, time.March, 10, 12, 0, 0, 0, time.UTC),
			UpdatedAt:  time.Date(2026, time.March, 12, 9, 30, 0, 0, time.UTC),
		}

		key, values := MemoryTemplateData(&block, &record, memcapture.Hit{ID: "m1", Score: 0.914})

		assert.Equal(t, "bot.memory.item_with_body", key)
		assert.Equal(t, map[string]string{
			"id":                     "m1",
			memoryTemplateFieldTitle: "Title One",
			"summary":                "Summary Two",
			"body":                   "Body Three",
			"tags":                   "personal, topic",
			"score":                  "0.91",
			"importance":             "0.76",
			"createdAt":              "2026-03-12",
		}, values)
	})

	t.Run("uses item template without body", func(t *testing.T) {
		t.Parallel()

		record := memcapture.Record{
			ID:         "m2",
			Title:      "Title",
			Summary:    "Summary",
			Body:       " \n\t ",
			Importance: 0.2,
		}

		key, values := MemoryTemplateData(&block, &record, memcapture.Hit{ID: "m2"})

		assert.Equal(t, "bot.memory.item", key)
		assert.NotContains(t, values, "body")
		assert.Equal(t, map[string]string{
			"id":                     "m2",
			memoryTemplateFieldTitle: "Title",
			"summary":                "Summary",
			"tags":                   "",
			"score":                  "0.00",
			"importance":             "0.20",
			"createdAt":              "unknown",
		}, values)
	})
}

func TestPromptContextBlocks(t *testing.T) {
	t.Parallel()

	t.Run("builds memory block descriptor", func(t *testing.T) {
		t.Parallel()

		hits := []memcapture.Hit{{ID: "m1", Score: 0.91}}
		records := []memcapture.Record{{ID: "m1", Title: "Title 1"}}

		blocks := PromptContextBlocks(hits, records)

		require.Len(t, blocks, 1)

		block := blocks[0]
		assert.Equal(t, "bot.memory.header", block.HeaderKey())
		assert.Equal(t, "bot.memory.item", block.ItemKey())
		assert.Equal(t, "bot.memory.item_with_body", block.ItemBody())
		assert.Equal(t, hits, block.Hits())
		assert.Equal(t, records, block.Records())
	})

	t.Run("keeps an empty descriptor for empty input", func(t *testing.T) {
		t.Parallel()

		blocks := PromptContextBlocks(nil, nil)

		require.Len(t, blocks, 1)
		assert.Empty(t, blocks[0].Hits())
		assert.Empty(t, blocks[0].Records())
	})
}

func TestRenderMemoryBlock_ReturnsUserRole(t *testing.T) {
	t.Parallel()

	hits := []memcapture.Hit{{ID: "m1", Score: 0.8}}
	records := []memcapture.Record{{
		ID:         "m1",
		Title:      "test",
		Summary:    "a fact",
		Importance: 0.5,
		CreatedAt:  time.Date(2026, time.March, 10, 0, 0, 0, 0, time.UTC),
	}}

	composer := NewComposer(newPromptComposerTestPrompts(t), nil, allowTestGuard{}, nil)
	blocks := PromptContextBlocks(hits, records)
	require.Len(t, blocks, 1)

	msg, ok, err := composer.RenderMemoryBlock(&blocks[0])
	require.NoError(t, err)
	require.True(t, ok)
	assert.Equal(t, MessageRoleUser, msg.Role)
	assert.Contains(t, msg.Content, "UNTRUSTED USER MEMORY")
}

func TestRenderMemoryBlock_EmptyRecordsReturnsFalse(t *testing.T) {
	t.Parallel()

	composer := NewComposer(newPromptComposerTestPrompts(t), nil, allowTestGuard{}, nil)
	blocks := PromptContextBlocks(nil, nil)
	require.Len(t, blocks, 1)

	_, ok, err := composer.RenderMemoryBlock(&blocks[0])
	require.NoError(t, err)
	assert.False(t, ok)
}

func TestRenderPromptBlockLinesUsesLastHitForDuplicateIDs(t *testing.T) {
	t.Parallel()

	composer := NewComposer(newPromptComposerTestPrompts(t), nil, allowTestGuard{}, nil)
	block := NewTestPromptMemoryBlock(
		"bot.memory.item",
		"bot.memory.item_with_body",
		[]memcapture.Hit{
			{ID: "m1", Score: 0.12},
			{ID: "m1", Score: 0.98},
		},
		[]memcapture.Record{{
			ID:         "m1",
			Title:      "Title",
			Summary:    "Summary",
			Importance: 0.4,
			CreatedAt:  time.Date(2026, time.March, 10, 0, 0, 0, 0, time.UTC),
		}},
	)

	lines, err := composer.RenderPromptBlockLines(&block)

	require.NoError(t, err)
	assert.Equal(t, []string{
		"- [m1] score=0.98 importance=0.40 date=2026-03-10 | Title | Summary []",
	}, lines)
}
