# Factorio RAG Bot Design

## Overview

Factorio 게임에 특화된 질답 봇. 카카오톡(Iris)에서 `!팩토리오` prefix로 트리거되며,
Factorio Wiki + 커스텀 마크다운 지식 베이스를 RAG하여 CLIProxy로 답변을 생성한다.

기존 chat-bot-go-kakao 레포 내 독립 바이너리(`cmd/factorio-bot`, `cmd/factorio-ingest`)로 구성.
기존 memory-service와 완전 분리된 전용 스키마를 사용한다.

## Architecture

```
카카오톡 "!팩토리오 철판 비율"
  -> Iris webhook POST /webhook/iris
  -> prefix 파싱 -> "철판 비율" 추출
  -> Gemini EmbedQuery("철판 비율")
  -> factorio_documents 벡터 검색 (cosine similarity, top-K=5)
  -> 검색된 청크를 시스템 프롬프트에 주입
  -> CLIProxy Chat Completions 호출
  -> Iris /reply 응답
```

### Ingestion Pipeline

```
cmd/factorio-ingest
  ├── MediaWiki API -> 페이지 목록 순회 (카테고리 필터)
  │   -> 위키텍스트/HTML -> 플레인텍스트 변환 (Infobox 보존)
  │   -> 섹션 단위 청크 분할 (~500 토큰)
  ├── data/factorio/*.md -> 프론트매터 파싱 -> 동일 청크 분할
  └── 청크 -> Gemini BatchEmbedDocuments -> factorio_documents upsert
      (content_hash 기반 중복 skip)
```

## Data Schema

```sql
CREATE TABLE factorio_documents (
    id            UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    source_type   TEXT NOT NULL,        -- 'wiki' | 'custom'
    source_key    TEXT NOT NULL,         -- 문서 단위 식별자: 'wiki:12345' | 'custom:guides/smelting.md'
    source_url    TEXT,                  -- 위키 페이지 URL (custom은 NULL)
    page_title    TEXT NOT NULL,         -- 원본 페이지/파일 제목
    section       TEXT,                  -- 섹션 헤딩 (NULL이면 전체 페이지)
    chunk_index   INT NOT NULL DEFAULT 0,
    content       TEXT NOT NULL,         -- 청크 본문
    content_hash  TEXT NOT NULL,          -- SHA256 (변경 감지용)
    UNIQUE (source_key, chunk_index),     -- 문서 단위 + 청크 순서로 유일성 보장
    tags          TEXT[],               -- ['item', 'iron-plate', 'smelting']
    embed_model   TEXT NOT NULL,
    embedding     vector(1536) NOT NULL,
    revision_id   TEXT,                  -- 위키 revision ID (변경 감지용)
    created_at    TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    updated_at    TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

CREATE INDEX idx_factorio_docs_embedding ON factorio_documents
    USING hnsw (embedding vector_cosine_ops);
CREATE INDEX idx_factorio_docs_source_key ON factorio_documents (source_key);
```

### Migration

`cmd/factorio-ingest --migrate` 플래그로 테이블 생성/마이그레이션 실행.
database/sql + 직접 DDL 방식 (GORM 미사용, 기존 memory Store와 동일 패턴).

### Source Refresh Strategy

- **위키:** `source_key = 'wiki:{pageid}'`로 문서 단위 식별. 재크롤링 시 `revision_id` 비교 후 변경된 페이지만 처리.
  변경 시: 해당 `source_key`의 기존 청크 전체 DELETE → 새 청크 INSERT (replace 전략).
- **커스텀:** `source_key = 'custom:{filepath}'`. 파일 수정 시 동일 replace 전략.
- **삭제된 문서:** 위키 API에서 missing으로 반환되거나, `data/factorio/`에서 파일이 사라진 경우 해당 `source_key` 행 DELETE.

## Package Structure

```
cmd/factorio-ingest/          -- 위키 크롤링 + 마크다운 로드 -> 임베딩 -> DB 저장 CLI
cmd/factorio-bot/             -- Iris webhook 서버 (reply 경로)
internal/factorio/
  ├── store.go                -- factorio_documents pgvector CRUD + 벡터 검색
  ├── ingest.go               -- 청크 분할, content hash, 임베딩 orchestration
  ├── wiki.go                 -- MediaWiki API 클라이언트 (페이지 목록, 콘텐츠 fetch)
  ├── markdown.go             -- data/factorio/ 마크다운 로더
  ├── prompt.go               -- 검색 결과 -> 프롬프트 조립
  └── bot.go                  -- prefix 파싱, CLIProxy 호출 -> reply 조립
internal/factorioapp/
  └── app.go                  -- DI 조립 계층 (cmd/factorio-bot의 의존성 wiring)
internal/factorioingestapp/
  └── app.go                  -- DI 조립 계층 (cmd/factorio-ingest의 의존성 wiring)
data/factorio/                -- 커스텀 마크다운 지식 베이스
configs/prompts.factorio.yml  -- 팩토리오 봇 시스템 프롬프트 템플릿
```

