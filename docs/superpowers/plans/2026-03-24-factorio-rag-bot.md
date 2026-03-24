# Factorio RAG Bot Implementation Plan

> **For agentic workers:** REQUIRED SUB-SKILL: Use superpowers:subagent-driven-development (recommended) or superpowers:executing-plans to implement this plan task-by-task. Steps use checkbox (`- [ ]`) syntax for tracking.

**Goal:** Factorio 게임 특화 질답 봇 — MediaWiki + 마크다운 RAG 파이프라인, 전용 pgvector 검색, CLIProxy 답변 생성, Iris /reply 응답.

**Architecture:** 독립 바이너리 2개 (`cmd/factorio-bot`, `cmd/factorio-ingest`) + 도메인 패키지 `internal/factorio` + DI 조립 패키지 `internal/factorioapp`, `internal/factorioingestapp`. 기존 `internal/gemini` (임베딩), `internal/cliproxy` (LLM), `iris-client-go` (webhook/reply), `internal/config` (환경변수), `internal/prompt` (템플릿 포매팅) 재활용.

**Tech Stack:** Go 1.26, pgvector (HNSW), database/sql + pgx, Gemini Embedding API, MediaWiki API, testify

**Spec:** `docs/superpowers/specs/2026-03-24-factorio-rag-bot-design.md`

---

## File Structure

| Action | Path | Responsibility |
|--------|------|----------------|
| Create | `internal/factorio/store.go` | factorio_documents DDL, Store struct, migration, vector search, CRUD |
| Create | `internal/factorio/store_test.go` | Store 단위 테스트 |
| Create | `internal/factorio/store_integration_test.go` | Store 통합 테스트 (실제 pgvector) |
| Create | `internal/factorio/chunker.go` | HTML→텍스트, 섹션 분할, ContentHash |
| Create | `internal/factorio/chunker_test.go` | 청커 단위 테스트 |
| Create | `internal/factorio/wiki.go` | MediaWiki API 클라이언트 |
| Create | `internal/factorio/wiki_test.go` | Wiki 클라이언트 단위 테스트 (httptest) |
| Create | `internal/factorio/markdown.go` | data/factorio/ 마크다운 로더 + 프론트매터 |
| Create | `internal/factorio/markdown_test.go` | 마크다운 로더 단위 테스트 |
| Create | `internal/factorio/ingest.go` | Ingestion orchestrator + 삭제 감지 |
| Create | `internal/factorio/ingest_test.go` | Ingest 오케스트레이터 단위 테스트 |
| Create | `internal/factorio/prompt.go` | 검색 결과 → 프롬프트 조립 (`internal/prompt.FormatTemplate` 재사용) |
| Create | `internal/factorio/prompt_test.go` | 프롬프트 조립 단위 테스트 |
| Create | `internal/factorio/bot.go` | prefix 파싱, 검색+답변 orchestration |
| Create | `internal/factorio/bot_test.go` | 봇 핸들러 단위 테스트 |
| Create | `internal/factorio/adapter.go` | CLIProxy + Gemini consumer-side 어댑터 |
| Create | `internal/factorioapp/app.go` | cmd/factorio-bot DI 조립 |
| Create | `internal/factorioingestapp/app.go` | cmd/factorio-ingest DI 조립 |
| Create | `cmd/factorio-bot/main.go` | 봇 서버 엔트리포인트 |
| Create | `cmd/factorio-ingest/main.go` | 인제스트 CLI 엔트리포인트 (`--migrate` 플래그 정의) |
| Modify | `internal/config/config.go` | Factorio Config 필드 추가 |
| Modify | `internal/config/load.go` | LoadFactorioBot(), LoadFactorioIngest() 추가 |
| Create | `internal/config/load_factorio.go` | applyFactorioBotEnvConfig, applyFactorioIngestEnvConfig |
| Modify | `internal/config/validate.go` | ValidateFactorioBot(), ValidateFactorioIngest() 추가 |
| Create | `configs/prompts.factorio.yml` | 팩토리오 봇 시스템 프롬프트 템플릿 |
| Modify | `scripts/build-go-binaries.sh` | factorio-bot, factorio-ingest 빌드 추가 |
| Create | `data/factorio/README.md` | 커스텀 마크다운 지식 베이스 가이드 |

---

### Task 1: Store — Chunk 타입, DDL, 마이그레이션

**Files:**
- Create: `internal/factorio/store.go`
- Create: `internal/factorio/store_test.go`

- [ ] **Step 1: Store 타입 테스트 작성**

`internal/factorio/store_test.go` — Store 생성과 Chunk 타입이 존재하는지 컴파일 레벨 검증:
```go
package factorio_test

import (
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/factorio"
	"github.com/stretchr/testify/assert"
)

func TestSearchOptionsDefaults(t *testing.T) {
	t.Parallel()

	opts := factorio.SearchOptions{}
	assert.Equal(t, 0, opts.TopK)     // 기본값은 Search 내부에서 적용
	assert.Equal(t, 0.0, opts.MinScore)
}
```

