UPDATE chatbot_webhook_inbox_metadata
SET last_error = coalesce($2::text, last_error), retry_scheduled = $3
WHERE inbox_id = ANY($1::bigint[])
