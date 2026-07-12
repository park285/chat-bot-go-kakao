UPDATE webhook_inbox
SET status = 'dead', payload = '{}'::jsonb, completed_at = NOW(), updated_at = NOW(), last_error = $3
WHERE id = $1 AND status = 'processing' AND attempts = $2
