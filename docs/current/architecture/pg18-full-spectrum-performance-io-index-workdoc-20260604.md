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
- `deploy/compose/infra.yml`의 postgres는 이미 `postgres:18` 및 `pgdata18` 볼륨으로 전환되어 있다.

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

현재 `deploy/compose/infra.yml` 기준 PostgreSQL은 다음과 같다.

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

라이브 실측 (2026-06-04, `chat-bot-go-kakao-postgres-1` / `bot-chatbotgo`):

- `SHOW server_version` = **18.4** — `postgres:18` 태그가 이미 18.4 바이너리로 운영 중이고, 라이브 데이터는 `pgdata18`에 있다(`session_metadata` 577 rows). PG17 dump→restore 단계는 이미 지난 상태다.
- `shared_preload_libraries`는 비어 있고, extension은 `plpgsql`, `pg_trgm 1.6`뿐이다.
- `pg_stat_activity` 기준 동시 커넥션 2. bot-chatbotgo 컨테이너에는 `DATABASE_MAX_OPEN_CONNS`/`DATABASE_MAX_IDLE_CONNS`가 설정되어 있지 않아 `internal/config/load_memory.go`의 코드 기본값 20/10이 적용 중이다.
- 운영 `LONG_TERM_MEMORY_ENABLED=false`, `memories`는 live tuple 0 / dead 25 — 장기 메모리 검색 경로에는 현재 트래픽이 없다. C6/C7은 선행 정비 성격이다.
- `pg_stat_user_indexes` 기준 `idx_memories_*_trgm` 3개와 `idx_memories_scope` 모두 `idx_scan = 0`.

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

정정(2026-06-04 2차 적용): envelope를 **2GB**로 상향했다(호스트 61GB/available 32GB 실측). `mem_limit: 2g`, `shm_size: 512mb`, `shared_buffers=512MB`, `effective_cache_size=1536MB`, `work_mem=16MB`, `maintenance_work_mem=256MB`. valkey 512m, bot-chatbotgo 512m, `x-app-runtime` 512m로 동반 상향. “작게, 명시적으로, 관측 가능하게” 정책 자체는 유지 — 값만 새 envelope에 재산정.

## 4. 최종 결정 사항

### 결정 C1 — PostgreSQL image는 patch version까지 pinning한다

`deploy/compose/infra.yml`의 postgres image를 다음처럼 바꾼다.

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
- 라이브 실측: 운영 서버는 이미 18.4 바이너리다. pinning은 바이너리 변경 없이 태그 표기만 고정한다. 단, redeploy 가드는 image **문자열** 비교라 `postgres:18` → `postgres:18.4` 태그 변경만으로 발동한다(Phase 2 참고).

### 결정 C2 — chatbotgo postgres에도 PG18 관측 GUC를 명시한다

`deploy/compose/infra.yml`의 postgres service에 다음을 추가한다.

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
- `track_wal_io_timing`: hololive Track A 리뷰에서 "PG18에서 제거된 GUC" 주장이 오류로 정정되었고, PG18.4 `pg_settings` 실측으로 존재가 확인되었다(`hololive-bot/docs/current/architecture/pg18-tracka-optimization-20260604.md` A1). 동일 GUC 세트를 그대로 적용한다.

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

그리고 `deploy/compose/infra.yml` postgres volumes에 init-db mount를 추가한다.

```yaml
volumes:
  - "pgdata18:/var/lib/postgresql/data"
  - "./scripts/init-db:/docker-entrypoint-initdb.d:ro"
```

주의: `scripts/init-db/` 디렉토리는 현재 존재하지 않는다. SQL 파일과 함께 같은 PR에서 신설해 커밋한다 — 디렉토리 없이 mount만 먼저 적용되면 Docker가 root 소유 빈 디렉토리를 만들고 init 스크립트는 아무것도 실행하지 않는다. 이 mount는 fresh 볼륨 재구축 시에만 실효가 있다.

기존 볼륨은 init-db가 재실행되지 않으므로, 운영 적용 시 1회 수동 생성한다 (라이브 실측: `to_regclass('pg_stat_statements')`가 현재 NULL — Phase 3에 독립 단계로 명시).

```bash
docker compose -f deploy/compose/infra.yml exec postgres psql \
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
```

정정(코드 실측): `DATABASE_CONN_MAX_LIFETIME=1h`, `DATABASE_CONN_MAX_IDLE_TIME=15m`은 `.env.example`에 이미 존재하므로 추가 작업이 없다.

정정(운영 실측): 운영 bot-chatbotgo 컨테이너에는 이 두 키가 설정되어 있지 않아 `internal/config/load_memory.go`의 코드 기본값 20/10이 적용 중이다. `.env.example`만 바꾸면 운영에는 아무 효과가 없다. 따라서 두 가지를 같이 한다.

정정(2026-06-04 2차 적용): envelope 2GB 상향(§3.3 정정)과 함께 pool 기본값을 **16/8**로 재상향했다(코드 기본값 + `.env.example` + 기본값 단언 테스트 동기 갱신). 총 cap 32(= metadata pgxpool 16 + quota sql.DB 16), worst-case 백엔드 ~320MB로 2GB에서 여유. 참고: `DATABASE_MAX_IDLE_CONNS`는 pgxpool에 적용되지 않고 quota `database/sql` 풀에만 유효하다(§8 교차 토론 2차).

