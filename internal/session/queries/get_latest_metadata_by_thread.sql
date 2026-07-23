SELECT session_id, room_id, user_id, thread_id, seq, preview, summary,
       turn_count, pinned, model, temperature, created_at, updated_at
FROM session_metadata
WHERE room_id = $1 AND user_id = $2 AND thread_id = $3
ORDER BY updated_at DESC, seq DESC
LIMIT 1
