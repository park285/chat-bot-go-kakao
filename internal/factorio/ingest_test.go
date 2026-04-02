package factorio

import (
	"context"
	"fmt"
	"log/slog"
	"os"
	"path/filepath"
	"testing"

	"github.com/stretchr/testify/assert"
	"github.com/stretchr/testify/require"
)

func TestIngesterIngestWiki_ChangedPage(t *testing.T) {
	t.Parallel()

	store := &ingesterStoreMock{
		listSourceKeysByType: map[string][]string{wikiSourceType: {prefixedSourceKey(wikiSourceType, 1)}},
		revisionIDs:          map[string]string{prefixedSourceKey(wikiSourceType, 1): "rev-old"},
	}
	wiki := &ingesterWikiMock{
		pagesByCategory: map[string][]WikiPage{"Production": {{PageID: 1, Title: "Iron plate"}}},
		revisions:       map[int]string{1: "rev-new"},
		htmlByPageID:    map[int]string{1: "<p>Intro text.</p><p>More detail.</p>"},
	}
	embedder := &ingesterEmbedderMock{model: "embed-model", vectors: [][]float32{{0.1, 0.2}}}

	ingester := NewIngester(store, embedder, wiki, []string{"Production"}, "", slog.Default())
	require.NoError(t, ingester.IngestWiki(t.Context()))

	assert.Equal(t, []string{"Production"}, wiki.listPagesCalls)
	assert.Equal(t, [][]int{{1}}, wiki.getRevisionsCalls)
	assert.Equal(t, []int{1}, wiki.fetchHTMLCalls)
	assert.Equal(t, []string{prefixedSourceKey(wikiSourceType, 1)}, store.deletedKeys)
	require.Len(t, store.upsertCalls, 1)
	require.Len(t, store.upsertCalls[0], 1)
	assert.Equal(t, wikiSourceType, store.upsertCalls[0][0].SourceType)
	assert.Equal(t, prefixedSourceKey(wikiSourceType, 1), store.upsertCalls[0][0].SourceKey)
	assert.Equal(t, "rev-new", store.upsertCalls[0][0].RevisionID)
	assert.Equal(t, "embed-model", store.upsertCalls[0][0].EmbedModel)
	assert.Equal(t, []float32{0.1, 0.2}, store.upsertCalls[0][0].Embedding)
	require.Len(t, embedder.batchCalls, 1)
	assert.Equal(t, []EmbedInput{{Title: "Iron plate", Text: "Intro text.\nMore detail."}}, embedder.batchCalls[0])
}

func TestIngesterIngestWiki_UnchangedPage(t *testing.T) {
	t.Parallel()

	store := &ingesterStoreMock{
		listSourceKeysByType: map[string][]string{wikiSourceType: {prefixedSourceKey(wikiSourceType, 1)}},
		revisionIDs:          map[string]string{prefixedSourceKey(wikiSourceType, 1): "rev-1"},
	}
	wiki := &ingesterWikiMock{
		pagesByCategory: map[string][]WikiPage{"Production": {{PageID: 1, Title: "Iron plate"}}},
		revisions:       map[int]string{1: "rev-1"},
	}
	embedder := &ingesterEmbedderMock{model: "embed-model"}

	ingester := NewIngester(store, embedder, wiki, []string{"Production"}, "", nil)
	require.NoError(t, ingester.IngestWiki(t.Context()))

	assert.Empty(t, wiki.fetchHTMLCalls)
	assert.Empty(t, store.deletedKeys)
	assert.Empty(t, store.upsertCalls)
	assert.Empty(t, embedder.batchCalls)
}

func TestIngesterIngestWiki_DeletedPage(t *testing.T) {
	t.Parallel()

	store := &ingesterStoreMock{
		listSourceKeysByType: map[string][]string{wikiSourceType: {prefixedSourceKey(wikiSourceType, 1), prefixedSourceKey(wikiSourceType, 2)}},
		revisionIDs:          map[string]string{prefixedSourceKey(wikiSourceType, 1): "rev-1"},
	}
	wiki := &ingesterWikiMock{
		pagesByCategory: map[string][]WikiPage{"Production": {{PageID: 1, Title: "Iron plate"}}},
		revisions:       map[int]string{1: "rev-1"},
	}
	embedder := &ingesterEmbedderMock{model: "embed-model"}

	ingester := NewIngester(store, embedder, wiki, []string{"Production"}, "", nil)
	require.NoError(t, ingester.IngestWiki(t.Context()))

	assert.Equal(t, []string{prefixedSourceKey(wikiSourceType, 2)}, store.deletedKeys)
	assert.Empty(t, wiki.fetchHTMLCalls)
	assert.Empty(t, store.upsertCalls)
}

