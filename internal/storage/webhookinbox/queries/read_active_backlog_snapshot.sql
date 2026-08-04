SELECT COUNT(webhook_inbox.id) FILTER (WHERE status IN ('pending', 'retry')),
       COUNT(webhook_inbox.id) FILTER (WHERE status = 'processing'),
       COALESCE(EXTRACT(EPOCH FROM (NOW() - MIN(created_at))), 0),
       COALESCE(EXTRACT(EPOCH FROM (NOW() - MIN(created_at) FILTER (WHERE status = 'retry'))), 0)
FROM webhook_inbox
WHERE status IN ('pending', 'retry', 'processing')