- [ ] **Step 2: 테스트 실행 → 실패 확인**

Run: `go test ./internal/factorio/ -run TestSearchOptionsDefaults -v`
Expected: FAIL — `factorio` 패키지 없음

- [ ] **Step 3: Chunk, SearchResult, SearchOptions, Store struct + NewStore + Migrate + Close 구현**

`internal/factorio/store.go` — Chunk 타입에 `ContentHash` 필드만 포함. 해시 생성 함수는 Task 3(chunker)에서 구현.

```go
package factorio

import (
	"context"
	"database/sql"
	"fmt"
	"log/slog"
	"time"

	_ "github.com/jackc/pgx/v5/stdlib"
)

const embeddingDim = 1536

type Chunk struct {
	ID, SourceType, SourceKey, SourceURL string
	PageTitle, Section                   string
	ChunkIndex                           int
	Content, ContentHash                 string
	Tags                                 []string
	EmbedModel                           string
	Embedding                            []float32
	RevisionID                           string
	CreatedAt, UpdatedAt                 time.Time
}

type SearchResult struct {
	Chunk
	Score float64
}

type SearchOptions struct {
	TopK     int
	MinScore float64
}

type StoreOptions struct {
	MaxOpenConns    int
	MaxIdleConns    int
	ConnMaxLifetime time.Duration
}

type Store struct {
	db     *sql.DB
	logger *slog.Logger
}

func NewStore(ctx context.Context, databaseURL string, opts StoreOptions, logger *slog.Logger) (*Store, error) { ... }
func (s *Store) Migrate(ctx context.Context) error { ... } // DDL from spec
func (s *Store) Close() error { return s.db.Close() }
```

- [ ] **Step 4: 테스트 실행 → 성공 확인**

Run: `go test ./internal/factorio/ -run TestSearchOptionsDefaults -v`
Expected: PASS

- [ ] **Step 5: Commit**

```bash
git add internal/factorio/store.go internal/factorio/store_test.go
git commit -m "feat(factorio): add Store struct, Chunk types, migration DDL"
```

---

### Task 2: Store — UpsertChunks, DeleteBySourceKey, Search, GetRevisionIDs

**Files:**
- Modify: `internal/factorio/store.go`
- Modify: `internal/factorio/store_test.go`

이 태스크의 메서드는 DB를 필요로 한다. 단위 테스트에서는 consumer-side 인터페이스를 정의하고 mock으로 호출 계약을 검증한다. 실제 DB 검증은 Task 13(통합 테스트)에서 수행.

- [ ] **Step 1: consumer-side 인터페이스 + mock 테스트 작성**

```go
func TestStoreImplementsInterfaces(t *testing.T) {
	t.Parallel()
	// Store가 bot/ingest에서 요구하는 인터페이스를 만족하는지 컴파일 타임 검증
	var _ interface {
		UpsertChunks(ctx context.Context, chunks []factorio.Chunk) error
		DeleteBySourceKey(ctx context.Context, sourceKey string) (int64, error)
		Search(ctx context.Context, embedding []float32, opts factorio.SearchOptions) ([]factorio.SearchResult, error)
		GetRevisionIDs(ctx context.Context, sourceKeys []string) (map[string]string, error)
		ListSourceKeys(ctx context.Context, sourceType string) ([]string, error)
	} = (*factorio.Store)(nil)
}
```

- [ ] **Step 2: 테스트 실행 → 실패 확인**

Run: `go test ./internal/factorio/ -run TestStoreImplementsInterfaces -v`
Expected: FAIL — 메서드 없음

- [ ] **Step 3: UpsertChunks 구현**

`store.go` — 트랜잭션 내에서 prepared statement로 batch upsert. `ON CONFLICT (source_key, chunk_index) DO UPDATE`.

- [ ] **Step 4: DeleteBySourceKey 구현**

`DELETE FROM factorio_documents WHERE source_key = $1`, `RowsAffected` 반환.

- [ ] **Step 5: Search 구현**

cosine similarity: `1 - (embedding <=> $1)`, `WHERE >= $2`, `ORDER BY`, `LIMIT $3`. `pgvector.NewVector` 사용.

- [ ] **Step 6: GetRevisionIDs 구현**

`SELECT DISTINCT source_key, revision_id ... WHERE source_key = ANY($1)`. 증분 ingest에서 변경 감지용.

- [ ] **Step 7: ListSourceKeys 구현**

`SELECT DISTINCT source_key FROM factorio_documents WHERE source_type = $1`. 삭제 감지용 — DB에 존재하는 source_key 전체 목록을 source_type별로 조회.

- [ ] **Step 8: 테스트 실행 → 성공 확인**

Run: `go test ./internal/factorio/ -run TestStoreImplementsInterfaces -v`
Expected: PASS

- [ ] **Step 8: Commit**

```bash
git add internal/factorio/store.go internal/factorio/store_test.go
git commit -m "feat(factorio): add Store CRUD — UpsertChunks, DeleteBySourceKey, Search, GetRevisionIDs"
```

