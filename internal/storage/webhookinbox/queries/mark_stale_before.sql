WITH pending_candidates AS MATERIALIZED (
    SELECT id, created_at
    FROM webhook_inbox
    WHERE status = 'pending' AND created_at < $1
    ORDER BY created_at
    LIMIT $2
), retry_candidates AS MATERIALIZED (
    SELECT id, created_at
    FROM webhook_inbox
    WHERE status = 'retry' AND created_at < $1
    ORDER BY created_at
    LIMIT $2
), preselected AS MATERIALIZED (
    SELECT id, created_at FROM pending_candidates
    UNION ALL
    SELECT id, created_at FROM retry_candidates
), candidates AS (
    SELECT inbox.id
    FROM webhook_inbox AS inbox
    WHERE inbox.id = ANY(ARRAY(SELECT id FROM preselected))
      AND inbox.status IN ('pending', 'retry')
      AND inbox.created_at < $1
    ORDER BY inbox.created_at, inbox.id
    LIMIT $2
    FOR UPDATE OF inbox SKIP LOCKED
)
UPDATE webhook_inbox AS inbox
SET status = 'stale', payload = '{}'::jsonb, completed_at = NOW(), updated_at = NOW(), last_error = 'inbox age exceeded'
WHERE inbox.id = ANY(ARRAY(SELECT id FROM candidates))
