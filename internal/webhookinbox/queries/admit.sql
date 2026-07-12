INSERT INTO webhook_inbox (message_id, ordering_key, payload)
VALUES ($1, $2, $3::jsonb)
ON CONFLICT (message_id) DO NOTHING
