SELECT count(*)
FROM chatbot_webhook_inbox_metadata WHERE inbox_id = ANY($1::bigint[])