---

### Task 3: Chunker — HTML→텍스트, 섹션 분할, ContentHash

**Files:**
- Create: `internal/factorio/chunker.go`
- Create: `internal/factorio/chunker_test.go`

- [ ] **Step 1: ContentHash 테스트 작성**

```go
func TestContentHash(t *testing.T) {
	t.Parallel()

	tests := []struct {
		name   string
		a, b   string
		same   bool
	}{
		{name: "identical", a: "iron plate", b: "iron plate", same: true},
		{name: "whitespace normalized", a: "  iron  plate \n", b: "iron plate", same: true},
		{name: "different content", a: "iron plate", b: "copper plate", same: false},
	}

	for _, tt := range tests {
		t.Run(tt.name, func(t *testing.T) {
			t.Parallel()
			ha, hb := factorio.ContentHash(tt.a), factorio.ContentHash(tt.b)
			assert.Len(t, ha, 64)
			if tt.same {
				assert.Equal(t, ha, hb)
			} else {
				assert.NotEqual(t, ha, hb)
			}
		})
	}
}
```

- [ ] **Step 2: 테스트 실행 → 실패 확인**

Run: `go test ./internal/factorio/ -run TestContentHash -v`
Expected: FAIL

- [ ] **Step 3: ContentHash 구현**

`internal/factorio/chunker.go`:
```go
func ContentHash(content string) string {
	normalized := strings.Join(strings.Fields(content), " ")
	h := sha256.Sum256([]byte(normalized))
	return hex.EncodeToString(h[:])
}
```

- [ ] **Step 4: 테스트 실행 → 성공 확인**

- [ ] **Step 5: HTMLToText 테스트 작성**

```go
func TestHTMLToText(t *testing.T) {
	t.Parallel()
	tests := []struct {
		name, html, want string
	}{
		{name: "plain paragraph", html: "<p>Iron plate is a basic item.</p>", want: "Iron plate is a basic item."},
		{name: "strips toc and navbox", html: `<div class="toc">TOC</div><p>Content</p><div class="navbox">Nav</div>`, want: "Content"},
		{name: "infobox table", html: `<table class="infobox"><tr><th>Stack size</th><td>100</td></tr></table>`, want: "Stack size: 100"},
		{name: "list items", html: "<ul><li>Item A</li><li>Item B</li></ul>", want: "- Item A\n- Item B"},
		{name: "nested tags stripped", html: "<p><b>Bold</b> and <i>italic</i></p>", want: "Bold and italic"},
	}
	for _, tt := range tests {
		t.Run(tt.name, func(t *testing.T) {
			t.Parallel()
			assert.Equal(t, tt.want, factorio.HTMLToText(tt.html))
		})
	}
}
```

- [ ] **Step 6: 테스트 실행 → 실패 확인**

- [ ] **Step 7: HTMLToText 구현**

`golang.org/x/net/html` Tokenizer로 순회. `stripClasses` 맵으로 불필요 요소 제거, `<table class="infobox">` → `key: value`, `<li>` → `- item`.

- [ ] **Step 8: 테스트 실행 → 성공 확인**

- [ ] **Step 9: SplitSections 테스트 작성**

```go
func TestSplitSections(t *testing.T) {
	t.Parallel()
	tests := []struct {
		name string
		text string
		want []factorio.Section
	}{
		{name: "no headings", text: "Intro text.", want: []factorio.Section{{Heading: "", Body: "Intro text."}}},
		{name: "multiple", text: "Intro\n\n== Production ==\nDetails\n\n== Usage ==\nCircuits", want: []factorio.Section{
			{Heading: "", Body: "Intro"},
			{Heading: "Production", Body: "Details"},
			{Heading: "Usage", Body: "Circuits"},
		}},
		{name: "empty section skipped", text: "== Empty ==\n\n== Full ==\nContent", want: []factorio.Section{
			{Heading: "Full", Body: "Content"},
		}},
	}
	for _, tt := range tests {
		t.Run(tt.name, func(t *testing.T) {
			t.Parallel()
			got := factorio.SplitSections(tt.text)
			require.Len(t, got, len(tt.want))
			for i := range tt.want {
				assert.Equal(t, tt.want[i].Heading, got[i].Heading)
				assert.Equal(t, tt.want[i].Body, got[i].Body)
			}
		})
	}
}
```

- [ ] **Step 10: SplitSections 구현**

정규식 `^==\s*(.+?)\s*==$` 로 헤딩 감지. 빈 Body 섹션 skip.

- [ ] **Step 11: 테스트 실행 → 성공 확인**

- [ ] **Step 12: SplitLongSection 테스트 + 구현**

섹션이 `maxChunkChars`(기본 2000자, ~500토큰 근사)를 초과하면 문장 경계(`.\n`, `. `)에서 재분할:
```go
func TestSplitLongSection(t *testing.T) {
	t.Parallel()
	long := strings.Repeat("This is a sentence. ", 200) // ~4000자
	parts := factorio.SplitLongSection(long, 2000)
	require.Greater(t, len(parts), 1)
	for _, p := range parts {
		assert.LessOrEqual(t, len(p), 2100) // 약간의 오차 허용
	}
}
```