1. `internal/config/load_memory.go`의 기본값을 `envInt("DATABASE_MAX_OPEN_CONNS", 8)`, `envInt("DATABASE_MAX_IDLE_CONNS", 4)`로 내린다(이후 2차 적용에서 16/8로 재상향 — 아래 정정). 설정이 누락된 배포에서도 envelope가 안전해진다. 새 기본값을 단언하는 config 테스트를 추가한다 — 현재 기본값을 단언하는 테스트는 없고(env override 테스트만 존재), `validateMemoryDatabase`는 `LONG_TERM_MEMORY_ENABLED=false`에서 pool 값을 검증하지 않으므로 부팅 검증에도 의존할 수 없다.
2. 운영 `.env`에도 8/4를 명시하고, bot-chatbotgo recreate 후 `docker inspect` Config.Env로 반영을 확인한다.

이유:

- `openMetadataRepo()`는 `pgxpool`을 만든다.
- `openQuotaDB()`는 별도 `database/sql` pool을 만든다.
- 둘 다 같은 `DATABASE_MAX_OPEN_CONNS`를 사용하므로, 기본 20이면 단일 bot이 이론상 40 connections까지 사용할 수 있다.
- chatbotgo는 단일 bot 서비스이므로 `8 + 8 = 16` 상한이면 충분하다. 라이브 실측 동시 커넥션은 2라 하향 리스크가 없다.
- `cmd/db-migrate`도 같은 키를 읽지만 단발 실행이라 영향이 없다.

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
			OR (` + memorySearchDocumentSQL + `) % $2
		)
	ORDER BY sim DESC, updated_at DESC
	LIMIT $4
`
```

정정 1차 — `%` 전환을 이 작업에 포함한다:

- 원안은 `OR similarity((doc), $2) > 0.1` 함수 분기를 유지하고 `%` 전환을 후속으로 미뤘다. 그러나 disjunction에 비인덱서블 분기가 하나라도 남아 있으면 planner는 OR 전체를 인덱스로 해소할 수 없다. `%` 전환은 이 구조적 봉쇄를 풀고 threshold 의미를 일원화한다.
- threshold 불안정성 우려는 `openMetadataRepo()`의 pgxpool config에 `AfterConnect`를 추가해 `SET pg_trgm.similarity_threshold = 0.1`로 세션 고정하여 해소한다. `doc % $2`는 "similarity > threshold"와 동일 의미이므로 기존 `> 0.1` 필터와 등가다.

정정 2차 (교차 검증 실측, §8 참고) — `%` 전환은 유지하되 "이 형태로 문서 GIN이 사용된다"는 기대는 철회한다:

- 리뷰어 3인의 temp 테이블 EXPLAIN 교차 실측 결과, `%` 전환 후에도 planner는 현실 분포에서 단일 컬럼 문서 GIN을 선택하지 않는다. chatbotgo의 scope는 `user::<userid>`(사용자당 1 scope)라 scope당 행수가 작고, `scope_key = $1` btree 선필터가 항상 더 싸다 — ILIKE/`%` 분기는 Filter로 처리된다 (scope당 5/50/100행 분포, random_page_cost 4.0/1.1, `enable_seqscan=off` 강제에서도 동일).
- 문서 GIN이 선택되는 경우는 희소 검색어(코퍼스에 거의 없는 term)뿐이다. 즉 `idx_scan > 0`은 검색어 분포 의존이라 무조건적 성공 기준이 될 수 없다.
- `ORDER BY sim DESC`는 어떤 인덱스 정렬과도 불일치해 LIMIT early-stop을 막는다 — 인덱스가 후보를 좁혀도 정렬 비용은 남는다.
- 따라서 이 변경의 1차 가치는 쿼리 구조 정규화(단일 expression + threshold 일원화)이며, 인덱스 전략은 C7에서 보류로 처리한다.
- 의미 변화: `GREATEST(컬럼별 similarity)` → 문서 단위 similarity는 긴 body가 짧은 title 매치를 희석할 수 있다. 운영 `memories`는 현재 0 rows이고 `LONG_TERM_MEMORY_ENABLED=false`라 회귀 영향이 없다. integration test에 "짧은 title 매치 + 긴 body" 희석 케이스를 추가해 recall이 유지되는지 커버한다. 희석이 문제가 되면 SELECT의 sim만 `GREATEST` 형태로 되돌리는 선택지가 있다(WHERE는 문서 expression 유지).

정정 3차 (교차 토론 2차 — 구현 검증 실측, §8 참고) — trigram 멤버십·랭킹을 **컬럼별로 복원**한다:

