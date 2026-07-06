UPDATE session_metadata
SET turn_count = turn_count + 1,
    preview = COALESCE(NULLIF($2, ''), preview),
    updated_at = now()
WHERE session_id = $1