구현: 문장 경계에서 분할, 경계를 찾지 못하면 maxChunkChars 위치에서 강제 분할.

- [ ] **Step 13: 테스트 실행 → 성공 확인**

- [ ] **Step 14: ChunkDocument 테스트 + 구현**

`ChunkDocument(pageTitle, rawHTML, sourceKey, sourceURL, revisionID string, tags []string) []Chunk` — HTMLToText → SplitSections → SplitLongSection(필요 시) → 섹션별 Chunk 생성 + ContentHash. 테스트: 입력 HTML에서 올바른 청크 수, source_key, chunk_index, content_hash, 긴 섹션 재분할 검증.

- [ ] **Step 13: 테스트 실행 → 성공 확인**

- [ ] **Step 14: Commit**

```bash
git add internal/factorio/chunker.go internal/factorio/chunker_test.go
git commit -m "feat(factorio): add HTML-to-text chunker with section splitting and ContentHash"
```

---

### Task 4: Wiki 클라이언트 — MediaWiki API

**Files:**
- Create: `internal/factorio/wiki.go`
- Create: `internal/factorio/wiki_test.go`

- [ ] **Step 1: ListPages 테스트 (httptest mock)**

```go
func TestWikiClientListPages(t *testing.T) {
	t.Parallel()
	srv := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		assert.Equal(t, "query", r.URL.Query().Get("action"))
		assert.Equal(t, "categorymembers", r.URL.Query().Get("list"))
		w.Header().Set("Content-Type", "application/json")
		w.Write([]byte(`{"query":{"categorymembers":[{"pageid":123,"title":"Iron plate"},{"pageid":456,"title":"Copper plate"}]}}`))
	}))
	defer srv.Close()
	client := factorio.NewWikiClient(srv.URL, nil)
	pages, err := client.ListPages(context.Background(), "Items")
	require.NoError(t, err)
	require.Len(t, pages, 2)
	assert.Equal(t, 123, pages[0].PageID)
}
```

- [ ] **Step 2: 테스트 실행 → 실패 확인**

- [ ] **Step 3: WikiClient + ListPages 구현**

`action=query&list=categorymembers&cmtitle=Category:{category}&cmlimit=500&format=json`. `cmcontinue` 페이징.

- [ ] **Step 4: 테스트 실행 → 성공 확인**

- [ ] **Step 5: GetRevisions 테스트 (httptest)**

`action=query&prop=revisions&rvprop=ids&pageids=123|456`. 반환: `map[int]string{123: "1001", 456: "2002"}`.

- [ ] **Step 6: GetRevisions 구현**

- [ ] **Step 7: 테스트 실행 → 성공 확인**

- [ ] **Step 8: FetchParsedHTML 테스트 (httptest)**

`action=parse&pageid=123&prop=text&format=json`. 반환: parsed HTML string.

- [ ] **Step 9: FetchParsedHTML 구현**

- [ ] **Step 10: 테스트 실행 → 성공 확인**

- [ ] **Step 11: 에러 케이스 테스트 — 네트워크 에러, 빈 응답, missing 페이지**

```go
func TestWikiClientListPages_ServerError(t *testing.T) {
	t.Parallel()
	srv := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		w.WriteHeader(http.StatusInternalServerError)
	}))
	defer srv.Close()
	client := factorio.NewWikiClient(srv.URL, nil)
	_, err := client.ListPages(context.Background(), "Items")
	assert.Error(t, err)
}
```

- [ ] **Step 12: Commit**

```bash
git add internal/factorio/wiki.go internal/factorio/wiki_test.go
git commit -m "feat(factorio): add MediaWiki API client — ListPages, GetRevisions, FetchParsedHTML"
```

---

### Task 5: 마크다운 로더

**Files:**
- Create: `internal/factorio/markdown.go`
- Create: `internal/factorio/markdown_test.go`
- Create: `data/factorio/README.md`

- [ ] **Step 1: LoadMarkdownDir 테스트 — 정상 케이스 + 빈 디렉토리 + 프론트매터 없음**

```go
func TestLoadMarkdownDir(t *testing.T) {
	t.Parallel()
	tests := []struct {
		name     string
		files    map[string]string // filename -> content
		wantLen  int
		wantErr  bool
	}{
		{
			name:    "single file with frontmatter",
			files:   map[string]string{"smelting.md": "---\ntitle: Smelting Guide\ntags: [smelting]\n---\n\nIron ore smelts."},
			wantLen: 1,
		},
		{name: "empty dir", files: nil, wantLen: 0},
		{
			name:    "no frontmatter uses filename",
			files:   map[string]string{"tips.md": "Just some tips."},
			wantLen: 1,
		},
	}
	for _, tt := range tests {
		t.Run(tt.name, func(t *testing.T) {
			t.Parallel()
			dir := t.TempDir()
			for name, content := range tt.files {
				os.WriteFile(filepath.Join(dir, name), []byte(content), 0o644)
			}
			docs, err := factorio.LoadMarkdownDir(dir)
			if tt.wantErr {
				assert.Error(t, err)
			} else {
				require.NoError(t, err)
				assert.Len(t, docs, tt.wantLen)
			}
		})
	}
}
```

