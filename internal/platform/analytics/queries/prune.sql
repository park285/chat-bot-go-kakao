DELETE FROM admin_ai_observations
WHERE id IN (
    SELECT id FROM admin_ai_observations
    WHERE started_at < now() - interval '30 days'
    ORDER BY started_at, id
    LIMIT 1000
    FOR UPDATE SKIP LOCKED
);
