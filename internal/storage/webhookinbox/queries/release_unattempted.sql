UPDATE webhook_inbox
SET status = 'pending',
    attempts = GREATEST(attempts - 1, 0),
    available_at = $3,
    claimed_at = NULL,
    updated_at = NOW()
WHERE id = $1 AND status = 'processing' AND attempts = $2
