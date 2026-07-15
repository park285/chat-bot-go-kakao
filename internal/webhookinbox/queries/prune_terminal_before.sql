WITH doomed AS (
    SELECT id
    FROM webhook_inbox
    WHERE status IN ('succeeded', 'dead', 'stale')
      AND completed_at IS NOT NULL
      AND completed_at < $1
    ORDER BY completed_at, id
    LIMIT $2
    FOR UPDATE SKIP LOCKED
)
DELETE FROM webhook_inbox AS inbox
USING doomed
WHERE inbox.id = doomed.id
