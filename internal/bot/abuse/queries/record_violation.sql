INSERT INTO chatbot_abuse_state (subject, kind, value, expires_at)
VALUES (?1, 'vio', 1, ?3 + ?2)
ON CONFLICT (subject, kind) DO UPDATE SET
    value = CASE WHEN chatbot_abuse_state.expires_at <= ?3 THEN 1 ELSE chatbot_abuse_state.value + 1 END,
    expires_at = CASE WHEN chatbot_abuse_state.expires_at > ?3 THEN chatbot_abuse_state.expires_at ELSE ?3 + ?2 END
RETURNING value
