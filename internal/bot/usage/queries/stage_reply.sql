WITH session_state AS (
    SELECT EXISTS (
        SELECT 1
        FROM session_deletion_tombstones
        WHERE session_id = $15 AND state = 'deleted' AND $15 <> ''
    ) AS deleted
)
INSERT INTO question_reply_outbox (
    canonical_message_id, user_id, room_id, thread_id, thread_scope, client_request_id, reply_text, storage_text,
    input_tokens, output_tokens, total_tokens, cached_input_tokens,
    reasoning_output_tokens, model, active_session_id, session_thread_id,
    capture_thread_id, memory_enabled, state, terminal_at
)
SELECT $1, $2, $3,
       CASE WHEN deleted THEN '' ELSE $4 END,
       CASE WHEN deleted THEN 0 ELSE $5 END,
       $6,
       CASE WHEN deleted THEN '[canceled]' ELSE $7 END,
       CASE WHEN deleted THEN '' ELSE $8 END,
       CASE WHEN deleted THEN 0 ELSE $9 END,
       CASE WHEN deleted THEN 0 ELSE $10 END,
       CASE WHEN deleted THEN 0 ELSE $11 END,
       CASE WHEN deleted THEN 0 ELSE $12 END,
       CASE WHEN deleted THEN 0 ELSE $13 END,
       CASE WHEN deleted THEN '' ELSE $14 END,
       $15,
       CASE WHEN deleted THEN '' ELSE $16 END,
       CASE WHEN deleted THEN '' ELSE $17 END,
       CASE WHEN deleted THEN false ELSE $18 END,
       CASE WHEN deleted THEN 'canceled' ELSE 'staged' END,
       CASE WHEN deleted THEN now() ELSE NULL END
FROM session_state
ON CONFLICT (canonical_message_id) DO NOTHING
