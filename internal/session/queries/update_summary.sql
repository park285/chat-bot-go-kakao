UPDATE session_metadata
SET summary = $2,
    updated_at = now()
WHERE session_id = $1
