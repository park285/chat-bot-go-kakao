package factorio

import (
	"context"
	"fmt"
	"log/slog"
	"net/url"
	"slices"
	"strconv"
	"strings"

	"github.com/google/uuid"
)

const (
	wikiSourceType      = "wiki"
	customSourceType    = "custom"
	defaultWikiPageBase = "https://wiki.factorio.com/"
)

// WikiSource는 추가 위키 소스(모드 위키 등)를 정의한다.
type WikiSource struct {
	Wiki         ingesterWiki
	Categories   []string
	SourcePrefix string
	PageBaseURL  string
}

type ingesterStore interface {
	UpsertChunks(ctx context.Context, chunks []Chunk) error
	DeleteBySourceKey(ctx context.Context, sourceKey string) (int64, error)
	GetRevisionIDs(ctx context.Context, sourceKeys []string) (map[string]string, error)
	ListSourceKeys(ctx context.Context, sourceType string) ([]string, error)
}

type ingesterEmbedder interface {
	BatchEmbedDocuments(ctx context.Context, docs []EmbedInput) ([][]float32, error)
	EmbedDocument(ctx context.Context, title, text string) ([]float32, error)
	EmbeddingModel() string
}

type ingesterWiki interface {
	ListPages(ctx context.Context, category string) ([]WikiPage, error)
	GetRevisions(ctx context.Context, pageIDs []int) (map[int]string, error)
	FetchParsedHTML(ctx context.Context, pageID int) (string, error)
}

type EmbedInput struct {
	Title string
	Text  string
}

type Ingester struct {
	store      ingesterStore
	embedder   ingesterEmbedder
	wiki       ingesterWiki
	categories []string
	mdDir      string
	logger     *slog.Logger
}

type wikiIngestPage struct {
	page       WikiPage
	sourceKey  string
	revisionID string
}

func NewIngester(store ingesterStore, embedder ingesterEmbedder, wiki ingesterWiki, categories []string, mdDir string, logger *slog.Logger) *Ingester {
	if logger == nil {
		logger = slog.Default()
	}

	return &Ingester{
		store:      store,
		embedder:   embedder,
		wiki:       wiki,
		categories: append([]string(nil), categories...),
		mdDir:      strings.TrimSpace(mdDir),
		logger:     logger,
	}
}

// IngestWiki는 기본 팩토리오 위키의 변경된 페이지를 재수집하고 삭제된 페이지를 정리한다.
func (i *Ingester) IngestWiki(ctx context.Context) error {
	if err := i.ingestWikiFrom(ctx, i.wiki, i.categories, wikiSourceType, defaultWikiPageBase); err != nil {
		return fmt.Errorf("ingest default wiki: %w", err)
	}

	return nil
}

// IngestWikiSource는 추가 위키 소스(모드 위키 등)의 데이터를 수집한다.
func (i *Ingester) IngestWikiSource(ctx context.Context, src WikiSource) error {
	if err := i.ingestWikiFrom(ctx, src.Wiki, src.Categories, src.SourcePrefix, src.PageBaseURL); err != nil {
		return fmt.Errorf("ingest wiki source %q: %w", src.SourcePrefix, err)
	}

	return nil
}

func (i *Ingester) ingestWikiFrom(
	ctx context.Context,
	wiki ingesterWiki,
	categories []string,
	sourcePrefix, pageBaseURL string,
) error {
	pages, err := collectWikiPagesFrom(ctx, wiki, categories)
	if err != nil {
		return fmt.Errorf("collect wiki pages: %w", err)
	}

	currentKeys, pageIDs, pageByKey := buildWikiPageIndexWith(pages, sourcePrefix)

	storedKeys, err := i.store.ListSourceKeys(ctx, sourcePrefix)
	if err != nil {
		return fmt.Errorf("list stored wiki source keys: %w", err)
	}

	if ingestErr := i.ingestChangedFrom(ctx, wiki, sourcePrefix, pageBaseURL, currentKeys, pageIDs, pageByKey); ingestErr != nil {
		return fmt.Errorf("ingest changed wiki pages: %w", ingestErr)
	}

	if deleteErr := i.deleteStaleSourceKeys(ctx, storedKeys, currentKeys); deleteErr != nil {
		return fmt.Errorf("delete stale wiki source keys: %w", deleteErr)
	}

	return nil
}

// IngestMarkdown는 마크다운 문서를 전체 교체 방식으로 수집하고 삭제된 파일을 정리한다.
func (i *Ingester) IngestMarkdown(ctx context.Context) error {
	docs, err := LoadMarkdownDir(i.mdDir)
	if err != nil {
		return fmt.Errorf("load markdown docs: %w", err)
	}

	currentKeys, ingestErr := i.ingestMarkdownDocs(ctx, docs)
	if ingestErr != nil {
		return fmt.Errorf("ingest markdown docs: %w", ingestErr)
	}

	storedKeys, err := i.store.ListSourceKeys(ctx, customSourceType)
	if err != nil {
		return fmt.Errorf("list stored markdown source keys: %w", err)
	}

	if deleteErr := i.deleteStaleSourceKeys(ctx, storedKeys, currentKeys); deleteErr != nil {
		return fmt.Errorf("delete stale markdown source keys: %w", deleteErr)
	}

	return nil
}