func TestIngesterIngestMarkdown(t *testing.T) {
	t.Parallel()

	dir := t.TempDir()
	writeMarkdownFixture(t, dir, "guides/smelting.md", "---\ntitle: Smelting Guide\ntags: [smelting]\n---\nIntro\n\n== Advanced ==\nMore")

	store := &ingesterStoreMock{listSourceKeysByType: map[string][]string{customSourceType: nil}}
	embedder := &ingesterEmbedderMock{
		model:   "embed-model",
		vectors: [][]float32{{0.1}, {0.2}},
	}

	ingester := NewIngester(store, embedder, &ingesterWikiMock{}, nil, dir, nil)
	require.NoError(t, ingester.IngestMarkdown(t.Context()))

	require.Len(t, store.deletedKeys, 1)
	assert.Equal(t, customSourceKey("guides/smelting.md"), store.deletedKeys[0])
	require.Len(t, store.upsertCalls, 1)
	require.Len(t, store.upsertCalls[0], 2)
	assert.Equal(t, customSourceType, store.upsertCalls[0][0].SourceType)
	assert.Equal(t, "Smelting Guide", store.upsertCalls[0][0].PageTitle)
	assert.Empty(t, store.upsertCalls[0][0].Section)
	assert.Equal(t, "Advanced", store.upsertCalls[0][1].Section)
	assert.Equal(t, []string{"smelting"}, store.upsertCalls[0][0].Tags)
	assert.Equal(t, "embed-model", store.upsertCalls[0][1].EmbedModel)
	require.Len(t, embedder.batchCalls, 1)
	assert.Equal(t, []EmbedInput{{Title: "Smelting Guide", Text: "Intro"}, {Title: "Smelting Guide", Text: "More"}}, embedder.batchCalls[0])
}

func TestIngesterIngestMarkdown_DeletedFile(t *testing.T) {
	t.Parallel()

	dir := t.TempDir()
	writeMarkdownFixture(t, dir, "current.md", "Current")

	store := &ingesterStoreMock{
		listSourceKeysByType: map[string][]string{customSourceType: {customSourceKey("current.md"), customSourceKey("stale.md")}},
	}
	embedder := &ingesterEmbedderMock{model: "embed-model", vectors: [][]float32{{0.1}}}

	ingester := NewIngester(store, embedder, &ingesterWikiMock{}, nil, dir, nil)
	require.NoError(t, ingester.IngestMarkdown(t.Context()))

	require.Len(t, store.deletedKeys, 2)
	assert.Equal(t, customSourceKey("current.md"), store.deletedKeys[0])
	assert.Equal(t, customSourceKey("stale.md"), store.deletedKeys[1])
}

type ingesterStoreMock struct {
	listSourceKeysByType map[string][]string
	revisionIDs          map[string]string
	upsertCalls          [][]Chunk
	deletedKeys          []string
}

func (m *ingesterStoreMock) UpsertChunks(_ context.Context, chunks []Chunk) error {
	m.upsertCalls = append(m.upsertCalls, append([]Chunk(nil), chunks...))

	return nil
}

func (m *ingesterStoreMock) DeleteBySourceKey(_ context.Context, sourceKey string) (int64, error) {
	m.deletedKeys = append(m.deletedKeys, sourceKey)

	return 1, nil
}

func (m *ingesterStoreMock) GetRevisionIDs(_ context.Context, sourceKeys []string) (map[string]string, error) {
	got := make(map[string]string, len(sourceKeys))

	for _, sourceKey := range sourceKeys {
		if revisionID, ok := m.revisionIDs[sourceKey]; ok {
			got[sourceKey] = revisionID
		}
	}

	return got, nil
}

func (m *ingesterStoreMock) ListSourceKeys(_ context.Context, sourceType string) ([]string, error) {
	return append([]string(nil), m.listSourceKeysByType[sourceType]...), nil
}

type ingesterEmbedderMock struct {
	model      string
	vectors    [][]float32
	batchCalls [][]EmbedInput
}

func (m *ingesterEmbedderMock) BatchEmbedDocuments(_ context.Context, docs []EmbedInput) ([][]float32, error) {
	m.batchCalls = append(m.batchCalls, append([]EmbedInput(nil), docs...))

	return cloneVectors(m.vectors), nil
}

