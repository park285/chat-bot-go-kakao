SELECT session_id, room_id, user_id, thread_id, seq, coalesce(preview,''),
       turn_count, pinned AND (pin_expires_at IS NULL OR pin_expires_at > statement_timestamp()), created_at, updated_at
FROM session_metadata
WHERE session_id = ANY($1)
ORDER BY updated_at DESC