func (i *Ingester) ingestMarkdownDocs(ctx context.Context, docs []MarkdownDoc) (map[string]struct{}, error) {
	currentKeys := make(map[string]struct{}, len(docs))

	for _, doc := range docs {
		sourceKey := customSourceKey(doc.FilePath)

		currentKeys[sourceKey] = struct{}{}

		if err := i.replaceMarkdownDoc(ctx, doc, sourceKey); err != nil {
			return nil, fmt.Errorf("replace markdown doc %q: %w", doc.FilePath, err)
		}
	}

	return currentKeys, nil
}

func collectWikiPagesFrom(ctx context.Context, wiki ingesterWiki, categories []string) ([]WikiPage, error) {
	pages := make([]WikiPage, 0)

	for _, category := range categories {
		listed, err := wiki.ListPages(ctx, category)
		if err != nil {
			return nil, fmt.Errorf("list wiki pages for category %q: %w", category, err)
		}

		pages = append(pages, listed...)
	}

	return dedupeWikiPages(pages), nil
}

func buildWikiPageIndexWith(pages []WikiPage, sourcePrefix string) (map[string]struct{}, []int, map[string]WikiPage) { //nolint:gocritic // 세 반환값 조합은 이름 없이 두는 편이 규칙 충돌을 줄인다.
	currentKeys := make(map[string]struct{}, len(pages))
	pageIDs := make([]int, 0, len(pages))
	pageByKey := make(map[string]WikiPage, len(pages))

	for _, page := range pages {
		sourceKey := prefixedSourceKey(sourcePrefix, page.PageID)

		currentKeys[sourceKey] = struct{}{}

		pageIDs = append(pageIDs, page.PageID)
		pageByKey[sourceKey] = page
	}

	return currentKeys, pageIDs, pageByKey
}

func (i *Ingester) ingestChangedFrom( //nolint:cyclop // 오케스트레이션 함수로 분기보다 순차 호출 중심이다.
	ctx context.Context,
	wiki ingesterWiki,
	sourcePrefix, pageBaseURL string,
	currentKeys map[string]struct{},
	pageIDs []int,
	pageByKey map[string]WikiPage,
) error {
	storedRevisions, err := i.store.GetRevisionIDs(ctx, mapKeysSorted(currentKeys))
	if err != nil {
		return fmt.Errorf("get stored wiki revisions: %w", err)
	}

	currentRevisions, err := wiki.GetRevisions(ctx, pageIDs)
	if err != nil {
		return fmt.Errorf("get current wiki revisions: %w", err)
	}

	for _, page := range changedWikiPages(pageByKey, storedRevisions, currentRevisions) {
		if err := i.replaceWikiPageFrom(ctx, page, wiki, sourcePrefix, pageBaseURL); err != nil {
			return fmt.Errorf("replace wiki page %s: %w", page.sourceKey, err)
		}
	}

	return nil
}

func changedWikiPages(
	pageByKey map[string]WikiPage,
	storedRevisions map[string]string,
	currentRevisions map[int]string,
) []wikiIngestPage {
	changed := make([]wikiIngestPage, 0, len(pageByKey))

	for _, sourceKey := range mapKeysSorted(pageByKey) {
		page := pageByKey[sourceKey]

		revisionID := strings.TrimSpace(currentRevisions[page.PageID])
		if revisionID == "" || storedRevisions[sourceKey] == revisionID {
			continue
		}

		changed = append(changed, wikiIngestPage{page: page, sourceKey: sourceKey, revisionID: revisionID})
	}

	return changed
}

func (i *Ingester) replaceWikiPageFrom(ctx context.Context, page wikiIngestPage, wiki ingesterWiki, sourceType, pageBaseURL string) error {
	if _, err := i.store.DeleteBySourceKey(ctx, page.sourceKey); err != nil {
		return fmt.Errorf("delete wiki chunks for %s: %w", page.sourceKey, err)
	}

	rawHTML, err := wiki.FetchParsedHTML(ctx, page.page.PageID)
	if err != nil {
		return fmt.Errorf("fetch parsed html for wiki page %d: %w", page.page.PageID, err)
	}

	chunks := ChunkDocument(page.page.Title, rawHTML, page.sourceKey, wikiPageURL(pageBaseURL, page.page.Title), page.revisionID, nil)
	setChunkSourceType(chunks, sourceType)

	if err := i.embedAndUpsert(ctx, chunks); err != nil {
		return fmt.Errorf("store wiki page %d: %w", page.page.PageID, err)
	}

	return nil
}

func (i *Ingester) replaceMarkdownDoc(ctx context.Context, doc MarkdownDoc, sourceKey string) error {
	if _, err := i.store.DeleteBySourceKey(ctx, sourceKey); err != nil {
		return fmt.Errorf("delete markdown chunks for %s: %w", sourceKey, err)
	}

	chunks := markdownChunks(doc, sourceKey)
	if err := i.embedAndUpsert(ctx, chunks); err != nil {
		return fmt.Errorf("store markdown doc %q: %w", doc.FilePath, err)
	}

	return nil
}

