# PG18 전범위 성능 / I/O / 인덱스 작업 문서 — chat-bot-go-kakao / chatbotgo

작성일: 2026-06-04
대상 저장소: `park285/chat-bot-go-kakao`
대상 런타임: `bot-chatbotgo`, `postgres`, `valkey`
상태: **결정 완료 / 코드 레벨 작업 항목 확정 / 운영 검증 절차 포함**

## 1. 목적

이 문서는 chatbotgo lane의 PostgreSQL 18 전환을 단순 이미지 교체가 아니라 성능, I/O, 인덱스, 커넥션 풀, migration, 관측 체계까지 완결된 작업으로 만들기 위한 실행 문서다.

현재 chatbotgo는 다음 특징을 가진다.

- 단일 Go bot 서비스가 Kakao/Iris webhook, 세션, 장기 메모리, 이미지 quota, 관리자 기능을 처리한다.
- PostgreSQL은 `session_metadata`, `image_quota_usage`, `nickname_history`, `memories`, `chatbotgo_observed_rooms` 등을 담당한다.
- 장기 메모리 검색은 `memories` 테이블 + `pg_trgm` + native SQL via `pgx` 구조다.
- `docker-compose.yml`의 postgres는 이미 `postgres:18` 및 `pgdata18` 볼륨으로 전환되어 있다.

이 문서의 최종 목표는 다음 5가지다.

1. PostgreSQL 18의 관측 기능을 chatbotgo DB에도 켠다.
2. 512MB DB 컨테이너 envelope에서 pool / work_mem 과약정을 방지한다.
3. `memories` 검색 쿼리를 `pg_trgm` 인덱스 친화적으로 정리한다.
4. 큰 GIN 인덱스는 일반 migration이 아니라 maintenance 절차로 만든다.
5. 롤백 가능한 순서로 작업을 분리한다.

공식 PostgreSQL 18 기준 문서:

- PostgreSQL 18 release notes: https://www.postgresql.org/docs/18/release-18.html
- PostgreSQL 18 resource configuration: https://www.postgresql.org/docs/18/runtime-config-resource.html
- PostgreSQL 18 cumulative statistics / `pg_stat_io`: https://www.postgresql.org/docs/18/monitoring-stats.html
- `pg_stat_statements`: https://www.postgresql.org/docs/18/pgstatstatements.html
- `pg_trgm`: https://www.postgresql.org/docs/18/pgtrgm.html
- generated columns: https://www.postgresql.org/docs/18/ddl-generated-columns.html

## 2. 현재 상태 요약

현재 `docker-compose.yml` 기준 PostgreSQL은 다음과 같다.

```yaml
postgres:
  image: postgres:18
  environment:
    POSTGRES_DB: chatbot
    POSTGRES_USER: postgres
    POSTGRES_PASSWORD: postgres
    PGDATA: /var/lib/postgresql/data/pgdata
  volumes: ["pgdata18:/var/lib/postgresql/data"]
  mem_limit: 512m
  cpus: 1.0
```

전환 안전장치는 이미 있다.

- 기존 PG17 볼륨 `pgdata`는 분리 보존한다.
- 새 PG18 볼륨 `pgdata18`을 사용한다.
- `scripts/chatbotgo-redeploy.sh`에는 실행 중인 postgres 이미지와 compose 이미지가 다르면 `ALLOW_PG_IMAGE_SWAP=1` 없이 재생성을 막는 가드가 있다.
- redeploy 시 `db-migrate`가 먼저 실행된다.
- `cmd/db-migrate`는 advisory lock, `lock_timeout`, `statement_timeout`을 적용한다.

하지만 다음은 아직 완결되어 있지 않다.

- `pg_stat_statements` preload가 없다.
- `pg_stat_io` 기반 I/O 관측을 위한 명시 GUC가 없다.
- 512MB envelope 기준 `shared_buffers`, `work_mem`, `effective_cache_size`가 명시되어 있지 않다.
- `DATABASE_MAX_OPEN_CONNS=20` 기본값은 metadata pool과 quota `sql.DB`가 동시에 열릴 경우 단일 bot 기준 최대 40 connections까지 커질 수 있다.
- `memories` 검색 쿼리는 title/summary/body 3개 컬럼 OR 조건과 `similarity()` 함수 필터를 동시에 사용해, 데이터가 커질수록 GIN 인덱스 사용성이 흔들릴 수 있다.

## 3. 불변 원칙

