WITH expected(names) AS (
    VALUES (ARRAY[
        '0002_user_preferences.sql',
        '0003_session_metadata.sql',
        '0004_chat_summary_cursors.sql',
        '0005_image_quota_usage.sql',
        '0007_agent_memory.sql',
        '0008_chatbotgo_observed_rooms.sql',
        '0009_pg18_autovacuum_policy.sql',
        '0010_nickname_projection.sql',
        '0011_final_query_optimization.sql',
        '0012_agent_memory_retention_index.sql',
        '0013_recall_projection_indexes.sql',
        '0014_projection_autovacuum.sql',
        '0015_drop_nickname_history.sql',
        '0016_drop_unused_memories_indexes.sql',
        '0017_memories_prune_updated_at_id.sql',
        '0018_nickname_projection_events_pk_user.sql',
        '0019_memories_id_not_empty.sql',
        '0020_memories_integrity_constraints.sql',
        '0021_memories_integrity_constraints_validate.sql',
        '0022_webhook_inbox.sql',
        '0023_webhook_inbox_terminal_retention_index.sql',
        '0024_mention_inbox.sql',
        '0025_mention_digest_first_attempt.sql',
        '0026_question_status_dashboard.sql',
        '0027_webhook_inbox_ordering_partition.sql',
        '0028_question_reply_artifacts.sql',
        '0029_drop_long_term_memory.sql',
        '0030_session_thread_bindings.sql',
        '0031_session_metadata_thread_index.sql',
        '0032_session_binding_provenance.sql',
        '0033_persona_preference.sql',
        '0034_webhook_inbox_backlog_snapshot_index.sql',
        '0035_webhook_inbox_traceparent.sql',
        '0036_mention_inbox_terminal_failure.sql',
        '0037_mention_inbox_source_context.sql',
        '0038_webhook_inbox_dead_resolution.sql',
        '0039_question_reply_notice_kind.sql',
        '0040_admin_ai_observations.sql',
        '0041_irisdurable_inbox.sql',
        '0042_revoke_public_session_binding_execute.sql',
        '0043_drop_retired_webhook_inbox.sql',
        '0044_admin_ai_billing.sql',
        '0045_draw_operations.sql',
        '0046_database_idle_transaction_timeout.sql',
        '0047_drop_mention_digest_active_return.sql',
        '0048_reply_rich_text.sql',
        '0049_drop_retired_schema_objects.sql',
        '0050_inbox_resolved_state_guard_condition.sql',
        '0051_retire_legacy_thread_alias_update.sql',
        '0052_drop_webhook_inbox_traceparent.sql',
        '0053_drop_user_preferences_retired_columns.sql',
        '0054_webhook_inbox_head_by_id.sql'
    ]::text[])
), receipts AS (
    SELECT array_agg(filename ORDER BY filename COLLATE "C")
               FILTER (WHERE filename COLLATE "C" <= '0055_chatbotgo_baseline.sql') AS names,
           bool_and(isfinite(applied_at) AND applied_at <= statement_timestamp()) AS valid_times,
           bool_and(filename COLLATE "C" ~ '^[0-9]{4}_[a-z0-9_]+[.]sql$') AS valid_names
    FROM public.schema_migrations
), result(rank, value) AS (
    SELECT 0, CASE
    WHEN NOT coalesce(r.valid_times, false) THEN 'invalid receipt time or empty ledger'
    WHEN NOT r.valid_names THEN 'unknown, mixed or gapped migration ledger'
    WHEN r.names = ARRAY['0055_chatbotgo_baseline.sql'] THEN 'baseline'
    WHEN r.names = e.names THEN 'legacy'
    WHEN r.names = e.names[1:cardinality(r.names)] THEN 'partial legacy ledger before ' || e.names[cardinality(r.names) + 1]
    ELSE 'unknown, mixed or gapped migration ledger'
    END
    FROM receipts r CROSS JOIN expected e
    UNION ALL
    SELECT 1, filename FROM public.schema_migrations WHERE filename COLLATE "C" > '0055_chatbotgo_baseline.sql'
)
SELECT value FROM result ORDER BY rank, value COLLATE "C";
