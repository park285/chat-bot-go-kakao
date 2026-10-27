WITH preselected AS MATERIALIZED (
    SELECT id FROM iris_webhook_inbox
    WHERE scope = $1 AND status = 'pending' AND created_at < $2
    ORDER BY created_at, id
    LIMIT $3
)
SELECT id, message_id FROM iris_webhook_inbox
WHERE id = ANY(ARRAY(SELECT id FROM preselected))
  AND scope = $1 AND status = 'pending' AND created_at < $2
ORDER BY created_at, id
FOR UPDATE SKIP LOCKED
