SELECT COUNT(id) FILTER (WHERE status = 'pending'),
       COUNT(id) FILTER (WHERE status = 'processing'),
       COALESCE(EXTRACT(EPOCH FROM (NOW() - MIN(created_at))), 0),
       COALESCE(EXTRACT(EPOCH FROM (NOW() - MIN(created_at) FILTER (WHERE status = 'pending' AND id IN (SELECT inbox_id FROM chatbot_webhook_inbox_metadata WHERE retry_scheduled)))), 0)
FROM iris_webhook_inbox
WHERE scope = 'chatbotgo' AND status IN ('pending', 'processing')