기존 `internal/app`, `internal/memoryapp` 패턴을 따라 cmd는 얇게, 조립은 app 계층에서 수행.

### Reused Packages

| Package | Usage |
|---|---|
| `internal/gemini` | EmbedQuery, EmbedDocument, BatchEmbedDocuments |
| `internal/cliproxy` | Chat Completions (답변 생성) |
| `iris-client-go` | Webhook 수신 + /reply 응답 |
| `internal/config` | 환경변수 로딩, *_FILE secret injection |

## Runtime Flow

1. Iris webhook 수신 (`POST /webhook/iris`)
2. X-Iris-Token 검증 + X-Iris-Message-Id 중복 제거 (Valkey)
3. 메시지에서 `!팩토리오` prefix 파싱, 질문 텍스트 추출
4. Gemini `EmbedQuery`로 질문 임베딩 생성
5. `factorio_documents` 테이블에서 cosine similarity 벡터 검색 (top-K=5)
6. 검색된 청크를 시스템 프롬프트에 `[문서: 페이지제목 - 섹션]` 형식으로 주입
7. CLIProxy Chat Completions 호출 (팩토리오 전문가 페르소나 + 문서 컨텍스트)
8. Iris `/reply`로 응답 반환

## Prompt Design

`configs/prompts.factorio.yml`에 외부화:

- **시스템 프롬프트:** 팩토리오 전문가 페르소나, 제공된 문서 기반 답변 지침, 문서에 없으면 모른다고 답변
- **문서 주입 형식:** `[문서1: 제철 - 철판]\n내용...\n[문서2: ...]`
- **유저 메시지:** 원본 질문 텍스트

## Ingestion Details

### Wiki Crawling — API 호출 조합

세 가지 MediaWiki API를 조합한다:

1. **페이지 목록 수집:** `action=query&list=categorymembers` — 카테고리별 페이지 ID/제목 순회
   카테고리: Items, Recipes, Mechanics, Tutorials, Combat 등
2. **revision 확인:** `action=query&prop=revisions&rvprop=ids` — 페이지별 최신 revision ID 수집.
   DB에 저장된 `revision_id`와 비교하여 변경된 페이지만 필터링 (증분 ingest).
3. **본문 fetch:** `action=parse&pageid={id}&prop=text` — 변경된 페이지만 parsed HTML로 본문 취득.

이 조합으로 "목록은 query, revision 비교는 revisions, 본문은 parse"를 명확히 분리한다.

### Custom Markdown

- `data/factorio/` 디렉토리에 마크다운 파일 배치
- 프론트매터로 메타데이터 관리 (`title`, `tags`, `category`)
- 동일한 섹션 단위 청크 분할 로직 적용

### Dedup & Update Strategy

- `UNIQUE(source_key, chunk_index)` 제약으로 문서 출처별 유일성 보장.
- 동일 content가 다른 source_key에 존재해도 각각 저장 (출처 추적 보존).
- `content_hash`는 변경 감지 용도: 재ingest 시 해시가 동일하면 임베딩 재계산 skip.
- 위키 재크롤링: revision_id 비교 → 변경된 페이지만 source_key 단위 replace.

## Configuration

기존 `internal/config`의 `LoadBot()/LoadMemory()` 패턴에 맞춰 `LoadFactorioBot()/LoadFactorioIngest()` 함수를 추가한다.
환경변수 네이밍은 기존 관례를 따르되, factorio 전용 접두사를 사용:

