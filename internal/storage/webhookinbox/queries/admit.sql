-- sequence 할당 전에 canonical scope를 잠그고 recorder의 commit/rollback까지 유지한다.
-- partition별 실행은 claim이 소유하며 NULL partition barrier도 같은 admission 순서를 따른다.
WITH ordering_lock AS (
    SELECT pg_advisory_xact_lock(hashtext('webhook_inbox'), hashtext($2::text))
)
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
SELECT $1, $2, $3, $4::jsonb, $5, 'pending', 0, NOW(), NOW(), NOW()
FROM ordering_lock
ON CONFLICT (message_id) DO NOTHING
RETURNING id, created_at;
