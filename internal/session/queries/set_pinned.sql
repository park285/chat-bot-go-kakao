UPDATE session_metadata
SET pinned = $2,
    updated_at = now()
WHERE session_id = $1
