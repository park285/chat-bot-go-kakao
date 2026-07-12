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
        ('table webhook_inbox', to_regclass('public.webhook_inbox') IS NOT NULL),
        ('index idx_webhook_inbox_claim', to_regclass('public.idx_webhook_inbox_claim') IS NOT NULL),
        ('index idx_webhook_inbox_ordering', to_regclass('public.idx_webhook_inbox_ordering') IS NOT NULL),
        ('index idx_webhook_inbox_processing_lease', to_regclass('public.idx_webhook_inbox_processing_lease') IS NOT NULL),
        ('column memories.scope_key', EXISTS (
            SELECT 1 FROM information_schema.columns
            WHERE table_schema = 'public' AND table_name = 'memories' AND column_name = 'scope_key')),
        ('column session_metadata.thread_id', EXISTS (
            SELECT 1 FROM information_schema.columns
            WHERE table_schema = 'public' AND table_name = 'session_metadata' AND column_name = 'thread_id')),
        ('column webhook_inbox.message_id', EXISTS (
            SELECT 1 FROM information_schema.columns
            WHERE table_schema = 'public' AND table_name = 'webhook_inbox' AND column_name = 'message_id')),
        ('column webhook_inbox.ordering_key', EXISTS (
            SELECT 1 FROM information_schema.columns
            WHERE table_schema = 'public' AND table_name = 'webhook_inbox' AND column_name = 'ordering_key')),
        ('column webhook_inbox.payload', EXISTS (
            SELECT 1 FROM information_schema.columns
            WHERE table_schema = 'public' AND table_name = 'webhook_inbox' AND column_name = 'payload')),
        ('column webhook_inbox.status', EXISTS (
            SELECT 1 FROM information_schema.columns
            WHERE table_schema = 'public' AND table_name = 'webhook_inbox' AND column_name = 'status')),
        ('column webhook_inbox.attempts', EXISTS (
            SELECT 1 FROM information_schema.columns
            WHERE table_schema = 'public' AND table_name = 'webhook_inbox' AND column_name = 'attempts')),
        ('column webhook_inbox.available_at', EXISTS (
            SELECT 1 FROM information_schema.columns
            WHERE table_schema = 'public' AND table_name = 'webhook_inbox' AND column_name = 'available_at')),
        ('column webhook_inbox.claimed_at', EXISTS (
            SELECT 1 FROM information_schema.columns
            WHERE table_schema = 'public' AND table_name = 'webhook_inbox' AND column_name = 'claimed_at')),
        ('column webhook_inbox.created_at', EXISTS (
            SELECT 1 FROM information_schema.columns
            WHERE table_schema = 'public' AND table_name = 'webhook_inbox' AND column_name = 'created_at')),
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