- 정정 2차의 수용 근거("희석에도 recall 유지")가 실측으로 반증되었다. 다양(비반복) 본문 1.3KB에서 fuzzy query(ILIKE 비매칭)의 title sim은 0.5인데 문서 단위 sim은 0.029로 붕괴해 `%` 멤버십을 탈락한다 — 구 코드는 recall, 문서 단위 코드는 누락. 반복 filler는 unique trigram이 한 번만 늘어 희석이 약해(0.139) 이 회귀를 드러내지 못했고, 정확 일치 query는 ILIKE 분기에 가려 테스트가 통과해 버렸다.
- title/summary는 증류된 검색 신호다. body 길이로 그 신호가 희석되는 것은 관련성 버그이므로, 멤버십은 `coalesce(col, '') % $2` 컬럼별 3분기, SELECT sim은 `GREATEST(컬럼별 similarity)`로 복원한다. ILIKE 분기는 문서 expression을 유지한다(컬럼별 ILIKE 3개의 상위집합 — 컬럼 경계를 걸치는 부분문자열도 매칭).
- AfterConnect의 `SET pg_trgm.similarity_threshold = 0.1` 세션 고정은 그대로 유효하다 — 이제 컬럼별 `%`의 컷오프로 작동한다.
- 경계 정정: `%`는 `similarity >= threshold`다 (threshold 1.0에서 sim 1.0이 match로 실측, 소스 `trgm_op.c`의 `res >= nlimit`). PG 공식 문서의 "greater than" 문구는 구현과 다르다. 정정 1차의 "기존 `> 0.1` 필터와 등가" 표현은 경계 포함 여부에서 부정확 — 영향은 measure-zero라 수용.
- 인덱스 정합: 컬럼별 `%`는 롤백 안전망으로 보존한 기존 3개 컬럼별 GIN과 정합한다. C7의 btree_gin 복합 GIN 후보는 문서 ILIKE 분기 평가용으로 여전히 유효하다.

최종 `matchSQL` 형태:

```go
matchSQL := `
	SELECT ` + memoryColumns + `,
		GREATEST(
			similarity(coalesce(title, ''), $2),
			similarity(coalesce(summary, ''), $2),
			similarity(coalesce(body, ''), $2)
		) AS sim
	FROM memories
	WHERE scope_key = $1
		AND (
			(` + memorySearchDocumentSQL + `) ILIKE '%' || $3 || '%' ESCAPE E'\\'
			OR coalesce(title, '') % $2
			OR coalesce(summary, '') % $2
			OR coalesce(body, '') % $2
		)
	ORDER BY sim DESC, updated_at DESC
	LIMIT $4
`
```

### 결정 C7 — memories document trigram index는 **보류**한다 (정정 2차)

원안은 `idx_memories_document_trgm`을 maintenance로 즉시 생성하는 것이었다. 교차 검증 실측(§8)으로 **보류**로 변경한다.

- 단일 컬럼 문서 GIN은 chatbotgo의 현실 scope 분포(`user::<userid>`)에서 흔한 검색어에 대해 planner가 선택하지 않는다(C6 정정 2차). 지금 생성하면 write/vacuum 비용만 추가되고 `idx_scan`은 0으로 남는다.
- 인덱스 도입 판정은 `LONG_TERM_MEMORY_ENABLED=true` 활성화 게이트로 미룬다: 실제 데이터·검색어 분포가 생긴 뒤 `EXPLAIN (ANALYZE)` 실측으로 필요성을 판정한다.
- 인덱스가 필요해지면 검증된 후보는 단일 doc GIN이 아니라 **btree_gin 복합 GIN**이다: `CREATE EXTENSION btree_gin` 후 `gin (scope_key, (문서 expression) gin_trgm_ops)` — 교차 검증에서 힌트 없이 자연 선택됨을 확인했다(scope 동등 + trigram을 단일 Index Cond로 결합). 단, 0.1 threshold에서는 recheck 제거율이 높아 threshold 재조정과 함께 판단한다.
- maintenance 파일(`pg18-create-memory-document-trgm-index.sql`)은 이번 PR에서 만들지 않는다. 활성화 게이트에서 인덱스 형태가 확정된 뒤 작성하며, 그때도 일반 migration이 아닌 maintenance(`CREATE INDEX CONCURRENTLY`, host `psql "$DATABASE_URL" -f ...` 직접 실행)로 수행한다. 컨테이너 내부 경로(`/workdir/...`) 실행은 postgres 서비스에 repo mount가 없어 불가능하므로 host 실행이 정본 경로다.

기존 개별 GIN 인덱스 3개는 유지한다.

```sql
idx_memories_body_trgm
idx_memories_title_trgm
idx_memories_summary_trgm
```

