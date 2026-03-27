package factorio

import (
	"fmt"
	"os"
	"path/filepath"
	"testing"

	"github.com/stretchr/testify/assert"
	"github.com/stretchr/testify/require"
)

func TestLoadMarkdownDir(t *testing.T) {
	t.Parallel()

	for _, tt := range markdownDirTestCases() {
		t.Run(tt.name, func(t *testing.T) {
			t.Parallel()
			runLoadMarkdownDirTest(t, tt)
		})
	}
}

type loadMarkdownDirTestCase struct {
	name    string
	files   map[string]string
	wantLen int
	wantErr bool
	assert  func(t *testing.T, docs []MarkdownDoc)
}

func markdownDirTestCases() []loadMarkdownDirTestCase {
	return []loadMarkdownDirTestCase{
		{
			name: "single file with frontmatter",
			files: map[string]string{
				"smelting.md": "---\ntitle: Smelting Guide\ntags: [smelting]\n---\n\nIron ore smelts.",
			},
			wantLen: 1,
			assert:  assertSingleFrontmatterDoc,
		},
		{name: "empty dir", files: nil, wantLen: 0},
		{
			name: "no frontmatter uses filename",
			files: map[string]string{
				"tips.md": "Just some tips.",
			},
			wantLen: 1,
			assert:  assertFilenameFallbackDoc,
		},
		{
			name: "README.md is skipped",
			files: map[string]string{
				"README.md": "Skip me",
				"guide.md":  "---\ntitle: Guide\ntags: []\n---\nContent",
			},
			wantLen: 1,
		},
	}
}

func runLoadMarkdownDirTest(t *testing.T, tt loadMarkdownDirTestCase) {
	t.Helper()

	dir := t.TempDir()
	require.NoError(t, writeMarkdownTestFiles(dir, tt.files))

	docs, err := LoadMarkdownDir(dir)

	if tt.wantErr {
		require.Error(t, err)

		return
	}

	require.NoError(t, err)
	require.Len(t, docs, tt.wantLen)

	if tt.assert != nil {
		tt.assert(t, docs)
	}
}

func assertSingleFrontmatterDoc(t *testing.T, docs []MarkdownDoc) {
	t.Helper()
	require.Len(t, docs, 1)
	assert.Equal(t, "Smelting Guide", docs[0].Title)
	assert.Equal(t, []string{"smelting"}, docs[0].Tags)
	assert.Contains(t, docs[0].Content, "Iron ore smelts")
	assert.Equal(t, "smelting.md", docs[0].FilePath)
}

func assertFilenameFallbackDoc(t *testing.T, docs []MarkdownDoc) {
	t.Helper()
	require.Len(t, docs, 1)
	assert.Equal(t, "tips", docs[0].Title)
}

func writeMarkdownTestFiles(dir string, files map[string]string) error {
	for name, content := range files {
		path := filepath.Join(dir, name)
		if err := os.WriteFile(path, []byte(content), 0o600); err != nil {
			return fmt.Errorf("write markdown test file %s: %w", path, err)
		}
	}

	return nil
}
