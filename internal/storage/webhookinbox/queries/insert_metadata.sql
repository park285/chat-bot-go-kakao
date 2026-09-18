WITH inserted AS (
    INSERT INTO chatbot_webhook_inbox_metadata (inbox_id, traceparent)
    SELECT id, $3 FROM iris_webhook_inbox WHERE scope = $1 AND message_id = $2
    RETURNING inbox_id
)
SELECT inbox.created_at FROM iris_webhook_inbox AS inbox
JOIN inserted ON inserted.inbox_id = inbox.id
