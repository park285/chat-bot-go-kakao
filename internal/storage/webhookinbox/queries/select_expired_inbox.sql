SELECT id, message_id
FROM iris_webhook_inbox
WHERE scope = ?1 AND status = 'processing' AND lease_until < ?2
ORDER BY lease_until, id
LIMIT ?3
