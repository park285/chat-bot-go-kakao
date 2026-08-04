SELECT COUNT(webhook_inbox.id),
       COALESCE(EXTRACT(EPOCH FROM (NOW() - MIN(COALESCE(completed_at, created_at)))), 0)
FROM webhook_inbox
WHERE status = 'dead'
