SELECT id, message_id
FROM iris_webhook_inbox
WHERE scope = $1 AND status = 'processing'
  AND lease_until < LEAST($2::timestamptz, now())
ORDER BY lease_until, id
LIMIT $3
FOR UPDATE SKIP LOCKED
