UPDATE session_context_parts
SET expires_at = CASE WHEN ?2 THEN NULL ELSE ?4 + ?3 * 1000 END
WHERE session_id = ?1 AND (expires_at IS NULL OR expires_at > ?4)