| Variable | Description |
|---|---|
| `FACTORIO_BOT_IRIS_TOKEN` | Iris webhook 인증 토큰 |
| `FACTORIO_BOT_IRIS_REPLY_URL` | Iris /reply 엔드포인트 |
| `FACTORIO_BOT_CLIPROXY_URL` | CLIProxy 엔드포인트 |
| `FACTORIO_BOT_CLIPROXY_MODEL` | CLIProxy 모델명 |
| `FACTORIO_BOT_DB_DSN` | PostgreSQL 연결 문자열 |
| `FACTORIO_BOT_VALKEY_ADDR` | Valkey 주소 (dedup용) |
| `FACTORIO_BOT_GEMINI_API_KEY` | Gemini API 키 (임베딩) |
| `FACTORIO_BOT_SEARCH_TOP_K` | 벡터 검색 top-K (기본값 5) |
| `FACTORIO_BOT_SEARCH_MIN_SCORE` | 최소 유사도 임계값 (기본값 0.3) |
| `FACTORIO_BOT_LISTEN_ADDR` | HTTP 리슨 주소 (기본값 :8081) |

`*_FILE` suffix로 secret injection 지원 (기존 config 패키지 관례).

## Timeout and Fallback

- **webhook 타임아웃 예산:** Iris reply 경로의 제한 시간 내에서 처리. 임베딩(~200ms) + 벡터 검색(~50ms) + CLIProxy(~3-5s) = ~5s 목표.
- **검색 결과 없음:** 결과 0건이거나 전부 min_score 미만이면 "관련 문서를 찾지 못했습니다" 고정 메시지로 reply. CLIProxy 호출 생략 (비용 절감 + 환각 방지).
- **CLIProxy 장애:** circuit breaker (기존 cliproxy 패키지 내장) 활용. 장애 시 "일시적으로 답변할 수 없습니다" 고정 메시지.
- **Gemini 임베딩 장애:** 동일하게 고정 에러 메시지 reply. 사용자 요청을 무응답으로 방치하지 않는다.

## Search Quality

- **min_score threshold:** 기본 0.3. 이 이하는 노이즈로 판단하고 제외.
- **top-K=5:** 초기값. 운영 중 품질 관찰 후 조정.
- **중복 섹션 collapse:** 동일 `source_key`에서 복수 청크가 hit된 경우 chunk_index 순으로 병합하여 하나의 문서 블록으로 주입.
- **"모르겠다" 전환:** 검색 결과 전부가 min_score 미만이면 CLIProxy를 호출하지 않고 고정 메시지 반환 (Timeout and Fallback 섹션과 동일 정책).

## Wiki Parsing Strategy

- **parsed HTML 사용:** `action=parse&prop=text` API로 MediaWiki가 렌더링한 HTML을 받는다.
  원시 위키텍스트 대비 장점: 템플릿/Infobox/표가 이미 전개되어 있어 자체 파서 불필요.
- **HTML -> 텍스트 변환:** Go HTML tokenizer로 태그 제거, 표는 `key: value` 형식으로, 리스트는 `- item` 형식으로 변환.
- **Infobox 처리:** `.infobox` 클래스 감지 -> key-value 쌍 추출 -> 청크 상단에 structured 블록으로 배치.
- **불필요 요소 제거:** navigation box, edit link, category footer, TOC 등은 CSS 클래스 기반으로 strip.

## Test Plan

### Unit Tests (table-driven + testify)
- `prefix parser`: `!팩토리오` 추출, 빈 질문, 공백 처리
- `chunk splitter`: 섹션 분할, 토큰 한도 초과 시 재분할, 빈 섹션 skip
- `content hash`: 동일 콘텐츠 동일 해시, 공백 정규화
- `wiki HTML parser`: Infobox 추출, 표 변환, 불필요 요소 제거
- `markdown loader`: 프론트매터 파싱, 태그 추출
- `prompt renderer`: 문서 주입 형식, 빈 결과 처리
- `store search`: mock DB로 쿼리 파라미터 검증

### Integration Tests
- `ingest -> search`: 실제 PostgreSQL + pgvector. 문서 ingest 후 벡터 검색으로 관련 청크 반환 확인.
- `source refresh`: 동일 source_key 재ingest 시 이전 청크 교체 확인.

## Decisions

- **기존 memory-service와 분리:** memory Store 스키마가 대화 메모리 전용(RoomID, UserID, Importance 등)이라 문서 RAG와 맞지 않음
- **reply 경로 전용:** 비동기 callback 없이 webhook -> 동기 처리 -> /reply 반환
- **parsed HTML 사용:** 원시 위키텍스트보다 파싱 복잡도가 낮고 템플릿이 이미 전개됨
- **커스텀 마크다운 보조:** 위키에 없는 실전 노하우/최적화 전략 보완용
- **source_key 기반 replace 전략:** content_hash dedup에 더해, 문서 단위 교체/삭제를 안정적으로 지원
