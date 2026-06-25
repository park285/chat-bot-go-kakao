# Database maintenance SQL

This directory contains operator-run SQL that is not applied by the runtime
bootstrap path.

## pg18-final-query-optimization-indexes.sql

Apply `pg18-final-query-optimization-indexes.sql` manually with `psql` against
the target PostgreSQL database:

```bash
psql "$DATABASE_URL" -f scripts/db/maintenance/pg18-final-query-optimization-indexes.sql
```

Run it with autocommit enabled. The file uses `CREATE INDEX CONCURRENTLY`, which
PostgreSQL rejects inside an explicit transaction block.

After applying, confirm the indexes exist:

```sql
SELECT indexname, indexdef
FROM pg_indexes
WHERE schemaname = 'public'
  AND indexname IN (
    'idx_memories_scope_room_updated',
    'idx_memories_search_doc_trgm',
    'idx_nickname_projection_user_history'
  )
ORDER BY indexname;
```

Then verify the planner can use the maintenance indexes with representative
parameters from the target environment:

```sql
\set scope_key 'replace-with-scope-key'
\set room_id 'replace-with-room-id'
\set search_term 'replace-with-search-term'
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
SELECT id
FROM memories
WHERE (coalesce(title, '') || E'\n' ||
       coalesce(summary, '') || E'\n' ||
       coalesce(body, '')) ILIKE '%' || :'search_term' || '%'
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