- [ ] **Step 2: 테스트 실행 → 실패 확인**

- [ ] **Step 3: MarkdownDoc + LoadMarkdownDir 구현**

프론트매터 분리(`---` 구분자), YAML 파싱(title, tags). 프론트매터 없으면 파일명을 title로 사용.

- [ ] **Step 4: 테스트 실행 → 성공 확인**

- [ ] **Step 5: data/factorio/README.md 생성**

- [ ] **Step 6: Commit**

```bash
git add internal/factorio/markdown.go internal/factorio/markdown_test.go data/factorio/README.md
git commit -m "feat(factorio): add markdown knowledge base loader with frontmatter"
```

---

### Task 6: Config — LoadFactorioBot, LoadFactorioIngest, Validate

**Files:**
- Modify: `internal/config/config.go`
- Modify: `internal/config/load.go`
- Create: `internal/config/load_factorio.go`
- Modify: `internal/config/validate.go`

- [ ] **Step 1: Config struct에 Factorio 필드 추가**

기존 flat struct 패턴. 기존 `Config` struct 하단에 Factorio 블록 추가:
```go
// Factorio Bot
FactorioIrisToken, FactorioIrisReplyURL     string
FactorioCLIProxyURL, FactorioCLIProxyModel  string
FactorioDBDSN, FactorioValkeyAddr           string
FactorioGeminiAPIKey                        string
FactorioSearchTopK                          int
FactorioSearchMinScore                      float64
FactorioListenAddr                          string
// Factorio Ingest
FactorioWikiBaseURL    string
FactorioWikiCategories []string
FactorioMarkdownDir    string
```

- [ ] **Step 2: load_factorio.go 섹션 로더 생성**

기존 `env()`, `envOrFile()`, `envInt()`, `envFloat()`, `envList()` 헬퍼 사용. 정확한 시그니처는 `internal/config/load_sections.go`에서 확인 후 맞춤.

- [ ] **Step 3: load.go에 LoadFactorioBot, LoadFactorioIngest 추가**

기존 `LoadBot()` 패턴 따름: `loadConfigFromEnv(level)` → `applyFactorio*EnvConfig` → `Validate*`.

- [ ] **Step 4: validate.go에 ValidateFactorioBot, ValidateFactorioIngest 추가**

필수 필드 검증: `FactorioDBDSN`, `FactorioGeminiAPIKey`, `FactorioIrisToken` (bot), `FactorioWikiBaseURL` (ingest).

- [ ] **Step 5: 기존 config 테스트 깨지지 않는지 확인**

Run: `go test ./internal/config/ -v`
Expected: PASS

- [ ] **Step 6: Commit**

```bash
git add internal/config/config.go internal/config/load.go internal/config/load_factorio.go internal/config/validate.go
git commit -m "feat(config): add LoadFactorioBot, LoadFactorioIngest with validation"
```

---

### Task 7: Ingest Orchestrator + 삭제 감지

**Files:**
- Create: `internal/factorio/ingest.go`
- Create: `internal/factorio/ingest_test.go`

- [ ] **Step 1: Ingester 인터페이스 정의 + IngestWiki 테스트**

consumer-side 인터페이스로 wiki/store/embedder를 mock. `ingesterStore`는 `ListSourceKeys`를 포함:
```go
type ingesterStore interface {
	UpsertChunks(ctx context.Context, chunks []Chunk) error
	DeleteBySourceKey(ctx context.Context, sourceKey string) (int64, error)
	GetRevisionIDs(ctx context.Context, sourceKeys []string) (map[string]string, error)
	ListSourceKeys(ctx context.Context, sourceType string) ([]string, error)
}

func TestIngesterIngestWiki_ChangedPage(t *testing.T) {
	t.Parallel()
	// mock wiki: ListPages → [{PageID:123, Title:"Iron plate"}]
	// mock wiki: GetRevisions → {123: "rev2"}
	// mock store: GetRevisionIDs → {"wiki:123": "rev1"} (변경됨)
	// mock store: DeleteBySourceKey("wiki:123") 호출 검증
	// mock wiki: FetchParsedHTML(123) → "<p>Content</p>"
	// mock embedder: BatchEmbedDocuments → 임의 벡터
	// mock store: UpsertChunks 호출 검증
}

func TestIngesterIngestWiki_UnchangedPage(t *testing.T) {
	t.Parallel()
	// revision 동일 → FetchParsedHTML 호출 안 됨 검증
}

func TestIngesterIngestWiki_DeletedPage(t *testing.T) {
	t.Parallel()
	// mock store: ListSourceKeys("wiki") → ["wiki:123", "wiki:999"]
	// mock wiki: ListPages → [{PageID:123}] (999는 없음)
	// → DeleteBySourceKey("wiki:999") 호출 검증
}
```

