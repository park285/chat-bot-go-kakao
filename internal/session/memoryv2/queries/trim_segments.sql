DELETE FROM session_context_items WHERE session_id = ?1 AND part = 'segments' AND ordinal <= (
SELECT ordinal FROM session_context_items WHERE session_id = ?1 AND part = 'segments' ORDER BY ordinal DESC LIMIT 1 OFFSET ?2)
