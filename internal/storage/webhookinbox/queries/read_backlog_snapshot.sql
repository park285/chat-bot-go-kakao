SELECT COUNT(webhook_inbox.id) FILTER (WHERE status IN ('pending', 'retry')),
       COUNT(webhook_inbox.id) FILTER (WHERE status = 'processing'),
       COALESCE(EXTRACT(EPOCH FROM (NOW() - MIN(created_at) FILTER (WHERE status IN ('pending', 'retry', 'processing')))), 0),
       COUNT(webhook_inbox.id) FILTER (WHERE status = 'dead'),
       COALESCE(EXTRACT(EPOCH FROM (NOW() - MIN(created_at) FILTER (WHERE status = 'retry'))), 0),
       COALESCE(EXTRACT(EPOCH FROM (NOW() - MIN(COALESCE(completed_at, created_at)) FILTER (WHERE status = 'dead'))), 0)
FROM webhook_inbox
WHERE status IN ('pending', 'retry', 'processing', 'dead')