- [ ] **Step 2: 테스트 실행 → 실패 확인**

- [ ] **Step 3: Ingester 구현 — IngestWiki (증분 + 삭제 감지)**

```go
type Ingester struct {
	store      ingesterStore
	embedder   ingesterEmbedder
	wiki       ingesterWiki
	categories []string
	mdDir      string
	logger     *slog.Logger
}

func (ing *Ingester) IngestWiki(ctx context.Context) error {
	// 1. 각 category → ListPages → 전체 wiki page 수집 → wikiKeys set 구성
	// 2. store.ListSourceKeys("wiki") → DB에 있는 전체 wiki source_key
	// 3. store.GetRevisionIDs(wikiKeys) → DB 현재 revision
	// 4. wiki.GetRevisions → 위키 현재 revision → 변경된 페이지 필터링
	// 5. 변경된 페이지: DeleteBySourceKey → FetchParsedHTML → ChunkDocument → embed → UpsertChunks
	// 6. DB에는 있지만 wikiKeys에 없는 source_key → DeleteBySourceKey (삭제된 문서)
}
```

**content_hash skip 정책 (v1):** 초기 버전에서는 wiki는 revision_id 비교로 변경 감지하고, 변경된 페이지는 전체 replace (delete+reinsert). content_hash 기반 개별 청크 skip은 이후 최적화로 남긴다. markdown은 전체 replace 방식 (파일 수 적음).

- [ ] **Step 4: 테스트 실행 → 성공 확인**

- [ ] **Step 5: IngestMarkdown 테스트 + 구현**

```go
func TestIngesterIngestMarkdown(t *testing.T) {
	t.Parallel()
	// t.TempDir에 .md 파일 배치
	// mock embedder + mock store
	// UpsertChunks 호출 검증: source_key = "custom:{filepath}"
}

func TestIngesterIngestMarkdown_DeletedFile(t *testing.T) {
	t.Parallel()
	// mock store: ListSourceKeys("custom") → ["custom:smelting.md", "custom:old.md"]
	// t.TempDir에 smelting.md만 배치 (old.md 없음)
	// → DeleteBySourceKey("custom:old.md") 호출 검증
}
```

- [ ] **Step 6: 테스트 실행 → 성공 확인**

- [ ] **Step 7: Commit**

```bash
git add internal/factorio/ingest.go internal/factorio/ingest_test.go
git commit -m "feat(factorio): add Ingester with incremental wiki crawl and deletion detection"
```

---

### Task 8: 프롬프트 — 검색 결과 조립 + 템플릿

**Files:**
- Create: `internal/factorio/prompt.go`
- Create: `internal/factorio/prompt_test.go`
- Create: `configs/prompts.factorio.yml`

- [ ] **Step 1: BuildDocumentBlock 테스트**

```go
func TestBuildDocumentBlock(t *testing.T) {
	t.Parallel()
	tests := []struct {
		name    string
		results []factorio.SearchResult
		want    string
	}{
		{name: "empty", results: nil, want: ""},
		{
			name: "single chunk",
			results: []factorio.SearchResult{
				{Chunk: factorio.Chunk{PageTitle: "Iron plate", Section: "Production", Content: "Smelting"}, Score: 0.85},
			},
			want: "[문서: Iron plate - Production]\nSmelting",
		},
		{
			name: "collapse same source_key by chunk_index",
			results: []factorio.SearchResult{
				{Chunk: factorio.Chunk{SourceKey: "wiki:123", PageTitle: "Iron plate", Section: "Production", ChunkIndex: 1, Content: "Part 2"}, Score: 0.8},
				{Chunk: factorio.Chunk{SourceKey: "wiki:123", PageTitle: "Iron plate", Section: "Production", ChunkIndex: 0, Content: "Part 1"}, Score: 0.9},
			},
			want: "[문서: Iron plate - Production]\nPart 1\nPart 2",
		},
	}
	for _, tt := range tests {
		t.Run(tt.name, func(t *testing.T) {
			t.Parallel()
			assert.Equal(t, tt.want, factorio.BuildDocumentBlock(tt.results))
		})
	}
}
```

- [ ] **Step 2: 테스트 실행 → 실패 확인**

- [ ] **Step 3: BuildDocumentBlock 구현**

source_key 그룹핑 → chunk_index 정렬 → 병합. 그룹 간 `\n\n` 구분.

- [ ] **Step 4: 테스트 실행 → 성공 확인**

- [ ] **Step 5: configs/prompts.factorio.yml 생성**

```yaml
factorio:
  system: |
    당신은 팩토리오(Factorio) 게임 전문가입니다.
    아래 제공된 문서를 기반으로 사용자의 질문에 정확하게 답변하세요.
    문서에 없는 내용은 추측하지 말고 "해당 정보를 찾을 수 없습니다"라고 답변하세요.
    답변은 한국어로 작성하세요.

    {documents}
  no_results: "관련 문서를 찾지 못했습니다. 질문을 다르게 표현해 주세요."
  error: "일시적으로 답변할 수 없습니다. 잠시 후 다시 시도해 주세요."
```