### 3.1. 일반 migration에 `CREATE INDEX CONCURRENTLY`를 넣지 않는다

`dbmigrate.Apply()`는 manifest의 SQL 파일을 순서대로 읽어 `ExecContext`로 실행한다. `CREATE INDEX CONCURRENTLY`는 트랜잭션 블록 안에서 실행할 수 없고, multi-statement simple query와도 운영상 충돌하기 쉽다.

따라서 일반 migration에는 다음만 넣는다.

- `CREATE EXTENSION IF NOT EXISTS`
- `CREATE TABLE IF NOT EXISTS`
- `ALTER TABLE ... ADD COLUMN IF NOT EXISTS`
- table storage parameter 변경
- 작은 테이블용 `CREATE INDEX IF NOT EXISTS`

대형 또는 성장 가능성이 있는 GIN/B-tree 인덱스는 `scripts/db/maintenance/*.sql`로 분리한다.

### 3.2. 검색 성능 개선은 쿼리 구조와 인덱스를 같이 바꾼다

인덱스만 추가하고 SQL이 기존처럼 세 컬럼 OR + 함수 필터 위주면 인덱스 효과가 제한된다. `memories` 검색은 검색 대상 text expression을 하나로 정규화하고, 코드 쿼리도 같은 expression을 사용해야 한다.

### 3.3. DB 서버 튜닝은 512MB envelope를 넘지 않는다

chatbotgo의 postgres는 `mem_limit: 512m`, `cpus: 1.0`이다. 따라서 기본 정책은 “작게, 명시적으로, 관측 가능하게”이다.

## 4. 최종 결정 사항

### 결정 C1 — PostgreSQL image는 patch version까지 pinning한다

`docker-compose.yml`의 postgres image를 다음처럼 바꾼다.

```yaml
postgres:
  image: ${POSTGRES_IMAGE:-postgres:18.4}
```

`.env.example`에는 다음을 추가한다.

```env
POSTGRES_IMAGE=postgres:18.4
```

이유:

- `postgres:18`은 patch release를 자동으로 따라가므로 장애 재현성이 낮다.
- 현재 공식 PostgreSQL 18 문서 헤더 기준 18.4가 release된 상태다.
- patch upgrade는 별도 작업으로 통제한다.

### 결정 C2 — chatbotgo postgres에도 PG18 관측 GUC를 명시한다

`docker-compose.yml`의 postgres service에 다음을 추가한다.

```yaml
postgres:
  image: ${POSTGRES_IMAGE:-postgres:18.4}
  shm_size: 128mb
  command:
    - postgres
    - "-c"
    - "shared_preload_libraries=pg_stat_statements"
    - "-c"
    - "pg_stat_statements.track=all"
    - "-c"
    - "pg_stat_statements.max=2000"
    - "-c"
    - "compute_query_id=on"
    - "-c"
    - "track_io_timing=on"
    - "-c"
    - "track_wal_io_timing=on"
    - "-c"
    - "shared_buffers=128MB"
    - "-c"
    - "effective_cache_size=256MB"
    - "-c"
    - "maintenance_work_mem=64MB"
    - "-c"
    - "work_mem=4MB"
    - "-c"
    - "io_method=worker"
    - "-c"
    - "io_workers=3"
    - "-c"
    - "effective_io_concurrency=16"
    - "-c"
    - "maintenance_io_concurrency=16"
```

판단 근거:

- `shared_buffers=128MB`: 512MB 컨테이너에서 안전한 시작점이다.
- `effective_cache_size=256MB`: stock default 4GB는 512MB container에 과대 힌트다.
- `work_mem=4MB`: pool cap 적용 전후 모두 안전한 기본값이다.
- `io_method=worker`, `io_workers=3`: PostgreSQL 18 기본 AIO 경로와 맞고, Docker official image에서 `io_uring` build/runtime 조건을 별도로 검증하지 않아도 된다.
- `pg_stat_statements.max=2000`: chatbotgo는 쿼리 종류가 많지 않으므로 hololive 본체의 5000보다 작게 잡아 shared memory 사용량을 줄인다.

### 결정 C3 — `pg_stat_statements` extension 생성 경로를 추가한다

새 파일을 추가한다.

```text
scripts/init-db/05-create-pg-stat-statements.sql
```

내용:

```sql
-- shared_preload_libraries=pg_stat_statements 선행이 전제조건이다.
-- fresh pgdata18 volume에서 자동 생성한다.
CREATE EXTENSION IF NOT EXISTS pg_stat_statements;
```

