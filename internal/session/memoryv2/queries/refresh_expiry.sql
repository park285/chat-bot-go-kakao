UPDATE session_context_parts p SET expires_at=statement_timestamp()+$2::bigint*interval '1 second'
 FROM session_metadata m WHERE m.session_id=$1 AND p.session_id=m.session_id
 AND NOT (m.pinned AND (m.pin_expires_at IS NULL OR m.pin_expires_at>statement_timestamp()))