- C6 SQL 전환 후에는 새 문서 expression과 매칭되지 않아 어차피 사용되지 않지만(현재도 `idx_scan = 0`, 빈 테이블이라 유지 비용 0), §6.4 코드 롤백 시 검색 성능을 받치는 안전망이다.
- 제거 시점: C6 코드가 안정화되어 롤백 가능성이 사라진 뒤(활성화 후 recall 정상 확인 또는 별도 결정), maintenance로 제거한다.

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
deploy/compose/infra.yml                        # image pin + command 블록 + init-db mount + line 67 stale 주석 정정
.env.example
scripts/init-db/05-create-pg-stat-statements.sql   # 디렉토리 신설 포함
scripts/migrations/manifest.txt
scripts/migrations/0009_pg18_autovacuum_policy.sql
scripts/db/maintenance/pg18-observe-chatbotgo.sql  # 디렉토리 신설 포함
internal/dbmigrate/dbmigrate_test.go      # TestManifestOrder want 배열에 0009 추가 — 누락 시 go test ./... 확정 실패
```

정정(교차 검증): `TestManifestOrder`는 manifest 항목을 0002~0008로 하드코딩 단언하므로 0009 추가와 같은 PR에서 반드시 갱신한다. `deploy/compose/infra.yml:67`의 "pgdata18은 비어 있으므로 pg_dump→restore로 옮긴다" 주석은 라이브 실측(데이터가 이미 pgdata18에 있음)과 모순이므로 같이 정정한다. C7 보류에 따라 trigram index maintenance 파일은 이 목록에서 제외되었다.

검증 (정정: `docker compose -f deploy/compose/infra.yml config`는 env_file 값을 펼치지 않으므로 pool 키는 파일에서 직접 확인한다):

```bash
docker compose -f deploy/compose/infra.yml config | grep -E 'postgres:18.4|pg_stat_statements|io_method|shared_buffers'
grep -E '^DATABASE_MAX_(OPEN|IDLE)_CONNS' .env.example .env
go test ./...
```

### Phase 2 — PostgreSQL recreate 승인

정정(라이브 실측): 운영 서버는 이미 18.4 바이너리이고 데이터도 `pgdata18`에 있으므로 `pg_dump -> restore`는 필요 없다. 그러나 `guard_postgres_image_transition`은 running image와 compose image의 **문자열** 비교라 `postgres:18` → `postgres:18.4` 태그 변경만으로 발동한다. GUC `command:` 블록 적용을 위해 recreate가 어차피 필요하므로 같은 창에서 진행한다.

```bash
ALLOW_PG_IMAGE_SWAP=1 ./scripts/chatbotgo-redeploy.sh --no-build
```

recreate 동안 bot-chatbotgo의 DB 연결이 잠시 끊긴다. hololive Track A에서 동일 절차로 의존 서비스 5개의 재연결 백오프가 정상 동작함을 확인했고(A1), chatbotgo도 pool 재연결로 복구된다. redeploy 스크립트가 postgres healthy 대기 → `db-migrate` → bot recreate 순서를 보장한다.

### Phase 3 — extension 생성·확인

기존 `pgdata18` 볼륨에는 init-db가 재실행되지 않으므로, recreate 직후 1회 수동 생성을 독립 단계로 실행한다 (라이브 실측: `to_regclass('pg_stat_statements')` = NULL).

```bash
docker compose -f deploy/compose/infra.yml exec postgres psql -U postgres -d chatbot \
  -c 'CREATE EXTENSION IF NOT EXISTS pg_stat_statements;'
```

확인:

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
docker compose -f deploy/compose/chatbotgo.yml run --rm --no-deps --entrypoint /app/db-migrate bot-chatbotgo
```

### Phase 5 — memory document trigram index 생성 (**보류**)

C7 정정 2차에 따라 이번 작업에서 실행하지 않는다. `LONG_TERM_MEMORY_ENABLED=true` 활성화 게이트에서 실제 데이터·검색어 분포로 `EXPLAIN (ANALYZE)`를 실측한 뒤, 인덱스 형태(btree_gin 복합 GIN 후보)를 확정하고 별도 maintenance로 진행한다. 활성화 게이트의 선행 조건: Phase 6 코드(AfterConnect threshold 포함)가 먼저 배포되어 있어야 한다.

### Phase 6 — 코드 변경 배포

변경 파일:

```text
internal/agentmemory/store.go                    # recallCandidates() 문서 expression + % 전환 (C6)
internal/agentmemory/store_integration_test.go   # 테스트 pool threshold 동일화 + 기존 랭킹 단언 재검토 + 희석 케이스 (아래)
internal/app/app_storage.go                      # openMetadataRepo() AfterConnect로 pg_trgm.similarity_threshold=0.1 세션 고정 (C6)
internal/config/load_memory.go                   # pool 기본값 20/10 → 8/4 하향 (C4)
internal/config/*_test.go                        # 기본값 8/4 단언 테스트 추가 (C4)
```

테스트 요구사항 (교차 검증 반영):

