INSERT INTO session_metadata (session_id, room_id, user_id, thread_id, seq, preview, turn_count, pinned, created_at, updated_at)
SELECT $1, $2, $3, $4, $5, $6, $7, $8, $9, $10
WHERE NOT EXISTS (SELECT FROM session_deletion_tombstones WHERE session_id=$1)
ON CONFLICT (session_id) DO UPDATE SET
    preview     = COALESCE(NULLIF(EXCLUDED.preview, ''), session_metadata.preview),
    turn_count  = EXCLUDED.turn_count,
    updated_at  = EXCLUDED.updated_at
WHERE (session_metadata.room_id, session_metadata.user_id, session_metadata.thread_id, session_metadata.seq)
    = (EXCLUDED.room_id, EXCLUDED.user_id, EXCLUDED.thread_id, EXCLUDED.seq)
