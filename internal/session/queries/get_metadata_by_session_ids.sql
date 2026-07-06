SELECT session_id, room_id, user_id, thread_id, seq, preview, summary,
       turn_count, pinned, model, temperature, created_at, updated_at
FROM session_metadata
WHERE session_id = ANY($1)
ORDER BY updated_at DESC
