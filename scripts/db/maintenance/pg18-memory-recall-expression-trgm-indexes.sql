-- pg18-memory-recall-expression-trgm-indexes.sql
--
-- Run from psql with autocommit enabled. Do not wrap this file in BEGIN/COMMIT.
-- CREATE INDEX CONCURRENTLY is intentionally kept outside the normal migration
-- manifest because memories can be a large runtime table.

CREATE INDEX CONCURRENTLY IF NOT EXISTS idx_memories_title_expr_trgm
    ON public.memories USING gin ((coalesce(title, '')) gin_trgm_ops);

CREATE INDEX CONCURRENTLY IF NOT EXISTS idx_memories_summary_expr_trgm
    ON public.memories USING gin ((coalesce(summary, '')) gin_trgm_ops);

CREATE INDEX CONCURRENTLY IF NOT EXISTS idx_memories_body_expr_trgm
    ON public.memories USING gin ((coalesce(body, '')) gin_trgm_ops);

CREATE INDEX CONCURRENTLY IF NOT EXISTS idx_memories_search_document_expr_trgm
    ON public.memories USING gin ((
        coalesce(title, '') || E'\n' || coalesce(summary, '') || E'\n' || coalesce(body, '')
    ) gin_trgm_ops);

-- Post-apply validation. These indexes are maintenance-only performance assets:
-- deploy diagnostics require them to be both indisready and indisvalid, while
-- service startup VerifyRequiredSchema intentionally does not hard-fail on them.
--
-- SELECT c.relname, i.indisready, i.indisvalid
-- FROM pg_class c
-- JOIN pg_namespace n ON n.oid = c.relnamespace
-- JOIN pg_index i ON i.indexrelid = c.oid
-- WHERE n.nspname = 'public'
--   AND c.relname IN (
--     'idx_memories_title_expr_trgm',
--     'idx_memories_summary_expr_trgm',
--     'idx_memories_body_expr_trgm',
--     'idx_memories_search_document_expr_trgm'
--   )
-- ORDER BY c.relname;
