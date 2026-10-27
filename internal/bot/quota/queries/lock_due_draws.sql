-- lease가 지난 미종결 draw를 오래된 순으로 잠근다. 다른 transaction이 잡은 draw는 다음 pass로 넘긴다.
SELECT message_id
FROM draw_operations
WHERE state IN ('reserved', 'provider_started') AND claim_expires_at <= now()
ORDER BY claim_expires_at, message_id
LIMIT $1
FOR UPDATE SKIP LOCKED
