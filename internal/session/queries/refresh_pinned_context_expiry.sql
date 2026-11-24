WITH expired AS (DELETE FROM session_context_parts WHERE session_id=$1 AND expires_at <= statement_timestamp())
UPDATE session_context_parts SET expires_at = CASE WHEN $2::boolean THEN NULL ELSE statement_timestamp() + $3::bigint * interval '1 second' END
WHERE session_id=$1 AND (expires_at IS NULL OR expires_at > statement_timestamp())
