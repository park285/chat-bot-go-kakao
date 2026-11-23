SELECT COUNT(session_id)
FROM session_metadata
WHERE room_id = $1 AND user_id = $2 AND pinned = true
AND (pin_expires_at IS NULL OR pin_expires_at > statement_timestamp())
