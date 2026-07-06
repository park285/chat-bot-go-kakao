SELECT COUNT(*)
FROM session_metadata
WHERE room_id = $1 AND user_id = $2 AND pinned = true