그리고 `docker-compose.yml` postgres volumes에 init-db mount를 추가한다.

```yaml
volumes:
  - "pgdata18:/var/lib/postgresql/data"
  - "./scripts/init-db:/docker-entrypoint-initdb.d:ro"
```

기존 볼륨은 init-db가 재실행되지 않으므로, 운영 적용 시 1회 수동 생성한다.

```bash
docker compose exec postgres psql \
  -U postgres \
  -d chatbot \
  -c 'CREATE EXTENSION IF NOT EXISTS pg_stat_statements;'
```

### 결정 C4 — DB pool 기본값을 chatbotgo envelope에 맞춘다

현재 `.env.example` 기본값:

```env
DATABASE_MAX_OPEN_CONNS=20
DATABASE_MAX_IDLE_CONNS=10
```

변경 후:

```env
DATABASE_MAX_OPEN_CONNS=8
DATABASE_MAX_IDLE_CONNS=4
DATABASE_CONN_MAX_LIFETIME=1h
DATABASE_CONN_MAX_IDLE_TIME=15m
```

이유:

- `openMetadataRepo()`는 `pgxpool`을 만든다.
- `openQuotaDB()`는 별도 `database/sql` pool을 만든다.
- 둘 다 같은 `DATABASE_MAX_OPEN_CONNS`를 사용하므로, 기본 20이면 단일 bot이 이론상 40 connections까지 사용할 수 있다.
- chatbotgo는 단일 bot 서비스이므로 `8 + 8 = 16` 상한이면 충분하다.

운영에서 이미지 quota DB 사용량이 높아져 quota pool을 별도 제어해야 하면 그때 다음 config를 추가한다.

```env
DATABASE_QUOTA_MAX_OPEN_CONNS=4
DATABASE_QUOTA_MAX_IDLE_CONNS=2
```

이 확장은 지금 즉시 적용하지 않는다. config surface를 늘리는 것보다 전체 cap을 8로 낮추는 쪽이 더 단순하고 안전하다.

### 결정 C5 — startup DDL은 prod에서 금지하고 `db-migrate`만 SSOT로 유지한다

현재 `.env.example`에 다음 값이 있다.

```env
DATABASE_BOOTSTRAP_ENABLED=false
```

이 값은 유지한다. 서비스 기동 중 `Bootstrap()`이 DDL을 적용하면, PostgreSQL recreate 또는 migration 실패 시 원인 분리가 어려워진다.

정본 순서:

1. postgres healthy
2. `db-migrate` 실행
3. bot 기동
4. `/ready` 확인

이미 `scripts/chatbotgo-redeploy.sh`가 이 순서를 갖고 있으므로 유지한다.

### 결정 C6 — `memories` 검색 쿼리를 문서 표현식 기반으로 정리한다

현재 `internal/agentmemory/store.go`의 `recallCandidates()`는 title/summary/body 각각에 대해 `ILIKE`와 `similarity()`를 적용한다.

문제:

- 컬럼 3개 OR 조건이 커질수록 planner가 안정적으로 최적 플랜을 잡기 어렵다.
- `similarity(coalesce(body,''), $2) > 0.1` 같은 함수 필터는 GIN trigram 인덱스 친화적이지 않다.
- title/summary/body 개별 GIN 인덱스 3개는 write cost와 vacuum cost를 늘린다.

코드 레벨 결정:

`internal/agentmemory/store.go`에 검색 문서 expression을 상수화한다.

```go
const memorySearchDocumentSQL = `coalesce(title, '') || E'\n' || coalesce(summary, '') || E'\n' || coalesce(body, '')`
```

`matchSQL`은 다음 형태로 바꾼다.

```go
matchSQL := `
	SELECT ` + memoryColumns + `,
		similarity((` + memorySearchDocumentSQL + `), $2) AS sim
	FROM memories
	WHERE scope_key = $1
		AND (
			(` + memorySearchDocumentSQL + `) ILIKE '%' || $3 || '%' ESCAPE E'\\'
			OR similarity((` + memorySearchDocumentSQL + `), $2) > 0.1
		)
	ORDER BY sim DESC, updated_at DESC
	LIMIT $4
`
```

주의:

- `%` trigram operator로 바꾸는 것은 후속으로 둔다. 기본 similarity threshold가 운영 설정에 따라 달라질 수 있기 때문이다.
- 1차 작업은 expression index가 `ILIKE` 후보 축소에 확실히 사용되도록 하는 것이다.
- similarity threshold까지 SQL에서 강제하는 작업은 별도 PR에서 `SET LOCAL pg_trgm.similarity_threshold` 방식의 안정성을 테스트한 후 진행한다.

### 결정 C7 — memories document trigram index는 maintenance로 만든다

새 maintenance 파일을 추가한다.

```text
scripts/db/maintenance/pg18-create-memory-document-trgm-index.sql
```

내용:

```sql
-- 실행 조건:
-- 1. pg_trgm extension이 존재해야 한다.
-- 2. 일반 db-migrate manifest가 아니라 psql 직접 실행으로 수행한다.
-- 3. 운영 중 blocking을 줄이기 위해 CONCURRENTLY를 사용한다.

CREATE INDEX CONCURRENTLY IF NOT EXISTS idx_memories_document_trgm
ON memories
USING gin ((coalesce(title, '') || E'\n' || coalesce(summary, '') || E'\n' || coalesce(body, '')) gin_trgm_ops);

ANALYZE memories;
```

실행:

```bash
docker compose exec postgres psql \
  -U postgres \
  -d chatbot \
  -f /workdir/scripts/db/maintenance/pg18-create-memory-document-trgm-index.sql
```

단, 컨테이너 안에 repo path가 없으면 host에서 실행한다.

```bash
psql "$DATABASE_URL" -f scripts/db/maintenance/pg18-create-memory-document-trgm-index.sql
```

기존 개별 GIN 인덱스는 바로 제거하지 않는다.

기존:

```sql
idx_memories_body_trgm
idx_memories_title_trgm
idx_memories_summary_trgm
```

제거 조건:

- `idx_memories_document_trgm.idx_scan > 0`
- 7일 이상 운영 후 memory recall p95 악화 없음
- `pg_stat_user_indexes`에서 기존 3개 인덱스의 `idx_scan`이 0 또는 충분히 낮음

제거 maintenance:

```sql
DROP INDEX CONCURRENTLY IF EXISTS idx_memories_body_trgm;
DROP INDEX CONCURRENTLY IF EXISTS idx_memories_title_trgm;
DROP INDEX CONCURRENTLY IF EXISTS idx_memories_summary_trgm;
```

### 결정 C8 — 일반 migration에는 autovacuum storage parameter만 추가한다

새 migration 파일을 추가한다.

```text
scripts/migrations/0009_pg18_autovacuum_policy.sql
```

manifest에 추가:

```text
0009 0009_pg18_autovacuum_policy.sql
```

내용:

```sql
-- PG18 chatbotgo hot table autovacuum policy.
-- 상태/메타데이터 갱신이 잦은 테이블의 dead tuple 회수와 통계 갱신 지연을 줄인다.

ALTER TABLE IF EXISTS session_metadata SET (
    autovacuum_vacuum_scale_factor = 0.05,
    autovacuum_vacuum_threshold = 50,
    autovacuum_analyze_scale_factor = 0.05,
    autovacuum_analyze_threshold = 50
);

ALTER TABLE IF EXISTS image_quota_usage SET (
    autovacuum_vacuum_scale_factor = 0.05,
    autovacuum_vacuum_threshold = 50,
    autovacuum_analyze_scale_factor = 0.05,
    autovacuum_analyze_threshold = 50
);

ALTER TABLE IF EXISTS nickname_history SET (
    autovacuum_vacuum_scale_factor = 0.05,
    autovacuum_vacuum_threshold = 100,
    autovacuum_analyze_scale_factor = 0.05,
    autovacuum_analyze_threshold = 100
);

ALTER TABLE IF EXISTS memories SET (
    autovacuum_vacuum_scale_factor = 0.05,
    autovacuum_vacuum_threshold = 100,
    autovacuum_analyze_scale_factor = 0.05,
    autovacuum_analyze_threshold = 100
);
```

이 migration은 안전하다.

- 데이터 rewrite 없음
- 인덱스 build 없음
- storage parameter만 바꿈
- rollback은 `ALTER TABLE ... RESET (...)`

### 결정 C9 — `pg_stat_statements` 기반 관측 SQL을 추가한다

새 파일:

```text
scripts/db/maintenance/pg18-observe-chatbotgo.sql
```

내용:

```sql
-- Top query latency / block / temp usage
SELECT
  calls,
  round(mean_exec_time::numeric, 3) AS mean_ms,
  round(max_exec_time::numeric, 3) AS max_ms,
  rows,
  shared_blks_hit,
  shared_blks_read,
  temp_blks_read,
  temp_blks_written,
  left(regexp_replace(query, '\s+', ' ', 'g'), 180) AS query
FROM pg_stat_statements
ORDER BY total_exec_time DESC
LIMIT 30;

-- Cluster I/O by object/context
SELECT
  backend_type,
  object,
  context,
  reads,
  read_time,
  writes,
  write_time,
  fsyncs,
  fsync_time,
  read_bytes,
  write_bytes
FROM pg_stat_io
ORDER BY object, backend_type, context;

-- Connection budget
SELECT usename, application_name, state, count(*)
FROM pg_stat_activity
WHERE datname = current_database()
GROUP BY usename, application_name, state
ORDER BY count(*) DESC;

-- Index usage for chatbotgo tables
SELECT
  relname,
  indexrelname,
  idx_scan,
  idx_tup_read,
  idx_tup_fetch
FROM pg_stat_user_indexes
WHERE relname IN (
  'session_metadata',
  'image_quota_usage',
  'nickname_history',
  'memories',
  'chatbotgo_observed_rooms'
)
ORDER BY relname, idx_scan DESC;

-- Table vacuum/analyze state
SELECT
  relname,
  n_live_tup,
  n_dead_tup,
  last_autovacuum,
  last_autoanalyze,
  vacuum_count,
  autovacuum_count,
  analyze_count,
  autoanalyze_count
FROM pg_stat_user_tables
WHERE relname IN (
  'session_metadata',
  'image_quota_usage',
  'nickname_history',
  'memories',
  'chatbotgo_observed_rooms'
)
ORDER BY relname;
```

### 결정 C10 — PG18 신기능 채택 여부

| 기능 | chatbotgo 판정 | 이유 |
|---|---|---|
| AIO `io_method=worker` | 채택 | Docker official image에서 안전한 기본 경로 |
| `io_uring` | 보류 | build/runtime 조건 검증 전에는 운영 불가 |
| skip scan | 직접 설계 대상 아님 | 현재 주요 인덱스는 PK, scope_key, partial, trigram 중심 |
| `uuidv7()` | 신규 row id 후보만 | 기존 ID는 text UUID 또는 domain key 유지 |
| virtual generated columns | 보류 | memory search는 expression index가 더 안전함 |
| stored generated column | 보류 | `memories` rewrite 가능성이 있어 maintenance 난도가 올라감 |
| `RETURNING old.*/new.*` | 후속 | quota/admin audit diff에 후보지만 즉시 ROI 낮음 |
| temporal `WITHOUT OVERLAPS` | 불필요 | chatbotgo에는 lease overlap constraint 대상 테이블이 없음 |

## 5. 실행 순서

### Phase 1 — 문서/설정 PR

변경 파일:

```text
docker-compose.yml
.env.example
scripts/init-db/05-create-pg-stat-statements.sql
scripts/migrations/manifest.txt
scripts/migrations/0009_pg18_autovacuum_policy.sql
scripts/db/maintenance/pg18-observe-chatbotgo.sql
scripts/db/maintenance/pg18-create-memory-document-trgm-index.sql
```

검증:

```bash
docker compose config | grep -E 'postgres:18.4|pg_stat_statements|io_method|shared_buffers|DATABASE_MAX_OPEN_CONNS'
go test ./...
```

### Phase 2 — PostgreSQL recreate 승인

이미지 전환 가드가 있으므로, PG image가 바뀌는 경우 다음을 명시해야 한다.

```bash
ALLOW_PG_IMAGE_SWAP=1 ./scripts/chatbotgo-redeploy.sh
```

단, 기존 데이터가 PG17 volume에 있으면 먼저 `pg_dump -> restore` 절차를 완료해야 한다.

### Phase 3 — extension 확인

```sql
SHOW server_version;
SHOW shared_preload_libraries;
SHOW compute_query_id;
SHOW track_io_timing;
SHOW track_wal_io_timing;
SHOW shared_buffers;
SHOW effective_cache_size;
SHOW work_mem;
SHOW maintenance_work_mem;
SHOW io_method;
SHOW io_workers;

SELECT extname, extversion
FROM pg_extension
WHERE extname IN ('pg_stat_statements', 'pg_trgm');
```

### Phase 4 — migration 실행

