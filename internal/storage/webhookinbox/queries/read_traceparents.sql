SELECT inbox_id, coalesce(traceparent, '')
FROM chatbot_webhook_inbox_metadata WHERE inbox_id = ANY($1::bigint[])
