SELECT part FROM session_context_parts WHERE session_id=$1 ORDER BY part FOR UPDATE
