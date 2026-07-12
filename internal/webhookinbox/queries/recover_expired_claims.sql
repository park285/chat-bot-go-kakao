UPDATE webhook_inbox
SET status = 'retry', available_at = NOW(), claimed_at = NULL, updated_at = NOW(), last_error = 'processing lease expired'
WHERE status = 'processing' AND claimed_at < $1
