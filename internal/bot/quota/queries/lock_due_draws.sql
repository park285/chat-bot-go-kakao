SELECT message_id
FROM draw_operations
WHERE state IN ('reserved', 'provider_started') AND claim_expires_at <= now()
ORDER BY claim_expires_at, message_id
LIMIT $1
FOR UPDATE SKIP LOCKED
