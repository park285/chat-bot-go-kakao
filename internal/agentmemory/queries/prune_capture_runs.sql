DELETE FROM memory_capture_runs
WHERE capture_id IN (
    SELECT capture_id
    FROM memory_capture_runs
    WHERE completed_at < $1
    ORDER BY completed_at ASC, capture_id ASC
    LIMIT $2
)
