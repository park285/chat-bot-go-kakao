UPDATE session_metadata
SET model = $2,
    updated_at = now()
WHERE session_id = $1
