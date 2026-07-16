WITH expected_inbox_columns(column_name, udt_name, is_nullable, default_expression) AS (
    VALUES
        ('id', 'int8', 'NO', 'sequence'),
        ('message_id', 'text', 'NO', 'none'),
        ('ordering_key', 'text', 'NO', 'none'),
        ('payload', 'jsonb', 'NO', 'none'),
        ('status', 'text', 'NO', '''pending''::text'),
        ('attempts', 'int4', 'NO', '0'),
        ('available_at', 'timestamptz', 'NO', 'now()'),
        ('claimed_at', 'timestamptz', 'YES', 'none'),
        ('completed_at', 'timestamptz', 'YES', 'none'),
        ('last_error', 'text', 'NO', '''''::text'),
        ('created_at', 'timestamptz', 'NO', 'now()'),
        ('updated_at', 'timestamptz', 'NO', 'now()')
),
actual_inbox_columns AS (
    SELECT column_name, udt_name, is_nullable, column_default
    FROM information_schema.columns
    WHERE table_schema = 'public'
      AND table_name = 'webhook_inbox'
),
expected_inbox_constraints(constraint_name, constraint_type, required_tokens) AS (
    VALUES
        ('webhook_inbox_pkey', 'p', ARRAY['primary key (id)']),
        ('webhook_inbox_message_id_not_blank', 'c', ARRAY['btrim(message_id)', '<>']),
        ('webhook_inbox_ordering_key_not_blank', 'c', ARRAY['btrim(ordering_key)', '<>']),
        ('webhook_inbox_payload_object', 'c', ARRAY['jsonb_typeof(payload)', '''object''']),
        ('webhook_inbox_status_valid', 'c', ARRAY['status', '''pending''', '''processing''', '''retry''', '''succeeded''', '''dead''', '''stale''']),
        ('webhook_inbox_attempts_nonnegative', 'c', ARRAY['attempts', '>= 0']),
        ('webhook_inbox_message_id_unique', 'u', ARRAY['unique (message_id)'])
),
actual_inbox_constraints AS (
    SELECT constraint_row.conname AS constraint_name,
           constraint_row.contype::text AS constraint_type,
           constraint_row.convalidated,
           lower(pg_get_constraintdef(constraint_row.oid)) AS definition
    FROM pg_constraint AS constraint_row
    WHERE constraint_row.conrelid = to_regclass('public.webhook_inbox')
),
expected_inbox_indexes(index_name, definition_tokens, predicate_tokens) AS (
    VALUES
        ('idx_webhook_inbox_claim', ARRAY['(available_at, id)'], ARRAY['status', '''pending''', '''retry''']),
        ('idx_webhook_inbox_processing_lease', ARRAY['(claimed_at, id)'], ARRAY['status', '''processing''']),
        ('idx_webhook_inbox_ordering', ARRAY['(ordering_key, id)'], ARRAY['status', '''pending''', '''processing''', '''retry''']),
        ('idx_webhook_inbox_terminal_retention', ARRAY['(completed_at, id)'], ARRAY['status', '''succeeded''', '''dead''', '''stale''', 'completed_at is not null'])
),
actual_inbox_indexes AS (
    SELECT index_class.relname AS index_name,
           index_row.indisvalid,
           index_row.indisready,
           lower(pg_get_indexdef(index_row.indexrelid)) AS definition,
           lower(coalesce(pg_get_expr(index_row.indpred, index_row.indrelid), '')) AS predicate
    FROM pg_index AS index_row
    JOIN pg_class AS index_class ON index_class.oid = index_row.indexrelid
    WHERE index_row.indrelid = to_regclass('public.webhook_inbox')
),
required(name, present) AS (
    SELECT fixed.name, fixed.present
    FROM (VALUES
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
    ) AS fixed(name, present)

    UNION ALL

    SELECT 'column webhook_inbox.' || expected.column_name || ' contract',
           actual.column_name IS NOT NULL
             AND actual.udt_name = expected.udt_name
             AND actual.is_nullable = expected.is_nullable
             AND CASE expected.default_expression
                 WHEN 'none' THEN actual.column_default IS NULL
                 WHEN 'sequence' THEN actual.column_default LIKE 'nextval(%'
                 ELSE actual.column_default = expected.default_expression
             END
    FROM expected_inbox_columns AS expected
    LEFT JOIN actual_inbox_columns AS actual USING (column_name)

    UNION ALL

    SELECT 'constraint public.webhook_inbox.' || expected.constraint_name || ' validated contract',
           actual.constraint_name IS NOT NULL
             AND actual.constraint_type = expected.constraint_type
             AND actual.convalidated
             AND NOT EXISTS (
                 SELECT 1
                 FROM unnest(expected.required_tokens) AS required_token
                 WHERE strpos(actual.definition, required_token) = 0
             )
    FROM expected_inbox_constraints AS expected
    LEFT JOIN actual_inbox_constraints AS actual USING (constraint_name)

    UNION ALL

    SELECT 'index public.' || expected.index_name || ' valid contract',
           actual.index_name IS NOT NULL
             AND actual.indisvalid
             AND actual.indisready
             AND NOT EXISTS (
                 SELECT 1
                 FROM unnest(expected.definition_tokens) AS required_token
                 WHERE strpos(actual.definition, required_token) = 0
             )
             AND NOT EXISTS (
                 SELECT 1
                 FROM unnest(expected.predicate_tokens) AS required_token
                 WHERE strpos(actual.predicate, required_token) = 0
             )
    FROM expected_inbox_indexes AS expected
    LEFT JOIN actual_inbox_indexes AS actual USING (index_name)
)
SELECT name
FROM required
WHERE NOT coalesce(present, false)
ORDER BY name
