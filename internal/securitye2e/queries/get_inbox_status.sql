SELECT status
FROM webhook_inbox
WHERE message_id = $1
