WITH expected_inbox_columns(column_name, udt_name, is_nullable, default_expression) AS (
    VALUES
        ('id', 'int8', 'NO', 'sequence'),
        ('message_id', 'text', 'NO', 'none'),
        ('ordering_key', 'text', 'NO', 'none'),
        ('ordering_partition', 'text', 'YES', 'none'),
        ('payload', 'jsonb', 'NO', 'none'),
        ('status', 'text', 'NO', '''pending''::text'),
        ('attempts', 'int4', 'NO', '0'),
        ('available_at', 'timestamptz', 'NO', 'now()'),
        ('claimed_at', 'timestamptz', 'YES', 'none'),
        ('completed_at', 'timestamptz', 'YES', 'none'),
        ('last_error', 'text', 'NO', '''''::text'),
        ('created_at', 'timestamptz', 'NO', 'now()'),
        ('updated_at', 'timestamptz', 'NO', 'now()'),
        ('traceparent', 'text', 'YES', 'none'),
        ('resolved_at', 'timestamptz', 'YES', 'none'),
        ('resolved_by', 'text', 'YES', 'none'),
        ('resolution_disposition', 'text', 'YES', 'none')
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
        ('webhook_inbox_ordering_partition_not_blank', 'c', ARRAY['ordering_partition is null', 'btrim(ordering_partition)', '<>']),
        ('webhook_inbox_payload_object', 'c', ARRAY['jsonb_typeof(payload)', '''object''']),
        ('webhook_inbox_status_valid', 'c', ARRAY['status', '''pending''', '''processing''', '''retry''', '''succeeded''', '''dead''', '''stale''']),
        ('webhook_inbox_attempts_nonnegative', 'c', ARRAY['attempts', '>= 0']),
        ('webhook_inbox_resolution_consistent', 'c', ARRAY[
            'resolved_at is null', 'resolved_by is null', 'resolution_disposition is null',
            'status', '''dead''', 'resolved_at is not null', 'resolved_by is not null',
            'resolution_disposition is not null', 'resolved_by = btrim(resolved_by,',
            'length(resolved_by) > 0', 'length(resolved_by) <= 128', '''closed_without_replay'''
        ]),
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
        ('idx_webhook_inbox_backlog_snapshot', ARRAY['(status, created_at) include (completed_at, id)'], ARRAY['status', '''pending''', '''retry''', '''processing''', '''dead''']),
        ('idx_webhook_inbox_ordering', ARRAY['(ordering_key, id)'], ARRAY['status', '''pending''', '''processing''', '''retry''']),
        ('idx_webhook_inbox_ordering_partition', ARRAY['(ordering_key, ordering_partition, id)'], ARRAY['status', '''pending''', '''processing''', '''retry''']),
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
expected_usage_columns(column_name, udt_name, is_nullable, default_expression) AS (
    VALUES
        ('canonical_message_id', 'text', 'NO', 'none'),
        ('user_id', 'text', 'NO', 'none'),
        ('used_date', 'date', 'NO', 'none'),
        ('token_count', 'int8', 'NO', 'none'),
        ('state', 'text', 'NO', '''pending''::text'),
        ('created_at', 'timestamptz', 'NO', 'now()')
),
actual_usage_columns AS (
    SELECT column_name, udt_name, is_nullable, column_default
    FROM information_schema.columns
    WHERE table_schema = 'public'
      AND table_name = 'ai_usage_ledger'
),
expected_usage_constraints(constraint_name, constraint_type, required_tokens) AS (
    VALUES
        ('ai_usage_ledger_pkey', 'p', ARRAY['primary key (canonical_message_id)']),
        ('ai_usage_ledger_message_id_not_blank', 'c', ARRAY['btrim(canonical_message_id)', '<>']),
        ('ai_usage_ledger_user_id_not_blank', 'c', ARRAY['btrim(user_id)', '<>']),
        ('ai_usage_ledger_token_count_positive', 'c', ARRAY['token_count', '> 0']),
        ('ai_usage_ledger_state_valid', 'c', ARRAY['state', '''pending''', '''delivered'''])
),
actual_usage_constraints AS (
    SELECT constraint_row.conname AS constraint_name,
           constraint_row.contype::text AS constraint_type,
           constraint_row.convalidated,
           lower(pg_get_constraintdef(constraint_row.oid)) AS definition
    FROM pg_constraint AS constraint_row
    WHERE constraint_row.conrelid = to_regclass('public.ai_usage_ledger')
),
expected_preference_columns(column_name, udt_name, is_nullable, default_expression) AS (
    VALUES
        ('thread_replies_enabled', 'bool', 'NO', 'true'),
        ('persona_id', 'text', 'NO', '''''::text')
),
actual_preference_columns AS (
    SELECT column_name, udt_name, is_nullable, column_default
    FROM information_schema.columns
    WHERE table_schema = 'public'
      AND table_name = 'user_preferences'
),
required(name, present) AS (
    SELECT fixed.name, fixed.present
    FROM (VALUES
        ('table chatbotgo_observed_rooms', to_regclass('public.chatbotgo_observed_rooms') IS NOT NULL),
        ('table chat_summary_cursors', to_regclass('public.chat_summary_cursors') IS NOT NULL),
        ('table image_quota_usage', to_regclass('public.image_quota_usage') IS NOT NULL),
        ('table nickname_projection_events', to_regclass('public.nickname_projection_events') IS NOT NULL),
        ('table nickname_projection_negative_queries', to_regclass('public.nickname_projection_negative_queries') IS NOT NULL),
        ('table nickname_projection_sync_state', to_regclass('public.nickname_projection_sync_state') IS NOT NULL),
        ('table session_metadata', to_regclass('public.session_metadata') IS NOT NULL),
        ('table session_sequence_counters', to_regclass('public.session_sequence_counters') IS NOT NULL),
        ('table user_preferences', to_regclass('public.user_preferences') IS NOT NULL),
        ('table ai_usage_ledger', to_regclass('public.ai_usage_ledger') IS NOT NULL),
        ('table admin_ai_observations contract', to_regclass('public.admin_ai_observations') IS NOT NULL AND NOT EXISTS (
            SELECT 1 FROM (VALUES
                ('id', 'uuid'), ('provider', 'text'), ('model', 'text'), ('operation', 'text'),
                ('started_at', 'timestamptz'), ('duration_ms', 'int8'), ('outcome', 'text'),
                ('usage_reported', 'bool'), ('input_tokens', 'int8'), ('output_tokens', 'int8'),
                ('cached_input_tokens', 'int8'), ('cache_write_tokens', 'int8'), ('reasoning_output_tokens', 'int8'),
                ('estimated_cost_nanousd', 'int8'), ('cost_complete', 'bool'), ('price_version', 'text'), ('search_requests', 'int8')
            ) AS expected(name, type)
            LEFT JOIN information_schema.columns actual ON actual.table_schema = 'public'
                AND actual.table_name = 'admin_ai_observations' AND actual.column_name = expected.name
                AND actual.udt_name = expected.type
            WHERE actual.column_name IS NULL)),
        ('index admin_ai_observations period contract', EXISTS (
            SELECT 1 FROM pg_index i JOIN pg_class c ON c.oid = i.indexrelid
            WHERE i.indrelid = to_regclass('public.admin_ai_observations')
                AND c.relname = 'idx_admin_ai_observations_started' AND i.indisvalid AND i.indisready)),
        ('table question_reply_outbox', to_regclass('public.question_reply_outbox') IS NOT NULL),
        ('table session_deletion_tombstones', to_regclass('public.session_deletion_tombstones') IS NOT NULL),
        ('table session_turn_applications', to_regclass('public.session_turn_applications') IS NOT NULL),
        ('table webhook_inbox', to_regclass('public.webhook_inbox') IS NOT NULL),
        ('index public.idx_webhook_inbox_backlog_snapshot exact maintenance contract', EXISTS (
            SELECT 1
            FROM pg_index AS index_row
            JOIN pg_class AS index_class ON index_class.oid = index_row.indexrelid
            WHERE index_row.indrelid = to_regclass('public.webhook_inbox')
              AND index_class.relname = 'idx_webhook_inbox_backlog_snapshot'
              AND index_row.indisvalid
              AND index_row.indisready
              AND index_row.indnkeyatts = 2
              AND index_row.indnatts = 4
              AND ARRAY(
                  SELECT attribute_row.attname::text
                  FROM unnest(index_row.indkey) WITH ORDINALITY AS key_row(attnum, position)
                  JOIN pg_attribute AS attribute_row
                    ON attribute_row.attrelid = index_row.indrelid
                   AND attribute_row.attnum = key_row.attnum
                  ORDER BY key_row.position
              ) = ARRAY['status', 'created_at', 'completed_at', 'id']
              AND pg_get_expr(index_row.indpred, index_row.indrelid) =
                  '(status = ANY (ARRAY[''pending''::text, ''retry''::text, ''processing''::text, ''dead''::text]))')),
        ('index public.idx_ai_usage_ledger_user_date valid contract', EXISTS (
            SELECT 1
            FROM pg_index AS index_row
            JOIN pg_class AS index_class ON index_class.oid = index_row.indexrelid
            WHERE index_row.indrelid = to_regclass('public.ai_usage_ledger')
              AND index_class.relname = 'idx_ai_usage_ledger_user_date'
              AND index_row.indisvalid
              AND index_row.indisready
              AND strpos(lower(pg_get_indexdef(index_row.indexrelid)), '(user_id, used_date)') > 0
              AND strpos(lower(pg_get_indexdef(index_row.indexrelid)), 'include (token_count)') > 0)),
        ('index public.idx_ai_usage_ledger_retention valid contract', EXISTS (
            SELECT 1
            FROM pg_index AS index_row
            JOIN pg_class AS index_class ON index_class.oid = index_row.indexrelid
            WHERE index_row.indrelid = to_regclass('public.ai_usage_ledger')
              AND index_class.relname = 'idx_ai_usage_ledger_retention'
              AND index_row.indisvalid
              AND index_row.indisready
              AND strpos(lower(pg_get_indexdef(index_row.indexrelid)), '(used_date, canonical_message_id)') > 0)),
        ('index public.idx_question_reply_outbox_retention valid contract', EXISTS (
            SELECT 1
            FROM pg_index AS index_row
            JOIN pg_class AS index_class ON index_class.oid = index_row.indexrelid
            WHERE index_row.indrelid = to_regclass('public.question_reply_outbox')
              AND index_class.relname = 'idx_question_reply_outbox_retention'
              AND index_row.indisvalid AND index_row.indisready
              AND strpos(lower(pg_get_indexdef(index_row.indexrelid)), '(created_at, canonical_message_id)') > 0)),
        ('index public.idx_question_reply_outbox_terminal_retention valid contract', EXISTS (
            SELECT 1
            FROM pg_index AS index_row
            JOIN pg_class AS index_class ON index_class.oid = index_row.indexrelid
            WHERE index_row.indrelid = to_regclass('public.question_reply_outbox')
              AND index_class.relname = 'idx_question_reply_outbox_terminal_retention'
              AND index_row.indisvalid AND index_row.indisready
              AND strpos(lower(pg_get_indexdef(index_row.indexrelid)), '(terminal_at, canonical_message_id)') > 0
              AND strpos(lower(pg_get_indexdef(index_row.indexrelid)), 'terminal_at is not null') > 0)),
        ('index public.idx_question_reply_outbox_active_retention valid contract', EXISTS (
            SELECT 1
            FROM pg_index AS index_row
            JOIN pg_class AS index_class ON index_class.oid = index_row.indexrelid
            WHERE index_row.indrelid = to_regclass('public.question_reply_outbox')
              AND index_class.relname = 'idx_question_reply_outbox_active_retention'
              AND index_row.indisvalid AND index_row.indisready
              AND strpos(lower(pg_get_indexdef(index_row.indexrelid)), '(created_at, canonical_message_id)') > 0
              AND strpos(lower(coalesce(pg_get_expr(index_row.indpred, index_row.indrelid), '')), '''staged''') > 0
              AND strpos(lower(coalesce(pg_get_expr(index_row.indpred, index_row.indrelid), '')), '''delivered''') > 0)),
        ('index public.idx_session_deletion_tombstones_retention valid contract', EXISTS (
            SELECT 1
            FROM pg_index AS index_row
            JOIN pg_class AS index_class ON index_class.oid = index_row.indexrelid
            WHERE index_row.indrelid = to_regclass('public.session_deletion_tombstones')
              AND index_class.relname = 'idx_session_deletion_tombstones_retention'
              AND index_row.indisvalid AND index_row.indisready
              AND strpos(lower(pg_get_indexdef(index_row.indexrelid)), '(deleted_at, session_id)') > 0)),
        ('index public.idx_session_turn_applications_session_id valid contract', EXISTS (
            SELECT 1
            FROM pg_index AS index_row
            JOIN pg_class AS index_class ON index_class.oid = index_row.indexrelid
            WHERE index_row.indrelid = to_regclass('public.session_turn_applications')
              AND index_class.relname = 'idx_session_turn_applications_session_id'
              AND index_row.indisvalid AND index_row.indisready
              AND strpos(lower(pg_get_indexdef(index_row.indexrelid)), '(session_id)') > 0)),
        ('index public.idx_session_turn_applications_retention valid contract', EXISTS (
            SELECT 1
            FROM pg_index AS index_row
            JOIN pg_class AS index_class ON index_class.oid = index_row.indexrelid
            WHERE index_row.indrelid = to_regclass('public.session_turn_applications')
              AND index_class.relname = 'idx_session_turn_applications_retention'
              AND index_row.indisvalid AND index_row.indisready
              AND strpos(lower(pg_get_indexdef(index_row.indexrelid)), '(applied_at, canonical_message_id)') > 0)),
        ('column question_reply_outbox exact payload contract',
	            (SELECT count(column_name) FROM information_schema.columns
	             WHERE table_schema = 'public' AND table_name = 'question_reply_outbox') = 25
            AND NOT EXISTS (
            SELECT 1 FROM (VALUES
                ('canonical_message_id', 'text', 'NO'), ('user_id', 'text', 'NO'),
                ('room_id', 'text', 'NO'), ('thread_id', 'text', 'NO'),
                ('thread_scope', 'int4', 'NO'), ('client_request_id', 'text', 'NO'),
                ('active_session_id', 'text', 'NO'), ('session_thread_id', 'text', 'NO'),
                ('reply_text', 'text', 'NO'), ('storage_text', 'text', 'NO'),
                ('artifact_format', 'text', 'NO'), ('artifact_file_name', 'text', 'NO'),
                ('artifact_content_type', 'text', 'NO'), ('artifact_content', 'bytea', 'NO'),
                ('input_tokens', 'int8', 'NO'), ('output_tokens', 'int8', 'NO'),
                ('total_tokens', 'int8', 'NO'), ('cached_input_tokens', 'int8', 'NO'),
	                ('reasoning_output_tokens', 'int8', 'NO'), ('model', 'text', 'NO'),
	                ('reply_kind', 'text', 'NO'),
                ('state', 'text', 'NO'), ('created_at', 'timestamptz', 'NO'),
                ('delivered_at', 'timestamptz', 'YES'), ('terminal_at', 'timestamptz', 'YES')
            ) AS expected(column_name, udt_name, is_nullable)
            LEFT JOIN information_schema.columns AS actual
              ON actual.table_schema = 'public'
             AND actual.table_name = 'question_reply_outbox'
             AND actual.column_name = expected.column_name
            WHERE actual.column_name IS NULL OR actual.udt_name <> expected.udt_name OR actual.is_nullable <> expected.is_nullable)),
        ('column question_reply_outbox prompt content absent contract', NOT EXISTS (
            SELECT 1 FROM information_schema.columns
            WHERE table_schema = 'public' AND table_name = 'question_reply_outbox'
              AND column_name IN ('prompt', 'prompt_text', 'question_text'))),
        ('constraint public.question_reply_outbox validated contract', NOT EXISTS (
            SELECT 1 FROM (VALUES
                ('question_reply_outbox_pkey'),
                ('question_reply_outbox_message_id_not_blank'),
                ('question_reply_outbox_user_id_not_blank'),
                ('question_reply_outbox_room_id_not_blank'),
                ('question_reply_outbox_client_request_id_not_blank'),
                ('question_reply_outbox_thread_scope_nonnegative'),
                ('question_reply_outbox_reply_not_blank'),
                ('question_reply_outbox_tokens_nonnegative'),
                ('question_reply_outbox_state_valid'),
                ('question_reply_outbox_delivery_time_consistent'),
                ('question_reply_outbox_terminal_time_consistent'),
	                ('question_reply_outbox_artifact_consistent'),
	                ('question_reply_outbox_kind_valid'),
	                ('question_reply_outbox_notice_no_effects')
            ) AS expected(constraint_name)
            LEFT JOIN pg_constraint AS actual
              ON actual.conrelid = to_regclass('public.question_reply_outbox')
             AND actual.conname = expected.constraint_name
             AND actual.convalidated
            WHERE actual.oid IS NULL)),
	        ('constraint public.question_reply_outbox terminal states contract', EXISTS (
            SELECT 1
            FROM pg_constraint
            WHERE conrelid = to_regclass('public.question_reply_outbox')
              AND conname = 'question_reply_outbox_state_valid'
              AND convalidated
              AND strpos(lower(pg_get_constraintdef(oid)), '''finalized''') > 0
	              AND strpos(lower(pg_get_constraintdef(oid)), '''canceled''') > 0)),
	        ('column public.question_reply_outbox reply kind default contract', EXISTS (
	            SELECT 1
	            FROM information_schema.columns
	            WHERE table_schema = 'public'
	              AND table_name = 'question_reply_outbox'
	              AND column_name = 'reply_kind'
	              AND column_default = '''answer''::text')),
	        ('constraint public.question_reply_outbox notice kind contract', EXISTS (
	            SELECT 1
	            FROM pg_constraint
	            WHERE conrelid = to_regclass('public.question_reply_outbox')
	              AND conname = 'question_reply_outbox_kind_valid'
	              AND convalidated
	              AND pg_get_constraintdef(oid) =
	                  'CHECK ((reply_kind = ANY (ARRAY[''answer''::text, ''notice''::text])))')),
	        ('constraint public.question_reply_outbox notice no effects contract', EXISTS (
	            SELECT 1
	            FROM pg_constraint
	            WHERE conrelid = to_regclass('public.question_reply_outbox')
	              AND conname = 'question_reply_outbox_notice_no_effects'
	              AND convalidated
	              AND pg_get_constraintdef(oid) =
	                  'CHECK (((reply_kind <> ''notice''::text) OR ((storage_text = ''''::text) AND (artifact_format = ''''::text) AND (artifact_file_name = ''''::text) AND (artifact_content_type = ''''::text) AND (octet_length(artifact_content) = 0) AND (input_tokens = 0) AND (output_tokens = 0) AND (total_tokens = 0) AND (cached_input_tokens = 0) AND (reasoning_output_tokens = 0) AND (model = ''''::text) AND (active_session_id = ''''::text) AND (session_thread_id = ''''::text))))')),
        ('column session_deletion_tombstones contract', NOT EXISTS (
            SELECT 1 FROM (VALUES
                ('session_id', 'text', 'NO'), ('state', 'text', 'NO'),
                ('deleted_at', 'timestamptz', 'NO')
            ) AS expected(column_name, udt_name, is_nullable)
            LEFT JOIN information_schema.columns AS actual
              ON actual.table_schema = 'public'
             AND actual.table_name = 'session_deletion_tombstones'
             AND actual.column_name = expected.column_name
            WHERE actual.column_name IS NULL OR actual.udt_name <> expected.udt_name OR actual.is_nullable <> expected.is_nullable)),
        ('constraint public.session_deletion_tombstones state contract', EXISTS (
            SELECT 1
            FROM pg_constraint
            WHERE conrelid = to_regclass('public.session_deletion_tombstones')
              AND conname = 'session_deletion_tombstones_state_valid'
              AND convalidated
              AND strpos(lower(pg_get_constraintdef(oid)), '''deleting''') > 0
              AND strpos(lower(pg_get_constraintdef(oid)), '''deleted''') > 0)),
        ('column session_turn_applications contract', NOT EXISTS (
            SELECT 1 FROM (VALUES
                ('session_id', 'text', 'NO'), ('canonical_message_id', 'text', 'NO'),
                ('applied_at', 'timestamptz', 'NO')
            ) AS expected(column_name, udt_name, is_nullable)
            LEFT JOIN information_schema.columns AS actual
              ON actual.table_schema = 'public'
             AND actual.table_name = 'session_turn_applications'
             AND actual.column_name = expected.column_name
            WHERE actual.column_name IS NULL OR actual.udt_name <> expected.udt_name OR actual.is_nullable <> expected.is_nullable)),
        ('constraint public.session_turn_applications cascade contract', EXISTS (
            SELECT 1
            FROM pg_constraint
            WHERE conrelid = to_regclass('public.session_turn_applications')
              AND contype = 'f'
              AND convalidated
              AND confrelid = to_regclass('public.session_metadata')
              AND confdeltype = 'c')),
        ('constraint public.session_turn_applications canonical primary key contract', EXISTS (
            SELECT 1
            FROM pg_constraint
            WHERE conrelid = to_regclass('public.session_turn_applications')
              AND conname = 'session_turn_applications_pkey'
              AND contype = 'p'
              AND convalidated
              AND strpos(lower(pg_get_constraintdef(oid)), 'primary key (canonical_message_id)') > 0)),
        ('column session_metadata.thread_id', EXISTS (
            SELECT 1 FROM information_schema.columns
            WHERE table_schema = 'public' AND table_name = 'session_metadata' AND column_name = 'thread_id')),
        ('column session_thread_bindings contract', NOT EXISTS (
            SELECT 1 FROM (VALUES
                ('room_id', 'text', 'NO'), ('user_id', 'text', 'NO'),
                ('thread_id', 'text', 'NO'), ('session_id', 'text', 'NO'),
                ('created_at', 'timestamptz', 'NO'), ('binding_kind', 'text', 'NO')
            ) AS expected(column_name, udt_name, is_nullable)
            LEFT JOIN information_schema.columns AS actual
              ON actual.table_schema = 'public'
             AND actual.table_name = 'session_thread_bindings'
             AND actual.column_name = expected.column_name
            WHERE actual.column_name IS NULL
               OR actual.udt_name <> expected.udt_name
               OR actual.is_nullable <> expected.is_nullable)),
        ('constraint public.session_thread_bindings primary key contract', EXISTS (
            SELECT 1
            FROM pg_constraint
            WHERE conrelid = to_regclass('public.session_thread_bindings')
              AND conname = 'session_thread_bindings_pkey'
              AND contype = 'p'
              AND convalidated
              AND strpos(lower(pg_get_constraintdef(oid)), 'primary key (room_id, user_id, thread_id)') > 0)),
        ('constraint public.session_metadata owner session key contract', EXISTS (
            SELECT 1
            FROM pg_constraint
            WHERE conrelid = to_regclass('public.session_metadata')
              AND conname = 'session_metadata_owner_session_key'
              AND contype = 'u'
              AND convalidated
              AND strpos(lower(pg_get_constraintdef(oid)), 'unique (room_id, user_id, session_id)') > 0)),
        ('constraint public.session_thread_bindings owner cascade contract', EXISTS (
            SELECT 1
            FROM pg_constraint
            WHERE conrelid = to_regclass('public.session_thread_bindings')
              AND conname = 'session_thread_bindings_owner_fkey'
              AND contype = 'f'
              AND convalidated
              AND confrelid = to_regclass('public.session_metadata')
              AND confdeltype = 'c'
              AND strpos(lower(pg_get_constraintdef(oid)), 'foreign key (room_id, user_id, session_id)') > 0)),
        ('constraint public.session_thread_bindings blank identity contract', NOT EXISTS (
            SELECT 1
            FROM (VALUES
                ('session_thread_bindings_room_not_blank'),
                ('session_thread_bindings_user_not_blank'),
                ('session_thread_bindings_thread_not_blank'),
                ('session_thread_bindings_session_not_blank')
            ) AS expected(constraint_name)
            LEFT JOIN pg_constraint AS actual
              ON actual.conrelid = to_regclass('public.session_thread_bindings')
             AND actual.conname = expected.constraint_name
             AND actual.convalidated
            WHERE actual.oid IS NULL)),
        ('constraint public.session_thread_bindings kind contract', EXISTS (
            SELECT 1
            FROM pg_constraint
            WHERE conrelid = to_regclass('public.session_thread_bindings')
              AND conname = 'session_thread_bindings_kind_valid'
              AND convalidated
              AND strpos(lower(pg_get_constraintdef(oid)), '''implicit_reply''') > 0
              AND strpos(lower(pg_get_constraintdef(oid)), '''explicit_load''') > 0)),
        ('default public.session_thread_bindings.binding_kind contract', EXISTS (
            SELECT 1
            FROM information_schema.columns
            WHERE table_schema = 'public'
              AND table_name = 'session_thread_bindings'
              AND column_name = 'binding_kind'
              AND column_default = '''implicit_reply''::text')),
        ('function public.bind_session_thread contract',
            to_regprocedure('public.bind_session_thread(text,text,text,text)') IS NOT NULL),
        ('function public.bind_explicit_session_thread contract',
            to_regprocedure('public.bind_explicit_session_thread(text,text,text,text)') IS NOT NULL),
        ('function public.bind_session_thread_internal eviction contract',
            to_regprocedure('public.bind_session_thread_internal(text,text,text,text,boolean,timestamptz)') IS NOT NULL),
        ('trigger public.session_metadata_thread_guard contract', EXISTS (
            SELECT 1
            FROM pg_trigger
            WHERE tgrelid = to_regclass('public.session_metadata')
              AND tgname = 'session_metadata_thread_guard'
              AND tgenabled <> 'D'
              AND NOT tgisinternal)),
        ('trigger public.question_reply_outbox_thread_binding contract', EXISTS (
            SELECT 1
            FROM pg_trigger
            WHERE tgrelid = to_regclass('public.question_reply_outbox')
              AND tgname = 'question_reply_outbox_thread_binding'
              AND tgenabled <> 'D'
              AND NOT tgisinternal))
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

    SELECT 'column ai_usage_ledger.' || expected.column_name || ' contract',
           actual.column_name IS NOT NULL
             AND actual.udt_name = expected.udt_name
             AND actual.is_nullable = expected.is_nullable
             AND CASE expected.default_expression
                 WHEN 'none' THEN actual.column_default IS NULL
                 ELSE actual.column_default = expected.default_expression
             END
    FROM expected_usage_columns AS expected
    LEFT JOIN actual_usage_columns AS actual USING (column_name)

    UNION ALL

    SELECT 'column user_preferences.' || expected.column_name || ' contract',
           actual.column_name IS NOT NULL
             AND actual.udt_name = expected.udt_name
             AND actual.is_nullable = expected.is_nullable
             AND CASE expected.default_expression
                 WHEN 'none' THEN actual.column_default IS NULL
                 ELSE actual.column_default = expected.default_expression
             END
    FROM expected_preference_columns AS expected
    LEFT JOIN actual_preference_columns AS actual USING (column_name)

    UNION ALL

    SELECT 'constraint public.ai_usage_ledger.' || expected.constraint_name || ' validated contract',
           actual.constraint_name IS NOT NULL
             AND actual.constraint_type = expected.constraint_type
             AND actual.convalidated
             AND NOT EXISTS (
                 SELECT 1
                 FROM unnest(expected.required_tokens) AS required_token
                 WHERE strpos(actual.definition, required_token) = 0
             )
    FROM expected_usage_constraints AS expected
    LEFT JOIN actual_usage_constraints AS actual USING (constraint_name)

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
ORDER BY name;
