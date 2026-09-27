UPDATE session_metadata
SET turn_count = 0,
    updated_at = now()
WHERE session_id = $1
