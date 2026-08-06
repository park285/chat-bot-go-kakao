INSERT INTO webhook_inbox (
    message_id,
    ordering_key,
    ordering_partition,
    payload,
    traceparent,
    status,
    attempts,
    available_at,
    created_at,
    updated_at
)
VALUES ($1, $2, $3, $4::jsonb, $5, 'pending', 0, NOW(), NOW(), NOW())
ON CONFLICT (message_id) DO NOTHING
RETURNING id, created_at;
