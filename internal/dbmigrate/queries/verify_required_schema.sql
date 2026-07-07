WITH required_tables(name, present) AS (
    VALUES
        ('extension pg_trgm', EXISTS (SELECT 1 FROM pg_extension WHERE extname = 'pg_trgm')),
        ('table chatbotgo_observed_rooms', to_regclass('public.chatbotgo_observed_rooms') IS NOT NULL),
        ('table chat_summary_cursors', to_regclass('public.chat_summary_cursors') IS NOT NULL),
        ('table image_quota_usage', to_regclass('public.image_quota_usage') IS NOT NULL),
        ('table memories', to_regclass('public.memories') IS NOT NULL),
        ('table nickname_projection_events', to_regclass('public.nickname_projection_events') IS NOT NULL),
        ('table nickname_projection_negative_queries', to_regclass('public.nickname_projection_negative_queries') IS NOT NULL),
        ('table nickname_projection_sync_state', to_regclass('public.nickname_projection_sync_state') IS NOT NULL),
        ('table session_metadata', to_regclass('public.session_metadata') IS NOT NULL),
        ('table session_sequence_counters', to_regclass('public.session_sequence_counters') IS NOT NULL),
        ('table user_preferences', to_regclass('public.user_preferences') IS NOT NULL)
), required_indexes(name, relname) AS (
    VALUES
        ('index idx_memories_title_expr_trgm', 'idx_memories_title_expr_trgm'),
        ('index idx_memories_summary_expr_trgm', 'idx_memories_summary_expr_trgm'),
        ('index idx_memories_body_expr_trgm', 'idx_memories_body_expr_trgm'),
        ('index idx_memories_search_document_expr_trgm', 'idx_memories_search_document_expr_trgm')
), valid_required_indexes(name) AS (
    SELECT required_indexes.name
    FROM required_indexes
    JOIN pg_class index_class ON index_class.relname = required_indexes.relname
    JOIN pg_namespace index_namespace ON index_namespace.oid = index_class.relnamespace
    JOIN pg_index index_state ON index_state.indexrelid = index_class.oid
    JOIN pg_class table_class ON table_class.oid = index_state.indrelid
    JOIN pg_namespace table_namespace ON table_namespace.oid = table_class.relnamespace
    JOIN pg_am access_method ON access_method.oid = index_class.relam
    WHERE index_namespace.nspname = 'public'
      AND index_class.relkind = 'i'
      AND table_namespace.nspname = 'public'
      AND table_class.relname = 'memories'
      AND access_method.amname = 'gin'
      AND index_state.indisvalid
      AND index_state.indisready
), required(name, present) AS (
    SELECT name, present
    FROM required_tables
    UNION ALL
    SELECT required_indexes.name,
           EXISTS (
               SELECT 1
               FROM valid_required_indexes
               WHERE valid_required_indexes.name = required_indexes.name
           )
    FROM required_indexes
)
SELECT name
FROM required
WHERE NOT present
ORDER BY name
