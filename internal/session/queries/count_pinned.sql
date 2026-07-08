SELECT COUNT(session_id)
FROM session_metadata
WHERE room_id = $1 AND user_id = $2 AND pinned = true
