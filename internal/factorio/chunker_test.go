package factorio

import (
	"fmt"
	"strings"
	"testing"

	"github.com/stretchr/testify/assert"
	"github.com/stretchr/testify/require"
)

func TestContentHash(t *testing.T) {
	t.Parallel()

	tests := []struct {
		name    string
		left    string
		right   string
		matches bool
	}{
		{
			name:    "identical content yields same hash",
			left:    "assembling machine 3",
			right:   "assembling machine 3",
			matches: true,
		},
		{
			name:    "whitespace variations yield same hash",
			left:    "assembling   machine\n3",
			right:   "assembling machine 3",
			matches: true,
		},
		{
			name:    "different content yields different hash",
			left:    "iron plate",
			right:   "copper plate",
			matches: false,
		},
	}

	for _, tt := range tests {
		t.Run(tt.name, func(t *testing.T) {
			t.Parallel()

			leftHash := ContentHash(tt.left)
			rightHash := ContentHash(tt.right)

			if tt.matches {
				assert.Equal(t, leftHash, rightHash)

				return
			}

			assert.NotEqual(t, leftHash, rightHash)
		})
	}
}

func TestHTMLToText(t *testing.T) {
	t.Parallel()

	tests := []struct {
		name     string
		rawHTML  string
		expected string
	}{
		{
			name:     "plain paragraph",
			rawHTML:  `<p>Hello <strong>world</strong>.</p>`,
			expected: "Hello world.",
		},
		{
			name:     "strips toc and navbox",
			rawHTML:  `<div class="toc">Contents</div><p>Body</p><div class="navbox">Nav</div>`,
			expected: "Body",
		},
		{
			name: "infobox table becomes key value lines",
			rawHTML: `<table class="infobox"><tr><th>Type</th><td>Assembler</td></tr>` +
				`<tr><th>Speed</th><td>0.75</td></tr></table>`,
			expected: "Type: Assembler\nSpeed: 0.75",
		},
		{
			name:     "list items use dash prefix",
			rawHTML:  `<ul><li>Iron plate</li><li>Copper cable</li></ul>`,
			expected: "- Iron plate\n- Copper cable",
		},
		{
			name:     "nested tags are stripped",
			rawHTML:  `<div><p><span>Factory</span> <em>planner</em></p></div>`,
			expected: "Factory planner",
		},
	}

	for _, tt := range tests {
		t.Run(tt.name, func(t *testing.T) {
			t.Parallel()

			assert.Equal(t, tt.expected, HTMLToText(tt.rawHTML))
		})
	}
}

func TestSplitSections(t *testing.T) {
	t.Parallel()

	tests := []struct {
		name     string
		text     string
		expected []Section
	}{
		{
			name: "no headings",
			text: "Intro body",
			expected: []Section{{
				Heading: "",
				Body:    "Intro body",
			}},
		},
		{
			name: "multiple headings",
			text: "Intro\n== Production ==\nUse assemblers\n== Logistics ==\nUse belts",
			expected: []Section{
				{Heading: "", Body: "Intro"},
				{Heading: "Production", Body: "Use assemblers"},
				{Heading: "Logistics", Body: "Use belts"},
			},
		},
		{
			name: "empty section skipped",
			text: "== Empty ==\n \n== Filled ==\nBody",
			expected: []Section{{
				Heading: "Filled",
				Body:    "Body",
			}},
		},
	}

	for _, tt := range tests {
		t.Run(tt.name, func(t *testing.T) {
			t.Parallel()

			assert.Equal(t, tt.expected, SplitSections(tt.text))
		})
	}
}

func TestSplitLongSection(t *testing.T) {
	t.Parallel()

	t.Run("short text unchanged", func(t *testing.T) {
		t.Parallel()

		text := "Short text."
		assert.Equal(t, []string{text}, SplitLongSection(text, 200))
	})

	t.Run("long text split at sentence boundary", func(t *testing.T) {
		t.Parallel()

		text := "Sentence one. Sentence two. Sentence three."
		parts := SplitLongSection(text, 25)
		require.Len(t, parts, 3)
		assert.Equal(t, "Sentence one.", parts[0])
		assert.Equal(t, "Sentence two.", parts[1])
		assert.Equal(t, "Sentence three.", parts[2])
	})

	t.Run("each part stays within max chars with force split fallback", func(t *testing.T) {
		t.Parallel()

		text := strings.Repeat("a", 65)
		parts := SplitLongSection(text, 20)
		require.Len(t, parts, 4)

		for _, part := range parts {
			assert.LessOrEqual(t, len(part), 20)
		}
	})
}

func TestChunkDocument(t *testing.T) {
	t.Parallel()

	rawHTML := `<p>Intro</p><p>== Production ==</p><p>` + strings.Repeat("Assembler output. ", 180) + `</p>`
	chunks := ChunkDocument(
		"Assembler",
		rawHTML,
		"wiki:assembler",
		"https://wiki.factorio.com/Assembler",
		"rev-123",
		[]string{"wiki", "production"},
	)

	require.Len(t, chunks, 3)

	for index, chunk := range chunks {
		assert.Equal(t, "factorio", chunk.SourceType)
		assert.Equal(t, "wiki:assembler", chunk.SourceKey)
		assert.Equal(t, "https://wiki.factorio.com/Assembler", chunk.SourceURL)
		assert.Equal(t, "Assembler", chunk.PageTitle)
		assert.Equal(t, index, chunk.ChunkIndex)
		assert.Equal(t, ContentHash(chunk.Content), chunk.ContentHash)
		assert.Equal(t, "rev-123", chunk.RevisionID)
		assert.Equal(t, []string{"wiki", "production"}, chunk.Tags)
		assert.NotEmpty(t, chunk.Content)
	}

	assert.Empty(t, chunks[0].Section)
	assert.Equal(t, "Production", chunks[1].Section)
	assert.Equal(t, "Production", chunks[2].Section)
	assert.LessOrEqual(t, len(chunks[1].Content), defaultMaxChunkLen)
	assert.LessOrEqual(t, len(chunks[2].Content), defaultMaxChunkLen)
	assert.Greater(t, len(chunks[1].Content)+len(chunks[2].Content), defaultMaxChunkLen)
}

func TestChunkDocumentSourceMetadata(t *testing.T) {
	t.Parallel()

	rawHTML := fmt.Sprintf("<p>%s</p>", strings.Repeat("factory ", 50))
	chunks := ChunkDocument("Factory", rawHTML, "wiki:factory", "https://example.com", "rev-a", []string{"guide"})
	assert.Len(t, chunks, 1)
	assert.Equal(t, 0, chunks[0].ChunkIndex)
	assert.NotEmpty(t, chunks[0].ContentHash)
}