```bash
./scripts/chatbotgo-redeploy.sh --no-build
```

또는 migration만:

```bash
docker compose -f docker-compose.chatbotgo.yml run --rm --no-deps --entrypoint /app/db-migrate bot-chatbotgo
```

### Phase 5 — memory document trigram index 생성

운영 데이터가 충분히 작으면 maintenance window에서 실행한다.

```bash
psql "$DATABASE_URL" -f scripts/db/maintenance/pg18-create-memory-document-trgm-index.sql
```

인덱스 생성 중에는 다음을 별도 세션에서 확인한다.

```sql
SELECT pid, datname, relid::regclass, phase, blocks_done, blocks_total
FROM pg_stat_progress_create_index;
```

### Phase 6 — 코드 쿼리 변경 배포

`internal/agentmemory/store.go`의 `recallCandidates()`를 문서 expression 기반으로 바꾼다.

배포 전 테스트:

```bash
go test ./internal/agentmemory -count=1
go test ./internal/app -count=1
go test ./... -count=1
```

통합 검증:

```bash
TEST_DATABASE_URL="$DATABASE_URL" go test -tags=integration ./internal/agentmemory -run Store -count=1
```

### Phase 7 — 관측

```bash
psql "$DATABASE_URL" -f scripts/db/maintenance/pg18-observe-chatbotgo.sql
```

성공 기준:

- `/ready` 정상
- PostgreSQL OOMKilled=false
- 일반 운영 중 `pg_stat_activity` active/idle 합 20 이하
- memory recall query mean < 10ms
- `idx_memories_document_trgm.idx_scan > 0`
- temp block read/write 0 또는 무시 가능한 수준
- `n_dead_tup`이 지속 증가하지 않음

## 6. 롤백

### 6.1. GUC / Compose 롤백

```bash
git revert <compose-change-commit>
./scripts/chatbotgo-redeploy.sh --no-build
```

데이터 볼륨은 건드리지 않는다.

### 6.2. autovacuum policy 롤백

```sql
ALTER TABLE IF EXISTS session_metadata RESET (
  autovacuum_vacuum_scale_factor,
  autovacuum_vacuum_threshold,
  autovacuum_analyze_scale_factor,
  autovacuum_analyze_threshold
);

ALTER TABLE IF EXISTS image_quota_usage RESET (
  autovacuum_vacuum_scale_factor,
  autovacuum_vacuum_threshold,
  autovacuum_analyze_scale_factor,
  autovacuum_analyze_threshold
);

ALTER TABLE IF EXISTS nickname_history RESET (
  autovacuum_vacuum_scale_factor,
  autovacuum_vacuum_threshold,
  autovacuum_analyze_scale_factor,
  autovacuum_analyze_threshold
);

ALTER TABLE IF EXISTS memories RESET (
  autovacuum_vacuum_scale_factor,
  autovacuum_vacuum_threshold,
  autovacuum_analyze_scale_factor,
  autovacuum_analyze_threshold
);
```

### 6.3. memory document trigram index 롤백

```sql
DROP INDEX CONCURRENTLY IF EXISTS idx_memories_document_trgm;
ANALYZE memories;
```

### 6.4. 코드 쿼리 롤백

`internal/agentmemory/store.go`의 `matchSQL`을 기존 title/summary/body 개별 조건으로 되돌린다.

기존 3개 GIN 인덱스를 아직 제거하지 않는 이유가 여기에 있다. 코드 롤백 시 검색 성능을 유지하기 위해서다.

## 7. 최종 요약

chatbotgo의 PG18 완결 작업은 다음 순서로 끝난다.

1. `postgres:18.4` pinning
2. PG18 관측 GUC 추가
3. `pg_stat_statements` extension init-db 추가
4. DB pool cap을 8/4로 하향
5. hot table autovacuum storage parameter migration 추가
6. `memories` 검색 query를 단일 document expression 기준으로 변경
7. `idx_memories_document_trgm`를 maintenance로 생성
8. 7일 관측 후 기존 3개 개별 trigram index 제거 여부 결정

이 순서를 따르면 chatbotgo는 PG18의 관측, I/O, 메모리 envelope, 장기 메모리 검색 인덱스까지 전범위로 정리된다. 핵심은 “서버 튜닝만 하는 것”이 아니라, 검색 SQL과 인덱스 구조를 같이 정리하고, GIN index build는 일반 migration에서 분리하는 것이다.
