# Database maintenance SQL

This directory contains operator-run SQL that is not applied by the runtime
bootstrap path.

## pg18-final-query-optimization-indexes.sql

Apply `pg18-final-query-optimization-indexes.sql` manually with `psql` against
the target PostgreSQL database:

```bash
PGSERVICEFILE=/dev/null PGDATABASE="$DATABASE_URL" \
  psql -f scripts/db/maintenance/pg18-final-query-optimization-indexes.sql
```

When using the Compose PostgreSQL service, stream the host file over stdin; the
repository path does not exist inside the `postgres` container:

```bash
docker compose --env-file "$CHATBOTGO_COMMON_ENV_FILE" -f deploy/compose/infra.yml \
  exec -T postgres psql -U postgres -d chatbot -f - \
  < scripts/db/maintenance/pg18-final-query-optimization-indexes.sql
```

Run it with autocommit enabled. The file uses `CREATE INDEX CONCURRENTLY`, which
PostgreSQL rejects inside an explicit transaction block.

New installs are covered by `scripts/migrations/0013_recall_projection_indexes.sql`
and `scripts/migrations/0017_memories_prune_updated_at_id.sql`.
Large live databases should keep using this manual `CONCURRENTLY` path; keep both
index definitions in lockstep. On an already-populated database, apply this manual
script BEFORE deploying 0013/0017: the migrations' non-concurrent `CREATE INDEX`
takes a write-blocking lock and can exceed db-migrate's 4min `statement_timeout`,
while with the manual indexes already in place 0013/0017 are name-match no-ops
(`IF NOT EXISTS`).

After applying, confirm the indexes exist:

```sql
SELECT indexname, indexdef
FROM pg_indexes
WHERE schemaname = 'public'
  AND indexname IN (
    'idx_memories_scope_room_updated',
    'idx_memories_updated_at_id',
    'idx_nickname_projection_user_history'
  )
ORDER BY indexname;
```

Then verify the planner can use the maintenance indexes with representative
parameters from the target environment:

```sql
\set scope_key 'replace-with-scope-key'
\set room_id 'replace-with-room-id'
\set nickname_user_id 'replace-with-user-id'

EXPLAIN (ANALYZE, BUFFERS)
SELECT id, scope_key, room_id, user_id, thread_id, title, summary, body,
       importance, created_at, updated_at
FROM memories
WHERE scope_key = :'scope_key'
  AND room_id = :'room_id'
ORDER BY updated_at DESC
LIMIT 20;

EXPLAIN (ANALYZE, BUFFERS)
SELECT room_id, source_log_id, user_id, previous_display_name,
       current_display_name, created_at_ms
FROM nickname_projection_events
WHERE room_id = :'room_id'
  AND user_id = :'nickname_user_id'
ORDER BY created_at_ms DESC, source_log_id DESC
LIMIT 20;
```

## pg18-memory-recall-expression-trgm-indexes.sql

Apply `pg18-memory-recall-expression-trgm-indexes.sql` manually with `psql`
against the target PostgreSQL database:

```bash
PGSERVICEFILE=/dev/null PGDATABASE="$DATABASE_URL" \
  psql -f scripts/db/maintenance/pg18-memory-recall-expression-trgm-indexes.sql
```

Compose mode likewise streams the host file into container stdin:

```bash
docker compose --env-file "$CHATBOTGO_COMMON_ENV_FILE" -f deploy/compose/infra.yml \
  exec -T postgres psql -U postgres -d chatbot -f - \
  < scripts/db/maintenance/pg18-memory-recall-expression-trgm-indexes.sql
```

Run it with autocommit enabled. The file uses `CREATE INDEX CONCURRENTLY`, which
PostgreSQL rejects inside an explicit transaction block. Apply it after
`cmd/db-migrate` has created the `memories` table. These indexes are
maintenance-only recall performance assets: `VerifyRequiredSchema` intentionally
does not require them at service startup, but `scripts/chatbotgo-redeploy.sh`
runs `scripts/db/check-memory-recall-indexes.sh` after migration and before
service restart.

Pass criteria: the check returns the four recall expression GIN indexes plus
`idx_memories_updated_at_id`; every row has `indisready=true` and
`indisvalid=true`; and the owning table, access method, key expressions,
opclasses, include-key count, uniqueness, and predicate match the maintenance
SQL definition. A ready/valid index with the expected name but a different
definition fails the deploy gate.

```sql
SELECT c.relname, i.indisready, i.indisvalid
FROM pg_class c
JOIN pg_namespace n ON n.oid = c.relnamespace
JOIN pg_index i ON i.indexrelid = c.oid
WHERE n.nspname = 'public'
  AND c.relname IN (
    'idx_memories_title_expr_trgm',
    'idx_memories_summary_expr_trgm',
    'idx_memories_body_expr_trgm',
    'idx_memories_search_document_expr_trgm',
    'idx_memories_updated_at_id'
  )
ORDER BY c.relname;
```

If any row is missing, `indisready=false`, or `indisvalid=false`, memory hot-path
performance is not trusted for deploy. Drop failed leftovers with autocommit
enabled, then reapply the relevant maintenance SQL:

```sql
DROP INDEX CONCURRENTLY IF EXISTS idx_memories_title_expr_trgm;
DROP INDEX CONCURRENTLY IF EXISTS idx_memories_summary_expr_trgm;
DROP INDEX CONCURRENTLY IF EXISTS idx_memories_body_expr_trgm;
DROP INDEX CONCURRENTLY IF EXISTS idx_memories_search_document_expr_trgm;
DROP INDEX CONCURRENTLY IF EXISTS idx_memories_updated_at_id;
```

```bash
PGSERVICEFILE=/dev/null PGDATABASE="$DATABASE_URL" \
  psql -f scripts/db/maintenance/pg18-memory-recall-expression-trgm-indexes.sql
PGSERVICEFILE=/dev/null PGDATABASE="$DATABASE_URL" \
  psql -f scripts/db/maintenance/pg18-final-query-optimization-indexes.sql
scripts/db/check-memory-recall-indexes.sh
```

## 제거된 인덱스: idx_memories_search_doc_trgm

이전 버전에는 `memories`의 title∥summary∥body concatenated 표현식 위에 GIN trgm 인덱스
`idx_memories_search_doc_trgm`가 있었으나, 실측 `EXPLAIN (ANALYZE)` 결과 production recall
쿼리(`internal/agentmemory/store.go`)에서 planner가 한 번도 선택하지 않는 dead index로 확인되어
제거했다. recall은 항상 `scope_key`/`room_id` 등치로 시작해 `idx_memories_scope_room_updated`가
후보를 좁히고, OR 안의 `coalesce(col, '') % term` 분기는 함수 표현식이라 색인 자체가 불가능해
trgm 인덱스가 BitmapOr 후보가 되지 못한다(같은 이유로 migration 0007의 per-column trgm 인덱스
`idx_memories_title/summary/body_trgm`도 구조적으로 사용 불가였고, 0013 `idx_memories_scope_room_updated`에
흡수된 잉여 인덱스 `idx_memories_scope`와 함께 migration 0016에서 제거했다). scope 무관 global
document 검색을 도입하는 시점에 다시 추가한다.