프롬프트 내 `{documents}` 치환은 기존 `internal/prompt.FormatTemplate` 재사용.

- [ ] **Step 6: Commit**

```bash
git add internal/factorio/prompt.go internal/factorio/prompt_test.go configs/prompts.factorio.yml
git commit -m "feat(factorio): add prompt builder and factorio prompt template"
```

---

### Task 9: Bot — prefix 파싱, 검색+답변 orchestration

**Files:**
- Create: `internal/factorio/bot.go`
- Create: `internal/factorio/bot_test.go`

- [ ] **Step 1: ParseFactorioCommand 테스트**

```go
func TestParseFactorioCommand(t *testing.T) {
	t.Parallel()
	tests := []struct {
		name, input, query string
		ok                 bool
	}{
		{name: "valid", input: "!팩토리오 철판 비율", query: "철판 비율", ok: true},
		{name: "no space", input: "!팩토리오철판", ok: false},
		{name: "empty query", input: "!팩토리오 ", ok: false},
		{name: "other command", input: "!질문 hello", ok: false},
		{name: "prefix only", input: "!팩토리오", ok: false},
	}
	for _, tt := range tests {
		t.Run(tt.name, func(t *testing.T) {
			t.Parallel()
			q, ok := factorio.ParseFactorioCommand(tt.input)
			assert.Equal(t, tt.ok, ok)
			if ok {
				assert.Equal(t, tt.query, q)
			}
		})
	}
}
```

- [ ] **Step 2: 테스트 실행 → 실패 확인**

- [ ] **Step 3: ParseFactorioCommand 구현**

- [ ] **Step 4: 테스트 실행 → 성공 확인**

- [ ] **Step 5: Bot.Handle 테스트 — 정상, 검색 결과 없음, 임베딩 에러, LLM 에러**

```go
func TestBotHandle(t *testing.T) {
	t.Parallel()
	tests := []struct {
		name        string
		message     string
		searchHits  []factorio.SearchResult
		embedErr    error
		llmAnswer   string
		llmErr      error
		wantReply   string
		wantErr     bool
	}{
		{
			name:       "normal answer",
			message:    "!팩토리오 철판 비율",
			searchHits: []factorio.SearchResult{{Chunk: factorio.Chunk{Content: "1:1 ratio"}, Score: 0.9}},
			llmAnswer:  "철판은 1:1 비율입니다",
			wantReply:  "철판은 1:1 비율입니다",
		},
		{
			name:      "no search results",
			message:   "!팩토리오 존재하지않는것",
			wantReply: "관련 문서를 찾지 못했습니다. 질문을 다르게 표현해 주세요.",
		},
		{
			name:      "embed error",
			message:   "!팩토리오 뭐든",
			embedErr:  errors.New("api down"),
			wantReply: "일시적으로 답변할 수 없습니다. 잠시 후 다시 시도해 주세요.",
			wantErr:   true,
		},
		{
			name:    "not factorio command",
			message: "!질문 hello",
		},
	}
	// 각 케이스별 mock embedder/store/llm 구성 → Bot.Handle 호출 → reply/error 검증
}
```

- [ ] **Step 6: Bot struct + Handle 구현**

consumer-side 인터페이스: `botEmbedder`, `botStore`, `botLLM`. Handle 흐름: ParseFactorioCommand → EmbedQuery → Search → (빈 결과면 noResultsMsg) → BuildDocumentBlock → FormatTemplate → LLM Complete → reply.

- [ ] **Step 7: 테스트 실행 → 성공 확인**

- [ ] **Step 8: Commit**

```bash
git add internal/factorio/bot.go internal/factorio/bot_test.go
git commit -m "feat(factorio): add Bot handler — prefix parse, search, LLM answer, fallback"
```

---

### Task 10: CLIProxy + Gemini 어댑터

**Files:**
- Create: `internal/factorio/adapter.go`

- [ ] **Step 1: CLIProxyAdapter 구현**

기존 `cliproxy.Client`를 `botLLM` 인터페이스에 래핑:
```go
type CLIProxyAdapter struct { client *cliproxy.Client; model string }
func (a *CLIProxyAdapter) Complete(ctx, systemPrompt, userMessage string) (string, error) { ... }
```

- [ ] **Step 2: GeminiAdapter 구현**

기존 `gemini.Client`를 `botEmbedder` + `ingesterEmbedder`에 래핑:
```go
type GeminiAdapter struct { client *gemini.Client }
func (a *GeminiAdapter) EmbedQuery(...) { ... }
func (a *GeminiAdapter) BatchEmbedDocuments(...) { ... }
func (a *GeminiAdapter) EmbedDocument(...) { ... }
func (a *GeminiAdapter) EmbeddingModel() string { ... }
```

- [ ] **Step 3: Commit**

```bash
git add internal/factorio/adapter.go
git commit -m "feat(factorio): add CLIProxy and Gemini adapters"
```