- 통합 테스트의 pool 생성(`pgxpool.New`)은 `openMetadataRepo()`의 AfterConnect를 거치지 않아 `%`가 기본 threshold 0.3으로 평가된다 — 운영(0.1)과 불일치. 테스트 pool에도 동일한 `SET pg_trgm.similarity_threshold = 0.1`을 적용한다.
- 기존 `TestStoreRecallRankingAndScopeIsolationIntegration`의 top-1 기대를 재검토한다. `GREATEST` → 문서 단위 sim 전환으로 sim 값이 바뀌며, 현재 기대가 통과하더라도 ILIKE 분기 매칭에 의존하는 우연일 수 있다.
- "짧은 title 매치 + 긴 body" 희석 케이스를 추가하고, 흔한/희소 검색어 양쪽에서 **recall correctness**를 단언한다. GIN 플랜 형태는 단언하지 않는다 — 흔한 검색어에서는 인덱스가 선택되지 않으므로(C6 정정 2차) 플랜 단언은 통과 불가능한 테스트가 된다.
- 희석 케이스는 **ILIKE 비매칭 fuzzy query + 다양(비반복) 본문**이어야 trigram 분기를 단독 검증한다(정정 3차 실측). 정확 일치 query는 ILIKE 분기에 가려 무조건 통과하고, 반복 filler는 unique trigram이 한 번만 늘어 희석을 일으키지 못한다(반복 0.139 vs 다양 0.029).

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
- 일반 운영 중 `pg_stat_activity` active/idle 합 16 이하 (pool cap 8+8)
- bot-chatbotgo `docker inspect` Config.Env에 `DATABASE_MAX_OPEN_CONNS=8`, `DATABASE_MAX_IDLE_CONNS=4` 반영
- temp block read/write 0 또는 무시 가능한 수준
- `n_dead_tup`이 지속 증가하지 않음

장기 메모리 관련 기준 (정정 2차 — 인덱스 플랜·idx_scan 기준 삭제):

- 문서 GIN 관련 기준은 제거한다(C7 보류). `idx_scan > 0`은 검색어 분포 의존이라 무조건적 성공 기준으로 부적합하다는 것이 교차 검증 결론이다.
- 비활성 동안: integration test의 recall correctness(흔한/희소 검색어 + 희석 케이스, threshold 0.1 동일화)가 통과 기준이다.
- 활성화 게이트: `LONG_TERM_MEMORY_ENABLED=true` 전환 전에 Phase 6 코드가 배포되어 있어야 하고, 실제 데이터로 `EXPLAIN (ANALYZE)` 실측 후 인덱스 도입(btree_gin 복합 GIN 후보)을 별도 결정한다.
- 활성화 후: memory recall query mean < 10ms를 `pg_stat_statements`로 관측한다.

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

C7 보류로 이번 작업에서는 해당 없음. 활성화 게이트에서 인덱스를 생성한 경우에만 적용한다.

```sql
DROP INDEX CONCURRENTLY IF EXISTS <생성한 인덱스명>;
ANALYZE memories;
```

### 6.4. 코드 쿼리 롤백

`internal/agentmemory/store.go`의 `matchSQL`을 기존 title/summary/body 개별 조건으로 되돌린다.

기존 3개 GIN 인덱스를 아직 제거하지 않는 이유가 여기에 있다. 코드 롤백 시 검색 성능을 유지하기 위해서다.

## 7. 최종 요약

chatbotgo의 PG18 완결 작업은 다음 순서로 끝난다.

1. `postgres:18.4` pinning (라이브는 이미 18.4 바이너리 — 태그 고정만) + compose stale 주석 정정
2. PG18 관측 GUC 추가
3. `pg_stat_statements` extension init-db 추가 + 기존 볼륨 1회 수동 생성(Phase 3 독립 단계)
4. DB pool cap을 8/4로 하향 — `.env.example`/운영 `.env` 명시 + `load_memory.go` 코드 기본값 하향 + 기본값 단언 테스트 (운영은 현재 코드 기본값 20/10에 의존 중)
5. hot table autovacuum storage parameter migration 추가 + `TestManifestOrder` want 갱신 (누락 시 Phase 1 게이트 확정 실패)
6. `memories` 검색 query 정규화 — ILIKE는 문서 expression, trigram 멤버십·랭킹은 컬럼별 `%` + `GREATEST` (정정 3차; `AfterConnect`로 threshold 세션 고정)
7. 문서 trigram index는 **보류** — `LONG_TERM_MEMORY_ENABLED=true` 활성화 게이트에서 `EXPLAIN (ANALYZE)` 실측으로 인덱스 형태(btree_gin 복합 GIN 후보)를 별도 결정
8. 기존 3개 개별 trigram index는 C6 롤백 안전망으로 유지 — 코드 안정화 후 제거 결정

이 순서를 따르면 chatbotgo는 PG18의 관측, I/O, 메모리 envelope, 장기 메모리 검색 SQL까지 전범위로 정리된다. 핵심은 “서버 튜닝만 하는 것”이 아니라, 검색 SQL을 정규화하되 인덱스 도입은 실측 근거가 생길 때까지 보류하고, 모든 DDL성 작업을 일반 migration에서 분리하는 것이다.

## 8. 교차 검증 노트 (2026-06-04)

독립 리뷰어 3인 + 교차 반박 라운드로 이 문서를 검증했다. 전원 NEEDS-CHANGES 판정이었고, 반영 결과가 위 정정들이다.

실측 확정된 사실:

- §2 라이브 실측 전부 재확인 (18.4 바이너리, preload 부재, pool 코드 기본값 20/10 적용, `memories` 0행, 동시 커넥션 2).
- C2/C9의 GUC·관측 SQL 컬럼 전부 PG18.4 유효 (`pg_stat_io`의 `read_bytes`/`write_bytes` 포함, `pg_stat_statements` 1.12, `track_wal_io_timing` 존재). C2 GUC 세트는 라이브 stock default와 대부분 동일 — 명시화가 본질.
- `SET pg_trgm.similarity_threshold = 0.1` 세션 고정 + `%` 동작 검증 (`similarity('abcdef','abcxyz') = 0.2727`이 0.1에서 match, 0.3에서 non-match). `agentmemory.NewStore(MetadataPool)` wiring으로 AfterConnect 적용 지점 정확.
- 단일 컬럼 문서 GIN은 scope 선필터 분포(scope당 5/50/100행, rpc 4.0/1.1, seqscan-off 강제 포함)에서 일관되게 미선택. 희소 검색어에서만 선택됨. `ORDER BY sim DESC`가 LIMIT early-stop을 봉쇄.
- btree_gin 복합 GIN `gin(scope_key, (doc) gin_trgm_ops)`은 힌트 없이 자연 선택됨 (Index Cond에 scope 동등 + trigram 결합) — 활성화 게이트의 검증된 후보. 단 0.1 threshold에서 recheck 제거율 높음.
- `TestManifestOrder`가 manifest 항목을 하드코딩 단언 — 0009 추가 시 미갱신이면 확정 실패 (베이스라인 그린 실측).
- 호스트 메모리: 2×512MB PG 동시 가동에도 available 32GB로 비위험.

미해결(비차단) 항목:

- ~~운영 `.env`(OpenBao 렌더링 경로 포함)에 `POSTGRES_IMAGE`가 별도 주입되는지 미확인~~ → 라이브 적용 시 실측 해소: 렌더링된 `.env`/`.env.chatbotgo`에 `POSTGRES_IMAGE`·`DATABASE_MAX_*` 키 부재 — compose 기본값 `postgres:18.4`와 코드 기본값 8/4가 적용된다.
- ~~chatbotgo bot의 postgres recreate 중 재연결 동작~~ → 비쟁점으로 해소: redeploy 스크립트가 postgres 기동 완료 후 bot을 recreate하므로 bot은 항상 새 postgres에 신규 연결한다.
- C8 대상에서 `chat_summary_cursors`/`user_preferences` 제외는 쓰기 빈도 근거 미기재 — 현 규모(각 수십 행)에서는 무해, 필요 시 후속.

## 9. 라이브 적용 기록 (2026-06-04 16:16~16:18 KST)

- Phase 2: postgres `postgres:18.4` + GUC 14개 `-c` 인자 전체로 recreate 완료 (`SHOW`로 `shared_preload_libraries=pg_stat_statements`, `io_method=worker`, `track_io_timing=on`, `track_wal_io_timing=on`, `shared_buffers=128MB` 확인).
- Phase 4: migration 0009 적용 — 4개 테이블 `reloptions` 실측 확인. bot recreate 후 healthy, 바이너리 해시 host↔container 일치, `session_metadata_repo_ready`(AfterConnect 포함 pool 정상).
- Phase 3: `CREATE EXTENSION pg_stat_statements` 수동 실행 — 1.12 생성, preload가 recreate 시점부터 활성이라 즉시 72개 쿼리 추적 중.
- Phase 7 베이스라인: 동시 커넥션 2(여유), `pg_stat_io`에 `read_bytes`/`write_bytes` 정상 집계, `session_metadata` 577 live/4 dead, `memories` 0 live/25 dead(autovacuum threshold 100 미달 — 무해).
- 잔여: LTM 활성화 게이트(C7 인덱스 판정·pool 경합 관측)는 계획대로 후속.

2차 적용 (2026-06-04 16:27~16:28 KST — envelope 2GB + pool 16/8):

- postgres recreate: `mem_limit` 2GiB·`shm_size` 512MB 실측, `SHOW`로 `shared_buffers=512MB`/`effective_cache_size=1536MB`/`work_mem=16MB`/`maintenance_work_mem=256MB`/`io_method=worker` 확인. `pg_stat_statements` 1.12는 카탈로그 잔존(통계만 리셋).
- valkey 512MiB·bot-chatbotgo 512MiB 실측. migration 재실행 완료(멱등), bot healthy + 바이너리 해시 검증 통과 — pool 16/8은 새 바이너리 코드 기본값으로 적용(렌더링 `.env`에 키 부재).
- recreate 직후 사용량: postgres 52.6MiB/2GiB, bot 19.7MiB/512MiB, valkey 3.6MiB/512MiB.

3차 완결성 검증 (2026-06-04, 교차 토론 3차 — 전 범위 완결성):

