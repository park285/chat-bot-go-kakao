UPDATE webhook_inbox
SET status = 'retry', available_at = $3, claimed_at = NULL, updated_at = NOW(), last_error = $4
WHERE id = $1 AND status = 'processing' AND attempts = $2