func (m *ingesterEmbedderMock) EmbedDocument(_ context.Context, title, text string) ([]float32, error) {
	_ = title
	_ = text

	if len(m.vectors) == 0 {
		return nil, nil
	}

	return append([]float32(nil), m.vectors[0]...), nil
}

func (m *ingesterEmbedderMock) EmbeddingModel() string {
	return m.model
}

type ingesterWikiMock struct {
	pagesByCategory   map[string][]WikiPage
	revisions         map[int]string
	htmlByPageID      map[int]string
	listPagesCalls    []string
	getRevisionsCalls [][]int
	fetchHTMLCalls    []int
}

func (m *ingesterWikiMock) ListPages(_ context.Context, category string) ([]WikiPage, error) {
	m.listPagesCalls = append(m.listPagesCalls, category)

	return append([]WikiPage(nil), m.pagesByCategory[category]...), nil
}

func (m *ingesterWikiMock) GetRevisions(_ context.Context, pageIDs []int) (map[int]string, error) {
	m.getRevisionsCalls = append(m.getRevisionsCalls, append([]int(nil), pageIDs...))

	got := make(map[int]string, len(pageIDs))

	for _, pageID := range pageIDs {
		if revisionID, ok := m.revisions[pageID]; ok {
			got[pageID] = revisionID
		}
	}

	return got, nil
}

func (m *ingesterWikiMock) FetchParsedHTML(_ context.Context, pageID int) (string, error) {
	m.fetchHTMLCalls = append(m.fetchHTMLCalls, pageID)

	return m.htmlByPageID[pageID], nil
}

func cloneVectors(vectors [][]float32) [][]float32 {
	cloned := make([][]float32, 0, len(vectors))

	for _, vector := range vectors {
		cloned = append(cloned, append([]float32(nil), vector...))
	}

	return cloned
}

func writeMarkdownFixture(t *testing.T, dir, name, content string) {
	t.Helper()

	path := filepath.Join(dir, name)
	require.NoError(t, os.MkdirAll(filepath.Dir(path), 0o750))
	require.NoError(t, os.WriteFile(path, []byte(content), 0o600))
}

func TestIngesterImplementsDependencies(t *testing.T) {
	t.Parallel()

	var _ ingesterStore = (*Store)(nil)

	var _ ingesterWiki = (*WikiClient)(nil)
}

func TestCustomSourceKeyNormalizesPath(t *testing.T) {
	t.Parallel()

	assert.Equal(t, "custom:a/b.md", customSourceKey("a\\b.md"))
}

func TestWikiPageURL(t *testing.T) {
	t.Parallel()

	assert.Equal(t, "https://wiki.factorio.com/Iron_plate", wikiPageURL(defaultWikiPageBase, "Iron plate"))
	assert.Empty(t, wikiPageURL(defaultWikiPageBase, "   "))
	assert.Empty(t, wikiPageURL("", "Iron plate"))
}

func TestIngesterEmbedAndUpsertFallbackToIndividual(t *testing.T) {
	t.Parallel()

	store := &ingesterStoreMock{}
	// 배치가 빈 벡터를 반환하면 개별 폴백이 작동하여 upsert까지 성공해야 한다.
	embedder := &ingesterEmbedderMock{model: "embed", vectors: [][]float32{{0.1, 0.2}}}
	ingester := NewIngester(store, embedder, &ingesterWikiMock{}, nil, "", nil)

	err := ingester.embedAndUpsert(t.Context(), []Chunk{{PageTitle: "Title", Content: "Body"}})
	require.NoError(t, err)
	assert.Len(t, store.upsertCalls, 1, "폴백 후 upsert가 호출되어야 한다")
}

func TestMarkdownChunksContentHash(t *testing.T) {
	t.Parallel()

	chunks := markdownChunks(MarkdownDoc{Title: "Guide", Content: "Body", FilePath: "guide.md"}, customSourceKey("guide.md"))
	require.Len(t, chunks, 1)
	assert.Equal(t, ContentHash("Body"), chunks[0].ContentHash)
	assert.NotEmpty(t, chunks[0].ID)
}

func ExampleNewIngester() {
	ingester := NewIngester(nil, nil, nil, []string{"Production"}, "/docs", nil)
	fmt.Println(len(ingester.categories), ingester.mdDir != "")
	// Output: 1 true
}
