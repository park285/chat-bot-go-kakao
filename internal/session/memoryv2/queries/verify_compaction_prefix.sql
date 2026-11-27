SELECT a.ordinal, a.body, b.ordinal, b.body FROM
(SELECT ordinal, body FROM session_context_items WHERE session_id = ?1 AND part = 'recent' ORDER BY ordinal LIMIT 1) a,
(SELECT ordinal, body FROM session_context_items WHERE session_id = ?1 AND part = 'recent' ORDER BY ordinal LIMIT 1 OFFSET ?2) b
