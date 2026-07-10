WITH required(name, present) AS (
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
        ('table user_preferences', to_regclass('public.user_preferences') IS NOT NULL),
        ('column memories.scope_key', EXISTS (
            SELECT 1 FROM information_schema.columns
            WHERE table_schema = 'public' AND table_name = 'memories' AND column_name = 'scope_key')),
        ('column session_metadata.thread_id', EXISTS (
            SELECT 1 FROM information_schema.columns
            WHERE table_schema = 'public' AND table_name = 'session_metadata' AND column_name = 'thread_id')),
        ('constraint public.memories.memories_id_not_blank validated', EXISTS (
            SELECT 1 FROM pg_constraint
            WHERE conrelid = to_regclass('public.memories')
              AND conname = 'memories_id_not_blank'
              AND contype = 'c'
              AND convalidated)),
        ('constraint public.memories.memories_room_not_blank validated', EXISTS (
            SELECT 1 FROM pg_constraint
            WHERE conrelid = to_regclass('public.memories')
              AND conname = 'memories_room_not_blank'
              AND contype = 'c'
              AND convalidated)),
        ('constraint public.memories.memories_owner_scope_consistent validated', EXISTS (
            SELECT 1 FROM pg_constraint
            WHERE conrelid = to_regclass('public.memories')
              AND conname = 'memories_owner_scope_consistent'
              AND contype = 'c'
              AND convalidated)),
        ('constraint public.memories.memories_tags_json_array validated', EXISTS (
            SELECT 1 FROM pg_constraint
            WHERE conrelid = to_regclass('public.memories')
              AND conname = 'memories_tags_json_array'
              AND contype = 'c'
              AND convalidated)),
        ('constraint public.memories.memories_importance_range validated', EXISTS (
            SELECT 1 FROM pg_constraint
            WHERE conrelid = to_regclass('public.memories')
              AND conname = 'memories_importance_range'
              AND contype = 'c'
              AND convalidated))
)
SELECT name
FROM required
WHERE NOT present
ORDER BY name
