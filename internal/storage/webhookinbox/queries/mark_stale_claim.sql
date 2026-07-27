UPDATE webhook_inbox
SET status = 'stale', payload = '{}'::jsonb, completed_at = NOW(), updated_at = NOW(), last_error = 'inbox age exceeded'
WHERE id = $1 AND status = 'processing' AND attempts = $2
