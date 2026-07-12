UPDATE webhook_inbox
SET status = 'stale', payload = '{}'::jsonb, completed_at = NOW(), updated_at = NOW(), last_error = 'inbox age exceeded'
WHERE status IN ('pending', 'retry') AND created_at < $1