func markdownChunks(doc MarkdownDoc, sourceKey string) []Chunk {
	sections := SplitSections(doc.Content)

	chunks := make([]Chunk, 0, len(sections))
	for idx, section := range sections {
		chunks = append(chunks, Chunk{
			ID:          uuid.NewString(),
			SourceType:  customSourceType,
			SourceKey:   sourceKey,
			PageTitle:   doc.Title,
			Section:     section.Heading,
			ChunkIndex:  idx,
			Content:     section.Body,
			ContentHash: ContentHash(section.Body),
			Tags:        append([]string(nil), doc.Tags...),
		})
	}

	return chunks
}

func (i *Ingester) embedAndUpsert(ctx context.Context, chunks []Chunk) error {
	if len(chunks) == 0 {
		return nil
	}

	embeddings, err := i.batchEmbed(ctx, chunks)
	if err != nil {
		return fmt.Errorf("embed chunks: %w", err)
	}

	assignEmbeddings(chunks, embeddings, i.embedder.EmbeddingModel())

	if err := i.store.UpsertChunks(ctx, chunks); err != nil {
		return fmt.Errorf("upsert chunks: %w", err)
	}

	return nil
}

func (i *Ingester) batchEmbed(ctx context.Context, chunks []Chunk) ([][]float32, error) {
	docs := make([]EmbedInput, 0, len(chunks))
	for idx := range chunks {
		docs = append(docs, EmbedInput{Title: chunks[idx].PageTitle, Text: chunks[idx].Content})
	}

	embeddings, err := i.embedder.BatchEmbedDocuments(ctx, docs)
	if err == nil && len(embeddings) == len(chunks) {
		return embeddings, nil
	}

	// 배치 실패 시 개별 호출로 폴백.
	if i.logger != nil {
		i.logger.Warn("batch_embed_fallback_to_individual", slog.Any("error", err), slog.Int("count", len(chunks)))
	}

	individual, individualErr := i.embedIndividually(ctx, chunks)
	if individualErr != nil {
		return nil, fmt.Errorf("individual embed fallback: %w", individualErr)
	}

	return individual, nil
}

func (i *Ingester) embedIndividually(ctx context.Context, chunks []Chunk) ([][]float32, error) {
	embeddings := make([][]float32, 0, len(chunks))

	for idx := range chunks {
		vec, err := i.embedder.EmbedDocument(ctx, chunks[idx].PageTitle, chunks[idx].Content)
		if err != nil {
			return nil, fmt.Errorf("embed chunk %d of %q: %w", idx, chunks[idx].PageTitle, err)
		}

		embeddings = append(embeddings, vec)
	}

	return embeddings, nil
}

func assignEmbeddings(chunks []Chunk, embeddings [][]float32, model string) {
	for idx := range chunks {
		chunks[idx].Embedding = embeddings[idx]
		chunks[idx].EmbedModel = model
	}
}

func setChunkSourceType(chunks []Chunk, sourceType string) {
	for idx := range chunks {
		chunks[idx].SourceType = sourceType
	}
}

func staleSourceKeys(currentKeys map[string]struct{}, storedKeys []string) []string {
	stale := make([]string, 0)

	for _, sourceKey := range storedKeys {
		if _, ok := currentKeys[sourceKey]; ok {
			continue
		}

		stale = append(stale, sourceKey)
	}

	slices.Sort(stale)

	return stale
}

func (i *Ingester) deleteStaleSourceKeys(ctx context.Context, storedKeys []string, currentKeys map[string]struct{}) error {
	for _, sourceKey := range staleSourceKeys(currentKeys, storedKeys) {
		if _, err := i.store.DeleteBySourceKey(ctx, sourceKey); err != nil {
			return fmt.Errorf("delete source key %s: %w", sourceKey, err)
		}
	}

	return nil
}

func dedupeWikiPages(pages []WikiPage) []WikiPage {
	seen := make(map[int]struct{}, len(pages))
	unique := make([]WikiPage, 0, len(pages))

	for _, page := range pages {
		if _, ok := seen[page.PageID]; ok {
			continue
		}

		seen[page.PageID] = struct{}{}
		unique = append(unique, page)
	}

	return unique
}

func mapKeysSorted[V any](items map[string]V) []string {
	keys := make([]string, 0, len(items))

	for key := range items {
		keys = append(keys, key)
	}

	slices.Sort(keys)

	return keys
}

func prefixedSourceKey(prefix string, pageID int) string {
	return prefix + ":" + strconv.Itoa(pageID)
}

func customSourceKey(path string) string {
	return customSourceType + ":" + filepathSlash(path)
}

func wikiPageURL(pageBaseURL, title string) string {
	if strings.TrimSpace(title) == "" || strings.TrimSpace(pageBaseURL) == "" {
		return ""
	}

	return pageBaseURL + url.PathEscape(strings.ReplaceAll(title, " ", "_"))
}

func filepathSlash(path string) string {
	return strings.ReplaceAll(strings.TrimSpace(path), "\\", "/")
}
