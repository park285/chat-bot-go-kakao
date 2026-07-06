UPDATE session_metadata
SET temperature = $2,
    updated_at = now()
WHERE session_id = $1
