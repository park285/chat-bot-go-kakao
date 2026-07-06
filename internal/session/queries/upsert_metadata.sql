INSERT INTO session_metadata (session_id, room_id, user_id, thread_id, seq, preview, summary, turn_count, pinned, model, temperature, created_at, updated_at)
VALUES ($1, $2, $3, $4, $5, $6, $7, $8, $9, $10, $11, $12, $13)
ON CONFLICT (session_id) DO UPDATE SET
    thread_id   = COALESCE(NULLIF(EXCLUDED.thread_id, ''), session_metadata.thread_id),
    preview     = COALESCE(NULLIF(EXCLUDED.preview, ''), session_metadata.preview),
    summary     = COALESCE(NULLIF(EXCLUDED.summary, ''), session_metadata.summary),
    turn_count  = EXCLUDED.turn_count,
    model       = EXCLUDED.model,
    temperature = EXCLUDED.temperature,
    updated_at  = EXCLUDED.updated_at
