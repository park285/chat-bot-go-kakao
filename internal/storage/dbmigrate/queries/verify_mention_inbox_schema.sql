WITH expected_columns(table_name, column_name, udt_name, is_nullable, default_expression) AS (
    VALUES
        ('mention_inbox_items', 'id', 'int8', 'NO', 'sequence'),
        ('mention_inbox_items', 'room_id', 'text', 'NO', 'none'),
        ('mention_inbox_items', 'target_user_id', 'text', 'NO', 'none'),
        ('mention_inbox_items', 'source_message_id', 'text', 'NO', 'none'),
		('mention_inbox_items', 'source_thread_scope', 'int4', 'NO', 'none'),
		('mention_inbox_items', 'source_thread_id', 'text', 'YES', 'none'),
        ('mention_inbox_items', 'sender_user_id', 'text', 'NO', 'none'),
        ('mention_inbox_items', 'sender_name_snapshot', 'text', 'NO', '''''::text'),
        ('mention_inbox_items', 'mentioned_at', 'timestamptz', 'NO', 'none'),
        ('mention_inbox_items', 'state', 'text', 'NO', '''pending''::text'),
        ('mention_inbox_items', 'claim_id', 'text', 'YES', 'none'),
        ('mention_inbox_items', 'resolution_reason', 'text', 'NO', '''''::text'),
        ('mention_inbox_items', 'consumed_at', 'timestamptz', 'YES', 'none'),
        ('mention_inbox_items', 'created_at', 'timestamptz', 'NO', 'now()'),
        ('mention_inbox_items', 'updated_at', 'timestamptz', 'NO', 'now()'),
        ('mention_digest_claims', 'id', 'text', 'NO', 'none'),
        ('mention_digest_claims', 'room_id', 'text', 'NO', 'none'),
        ('mention_digest_claims', 'target_user_id', 'text', 'NO', 'none'),
        ('mention_digest_claims', 'return_message_id', 'text', 'NO', 'none'),
        ('mention_digest_claims', 'reply_thread_id', 'text', 'NO', 'none'),
        ('mention_digest_claims', 'reply_thread_scope', 'int4', 'NO', '2'),
        ('mention_digest_claims', 'returned_at', 'timestamptz', 'NO', 'none'),
        ('mention_digest_claims', 'state', 'text', 'NO', '''preparing''::text'),
        ('mention_digest_claims', 'markdown_body', 'text', 'YES', 'none'),
        ('mention_digest_claims', 'body_sha256', 'text', 'YES', 'none'),
        ('mention_digest_claims', 'remaining_count', 'int4', 'NO', '0'),
        ('mention_digest_claims', 'attempts', 'int4', 'NO', '0'),
        ('mention_digest_claims', 'first_attempt_at', 'timestamptz', 'YES', 'none'),
        ('mention_digest_claims', 'last_attempt_at', 'timestamptz', 'YES', 'none'),
        ('mention_digest_claims', 'completed_at', 'timestamptz', 'YES', 'none'),
        ('mention_digest_claims', 'created_at', 'timestamptz', 'NO', 'now()'),
        ('mention_digest_claims', 'updated_at', 'timestamptz', 'NO', 'now()')
),
actual_columns AS (
    SELECT table_name, column_name, udt_name, is_nullable, column_default
    FROM information_schema.columns
    WHERE table_schema = 'public'
      AND table_name IN ('mention_inbox_items', 'mention_digest_claims')
),
expected_constraints(table_name, constraint_name, constraint_type, required_tokens) AS (
    VALUES
        ('mention_inbox_items', 'mention_inbox_items_pkey', 'p', ARRAY['primary key (id)']),
        ('mention_inbox_items', 'mention_inbox_items_room_id_numeric', 'c', ARRAY['room_id', '''^[1-9][0-9]*$''']),
        ('mention_inbox_items', 'mention_inbox_items_target_user_id_not_blank', 'c', ARRAY['btrim(target_user_id)', '<>']),
        ('mention_inbox_items', 'mention_inbox_items_source_message_id_numeric', 'c', ARRAY['source_message_id', '''^[1-9][0-9]*$''']),
		('mention_inbox_items', 'mention_inbox_items_source_thread_scope_valid', 'c', ARRAY['source_thread_scope >= 0']),
		('mention_inbox_items', 'mention_inbox_items_source_thread_context_valid', 'c', ARRAY['source_thread_scope = 0', 'source_thread_scope = 1', 'source_thread_scope >= 2', 'source_thread_id is null', 'source_thread_id ~ ''^[1-9][0-9]*$''']),
        ('mention_inbox_items', 'mention_inbox_items_sender_user_id_not_blank', 'c', ARRAY['btrim(sender_user_id)', '<>']),
        ('mention_inbox_items', 'mention_inbox_items_sender_name_snapshot_size', 'c', ARRAY['char_length(sender_name_snapshot)', '<= 80']),
        ('mention_inbox_items', 'mention_inbox_items_state_valid', 'c', ARRAY['state', '''pending''', '''claimed''', '''delivered''', '''ignored''']),
        ('mention_inbox_items', 'mention_inbox_items_resolution_reason_valid', 'c', ARRAY['resolution_reason', '''recent_return''', '''expired''', '''delivered''', '''permanent_failure''']),
        ('mention_inbox_items', 'mention_inbox_items_state_consistent', 'c', ARRAY['state', 'claim_id is null', 'claim_id is not null', 'consumed_at is null', 'consumed_at is not null', 'resolution_reason', '''permanent_failure''']),
        ('mention_inbox_items', 'mention_inbox_items_source_unique', 'u', ARRAY['unique (room_id, target_user_id, source_message_id)']),
        ('mention_inbox_items', 'mention_inbox_items_claim_id_fkey', 'f', ARRAY['foreign key (claim_id)', 'references mention_digest_claims(id)', 'on delete restrict']),
        ('mention_digest_claims', 'mention_digest_claims_pkey', 'p', ARRAY['primary key (id)']),
        ('mention_digest_claims', 'mention_digest_claims_id_sha256', 'c', ARRAY['id', '''^[0-9a-f]{64}$''']),
        ('mention_digest_claims', 'mention_digest_claims_room_id_numeric', 'c', ARRAY['room_id', '''^[1-9][0-9]*$''']),
        ('mention_digest_claims', 'mention_digest_claims_target_user_id_not_blank', 'c', ARRAY['btrim(target_user_id)', '<>']),
        ('mention_digest_claims', 'mention_digest_claims_return_message_id_numeric', 'c', ARRAY['return_message_id', '''^[1-9][0-9]*$''']),
        ('mention_digest_claims', 'mention_digest_claims_reply_thread_id_numeric', 'c', ARRAY['reply_thread_id', '''^[1-9][0-9]*$''']),
        ('mention_digest_claims', 'mention_digest_claims_reply_thread_scope_valid', 'c', ARRAY['reply_thread_scope = 2']),
        ('mention_digest_claims', 'mention_digest_claims_state_valid', 'c', ARRAY['state', '''preparing''', '''ready''', '''delivered''', '''failed''']),
        ('mention_digest_claims', 'mention_digest_claims_remaining_count_nonnegative', 'c', ARRAY['remaining_count >= 0']),
        ('mention_digest_claims', 'mention_digest_claims_attempts_nonnegative', 'c', ARRAY['attempts >= 0']),
        ('mention_digest_claims', 'mention_digest_claims_body_size', 'c', ARRAY['char_length(markdown_body)', '<= 15000']),
        ('mention_digest_claims', 'mention_digest_claims_body_hash_valid', 'c', ARRAY['body_sha256', '''^[0-9a-f]{64}$''']),
        ('mention_digest_claims', 'mention_digest_claims_state_consistent', 'c', ARRAY['state', '''failed''', 'markdown_body is null', 'markdown_body is not null', 'body_sha256 is null', 'body_sha256 is not null', 'completed_at is null', 'completed_at is not null']),
        ('mention_digest_claims', 'mention_digest_claims_return_unique', 'u', ARRAY['unique (room_id, target_user_id, return_message_id)'])
),
actual_constraints AS (
    SELECT relation.relname AS table_name,
           constraint_row.conname AS constraint_name,
           constraint_row.contype::text AS constraint_type,
           constraint_row.convalidated,
           lower(pg_get_constraintdef(constraint_row.oid)) AS definition
    FROM pg_constraint AS constraint_row
    JOIN pg_class AS relation ON relation.oid = constraint_row.conrelid
    WHERE relation.relnamespace = 'public'::regnamespace
      AND relation.relname IN ('mention_inbox_items', 'mention_digest_claims')
),
expected_indexes(table_name, index_name, unique_required, definition_tokens, predicate_tokens) AS (
    VALUES
        ('mention_inbox_items', 'idx_mention_inbox_items_pending', false, ARRAY['(room_id, target_user_id, mentioned_at, id)'], ARRAY['state', '''pending''']),
        ('mention_inbox_items', 'idx_mention_inbox_items_claim', false, ARRAY['(claim_id, mentioned_at, id)'], ARRAY['claim_id is not null']),
        ('mention_inbox_items', 'idx_mention_inbox_items_consumed', false, ARRAY['(consumed_at, id)'], ARRAY['consumed_at is not null']),
        ('mention_digest_claims', 'idx_mention_digest_claims_one_active', true, ARRAY['(room_id, target_user_id)'], ARRAY['state', '''preparing''', '''ready''']),
        ('mention_digest_claims', 'idx_mention_digest_claims_active_return', false, ARRAY['(return_message_id, state)'], ARRAY[]::text[]),
        ('mention_digest_claims', 'idx_mention_digest_claims_completed', false, ARRAY['(completed_at, id)'], ARRAY['completed_at is not null'])
),
actual_indexes AS (
    SELECT table_relation.relname AS table_name,
           index_relation.relname AS index_name,
           index_row.indisunique,
           index_row.indisvalid,
           index_row.indisready,
           lower(pg_get_indexdef(index_row.indexrelid)) AS definition,
           lower(coalesce(pg_get_expr(index_row.indpred, index_row.indrelid), '')) AS predicate
    FROM pg_index AS index_row
    JOIN pg_class AS table_relation ON table_relation.oid = index_row.indrelid
    JOIN pg_class AS index_relation ON index_relation.oid = index_row.indexrelid
    WHERE table_relation.relnamespace = 'public'::regnamespace
      AND table_relation.relname IN ('mention_inbox_items', 'mention_digest_claims')
),
expected_triggers(table_name, trigger_name, function_name) AS (
    VALUES
        ('mention_digest_claims', 'trg_mention_digest_first_attempt_at', 'set_mention_digest_first_attempt_at')
),
actual_triggers AS (
    SELECT relation.relname AS table_name,
           trigger_row.tgname AS trigger_name,
           function_row.proname AS function_name,
           trigger_row.tgenabled
    FROM pg_trigger AS trigger_row
    JOIN pg_class AS relation ON relation.oid = trigger_row.tgrelid
    JOIN pg_proc AS function_row ON function_row.oid = trigger_row.tgfoid
    WHERE relation.relnamespace = 'public'::regnamespace
      AND NOT trigger_row.tgisinternal
),
required(name, present) AS (
    SELECT 'table public.' || expected.table_name,
           to_regclass('public.' || expected.table_name) IS NOT NULL
    FROM (VALUES ('mention_inbox_items'), ('mention_digest_claims')) AS expected(table_name)

    UNION ALL

    SELECT 'column public.' || expected.table_name || '.' || expected.column_name || ' contract',
           actual.column_name IS NOT NULL
             AND actual.udt_name = expected.udt_name
             AND actual.is_nullable = expected.is_nullable
             AND CASE expected.default_expression
                 WHEN 'none' THEN actual.column_default IS NULL
                 WHEN 'sequence' THEN actual.column_default LIKE 'nextval(%'
                 ELSE actual.column_default = expected.default_expression
             END
    FROM expected_columns AS expected
    LEFT JOIN actual_columns AS actual
      ON actual.table_name = expected.table_name
     AND actual.column_name = expected.column_name

    UNION ALL

    SELECT 'constraint public.' || expected.table_name || '.' || expected.constraint_name || ' validated contract',
           actual.constraint_name IS NOT NULL
             AND actual.constraint_type = expected.constraint_type
             AND actual.convalidated
             AND NOT EXISTS (
                 SELECT 1
                 FROM unnest(expected.required_tokens) AS required_token
                 WHERE strpos(actual.definition, required_token) = 0
             )
    FROM expected_constraints AS expected
    LEFT JOIN actual_constraints AS actual
      ON actual.table_name = expected.table_name
     AND actual.constraint_name = expected.constraint_name

    UNION ALL

    SELECT 'index public.' || expected.index_name || ' valid contract',
           actual.index_name IS NOT NULL
             AND actual.indisvalid
             AND actual.indisready
             AND (NOT expected.unique_required OR actual.indisunique)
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
    FROM expected_indexes AS expected
    LEFT JOIN actual_indexes AS actual
      ON actual.table_name = expected.table_name
     AND actual.index_name = expected.index_name

    UNION ALL

    SELECT 'trigger public.' || expected.table_name || '.' || expected.trigger_name || ' enabled contract',
           actual.trigger_name IS NOT NULL
             AND actual.function_name = expected.function_name
             AND actual.tgenabled = 'O'
    FROM expected_triggers AS expected
    LEFT JOIN actual_triggers AS actual
      ON actual.table_name = expected.table_name
     AND actual.trigger_name = expected.trigger_name
)
SELECT name
FROM required
WHERE NOT coalesce(present, false)
ORDER BY name;