---

### Task 11: DI 조립 — factorioapp, factorioingestapp

**Files:**
- Create: `internal/factorioapp/app.go`
- Create: `internal/factorioingestapp/app.go`

- [ ] **Step 1: factorioapp 구현**

기존 `internal/app` 패턴 따름: `New(ctx, cfg)` → Store → Gemini → CLIProxy → Bot → webhook handler → HTTP server. `Run(ctx)` → graceful shutdown.

Iris webhook handler: `iris-client-go/webhook` 패키지 사용, `Bot.Handle` 호출 후 `iris-client-go/client.Reply` 응답.

- [ ] **Step 2: factorioingestapp 구현**

`New(ctx, cfg, migrate bool)` → Store → (migrate면 Store.Migrate) → Gemini → WikiClient → Ingester.
`Run(ctx)` → IngestWiki + IngestMarkdown 순차 실행 후 종료.

`migrate` 플래그는 `cmd/factorio-ingest/main.go`에서 `flag.Bool`로 파싱 후 전달.

- [ ] **Step 3: Commit**

```bash
git add internal/factorioapp/app.go internal/factorioingestapp/app.go
git commit -m "feat(factorio): add DI assembly layers — factorioapp, factorioingestapp"
```

---

### Task 12: Entry Points + 빌드 스크립트

**Files:**
- Create: `cmd/factorio-bot/main.go`
- Create: `cmd/factorio-ingest/main.go`
- Modify: `scripts/build-go-binaries.sh`

- [ ] **Step 1: cmd/factorio-bot/main.go**

기존 `cmd/bot/main.go` 패턴: `signal.NotifyContext` → `config.LoadFactorioBot()` → `factorioapp.New(ctx, cfg)` → `app.Run(ctx)`.

- [ ] **Step 2: cmd/factorio-ingest/main.go**

```go
func main() {
	migrate := flag.Bool("migrate", false, "run database migration before ingestion")
	flag.Parse()

	ctx, stop := signal.NotifyContext(context.Background(), syscall.SIGINT, syscall.SIGTERM)
	defer stop()

	cfg, err := config.LoadFactorioIngest()
	// ...
	app, err := factorioingestapp.New(ctx, cfg, *migrate)
	// ...
	app.Run(ctx)
}
```

- [ ] **Step 3: scripts/build-go-binaries.sh에 새 바이너리 추가**

기존 스크립트에 `./cmd/factorio-bot` + `./cmd/factorio-ingest` 빌드 라인 추가.

- [ ] **Step 4: 빌드 확인**

Run: `go build ./cmd/factorio-bot && go build ./cmd/factorio-ingest`
Expected: BUILD SUCCESS

- [ ] **Step 5: Lint 확인**

Run: `golangci-lint run`
Expected: 0 issues

- [ ] **Step 6: Commit**

```bash
git add cmd/factorio-bot/main.go cmd/factorio-ingest/main.go scripts/build-go-binaries.sh
git commit -m "feat(factorio): add factorio-bot and factorio-ingest entry points"
```

---

### Task 13: Integration Test — Ingest → Search 라운드트립

**Files:**
- Create: `internal/factorio/store_integration_test.go`

- [ ] **Step 1: 통합 테스트 작성**

```go
//go:build integration

package factorio_test

func TestStoreRoundtrip_Integration(t *testing.T) {
	// 실제 PostgreSQL + pgvector
	// 1. Store.Migrate
	// 2. UpsertChunks (테스트 청크 + 임의 임베딩)
	// 3. Search (동일 임베딩) → 결과 반환, Score ≈ 1.0
	// 4. GetRevisionIDs → 저장된 revision 확인
	// 5. DeleteBySourceKey → 삭제 확인
	// 6. Search → 결과 없음 확인
}

func TestStoreSourceRefresh_Integration(t *testing.T) {
	// 1. source_key="wiki:test" 청크 3개 upsert
	// 2. DeleteBySourceKey("wiki:test")
	// 3. 새 청크 2개 upsert (같은 source_key)
	// 4. Search → 새 청크만 반환
}
```

- [ ] **Step 2: 통합 테스트 실행**

Run: `FACTORIO_TEST_DB_DSN=... go test -tags=integration ./internal/factorio/ -v`
Expected: PASS

- [ ] **Step 3: Commit**

```bash
git add internal/factorio/store_integration_test.go
git commit -m "test(factorio): add Store integration tests — roundtrip and source refresh"
```

---

### Task 14: 전체 검증

- [ ] **Step 1: 전체 테스트**

Run: `go test ./...`
Expected: ALL PASS

- [ ] **Step 2: 전체 Lint**

Run: `golangci-lint run`
Expected: 0 issues

- [ ] **Step 3: 빌드 스크립트**

Run: `./scripts/build-go-binaries.sh`
Expected: BUILD SUCCESS (factorio-bot, factorio-ingest 포함)

- [ ] **Step 4: pre-commit gate**

Run: `./scripts/pre-commit-go-checks.sh`
Expected: ALL PASSED
