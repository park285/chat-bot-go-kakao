SELECT COUNT(id) FILTER (WHERE status = 'pending'),
       COUNT(id) FILTER (WHERE status = 'processing'),
       COALESCE(EXTRACT(EPOCH FROM (NOW() - MIN(created_at) FILTER (WHERE status IN ('pending', 'processing')))), 0),
       COUNT(id) FILTER (WHERE status = 'manual_review'),
       COALESCE(EXTRACT(EPOCH FROM (NOW() - MIN(created_at) FILTER (WHERE status = 'pending' AND id IN (SELECT inbox_id FROM chatbot_webhook_inbox_metadata WHERE retry_scheduled)))), 0),
       COALESCE(EXTRACT(EPOCH FROM (NOW() - MIN(terminal_at) FILTER (WHERE status = 'manual_review'))), 0),
       (SELECT COUNT(inbox.id) FROM iris_webhook_inbox AS inbox
        JOIN chatbot_webhook_inbox_metadata AS metadata ON metadata.inbox_id = inbox.id
        WHERE inbox.scope = 'chatbotgo' AND inbox.status = 'manual_review' AND metadata.resolved_at IS NULL)
FROM iris_webhook_inbox
WHERE scope = 'chatbotgo' AND status IN ('pending', 'processing', 'manual_review')
