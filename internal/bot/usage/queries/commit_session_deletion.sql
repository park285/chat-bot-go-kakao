WITH committed AS (
    UPDATE session_deletion_tombstones
    SET state = 'deleted',
        deleted_at = CASE WHEN state = 'deleting' THEN now() ELSE deleted_at END
    WHERE session_id = $1
      AND state IN ('deleting', 'deleted')
    RETURNING session_id
), canceled AS (
    UPDATE question_reply_outbox
    SET state = 'canceled',
        thread_id = '',
        thread_scope = 0,
        reply_text = '[canceled]',
        storage_text = '',
        artifact_format = '',
        artifact_file_name = '',
        artifact_content_type = '',
        artifact_content = ''::bytea,
        input_tokens = 0,
        output_tokens = 0,
        total_tokens = 0,
        cached_input_tokens = 0,
        reasoning_output_tokens = 0,
        model = '',
        session_thread_id = '',
        capture_thread_id = '',
        memory_enabled = false,
        delivered_at = NULL,
        terminal_at = COALESCE(terminal_at, now())
    WHERE active_session_id = $1
      AND state IN ('staged', 'delivered', 'blocked', 'canceled')
      AND EXISTS (SELECT 1 FROM committed)
    RETURNING canonical_message_id
)
SELECT count(session_id)
FROM committed
CROSS JOIN LATERAL (SELECT count(canonical_message_id) FROM canceled) AS canceled_count
