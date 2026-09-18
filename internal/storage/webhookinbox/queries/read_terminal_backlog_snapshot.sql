SELECT COUNT(id),
       COALESCE(EXTRACT(EPOCH FROM (NOW() - MIN(terminal_at))), 0),
       (SELECT COUNT(inbox.id) FROM iris_webhook_inbox AS inbox
        JOIN chatbot_webhook_inbox_metadata AS metadata ON metadata.inbox_id = inbox.id
        WHERE inbox.scope = 'chatbotgo' AND inbox.status = 'manual_review' AND metadata.resolved_at IS NULL)
FROM iris_webhook_inbox
WHERE scope = 'chatbotgo' AND status = 'manual_review'
