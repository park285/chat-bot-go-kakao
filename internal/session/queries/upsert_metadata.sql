INSERT INTO session_metadata (session_id, room_id, user_id, thread_id, seq, preview, turn_count, pinned, created_at, updated_at)
VALUES ($1, $2, $3, $4, $5, $6, $7, $8, $9, $10)
ON CONFLICT (session_id) DO UPDATE SET
    preview     = COALESCE(NULLIF(EXCLUDED.preview, ''), session_metadata.preview),
    turn_count  = EXCLUDED.turn_count,
    updated_at  = EXCLUDED.updated_at
