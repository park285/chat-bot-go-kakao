WITH expected(column_name, udt_name, nullable, default_value) AS (
    VALUES ('inbox_id', 'int8', 'NO', NULL), ('traceparent', 'text', 'YES', NULL),
        ('last_error', 'text', 'NO', '''''::text'), ('retry_scheduled', 'bool', 'NO', 'false'),
        ('resolved_at', 'timestamptz', 'YES', NULL), ('resolved_by', 'text', 'YES', NULL),
        ('resolution_disposition', 'text', 'YES', NULL)
), required(name, present) AS (
    SELECT 'column chatbot_webhook_inbox_metadata.' || expected.column_name,
           actual.column_name IS NOT NULL AND actual.udt_name = expected.udt_name
           AND actual.is_nullable = expected.nullable
           AND actual.column_default IS NOT DISTINCT FROM expected.default_value
    FROM expected LEFT JOIN information_schema.columns actual
      ON actual.table_schema = 'public' AND actual.table_name = 'chatbot_webhook_inbox_metadata'
      AND actual.column_name = expected.column_name
    UNION ALL
    SELECT 'constraint chatbot_webhook_inbox_metadata.' || specification.constraint_name,
           EXISTS (SELECT 1 FROM pg_constraint c
               WHERE c.conrelid = to_regclass('public.chatbot_webhook_inbox_metadata')
                 AND c.conname = specification.constraint_name AND c.convalidated
                 AND NOT EXISTS (SELECT 1 FROM unnest(specification.tokens) token
                     WHERE strpos(lower(pg_get_constraintdef(c.oid)), token) = 0))
    FROM (VALUES
        ('chatbot_webhook_inbox_metadata_pkey', ARRAY['primary key (inbox_id)']),
        ('chatbot_webhook_inbox_metadata_inbox_id_fkey', ARRAY['foreign key (inbox_id)', 'references iris_webhook_inbox(id)', 'on delete cascade']),
        ('chatbot_inbox_resolution_consistent', ARRAY['resolved_at is null', 'resolved_by is null', 'resolution_disposition is null',
            'resolved_at is not null', 'resolved_by is not null', 'resolution_disposition is not null',
            'resolved_by = btrim(resolved_by,', 'length(resolved_by) >= 1', 'length(resolved_by) <= 128', 'closed_without_replay'])
    ) specification(constraint_name, tokens)
    UNION ALL
    SELECT 'trigger ' || specification.trigger_name,
           EXISTS (SELECT 1 FROM pg_trigger t
               WHERE t.tgrelid = to_regclass(specification.table_name)
                 AND t.tgname = specification.trigger_name AND t.tgenabled = 'O'
                 AND t.tgfoid = to_regprocedure(specification.function_name) AND NOT t.tgisinternal)
    FROM (VALUES
        ('public.chatbot_webhook_inbox_metadata', 'chatbot_inbox_resolution_guard', 'check_chatbot_inbox_resolution()'),
        ('public.iris_webhook_inbox', 'chatbot_inbox_resolved_state_guard', 'check_chatbot_inbox_resolved_state()')
    ) specification(table_name, trigger_name, function_name)
)
SELECT name FROM required WHERE NOT coalesce(present, false) ORDER BY name;
