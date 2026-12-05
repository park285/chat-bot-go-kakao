SELECT EXISTS (
    SELECT 1 FROM draw_operations
    WHERE message_id = ?1 AND claim_token = ?2 AND state = 'provider_started' AND claim_expires_at > ?3
)
