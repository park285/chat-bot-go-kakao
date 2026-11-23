SELECT session_id,part FROM session_context_parts WHERE expires_at IS NULL OR expires_at>statement_timestamp()
