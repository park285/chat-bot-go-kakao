WITH candidates AS (
    SELECT id
    FROM webhook_inbox
    WHERE status = 'processing' AND claimed_at < $1
    ORDER BY claimed_at, id
    LIMIT $3
    FOR UPDATE SKIP LOCKED
), recovered AS (
    UPDATE webhook_inbox AS inbox
    SET status = CASE WHEN $2 > 0 AND attempts >= $2 THEN 'dead' ELSE 'retry' END,
        payload = CASE WHEN $2 > 0 AND attempts >= $2 THEN '{}'::jsonb ELSE payload END,
        completed_at = CASE WHEN $2 > 0 AND attempts >= $2 THEN NOW() ELSE completed_at END,
        available_at = CASE WHEN $2 > 0 AND attempts >= $2 THEN available_at ELSE NOW() END,
        claimed_at = CASE WHEN $2 > 0 AND attempts >= $2 THEN claimed_at ELSE NULL END,
        updated_at = NOW(),
        last_error = CASE WHEN $2 > 0 AND attempts >= $2 THEN 'processing lease expired; max attempts exhausted' ELSE 'processing lease expired' END
    WHERE inbox.id = ANY(ARRAY(SELECT id FROM candidates))
    RETURNING inbox.status
)
SELECT COUNT(status) FILTER (WHERE status = 'retry'),
       COUNT(status) FILTER (WHERE status = 'dead')
FROM recovered
