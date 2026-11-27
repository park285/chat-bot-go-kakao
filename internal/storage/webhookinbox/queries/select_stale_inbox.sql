SELECT id, message_id FROM iris_webhook_inbox
WHERE scope = ?1 AND status = 'pending' AND created_at < ?2
ORDER BY created_at, id
LIMIT ?3