- 독립 리뷰어 3인 교차 반박 결과 INCOMPLETE 수렴 → 본 커밋으로 해소. "배포 바이너리가 구코드"라는 주장 1건은 이미지 `.Created`(BuildKit base-layer 고정 시각) 오독으로 판명되어 철회됨 — `docker history`의 바이너리 COPY 레이어(16:27:52), `go version -m`(vcs.revision=HEAD, vcs.modified=true), sha256 host↔container 일치, strings의 정정 3차 SQL 존재로 라이브 바이너리 최신성이 3중 확정.
- 실재 결함 2건과 해소: (1) `btree_gin` 1.3이 라이브에 미기록 잔존(플랜 교차 검증의 EXPLAIN 실험 잔재 — oid 순서상 Phase 3 이전 생성, 의존 인덱스 0건) → `DROP EXTENSION btree_gin`으로 C7 보류 상태 복원, extension 카탈로그 = plpgsql/pg_trgm/pg_stat_statements. (2) envelope 2GB·pool 16/8 변경 6개 파일이 미커밋 상태로 라이브 구동(dirty 빌드) → 본 커밋으로 SSOT 복원, `git revert` 롤백 경로 회복.
- 잔여(비차단): C4 본문-정정 병존은 본문에 포인터 추가로 해소. `escapeLikePattern` 단위 테스트는 §8 후속 유지.

활성화 게이트 개시 (2026-06-04 17:42 KST — `LONG_TERM_MEMORY_ENABLED=true`):

- OpenBao KV `kv/prod/chatbotgo/bot-env` patch → agent 재렌더(`/run/chatbotgo/bot.env`) → bot recreate(`--no-build`). 컨테이너 env `LONG_TERM_MEMORY_ENABLED=true` 실측, healthy. 배포 바이너리는 `c90fd7598` clean 빌드(`vcs.modified=false`).
- 베이스라인: bot 커넥션 2 idle(pool cap 16 대비 여유), `memories` 0 live/25 dead.
- 게이트 판정 대기 항목(데이터 축적 후 실측): ① C7 인덱스 — 실제 검색어 분포로 `EXPLAIN (ANALYZE)` 후 btree_gin 복합 GIN 도입 여부 판정(필요 시 `CREATE EXTENSION btree_gin`부터 maintenance로), ② pool 경합 — capture worker 4 동시 write 부하에서 `pg_stat_activity` waiting 관측, ③ Phase 7 기준(`pg18-observe-chatbotgo.sql`) 재실행으로 recall/upsert 쿼리 latency 확인.

### 교차 토론 2차 — 구현 검증 (2026-06-04, 커밋 54855af1d 대상)

독립 리뷰어 3인 + 교차 반박 라운드로 Phase 1+6 구현 커밋을 검증했다. 전원 NEEDS-CHANGES로 수렴했고, 반영 결과가 C6 정정 3차다.

실측 확정된 사실:

- 희석 회귀 실증: 다양(비반복) 본문 1.3KB + fuzzy query(ILIKE 비매칭)에서 title sim 0.5, 문서 단위 sim 0.029 — 구 코드(컬럼별 `> 0.1`)는 recall, 문서 단위 `%` 코드는 누락. 커밋 54855af1d의 희석 테스트는 query가 title과 정확 일치해 ILIKE 분기로 무조건 통과 — trigram 희석을 검증하지 못했다.
- `%` 경계: `similarity >= threshold` (threshold 1.0에서 sim 1.0 match 실측, 소스 `trgm_op.c` `res >= nlimit`, 바이너리 디스어셈블 `setae` 일치). PG 공식 문서 "greater than" 문구는 구현과 괴리. 구 `> 0.1` 대비 경계 포함 — measure-zero.
- `DATABASE_MAX_IDLE_CONNS`는 pgxpool에 적용되지 않는다(pgxpool은 `MaxConns`만 사용) — quota `database/sql` 풀에만 유효. C4 모델(metadata 8 + quota 8 = 16 cap)과는 일치.
- AfterConnect GUC 부작용 봉쇄 재확인: `internal/session/`에 `%`/`similarity`/ILIKE 사용 0건, quota DB는 AfterConnect 없는 별도 풀.

비차단 후속(활성화 게이트 이전 권장):

- ~~`escapeLikePattern` 단위 테스트 부재 (통합 DB 불필요한 순수 함수).~~ → 완료: `134be2664`가 `store_test.go`에 단위 테스트 추가.
- ~~`chatbotgo-redeploy.sh` 가드 메시지의 "pg_dump→restore" 문구가 stale (라이브는 이미 pgdata18).~~ → 완료: `134be2664`에서 major upgrade 일반 문구로 정정.
- LTM 활성화 시 metadata pool 8 cap vs `MEMORY_INDEX_WORKERS` 4 동시 write 경합 — `pg_stat_activity` waiting 관측 후 게이트 판정. (§10 런북으로 판정 — 데이터 축적 후)
- ~~통합 하니스 `WithOnly(...)`가 0009를 적용하지 않음 — recall correctness와 무관하나 migration 실행 자체의 통합 검증은 없음(0009는 `ALTER TABLE IF EXISTS ... SET`라 정적 멱등).~~ → 완료: `134be2664`가 `store_integration_test.go` `WithOnly(...)`에 0009 포함.

2026-06-06 01:19 KST read-only 재관측:

- `bot-chatbotgo` compose status healthy, `/health={"status":"ok"}`, `/ready={"status":"ready"}`.
- 컨테이너 env `LONG_TERM_MEMORY_ENABLED=true` 유지.
- Postgres 18.4, `shared_preload_libraries=pg_stat_statements`, `track_io_timing=on`, `track_wal_io_timing=on`, `shared_buffers=512MB`.
- `memories`는 3 live / 25 dead, 2 scope뿐이라 §10의 "수백 행 이상 + 실사용 검색어 표본" 전제를 아직 충족하지 않는다.
- 현재 규모의 recall 형태 `EXPLAIN (ANALYZE, BUFFERS)`는 3 rows sequential scan, shared hit 8, execution 0.772ms. 현 규모에서는 복합 GIN 도입 근거 없음.
- `pg_stat_activity`는 bot idle 2 + 관측 query active 1, wait 상태 없음. `pg_stat_statements`의 `memories` 관련 쿼리 max는 1.548ms.

판정: 활성화 직후 안정성 게이트는 정상으로 닫는다. C7 복합 인덱스와 pool 경합 판정은 데이터가 `memories` 수백 행 이상으로 축적된 뒤 §10 기준으로 재실행한다.

## 10. LTM 활성화 게이트 판정 런북

활성화(2026-06-04 17:42 KST, §9) 이후 데이터가 축적되면 아래 절차로 게이트를 닫는다. 실행 전제: `memories` 수백 행 이상 + 실사용 검색어(흔한/희소) 표본 확보. 모든 판정 쿼리는 read-only이며 host에서 `docker compose -f deploy/compose/infra.yml exec -T postgres psql -U postgres -d chatbot` 으로 실행한다.

### 10.1. C7 인덱스 판정

운영 recall 쿼리 형태 그대로 EXPLAIN 한다 (`$1`=scope_key, `$2`=raw query, `$3`=escape된 query, threshold는 세션 0.1 고정):

```sql
SET pg_trgm.similarity_threshold = 0.1;
EXPLAIN (ANALYZE, BUFFERS)
SELECT id,
    GREATEST(
        similarity(coalesce(title, ''), $2),
        similarity(coalesce(summary, ''), $2),
        similarity(coalesce(body, ''), $2)
    ) AS sim
FROM memories
WHERE scope_key = $1
    AND (
        (coalesce(title, '') || E'\n' || coalesce(summary, '') || E'\n' || coalesce(body, '')) ILIKE '%' || $3 || '%' ESCAPE E'\\'
        OR coalesce(title, '') % $2
        OR coalesce(summary, '') % $2
        OR coalesce(body, '') % $2
    )
ORDER BY sim DESC, updated_at DESC
LIMIT 5;
```

판정 기준:

- `scope_key` btree 선필터 후 Filter 처리 시간이 한 자리 ms면 **보류 유지** (현실 분포에서 scope당 행수가 작으면 인덱스는 비용만 추가 — C6 정정 2차 실측과 동일 결론).
- recall mean이 지속적으로 수십 ms를 넘고 `pg_stat_statements`에서 recall 쿼리가 상위로 올라오면 도입 검토. 검증된 후보는 btree_gin 복합 GIN이나, **C6 정정 3차로 멤버십이 컬럼별 `%`로 복원되었으므로 인덱스 형태는 컬럼별 GIN 3개(이미 존재) 활용 가능성부터 재실측**한다 — 복합 GIN(doc expression)은 ILIKE 분기에만 대응함을 유의.
- 도입 확정 시: `CREATE EXTENSION btree_gin` → maintenance 파일 작성 → host `psql "$DATABASE_URL" -f ...`로 `CREATE INDEX CONCURRENTLY` (일반 migration 금지 — §3.1).

### 10.2. pool 경합 관측

capture worker(기본 4) 동시 write 부하 중 실행:

```sql
SELECT state, wait_event_type, wait_event, count(*)
FROM pg_stat_activity
WHERE datname = current_database() AND application_name <> 'psql'
GROUP BY 1,2,3 ORDER BY 4 DESC;
```

판정 기준: 합계가 cap 16에 근접하거나 `Lock`/`LWLock` wait가 지속 관측되면 `DATABASE_MAX_OPEN_CONNS` 상향 또는 `MEMORY_INDEX_WORKERS` 하향. `ClientRead` idle 대기는 정상.

### 10.3. Phase 7 재관측

```bash
docker compose -f deploy/compose/infra.yml exec -T postgres psql -U postgres -d chatbot -f - < scripts/db/maintenance/pg18-observe-chatbotgo.sql
```

확인 포인트: recall/upsert 쿼리 mean_ms, `memories` 인덱스 `idx_scan`(참고용 — 성공 기준 아님, §5 Phase 7), `n_dead_tup` 대비 autovacuum 동작(0009 threshold 100).

### 10.4. 롤백

LTM 비활성화는 데이터 보존 상태로 가역적이다:

```bash
sudo bash  # update-designated-user-names.sh 패턴
bao kv patch kv/prod/chatbotgo/bot-env LONG_TERM_MEMORY_ENABLED=false
# /run/chatbotgo/bot.env 재렌더 확인 (필요 시 systemctl restart openbao-agent-chatbotgo.service)
./scripts/chatbotgo-redeploy.sh --no-build
```

`memories` 데이터·인덱스·0009 정책은 그대로 남으며, 재활성화 시 이어서 사용된다.
