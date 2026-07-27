UPDATE webhook_inbox
SET status = 'succeeded', payload = '{}'::jsonb, completed_at = NOW(), updated_at = NOW(), last_error = ''
WHERE id = $1 AND status = 'processing' AND attempts = $2
