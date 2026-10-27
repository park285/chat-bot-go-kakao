-- 호출 transaction이 잠근 inbox 행의 draw를 잠근다. 다른 transaction이 잡은 draw와 lease가 살아 있는
-- reserved·provider_started draw는 blocked로 돌려 이번 inbox 회수에서 빼게 한다.
WITH locked AS MATERIALIZED (
    SELECT message_id, state, claim_expires_at
    FROM draw_operations
    WHERE message_id = ANY($1::text[])
    ORDER BY message_id
    FOR UPDATE SKIP LOCKED
)
SELECT d.message_id, COALESCE(l.state, ''),
       l.message_id IS NULL OR (l.state IN ('reserved', 'provider_started') AND l.claim_expires_at > now())
FROM draw_operations d
LEFT JOIN locked l ON l.message_id = d.message_id
WHERE d.message_id = ANY($1::text[])
