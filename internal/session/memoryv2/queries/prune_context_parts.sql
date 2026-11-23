DELETE FROM session_context_parts WHERE (session_id,part) IN (
SELECT session_id,part FROM session_context_parts WHERE expires_at<=statement_timestamp()
ORDER BY expires_at,session_id,part LIMIT $1 FOR UPDATE SKIP LOCKED)
